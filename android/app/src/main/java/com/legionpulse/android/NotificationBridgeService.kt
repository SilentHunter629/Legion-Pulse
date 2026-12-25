package com.legionpulse.android

import android.app.Notification
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.provider.Settings
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.CopyOnWriteArrayList

/**
 * Optional 100% Read-Only NotificationListenerService for Legion Pulse Android.
 * Enables live notification visibility and MediaSessionManager Now Playing access
 * when optionally granted by the user in Android Settings.
 */
class NotificationBridgeService : NotificationListenerService() {

    data class CapturedAlert(
        val id: Int,
        val app: String,
        val title: String,
        val body: String,
        val arrivalUnixSec: Long,
        val isMessage: Boolean
    ) {
        fun toJson(): JSONObject = JSONObject().apply {
            put("id", id)
            put("app", app)
            put("title", title)
            put("body", body)
            put("arrival_unix_sec", arrivalUnixSec)
            put("is_message", isMessage)
        }
    }

    override fun onListenerConnected() {
        super.onListenerConnected()
        refreshSnapshot()
    }

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        refreshSnapshot()
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        refreshSnapshot()
    }

    private fun refreshSnapshot() {
        val list = try {
            activeNotifications ?: emptyArray()
        } catch (_: Throwable) {
            emptyArray()
        }
        val pm = packageManager
        val out = mutableListOf<CapturedAlert>()
        for (sbn in list.sortedByDescending { it.postTime }) {
            val pkg = sbn.packageName ?: continue
            if (pkg == packageName) continue
            val notif = sbn.notification ?: continue
            val flags = notif.flags
            if ((flags and Notification.FLAG_GROUP_SUMMARY) != 0) continue
            if ((flags and Notification.FLAG_ONGOING_EVENT) != 0) continue

            val extras = notif.extras ?: continue
            val title = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString()?.trim().orEmpty()
            val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString()?.trim().orEmpty()
            if (title.isEmpty() && text.isEmpty()) continue

            val appLabel = try {
                val ai = pm.getApplicationInfo(pkg, 0)
                pm.getApplicationLabel(ai)?.toString()?.trim().orEmpty().ifEmpty { pkg }
            } catch (_: Throwable) {
                pkg
            }

            out.add(
                CapturedAlert(
                    id = sbn.key.hashCode(),
                    app = appLabel,
                    title = title.ifEmpty { appLabel },
                    body = text.take(200),
                    arrivalUnixSec = sbn.postTime / 1000L,
                    isMessage = notif.category == Notification.CATEGORY_MESSAGE
                )
            )
            if (out.size >= 25) break
        }
        cached.clear()
        cached.addAll(out)
    }

    companion object {
        private val cached = CopyOnWriteArrayList<CapturedAlert>()

        fun getComponentName(context: Context): ComponentName =
            ComponentName(context.applicationContext, NotificationBridgeService::class.java)

        fun isPermissionGranted(context: Context): Boolean {
            return try {
                val enabled = Settings.Secure.getString(
                    context.contentResolver,
                    "enabled_notification_listeners"
                ) ?: return false
                val flat = getComponentName(context).flattenToString()
                enabled.split(':').any { it.equals(flat, ignoreCase = true) }
            } catch (_: Throwable) {
                false
            }
        }

        fun getCachedNotificationsJson(): String {
            val arr = JSONArray()
            for (item in cached) arr.put(item.toJson())
            return arr.toString()
        }
    }
}

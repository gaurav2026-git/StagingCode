package com.nic.mparivahan.PushNotification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.RemoteViews
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.nic.mparivahan.Citizen.Activities.MainActivity
import com.nic.mparivahan.R
import android.os.Build;
import com.nic.mparivahan.Account.View.SignInScreen
import com.nic.mparivahan.Conts.Contstant.Companion.ChallanNotiTitla
import com.nic.mparivahan.Conts.Contstant.Companion.IntentChallVal
import com.nic.mparivahan.Conts.Contstant.Companion.IntentFlag
import com.nic.mparivahan.Conts.Contstant.Companion.IntentOtherVal
import com.nic.mparivahan.Session.FcmTokenSession
import com.nic.mparivahan.Session.UserSessionManager
import java.util.*
import kotlin.random.Random
import kotlin.random.Random.Default.nextInt


class LocalNotification
{

    companion object
    {
        private const val TAG = "MyFirebaseMsgService"

        fun showNotification(title: String?, message: String?,context: Context)
        {
            val myRandomValues = Random.nextInt(0,1000).toString()
            val channel_id = myRandomValues
            var builder: NotificationCompat.Builder = NotificationCompat.Builder(context,
                channel_id)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setAutoCancel(false)
                .setVibrate(longArrayOf(1000, 1000, 1000,
                    1000, 1000))
                .setOnlyAlertOnce(true)

            builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN)
            {
                builder.setContent(getCustomDesign(title, message,context))
            }
            // If Android Version is lower than Jelly Beans,
            else {
                builder.setContentTitle(title)
                    .setContentText(message)
                    .setSmallIcon(R.drawable.app_icon)
            }

            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            // Check if the Android Version is greater than Oreo
            if (Build.VERSION.SDK_INT
                >= Build.VERSION_CODES.O) {
                val notificationChannel = NotificationChannel(
                    channel_id, "mParivahan",
                    NotificationManager.IMPORTANCE_HIGH)
                notificationManager.createNotificationChannel(
                    notificationChannel)
            }
            notificationManager.notify(channel_id.toInt(), builder.build())
        }

        fun getCustomDesign(title: String?,
                            message: String?,context: Context): RemoteViews? {
            val remoteViews = RemoteViews(
                context.packageName,
                R.layout.notification_application_submit)
            remoteViews.setTextViewText(R.id.title, title)
            remoteViews.setTextViewText(R.id.message, message)
            return remoteViews
        }

    }
}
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


class MyFirebaseMessagingService : FirebaseMessagingService()
{

    companion object
    {
        private const val TAG = "MyFirebaseMsgService"
    }

    override fun onNewToken(p0: String)
    {
        super.onNewToken(p0)
        var fcmSession:FcmTokenSession = FcmTokenSession(this)
        Log.e("FcmTokenSession", p0.toString())
        fcmSession.saveDeviceToken(p0)
    }

    //this is called when a message is received
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        try
        {
            val myRandomValues = Random.nextInt(0,1000).toString()
            showNotification(remoteMessage.getNotification()?.getTitle(), remoteMessage.getNotification()?.getBody(),myRandomValues);
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }
        //check messages

    }


    fun getCustomDesign(title: String?,
                        message: String?): RemoteViews? {
        val remoteViews = RemoteViews(
                applicationContext.packageName,
                R.layout.notification)
        remoteViews.setTextViewText(R.id.title, title)
        remoteViews.setTextViewText(R.id.message, message)
        remoteViews.setImageViewResource(R.id.icon,
                R.drawable.app_icon)
        return remoteViews
    }

    // Method to display the notifications
    fun showNotification(title: String?, message: String?,channel_id:String)
    {
        var intent:Intent
        if(title.equals(ChallanNotiTitla,true))
        {
             intent = Intent(this, SignInScreen::class.java)
             intent.putExtra(IntentFlag,IntentChallVal)
             intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        else
        {
             intent = Intent(this, SignInScreen::class.java)
             intent.putExtra(IntentFlag,IntentOtherVal)
             intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        val channel_id = channel_id
        val pendingIntent: PendingIntent = PendingIntent.getActivity(
                this, 0, intent,
                PendingIntent.FLAG_ONE_SHOT)
        var builder: NotificationCompat.Builder = NotificationCompat.Builder(applicationContext,
                channel_id)
                .setSmallIcon(R.drawable.app_icon)
                .setAutoCancel(false)
                .setVibrate(longArrayOf(1000, 1000, 1000,
                        1000, 1000))
                .setOnlyAlertOnce(true)
                .setContentIntent(pendingIntent)


        builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN)
        {
            builder.setContent(
                    getCustomDesign(title, message))
        } // If Android Version is lower than Jelly Beans,
        else {
            builder.setContentTitle(title)
                    .setContentText(message)
                    .setSmallIcon(R.drawable.app_icon)
        }

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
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


}
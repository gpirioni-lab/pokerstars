package t7;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.liveperson.infra.v;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f17171a;

    /* renamed from: b  reason: collision with root package name */
    private final String f17172b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f17173c;

    /* renamed from: d  reason: collision with root package name */
    private int f17174d;

    /* renamed from: e  reason: collision with root package name */
    private PendingIntent f17175e;

    /* renamed from: t7.a$a  reason: collision with other inner class name */
    public static class C0240a {
        public static Notification.Builder a(Context context, String str, String str2) {
            if (Build.VERSION.SDK_INT < 26) {
                return new Notification.Builder(context);
            }
            b(context, str, str2);
            return new Notification.Builder(context, str);
        }

        @RequiresApi
        @VisibleForTesting
        public static void b(Context context, String str, String str2) {
            c(context).createNotificationChannel(new NotificationChannel(str, str2, 3));
        }

        @VisibleForTesting
        public static NotificationManager c(Context context) {
            return (NotificationManager) context.getSystemService("notification");
        }

        public static void d(Context context, String str) {
            ((NotificationManager) context.getSystemService("notification")).cancel(str, 1212322);
        }
    }

    public a(Context context, String str, String str2) {
        this.f17173c = context;
        this.f17171a = str;
        this.f17172b = str2;
    }

    private Notification.Builder b() {
        Notification.Builder a10 = C0240a.a(this.f17173c, this.f17173c.getString(v.push_notification_channel_id), this.f17173c.getString(v.push_notification_channel_name));
        a10.setContentTitle(this.f17171a).setAutoCancel(true).setDefaults(5).setSmallIcon(this.f17174d).setContentText(this.f17172b).setCategory("msg").setPriority(1);
        return a10;
    }

    public Notification.Builder a() {
        return C0240a.a(this.f17173c, this.f17173c.getString(v.foreground_service_notification_channel_id), this.f17173c.getString(v.foreground_service_notification_channel_name)).setContentTitle(this.f17171a).setSmallIcon(this.f17174d).setLargeIcon(BitmapFactory.decodeResource(this.f17173c.getResources(), this.f17174d)).setContentIntent(this.f17175e).setProgress(0, 0, true);
    }

    public a c(int i10) {
        this.f17174d = i10;
        return this;
    }

    public a d(PendingIntent pendingIntent) {
        this.f17175e = pendingIntent;
        return this;
    }

    public void e() {
        C0240a.c(this.f17173c).notify(1212322, b().build());
    }
}

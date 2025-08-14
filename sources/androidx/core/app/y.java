package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;

public class y {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final String f4382a;

    /* renamed from: b  reason: collision with root package name */
    CharSequence f4383b;

    /* renamed from: c  reason: collision with root package name */
    int f4384c;

    /* renamed from: d  reason: collision with root package name */
    String f4385d;

    /* renamed from: e  reason: collision with root package name */
    String f4386e;

    /* renamed from: f  reason: collision with root package name */
    boolean f4387f;

    /* renamed from: g  reason: collision with root package name */
    Uri f4388g;

    /* renamed from: h  reason: collision with root package name */
    AudioAttributes f4389h;

    /* renamed from: i  reason: collision with root package name */
    boolean f4390i;

    /* renamed from: j  reason: collision with root package name */
    int f4391j;

    /* renamed from: k  reason: collision with root package name */
    boolean f4392k;

    /* renamed from: l  reason: collision with root package name */
    long[] f4393l;

    /* renamed from: m  reason: collision with root package name */
    String f4394m;

    /* renamed from: n  reason: collision with root package name */
    String f4395n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f4396o;

    /* renamed from: p  reason: collision with root package name */
    private int f4397p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f4398q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f4399r;

    y(@NonNull String str, int i10) {
        this.f4387f = true;
        this.f4388g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.f4391j = 0;
        this.f4382a = (String) i.g(str);
        this.f4384c = i10;
        this.f4389h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    @RequiresApi
    y(@NonNull NotificationChannel notificationChannel) {
        this(notificationChannel.getId(), notificationChannel.getImportance());
        this.f4383b = notificationChannel.getName();
        this.f4385d = notificationChannel.getDescription();
        this.f4386e = notificationChannel.getGroup();
        this.f4387f = notificationChannel.canShowBadge();
        this.f4388g = notificationChannel.getSound();
        this.f4389h = notificationChannel.getAudioAttributes();
        this.f4390i = notificationChannel.shouldShowLights();
        this.f4391j = notificationChannel.getLightColor();
        this.f4392k = notificationChannel.shouldVibrate();
        this.f4393l = notificationChannel.getVibrationPattern();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f4394m = notificationChannel.getParentChannelId();
            this.f4395n = notificationChannel.getConversationId();
        }
        this.f4396o = notificationChannel.canBypassDnd();
        this.f4397p = notificationChannel.getLockscreenVisibility();
        if (i10 >= 29) {
            this.f4398q = notificationChannel.canBubble();
        }
        if (i10 >= 30) {
            this.f4399r = notificationChannel.isImportantConversation();
        }
    }
}

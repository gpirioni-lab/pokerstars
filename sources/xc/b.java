package xc;

import com.pokerstars.mf.a3;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.channel.AirshipChannelListener;
import com.urbanairship.push.NotificationActionButtonInfo;
import com.urbanairship.push.NotificationInfo;
import com.urbanairship.push.NotificationListener;
import com.urbanairship.push.PushListener;
import com.urbanairship.push.PushMessage;
import com.urbanairship.push.PushTokenListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class b implements PushListener, NotificationListener, PushTokenListener, AirshipChannelListener {

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28852l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(0);
            this.f28852l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28852l;
            return "Mf - Channel created. Channel Id: " + str + ".";
        }
    }

    /* renamed from: xc.b$b  reason: collision with other inner class name */
    static final class C0448b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ NotificationInfo f28853l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ NotificationActionButtonInfo f28854m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0448b(NotificationInfo notificationInfo, NotificationActionButtonInfo notificationActionButtonInfo) {
            super(0);
            this.f28853l = notificationInfo;
            this.f28854m = notificationActionButtonInfo;
        }

        @NotNull
        public final String invoke() {
            NotificationInfo notificationInfo = this.f28853l;
            NotificationActionButtonInfo notificationActionButtonInfo = this.f28854m;
            return "Mf - Notification action: " + notificationInfo + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + notificationActionButtonInfo;
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ NotificationInfo f28855l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(NotificationInfo notificationInfo) {
            super(0);
            this.f28855l = notificationInfo;
        }

        @NotNull
        public final String invoke() {
            String alert = this.f28855l.getMessage().getAlert();
            int notificationId = this.f28855l.getNotificationId();
            return "Mf - Notification dismissed. Alert: " + alert + ". Notification ID: " + notificationId;
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ NotificationInfo f28856l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ NotificationActionButtonInfo f28857m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(NotificationInfo notificationInfo, NotificationActionButtonInfo notificationActionButtonInfo) {
            super(0);
            this.f28856l = notificationInfo;
            this.f28857m = notificationActionButtonInfo;
        }

        @NotNull
        public final String invoke() {
            NotificationInfo notificationInfo = this.f28856l;
            NotificationActionButtonInfo notificationActionButtonInfo = this.f28857m;
            return "Mf - Notification action: " + notificationInfo + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + notificationActionButtonInfo;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ NotificationInfo f28858l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(NotificationInfo notificationInfo) {
            super(0);
            this.f28858l = notificationInfo;
        }

        @NotNull
        public final String invoke() {
            NotificationInfo notificationInfo = this.f28858l;
            return "Mf - Notification opened: " + notificationInfo;
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ NotificationInfo f28859l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(NotificationInfo notificationInfo) {
            super(0);
            this.f28859l = notificationInfo;
        }

        @NotNull
        public final String invoke() {
            NotificationInfo notificationInfo = this.f28859l;
            return "Mf - Notification posted: " + notificationInfo;
        }
    }

    static final class g extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ PushMessage f28860l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f28861m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(PushMessage pushMessage, boolean z10) {
            super(0);
            this.f28860l = pushMessage;
            this.f28861m = z10;
        }

        @NotNull
        public final String invoke() {
            String alert = this.f28860l.getAlert();
            boolean z10 = this.f28861m;
            return "Mf - Received push message. Alert: " + alert + ". Posted notification: " + z10;
        }
    }

    static final class h extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28862l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(String str) {
            super(0);
            this.f28862l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28862l;
            return "Mf - Push token updated. Channel Id: " + str + ".";
        }
    }

    public void onChannelCreated(@NotNull String str) {
        a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(str), 7, (Object) null);
        gf.b a10 = ff.a.f38392a.a().a();
        if (a10 != null) {
            a10.b(n0.k(y.a("android_channel", str)));
            a10.c(kc.b.f26461i.a().b());
        }
    }

    public void onNotificationBackgroundAction(@NotNull NotificationInfo notificationInfo, @NotNull NotificationActionButtonInfo notificationActionButtonInfo) {
        a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0448b(notificationInfo, notificationActionButtonInfo), 7, (Object) null);
    }

    public void onNotificationDismissed(@NotNull NotificationInfo notificationInfo) {
        a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(notificationInfo), 7, (Object) null);
    }

    public boolean onNotificationForegroundAction(@NotNull NotificationInfo notificationInfo, @NotNull NotificationActionButtonInfo notificationActionButtonInfo) {
        a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new d(notificationInfo, notificationActionButtonInfo), 7, (Object) null);
        return false;
    }

    public boolean onNotificationOpened(@NotNull NotificationInfo notificationInfo) {
        a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(notificationInfo), 7, (Object) null);
        return false;
    }

    public void onNotificationPosted(@NotNull NotificationInfo notificationInfo) {
        a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new f(notificationInfo), 7, (Object) null);
    }

    public void onPushReceived(@NotNull PushMessage pushMessage, boolean z10) {
        a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new g(pushMessage, z10), 7, (Object) null);
    }

    public void onPushTokenUpdated(@NotNull String str) {
        a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new h(str), 7, (Object) null);
    }
}

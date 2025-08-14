package com.ngapp.dependencies.analytics;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.pokerstars.casinog.alarms.MfAlarmBroadcastReceiver;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.urbanairship.push.fcm.AirshipFirebaseIntegration;
import d8.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import n8.f;
import org.jetbrains.annotations.NotNull;

public final class MessagingService extends FirebaseMessagingService {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f21176a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final f c(@NotNull RemoteMessage remoteMessage) {
        String a10;
        if (!remoteMessage.getData().containsKey("payload")) {
            return null;
        }
        try {
            b bVar = (b) w1.l(remoteMessage.getData().get("payload"), b.class);
            if (bVar == null || (a10 = bVar.a()) == null) {
                return null;
            }
            return a0.b(a10, f0.y0(), remoteMessage.getData());
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void d(@NotNull f fVar) {
        String i10 = fVar.i();
        String e10 = fVar.e();
        MfAlarmBroadcastReceiver.a.b(MfAlarmBroadcastReceiver.f23735a, f0.y0(), i10, fVar.g(), UrlUtils.safeParseUri("MessagingService", "pokerstarscasinouk://live_person/push?conversationId=" + e10), 0, (String) null, 48, (Object) null);
    }

    public void onMessageReceived(@NotNull RemoteMessage remoteMessage) {
        f c10 = c(remoteMessage);
        if (c10 != null) {
            d(c10);
        } else {
            AirshipFirebaseIntegration.processMessageSync(getApplicationContext(), remoteMessage);
        }
    }

    public void onNewToken(@NotNull String str) {
        boolean z10;
        gf.b a10;
        AirshipFirebaseIntegration.processNewToken(getApplicationContext());
        try {
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && (a10 = ff.a.f38392a.a().a()) != null) {
                a10.d(str);
            }
        } catch (Throwable unused) {
        }
    }

    public static final class b {
        @SerializedName("brandId")
        @Expose

        /* renamed from: a  reason: collision with root package name */
        private String f21177a;

        public b() {
            this((String) null, 1, (DefaultConstructorMarker) null);
        }

        public b(String str) {
            this.f21177a = str;
        }

        public final String a() {
            return this.f21177a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.a(this.f21177a, ((b) obj).f21177a);
        }

        public int hashCode() {
            String str = this.f21177a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.f21177a;
            return "LivePersonRemoteMessagePayload(accountNumber=" + str + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str);
        }
    }
}

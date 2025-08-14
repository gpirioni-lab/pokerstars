package com.pokerstars.mf;

import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.AvatarGalleryCategory;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.VectorAvatarGalleryImage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.j;
import we.x1;

public final class b1 extends i3<MfConfigServiceDelegate> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b1 f30981c = new b1();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Configuration.Listener f30982d;

    public static final class a extends Configuration.Listener {

        /* renamed from: com.pokerstars.mf.b1$a$a  reason: collision with other inner class name */
        static final class C0480a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0480a f30983l = new C0480a();

            C0480a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MPSR - onAvatarGalleryError...";
            }
        }

        public static final class b extends i3<MfConfigServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f30984b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(Error error) {
                super();
                this.f30984b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfConfigServiceDelegate mfConfigServiceDelegate) {
                mfConfigServiceDelegate.c(this.f30984b);
            }
        }

        static final class c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final c f30985l = new c();

            c() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return " MPSR - onAvatarGalleryUpdated...";
            }
        }

        public static final class d extends i3<MfConfigServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f30986b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ VectorAvatarGalleryImage f30987c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ AvatarGalleryCategory f30988d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, AvatarGalleryCategory avatarGalleryCategory) {
                super();
                this.f30986b = j10;
                this.f30987c = vectorAvatarGalleryImage;
                this.f30988d = avatarGalleryCategory;
            }

            /* renamed from: b */
            public void a(@NotNull MfConfigServiceDelegate mfConfigServiceDelegate) {
                mfConfigServiceDelegate.d(this.f30986b, this.f30987c, this.f30988d);
            }
        }

        static final class e extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final e f30989l = new e();

            e() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MPSR - onConnectionLost...";
            }
        }

        public static final class f extends i3<MfConfigServiceDelegate>.a {
            f() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfConfigServiceDelegate mfConfigServiceDelegate) {
                mfConfigServiceDelegate.e();
            }
        }

        static final class g extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final g f30990l = new g();

            g() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MPSR - onConnectionPause...";
            }
        }

        public static final class h extends i3<MfConfigServiceDelegate>.a {
            h() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfConfigServiceDelegate mfConfigServiceDelegate) {
                mfConfigServiceDelegate.f();
            }
        }

        static final class i extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final i f30991l = new i();

            i() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MPSR - onConnectionResume...";
            }
        }

        public static final class j extends i3<MfConfigServiceDelegate>.a {
            j() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfConfigServiceDelegate mfConfigServiceDelegate) {
                mfConfigServiceDelegate.g();
            }
        }

        static final class k extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f30992l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f30993m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ String f30994n;

            /* renamed from: o  reason: collision with root package name */
            final /* synthetic */ String f30995o;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            k(String str, String str2, String str3, String str4) {
                super(0);
                this.f30992l = str;
                this.f30993m = str2;
                this.f30994n = str3;
                this.f30995o = str4;
            }

            @NotNull
            public final String invoke() {
                String str = this.f30992l;
                String str2 = this.f30993m;
                String str3 = this.f30994n;
                String str4 = this.f30995o;
                return "MPSR - onCountryCodeUpdated... CountryCode: " + str + "/" + str2 + " IpCountryCode: " + str3 + "/" + str4;
            }
        }

        public static final class l extends i3<MfConfigServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f30996b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f30997c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            l(String str, String str2) {
                super();
                this.f30996b = str;
                this.f30997c = str2;
            }

            /* renamed from: b */
            public void a(@NotNull MfConfigServiceDelegate mfConfigServiceDelegate) {
                mfConfigServiceDelegate.h(this.f30996b, this.f30997c);
            }
        }

        static final class m extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final m f30998l = new m();

            m() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "  FAIL: onLobbyProtocolMismatch?...";
            }
        }

        static final class n extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final n f30999l = new n();

            n() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MPSR - onSystemMaintenance...";
            }
        }

        public static final class o extends i3<MfConfigServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f31000b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            o(Error error) {
                super();
                this.f31000b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfConfigServiceDelegate mfConfigServiceDelegate) {
                mfConfigServiceDelegate.i(this.f31000b);
            }
        }

        a() {
        }

        public void onApplicationResume() {
            if (f0.A0().U0()) {
                boolean z10 = true;
                if (f0.A0().w0() != 1) {
                    z10 = false;
                }
                if (z10) {
                    f0.A0().M1();
                }
                if (k1.SILENT_LOGIN.on() && f0.A0().isStarted() && jf.l.f38944o.b() && !MfRAMService.R1().B3() && Configuration.isConnected() && !s8.d(f0.A0().getApplicationContext())) {
                    Authentication.loginSilent();
                }
            }
        }

        public void onAvatarGalleryError(@NotNull Error error) {
            super.onAvatarGalleryError(error);
            a3.v(a3.f30956a, this, f.MPSR, (e) null, (f[]) null, C0480a.f30983l, 6, (Object) null);
            b1.f30981c.b(new b(error));
        }

        public void onAvatarGalleryUpdated(long j10, @NotNull VectorAvatarGalleryImage vectorAvatarGalleryImage, @NotNull AvatarGalleryCategory avatarGalleryCategory) {
            super.onAvatarGalleryUpdated(j10, vectorAvatarGalleryImage, avatarGalleryCategory);
            a3.v(a3.f30956a, this, f.MPSR, (e) null, (f[]) null, c.f30985l, 6, (Object) null);
            b1.f30981c.b(new d(j10, vectorAvatarGalleryImage, avatarGalleryCategory));
        }

        public void onConnectionLost() {
            a3.v(a3.f30956a, this, f.MPSR, (e) null, (f[]) null, e.f30989l, 6, (Object) null);
            b1.f30981c.b(new f());
        }

        public void onConnectionPause() {
            a3.v(a3.f30956a, this, f.MPSR, (e) null, (f[]) null, g.f30990l, 6, (Object) null);
            b1.f30981c.b(new h());
        }

        public void onConnectionResume() {
            a3.v(a3.f30956a, this, f.MPSR, (e) null, (f[]) null, i.f30991l, 6, (Object) null);
            if (k1.SILENT_LOGIN.on() && f0.A0().isApplicationResumed() && jf.l.f38944o.b() && !MfRAMService.R1().B3() && !s8.d(f0.y0())) {
                Authentication.loginSilent();
            }
            b1.f30981c.b(new j());
        }

        public void onCountryCodeUpdated(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            a3.v(a3.f30956a, this, f.MPSR, (e) null, (f[]) null, new k(str, str2, str3, str4), 6, (Object) null);
            d1.e("geoCountryCode", "CountryCode: " + str + "/" + str2 + " IpCountryCode: " + str3 + "/" + str4);
            b1.f30981c.b(new l(str, str2));
        }

        public void onLobbyProtocolMismatch() {
            a3.v(a3.f30956a, this, (f) null, (e) null, (f[]) null, m.f30998l, 7, (Object) null);
        }

        public void onModdedDeviceStatusUpdated() {
            x1.a();
        }

        public void onSystemMaintenance(@NotNull Error error) {
            super.onSystemMaintenance(error);
            a3.v(a3.f30956a, this, f.MPSR, (e) null, (f[]) null, n.f30999l, 6, (Object) null);
            b1.f30981c.b(new o(error));
        }
    }

    static {
        a aVar = new a();
        f30982d = aVar;
        j.e(aVar);
    }

    private b1() {
    }
}

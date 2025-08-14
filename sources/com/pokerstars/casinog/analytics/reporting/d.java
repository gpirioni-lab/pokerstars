package com.pokerstars.casinog.analytics.reporting;

import android.os.Build;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.pokerstars.mf.g;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.w;
import com.pokerstars.mpsrv.Configuration;
import com.urbanairship.json.matchers.VersionMatcher;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import sk.y;
import tf.q;
import we.r1;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f23760a = new d();

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f23761b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f23762c = f0.A0().getAppName();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f23763d;

    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f23764a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final String f23765b = l1.f();

        private a() {
        }

        @NotNull
        public final String a() {
            return f23765b;
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f23766a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static String f23767b = Build.BRAND;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private static String f23768c = "Android";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private static String f23769d = Build.MODEL;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private static String f23770e = String.valueOf(Build.VERSION.SDK_INT);

        private b() {
        }

        @NotNull
        public final String a() {
            return f23769d;
        }

        @NotNull
        public final String b() {
            return f23767b;
        }

        @NotNull
        public final String c() {
            return f23768c;
        }

        @NotNull
        public final String d() {
            return f23770e;
        }
    }

    static {
        String str;
        boolean isInternalBuild = Configuration.isInternalBuild();
        f23761b = isInternalBuild;
        if (isInternalBuild) {
            str = "https://telemetry.qa.pyr/hermesReceiver/event/";
        } else {
            str = "https://telemetry.ps.im/hermesReceiver/event/";
        }
        f23763d = str;
    }

    private d() {
    }

    @NotNull
    public final String a(@NotNull b bVar, @NotNull Map<String, ? extends Object> map) {
        String o10 = q.f39874p0.c().o();
        Locale locale = Locale.ROOT;
        String upperCase = o10.toUpperCase(locale);
        String upperCase2 = g.v().toUpperCase(locale);
        w.a aVar = w.f31748c;
        String j10 = aVar.j();
        int i10 = aVar.i();
        Map m10 = n0.m(y.a(AppMeasurementSdk.ConditionalUserProperty.NAME, f23762c), y.a(VersionMatcher.ALTERNATE_VERSION_KEY, j10 + "." + i10), y.a("key", "0402E17A-BFD2-4911-8436-BD670F425E69"));
        b bVar2 = b.f23766a;
        return new JSONObject(n0.l(y.a("timestamp", ISO8601Utils.format(new Date(), true)), y.a("report", n0.l(y.a(SessionDescription.ATTR_TYPE, bVar.description()), y.a(com.sumsub.sentry.a.f32726h, m10), y.a("client", n0.l(y.a("brand", a.f23764a.a()), y.a(SessionDescription.ATTR_TYPE, "NMA3"), y.a("site", upperCase), y.a(VersionMatcher.ALTERNATE_VERSION_KEY, bVar2.d()), y.a("platform", bVar2.c()), y.a("deviceType", bVar2.a()), y.a("deviceName", bVar2.b()), y.a("environment", upperCase2), y.a("source", aVar.g()), y.a("arch", r1.a()))), y.a(bVar.description(), map))))).toString();
    }

    @NotNull
    public final String b() {
        return f23763d;
    }
}

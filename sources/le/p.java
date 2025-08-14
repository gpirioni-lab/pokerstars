package le;

import android.os.Bundle;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.k1;
import com.pokerstars.mpsrv.SrvAppDelegate;
import com.pokerstars.mpsrv.UserInfo;
import gf.d;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.y;
import we.n0;

public final class p {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final p f26979a = new p();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m f26980b = o.a(a.f26985l);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static String f26981c = "";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static String f26982d = "";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static String f26983e = "";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static String f26984f = "";

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f26985l = new a();

        a() {
            super(0);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
            r0 = r0.a();
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke() {
            /*
                r1 = this;
                ff.a$a r0 = ff.a.f38392a
                ff.b r0 = r0.a()
                gf.d r0 = r0.d()
                if (r0 == 0) goto L_0x0012
                java.lang.String r0 = r0.a()
                if (r0 != 0) goto L_0x0014
            L_0x0012:
                java.lang.String r0 = ""
            L_0x0014:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: le.p.a.invoke():java.lang.String");
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Bundle f26986l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Bundle bundle) {
            super(0);
            this.f26986l = bundle;
        }

        @NotNull
        public final String invoke() {
            Bundle bundle = this.f26986l;
            return "Sending GTM event with data: " + bundle;
        }
    }

    private p() {
    }

    private final String a() {
        return (String) f26980b.getValue();
    }

    private final Map<String, String> b() {
        return n0.l(y.a("FirebaseInstanceId", a()), y.a("customerid", f26981c), y.a("WID", f26982d), y.a("afid", f26983e), y.a("rdid", c()), y.a("id_type", "advertisingid"), y.a("emhailhash", f26984f), y.a("snowplowid", d()));
    }

    private final String c() {
        SrvAppDelegate F0 = f0.A0().F0();
        if (F0.isLimitedAdvertisingTracking()) {
            return "00000000-0000-0000-0000-000000000000";
        }
        return F0.getMachineId();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r0.d();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String d() {
        /*
            r1 = this;
            ld.f0 r0 = ld.f0.A0()
            sd.e r0 = r0.G0()
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.d()
            if (r0 != 0) goto L_0x0012
        L_0x0010:
            java.lang.String r0 = ""
        L_0x0012:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: le.p.d():java.lang.String");
    }

    private final Bundle e(Map<String, String> map) {
        Bundle bundle = new Bundle();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : map.entrySet()) {
            if (!r.E((String) next.getValue())) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return bundle;
    }

    public static final void h() {
        if (!k1.GOOGLE_TAG_MANAGER.off()) {
            Map<String, String> b10 = f4.f31157e.b("mfprefs_gtm_data");
            Map<String, String> b11 = f26979a.b();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : b11.entrySet()) {
                if ((!r.E((CharSequence) next.getValue())) && (!b10.containsKey(next.getKey()) || !Intrinsics.a(b10.get(next.getKey()), next.getValue()))) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                Map z10 = n0.z(b10);
                z10.putAll(linkedHashMap);
                f4.f31157e.c("mfprefs_gtm_data", z10);
                Bundle e10 = f26979a.e(linkedHashMap);
                a3 a3Var = a3.f30956a;
                a3.v(a3Var, a3Var, f.ANALYTICS, e.SUCCESS, (f[]) null, new b(e10), 4, (Object) null);
                d d10 = ff.a.f38392a.a().d();
                if (d10 != null) {
                    d10.logEvent("ng_fingerPrint", e10);
                }
            }
        }
    }

    public final void f(@NotNull String str) {
        f26983e = str;
    }

    public final void g(@NotNull UserInfo userInfo) {
        f26982d = userInfo.getWebId();
        f26984f = n0.h(userInfo.getEmail());
        f26981c = n0.h(String.valueOf(userInfo.getUserIntId()));
        h();
    }
}

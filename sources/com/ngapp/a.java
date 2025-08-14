package com.ngapp;

import ag.w;
import android.net.Uri;
import com.google.firebase.perf.metrics.Trace;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mpsrv.mpsrvConstants;
import ic.c;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class a extends f0 {
    @NotNull
    public static final C0290a R = new C0290a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static a S;

    /* renamed from: com.ngapp.a$a  reason: collision with other inner class name */
    public static final class C0290a {
        private C0290a() {
        }

        public /* synthetic */ C0290a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a() {
            if (a.S == null) {
                a.S = new a((DefaultConstructorMarker) null);
            }
            a R1 = a.S;
            if (R1 == null) {
                return null;
            }
            return R1;
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ int f21157l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Uri f21158m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(int i10, Uri uri) {
            super(0);
            this.f21157l = i10;
            this.f21158m = uri;
        }

        @NotNull
        public final String invoke() {
            int i10 = this.f21157l;
            String host = this.f21158m.getHost();
            String path = this.f21158m.getPath();
            return "onHttpError statusCode=" + i10 + " host=" + host + " path=" + path;
        }
    }

    private a() {
        f0.G1(this);
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public String A1() {
        return c.f26169a.c();
    }

    public boolean P1() {
        return true;
    }

    public boolean Q1() {
        return true;
    }

    public boolean T0() {
        return true;
    }

    public void onHttpError(int i10, @NotNull Uri uri) {
        a3.f(a3.f30956a, this, (f) null, (e) null, (f[]) null, new b(i10, uri), 7, (Object) null);
        if (!w.f29215a.a().contains(String.valueOf(i10))) {
            String host = uri.getHost();
            String str = "";
            if (host == null) {
                host = str;
            }
            String path = uri.getPath();
            if (path != null) {
                str = path;
            }
            String queryParameter = uri.getQueryParameter(mpsrvConstants.PYRInfoParamPath);
            ic.e eVar = ic.e.f26182a;
            Trace b10 = eVar.b(ic.f.WEB_VIEW_ERRORS);
            if (queryParameter != null) {
                eVar.a(b10, "queryPath", queryParameter);
            }
            eVar.a(b10, "urlHost", host);
            eVar.a(b10, "urlPath", str);
            eVar.a(b10, "statusCode", String.valueOf(i10));
            eVar.c(b10);
        }
    }

    public void u1() {
        String str;
        a aVar = S;
        if (aVar == null) {
            aVar = null;
        }
        if (!(aVar.A == null || getApplicationContext() == null)) {
            gf.b a10 = ff.a.f38392a.a().a();
            if (a10 == null || (str = a10.a()) == null) {
                str = "";
            }
            if (p1.u(str)) {
                a aVar2 = S;
                if (aVar2 == null) {
                    aVar2 = null;
                }
                Map<String, String> map = aVar2.A;
                if (map != null) {
                    a aVar3 = S;
                    if (aVar3 == null) {
                        aVar3 = null;
                    }
                    aVar3.reportAppsFlyerConversionData(map, str);
                    a aVar4 = S;
                    if (aVar4 == null) {
                        aVar4 = null;
                    }
                    aVar4.A = null;
                }
            }
        }
        super.u1();
    }
}

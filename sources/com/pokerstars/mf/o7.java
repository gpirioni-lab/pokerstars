package com.pokerstars.mf;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.net.HttpHeaders;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.j;
import yo.u;
import zo.a;

public final class o7 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final o7 f31497a;

    /* renamed from: b  reason: collision with root package name */
    private static u f31498b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static int f31499c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static MfConfigServiceDelegate f31500d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final t6 f31501e = new e();

    public static final class a extends MfConfigServiceDelegate {
        a() {
        }

        public void g() {
            if (o7.f31500d != null) {
                b();
                o7.f31500d = null;
            }
            o7.f31497a.r();
        }
    }

    static final class b extends t implements Function1<zo.a, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f31502l = new b();

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f31503a;

            /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            static {
                /*
                    zo.a$a[] r0 = zo.a.C0883a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    zo.a$a r1 = zo.a.C0883a.OPENED     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    zo.a$a r1 = zo.a.C0883a.ERROR     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    zo.a$a r1 = zo.a.C0883a.CLOSED     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    zo.a$a r1 = zo.a.C0883a.FAILED_SERVER_HEARTBEAT     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    f31503a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.o7.b.a.<clinit>():void");
            }
        }

        b() {
            super(1);
        }

        /* access modifiers changed from: private */
        public static final void i() {
            t7.f31716c.f();
        }

        /* access modifiers changed from: private */
        public static final void j() {
            t7.f31716c.e();
        }

        /* access modifiers changed from: private */
        public static final void k() {
            u unused = o7.f31497a.l();
        }

        /* access modifiers changed from: private */
        public static final void l() {
            t7.f31716c.d();
        }

        public final void h(zo.a aVar) {
            a.C0883a b10 = aVar.b();
            if (b10 != null) {
                int i10 = a.f31503a[b10.ordinal()];
                if (i10 == 1) {
                    o7.f31497a.q("Connection opened");
                    f0.M.post(new p7());
                    o7.f31499c = 0;
                } else if (i10 == 2) {
                    o7 o7Var = o7.f31497a;
                    Exception a10 = aVar.a();
                    o7Var.q("connection error: " + a10);
                    Handler handler = f0.M;
                    handler.post(new q7());
                    if (o7.f31499c < 5) {
                        o7.f31499c = o7.f31499c + 1;
                        handler.postDelayed(new r7(), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                    }
                    o7Var.k();
                } else if (i10 == 3) {
                    o7.f31497a.q("Connection closed");
                    f0.M.post(new s7());
                } else if (i10 == 4) {
                    o7.f31497a.q("Failed server heartbeat");
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            h((zo.a) obj);
            return Unit.f39065a;
        }
    }

    static final class c extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f31504l = new c();

        c() {
            super(1);
        }

        public final void b(Throwable th2) {
            d1.f(th2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31505l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.f31505l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f31505l;
            return "MfStompClient stomp: " + str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
    }

    public static final class e extends t6 {
        e() {
        }

        public void H(@NotNull String str) {
            if (f0.A0().w0() == 0) {
                o7.f31497a.r();
            }
        }

        public void J() {
            o7.f31497a.r();
        }
    }

    static {
        o7 o7Var = new o7();
        f31497a = o7Var;
        f31498b = o7Var.l();
    }

    private o7() {
    }

    /* access modifiers changed from: private */
    public final void k() {
        if (f31500d == null) {
            f31500d = new a();
        }
    }

    /* access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final synchronized u l() {
        Boolean bool;
        rj.e<zo.a> H;
        u O;
        if (f31498b == null) {
            Uri safeParseUri = UrlUtils.safeParseUri("MfStompClient", p());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(HttpHeaders.ORIGIN, "https://" + safeParseUri.getHost());
            u c10 = yo.d.c(safeParseUri.toString(), linkedHashMap, false);
            f31498b = c10;
            if (!(c10 == null || (O = c10.O(5000)) == null)) {
                O.P(5000);
            }
            u uVar = f31498b;
            if (!(uVar == null || (H = uVar.H()) == null)) {
                H.o(new m7(b.f31502l), new n7(c.f31504l));
            }
        }
        Boolean bool2 = Boolean.TRUE;
        u uVar2 = f31498b;
        Boolean bool3 = null;
        if (uVar2 != null) {
            bool = Boolean.valueOf(uVar2.u());
        } else {
            bool = null;
        }
        if (!bool2.equals(bool)) {
            u uVar3 = f31498b;
            if (uVar3 != null) {
                bool3 = Boolean.valueOf(uVar3.t());
            }
            if (!bool2.equals(bool3)) {
                q("Connection request");
                try {
                    u uVar4 = f31498b;
                    if (uVar4 != null) {
                        uVar4.n();
                    }
                } catch (IllegalStateException e10) {
                    q("connection exception: " + e10.getMessage());
                    r();
                }
            }
        }
        return f31498b;
    }

    /* access modifiers changed from: private */
    public static final void m(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    private final String p() {
        String str;
        Uri C1 = MfRAMService.R1().C1();
        if (j.e(C1)) {
            str = C1.getHost();
        } else {
            str = "";
        }
        return "wss://" + str + "/clbservice/ws/stmp";
    }

    /* access modifiers changed from: private */
    public final void q(String str) {
        a3.v(a3.f30956a, this, f.STMP, (e) null, (f[]) null, new d(str), 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public final synchronized void r() {
        q("resetStompClient");
        u uVar = f31498b;
        if (uVar != null) {
            if (uVar.t() || uVar.u()) {
                uVar.p();
            }
            f31498b = null;
        }
        l();
    }

    public final u o() {
        return f31498b;
    }
}

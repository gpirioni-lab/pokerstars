package com.pokerstars.mf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Error;
import hf.u0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.t0;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import org.joda.time.f;
import retrofit2.u;
import se.r0;
import tf.q;
import we.w1;

public final class n0 {

    /* renamed from: a  reason: collision with root package name */
    private Navigator.OnPresentationChangeListener f31387a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public a1 f31388b;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Object f31389a;

        /* renamed from: b  reason: collision with root package name */
        private Object f31390b;

        /* renamed from: c  reason: collision with root package name */
        private Error f31391c;

        public a(Object obj, Object obj2, Error error) {
            this.f31389a = obj;
            this.f31390b = obj2;
            this.f31391c = error;
        }

        public final Error a() {
            return this.f31391c;
        }

        public final Object b() {
            return this.f31389a;
        }

        public final Object c() {
            return this.f31390b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f31389a, aVar.f31389a) && Intrinsics.a(this.f31390b, aVar.f31390b) && Intrinsics.a(this.f31391c, aVar.f31391c);
        }

        public int hashCode() {
            Object obj = this.f31389a;
            int i10 = 0;
            int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            Object obj2 = this.f31390b;
            int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
            Error error = this.f31391c;
            if (error != null) {
                i10 = error.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            Object obj = this.f31389a;
            Object obj2 = this.f31390b;
            Error error = this.f31391c;
            return "CallbackResponse(object1=" + obj + ", responseObject=" + obj2 + ", error=" + error + ")";
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Throwable f31392l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Throwable th2) {
            super(0);
            this.f31392l = th2;
        }

        @NotNull
        public final String invoke() {
            String message = this.f31392l.getMessage();
            return "createErrorResponse() has exception " + message;
        }
    }

    public static final class c implements Navigator.OnPresentationChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n0 f31393a;

        c(n0 n0Var) {
            this.f31393a = n0Var;
        }

        public void onPresentationChange(@NotNull Navigator.PresentationChange presentationChange) {
            if (Intrinsics.a(presentationChange.getScreenName(), "sn.set-gaming-limits") && presentationChange.getType() == Navigator.PresentationChangeType.DISMISS) {
                a1 c10 = this.f31393a.f31388b;
                if (c10 != null) {
                    this.f31393a.l(c10, false);
                }
                this.f31393a.m();
            }
        }
    }

    public static final class d implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f31394a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f31395b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ n0 f31396c;

        public static final class a implements retrofit2.d<String> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a1 f31397a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f31398b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ n0 f31399c;

            /* renamed from: com.pokerstars.mf.n0$d$a$a  reason: collision with other inner class name */
            public /* synthetic */ class C0487a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f31400a;

                /* JADX WARNING: Failed to process nested try/catch */
                /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
                static {
                    /*
                        se.h1[] r0 = se.h1.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        se.h1 r1 = se.h1.noError     // Catch:{ NoSuchFieldError -> 0x0010 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                        r2 = 1
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                    L_0x0010:
                        se.h1 r1 = se.h1.noSessionLimitIsSet     // Catch:{ NoSuchFieldError -> 0x0019 }
                        int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                        r2 = 2
                        r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                    L_0x0019:
                        f31400a = r0
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.n0.d.a.C0487a.<clinit>():void");
                }
            }

            static final class b extends t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ u<String> f31401l;

                /* renamed from: m  reason: collision with root package name */
                final /* synthetic */ String f31402m;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                b(u<String> uVar, String str) {
                    super(0);
                    this.f31401l = uVar;
                    this.f31402m = str;
                }

                @NotNull
                public final String invoke() {
                    int b10 = this.f31401l.b();
                    String str = this.f31402m;
                    String a10 = this.f31401l.a();
                    return "checkEsGameSession() got " + b10 + " errorBody " + str + " body " + a10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
                }
            }

            static final class c extends t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ int f31403l;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                c(int i10) {
                    super(0);
                    this.f31403l = i10;
                }

                @NotNull
                public final String invoke() {
                    int i10 = this.f31403l;
                    return "checkEsGameSession() got error " + i10;
                }
            }

            a(a1 a1Var, boolean z10, n0 n0Var) {
                this.f31397a = a1Var;
                this.f31398b = z10;
                this.f31399c = n0Var;
            }

            public void onFailure(@NotNull retrofit2.b<String> bVar, @NotNull Throwable th2) {
                this.f31397a.a((Object) null, (Object) null, new Error(-3, th2.getMessage()));
            }

            /* JADX WARNING: Removed duplicated region for block: B:17:0x007c  */
            /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void onResponse(@org.jetbrains.annotations.NotNull retrofit2.b<java.lang.String> r19, @org.jetbrains.annotations.NotNull retrofit2.u<java.lang.String> r20) {
                /*
                    r18 = this;
                    r8 = r18
                    okhttp3.ResponseBody r0 = r20.d()
                    r9 = 0
                    if (r0 == 0) goto L_0x000f
                    java.lang.String r0 = r0.string()
                    r10 = r0
                    goto L_0x0010
                L_0x000f:
                    r10 = r9
                L_0x0010:
                    com.pokerstars.mf.a3 r11 = com.pokerstars.mf.a3.f30956a
                    com.pokerstars.mf.f r12 = com.pokerstars.mf.f.CCMS
                    r3 = 0
                    r4 = 0
                    com.pokerstars.mf.n0$d$a$b r5 = new com.pokerstars.mf.n0$d$a$b
                    r0 = r20
                    r5.<init>(r0, r10)
                    r6 = 6
                    r7 = 0
                    r0 = r11
                    r1 = r18
                    r2 = r12
                    com.pokerstars.mf.a3.f(r0, r1, r2, r3, r4, r5, r6, r7)
                    r13 = 0
                    if (r10 == 0) goto L_0x0079
                    boolean r14 = r8.f31398b
                    com.pokerstars.mf.n0 r15 = r8.f31399c
                    com.pokerstars.mf.a1 r7 = r8.f31397a
                    com.google.gson.JsonObject r10 = com.pokerstars.mf.w1.G(r10)
                    java.lang.String r0 = "id"
                    com.google.gson.JsonElement r0 = r10.get(r0)
                    int r6 = com.pokerstars.mf.w1.K(r0, r13)
                    r3 = 0
                    r4 = 0
                    com.pokerstars.mf.n0$d$a$c r5 = new com.pokerstars.mf.n0$d$a$c
                    r5.<init>(r6)
                    r16 = 6
                    r17 = 0
                    r0 = r11
                    r1 = r18
                    r2 = r12
                    r11 = r6
                    r6 = r16
                    r12 = r7
                    r7 = r17
                    com.pokerstars.mf.a3.f(r0, r1, r2, r3, r4, r5, r6, r7)
                    se.h1 r0 = se.r0.R(r11)
                    int[] r1 = com.pokerstars.mf.n0.d.a.C0487a.f31400a
                    int r0 = r0.ordinal()
                    r0 = r1[r0]
                    r1 = 1
                    if (r0 == r1) goto L_0x0079
                    r1 = 2
                    if (r0 == r1) goto L_0x006c
                    com.pokerstars.mf.n0$a r0 = r15.i(r10, r11)
                    goto L_0x007a
                L_0x006c:
                    if (r14 == 0) goto L_0x0073
                    r15.k(r12)
                    r0 = r9
                    goto L_0x0077
                L_0x0073:
                    com.pokerstars.mf.n0$a r0 = r15.i(r10, r11)
                L_0x0077:
                    r13 = r14
                    goto L_0x007a
                L_0x0079:
                    r0 = r9
                L_0x007a:
                    if (r13 != 0) goto L_0x0097
                    com.pokerstars.mf.a1 r1 = r8.f31397a
                    if (r0 == 0) goto L_0x0085
                    java.lang.Object r2 = r0.b()
                    goto L_0x0086
                L_0x0085:
                    r2 = r9
                L_0x0086:
                    if (r0 == 0) goto L_0x008d
                    java.lang.Object r3 = r0.c()
                    goto L_0x008e
                L_0x008d:
                    r3 = r9
                L_0x008e:
                    if (r0 == 0) goto L_0x0094
                    com.pokerstars.mpsrv.Error r9 = r0.a()
                L_0x0094:
                    r1.a(r2, r3, r9)
                L_0x0097:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.n0.d.a.onResponse(retrofit2.b, retrofit2.u):void");
            }
        }

        d(a1 a1Var, boolean z10, n0 n0Var) {
            this.f31394a = a1Var;
            this.f31395b = z10;
            this.f31396c = n0Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error != null || !t0.n(obj2)) {
                a1 a1Var = this.f31394a;
                if (error != null) {
                    str = error.getErrStr();
                } else {
                    str = null;
                }
                a1Var.a((Object) null, (Object) null, new Error(-1, str));
                return;
            }
            r0.f0().j(t0.d(obj2)).enqueue(new a(this.f31394a, this.f31395b, this.f31396c));
        }
    }

    /* access modifiers changed from: private */
    public final a i(JsonObject jsonObject, int i10) {
        a aVar = new a((Object) null, jsonObject, new Error());
        Error a10 = aVar.a();
        if (a10 != null) {
            a10.setCode((short) i10);
        }
        return aVar;
    }

    /* access modifiers changed from: private */
    public final void k(a1 a1Var) {
        this.f31388b = a1Var;
        m();
        c cVar = new c(this);
        PlatformApplicationImpl.navigator().addOnPresentationChangeListener(cVar);
        this.f31387a = cVar;
        u0.A0((Fragment) null);
    }

    /* access modifiers changed from: private */
    public final void l(a1 a1Var, boolean z10) {
        ag.a.f29155a.a(new d(a1Var, z10, this));
    }

    /* access modifiers changed from: private */
    public final void m() {
        Navigator.OnPresentationChangeListener onPresentationChangeListener = this.f31387a;
        if (onPresentationChangeListener != null) {
            f0.M.post(new m0(onPresentationChangeListener));
            this.f31387a = null;
        }
    }

    /* access modifiers changed from: private */
    public static final void n(Navigator.OnPresentationChangeListener onPresentationChangeListener) {
        PlatformApplicationImpl.navigator().removeOnPresentationChangeListener(onPresentationChangeListener);
    }

    private final boolean o() {
        if (!q.f39874p0.c().l0() || !b2.h("withCasinoGameLimitsCheck")) {
            return false;
        }
        return true;
    }

    public final void g(@NotNull a1 a1Var) {
        if (o()) {
            h();
            l(a1Var, true);
            return;
        }
        a1Var.a((Object) null, (Object) null, (Error) null);
    }

    public final void h() {
        if (o()) {
            this.f31388b = null;
            m();
        }
    }

    public final String j(String str, JsonObject jsonObject) {
        String N;
        if (!(jsonObject == null || (N = w1.N(jsonObject.get("data"))) == null)) {
            try {
                long parseLong = Long.parseLong(N);
                if (parseLong > 0) {
                    org.joda.time.b p10 = new org.joda.time.b(parseLong * ((long) 1000), f.f45274b).p(f.k());
                    if (str == null) {
                        return null;
                    }
                    return r.N(str, "%0", w1.m(w1.f28803a, p10, false, 2, (Object) null), false, 4, (Object) null);
                }
            } catch (Throwable th2) {
                a3.R(a3.f30956a, this, f.CCMS, (e) null, (f[]) null, new b(th2), 6, (Object) null);
            }
        }
        return str;
    }
}

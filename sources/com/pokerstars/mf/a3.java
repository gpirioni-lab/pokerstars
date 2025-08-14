package com.pokerstars.mf;

import android.os.Looper;
import com.google.gson.JsonObject;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.impl.Log;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.c1;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;
import we.h;

public final class a3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a3 f30956a = new a3();

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f30957b = false;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final d f30958c;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30959a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.pokerstars.mpsrv.impl.Log$Level[] r0 = com.pokerstars.mpsrv.impl.Log.Level.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpsrv.impl.Log$Level r1 = com.pokerstars.mpsrv.impl.Log.Level.DEBUG     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpsrv.impl.Log$Level r1 = com.pokerstars.mpsrv.impl.Log.Level.WARN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mpsrv.impl.Log$Level r1 = com.pokerstars.mpsrv.impl.Log.Level.INFO     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mpsrv.impl.Log$Level r1 = com.pokerstars.mpsrv.impl.Log.Level.FAIL     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f30959a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.a3.a.<clinit>():void");
        }
    }

    static final class b extends t implements Function1<f, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f30960l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull f fVar) {
            return fVar.getValue();
        }
    }

    @f(c = "com.pokerstars.mf.MfLogger$log$1", f = "MfLogger.kt", l = {}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f30961q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ e f30962r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Function0<String> f30963s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ f[] f30964t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ Log.Level f30965u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ f f30966v;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(e eVar, Function0<String> function0, f[] fVarArr, Log.Level level, f fVar, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f30962r = eVar;
            this.f30963s = function0;
            this.f30964t = fVarArr;
            this.f30965u = level;
            this.f30966v = fVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f30962r, this.f30963s, this.f30964t, this.f30965u, this.f30966v, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f30961q == 0) {
                u.b(obj);
                a3.f30956a.y(this.f30962r, this.f30963s, this.f30964t, this.f30965u, this.f30966v);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @f(c = "com.pokerstars.mf.MfLogger$logForDebugBuilds$1", f = "MfLogger.kt", l = {}, m = "invokeSuspend")
    static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f30967q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Log.Level f30968r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ f f30969s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ e f30970t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ Function0<String> f30971u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ f[] f30972v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ Object f30973w;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Log.Level level, f fVar, e eVar, Function0<String> function0, f[] fVarArr, Object obj, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f30968r = level;
            this.f30969s = fVar;
            this.f30970t = eVar;
            this.f30971u = function0;
            this.f30972v = fVarArr;
            this.f30973w = obj;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f30968r, this.f30969s, this.f30970t, this.f30971u, this.f30972v, this.f30973w, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f30967q == 0) {
                u.b(obj);
                a3.f30956a.A(this.f30968r, this.f30969s, this.f30970t, this.f30971u, this.f30972v, this.f30973w);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static {
        d dVar;
        if (f30957b) {
            dVar = new d(true, true);
        } else {
            dVar = new d(false, true);
        }
        f30958c = dVar;
    }

    private a3() {
    }

    /* access modifiers changed from: private */
    public final void A(Log.Level level, f fVar, e eVar, Function0<String> function0, f[] fVarArr, Object obj) {
        try {
            int i10 = a.f30959a[level.ordinal()];
            if (i10 == 1) {
                android.util.Log.d(b3.b(obj), l(b.DEBUG, fVar, eVar, function0, fVarArr));
            } else if (i10 == 2) {
                android.util.Log.w(b3.b(obj), l(b.WARN, fVar, eVar, function0, fVarArr));
            } else if (i10 == 3) {
                android.util.Log.i(b3.b(obj), l(b.INFO, fVar, eVar, function0, fVarArr));
            } else if (i10 == 4) {
                android.util.Log.e(b3.b(obj), l(b.FAIL, fVar, eVar, function0, fVarArr));
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            Unit unit = Unit.f39065a;
            android.util.Log.e("MfLogger", "An error has occurred while trying to log to console: " + unit);
            h.x("An error has occurred while trying to log to console", "MfLogger", (String) null, 4, (Object) null);
        }
    }

    private final void B(f fVar, e eVar, Log.Level level, f[] fVarArr, Function0<String> function0) {
        x(fVar, eVar, level, function0, fVarArr);
    }

    public static /* synthetic */ void F(a3 a3Var, Object obj, f fVar, e eVar, f[] fVarArr, Function0 function0, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            fVar = f.GENERAL;
        }
        f fVar2 = fVar;
        if ((i10 & 2) != 0) {
            eVar = e.ERROR;
        }
        e eVar2 = eVar;
        if ((i10 & 4) != 0) {
            fVarArr = new f[0];
        }
        a3Var.C(obj, fVar2, eVar2, fVarArr, function0);
    }

    public static /* synthetic */ void J(a3 a3Var, Object obj, f fVar, e eVar, f[] fVarArr, Function0 function0, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            fVar = f.GENERAL;
        }
        f fVar2 = fVar;
        if ((i10 & 2) != 0) {
            eVar = e.SUCCESS;
        }
        e eVar2 = eVar;
        if ((i10 & 4) != 0) {
            fVarArr = new f[0];
        }
        a3Var.G(obj, fVar2, eVar2, fVarArr, function0);
    }

    public static /* synthetic */ void M(a3 a3Var, Object obj, f fVar, e eVar, f[] fVarArr, Function0 function0, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            fVar = f.GENERAL;
        }
        f fVar2 = fVar;
        if ((i10 & 2) != 0) {
            eVar = e.WARNING;
        }
        e eVar2 = eVar;
        if ((i10 & 4) != 0) {
            fVarArr = new f[0];
        }
        a3Var.K(obj, fVar2, eVar2, fVarArr, function0);
    }

    public static /* synthetic */ void R(a3 a3Var, Object obj, f fVar, e eVar, f[] fVarArr, Function0 function0, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            fVar = f.GENERAL;
        }
        f fVar2 = fVar;
        if ((i10 & 2) != 0) {
            eVar = e.WARNING;
        }
        e eVar2 = eVar;
        if ((i10 & 4) != 0) {
            fVarArr = new f[0];
        }
        a3Var.O(obj, fVar2, eVar2, fVarArr, function0);
    }

    public static /* synthetic */ void f(a3 a3Var, Object obj, f fVar, e eVar, f[] fVarArr, Function0 function0, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            fVar = f.GENERAL;
        }
        f fVar2 = fVar;
        if ((i10 & 2) != 0) {
            eVar = e.SUCCESS;
        }
        e eVar2 = eVar;
        if ((i10 & 4) != 0) {
            fVarArr = new f[0];
        }
        a3Var.c(obj, fVar2, eVar2, fVarArr, function0);
    }

    public static /* synthetic */ void k(a3 a3Var, Object obj, f fVar, e eVar, f[] fVarArr, Function0 function0, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            fVar = f.GENERAL;
        }
        f fVar2 = fVar;
        if ((i10 & 2) != 0) {
            eVar = e.ERROR;
        }
        e eVar2 = eVar;
        if ((i10 & 4) != 0) {
            fVarArr = new f[0];
        }
        a3Var.h(obj, fVar2, eVar2, fVarArr, function0);
    }

    private final String l(b bVar, f fVar, e eVar, Function0<String> function0, f[] fVarArr) {
        boolean z10 = false;
        String w02 = s.w0(bVar.name(), 5, 0, 2, (Object) null);
        String n10 = n(fVar);
        String m10 = m(eVar, function0);
        StringBuilder sb2 = new StringBuilder(w02 + ": " + n10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + m10);
        if (fVarArr.length == 0) {
            z10 = true;
        }
        if (!z10) {
            String o10 = o(fVarArr);
            sb2.append(" | " + o10);
        }
        return sb2.toString();
    }

    private final String m(e eVar, Function0<String> function0) {
        String emojiValue = eVar.getEmojiValue();
        String invoke = function0.invoke();
        return emojiValue + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + invoke;
    }

    private final String n(f fVar) {
        return s.w0(fVar.getValue(), 4, 0, 2, (Object) null);
    }

    private final String o(f[] fVarArr) {
        StringBuilder sb2 = new StringBuilder();
        Appendable unused = m.V(fVarArr, sb2, ",", "(", ")", 0, (CharSequence) null, b.f30960l, 48, (Object) null);
        return sb2.toString();
    }

    @NotNull
    public static final String p(Boolean bool) {
        return q(bool).getEmojiValue();
    }

    @NotNull
    public static final e q(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return e.ERROR;
        }
        return e.SUCCESS;
    }

    public static /* synthetic */ void v(a3 a3Var, Object obj, f fVar, e eVar, f[] fVarArr, Function0 function0, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            fVar = f.GENERAL;
        }
        f fVar2 = fVar;
        if ((i10 & 2) != 0) {
            eVar = e.SUCCESS;
        }
        e eVar2 = eVar;
        if ((i10 & 4) != 0) {
            fVarArr = new f[0];
        }
        a3Var.s(obj, fVar2, eVar2, fVarArr, function0);
    }

    private final boolean w() {
        Thread currentThread = Thread.currentThread();
        Looper myLooper = Looper.myLooper();
        return Intrinsics.a(currentThread, myLooper != null ? myLooper.getThread() : null);
    }

    private final void x(f fVar, e eVar, Log.Level level, Function0<String> function0, f[] fVarArr) {
        if (w()) {
            y(eVar, function0, fVarArr, level, fVar);
        } else {
            y1 unused = k.d(n0.a(c1.c()), (CoroutineContext) null, (o0) null, new c(eVar, function0, fVarArr, level, fVar, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void y(e eVar, Function0<String> function0, f[] fVarArr, Log.Level level, f fVar) {
        boolean z10;
        StringBuilder sb2 = new StringBuilder(m(eVar, function0));
        if (fVarArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            String o10 = o(fVarArr);
            sb2.append("| " + o10);
        }
        String sb3 = sb2.toString();
        Log.log(level, n(fVar), sb3, new Object[0]);
        d1.c(sb3);
    }

    private final void z(Object obj, f fVar, e eVar, Log.Level level, Function0<String> function0, f[] fVarArr) {
        if (!f30958c.a()) {
            return;
        }
        if (w()) {
            A(level, fVar, eVar, function0, fVarArr, obj);
            return;
        }
        y1 unused = k.d(n0.a(c1.c()), (CoroutineContext) null, (o0) null, new d(level, fVar, eVar, function0, fVarArr, obj, (kotlin.coroutines.d<? super d>) null), 3, (Object) null);
    }

    public final void C(@NotNull Object obj, @NotNull f fVar, @NotNull e eVar, @NotNull f[] fVarArr, @NotNull Function0<String> function0) {
        if (f30958c.b()) {
            B(fVar, eVar, Log.Level.FAIL, fVarArr, function0);
        } else if (f30957b) {
            x(fVar, eVar, Log.Level.FAIL, function0, fVarArr);
        }
    }

    public final void D(@NotNull Object obj, @NotNull f fVar, @NotNull Function0<String> function0) {
        F(this, obj, fVar, (e) null, (f[]) null, function0, 6, (Object) null);
    }

    public final void E(@NotNull Object obj, @NotNull Function0<String> function0) {
        F(this, obj, (f) null, (e) null, (f[]) null, function0, 7, (Object) null);
    }

    public final void G(@NotNull Object obj, @NotNull f fVar, @NotNull e eVar, @NotNull f[] fVarArr, @NotNull Function0<String> function0) {
        if (f30958c.b()) {
            B(fVar, eVar, Log.Level.INFO, fVarArr, function0);
        } else if (f30957b) {
            x(fVar, eVar, Log.Level.INFO, function0, fVarArr);
        }
    }

    public final void H(@NotNull Object obj, @NotNull f fVar, @NotNull Function0<String> function0) {
        J(this, obj, fVar, (e) null, (f[]) null, function0, 6, (Object) null);
    }

    public final void I(@NotNull Object obj, @NotNull Function0<String> function0) {
        J(this, obj, (f) null, (e) null, (f[]) null, function0, 7, (Object) null);
    }

    public final void K(@NotNull Object obj, @NotNull f fVar, @NotNull e eVar, @NotNull f[] fVarArr, @NotNull Function0<String> function0) {
        if (f30958c.b()) {
            B(fVar, eVar, Log.Level.WARN, fVarArr, function0);
        } else if (f30957b) {
            x(fVar, eVar, Log.Level.WARN, function0, fVarArr);
        }
    }

    public final void L(@NotNull Object obj, @NotNull f fVar, @NotNull Function0<String> function0) {
        M(this, obj, fVar, (e) null, (f[]) null, function0, 6, (Object) null);
    }

    public final void N() {
        JsonObject u10 = w1.u(MfLobbyService.n1().t0(), "ng_with_logs");
        boolean p10 = w1.p(u10, "internal", false);
        boolean p11 = w1.p(u10, "toFile", false);
        d dVar = f30958c;
        dVar.c(p10);
        dVar.d(p11);
    }

    public final void O(@NotNull Object obj, @NotNull f fVar, @NotNull e eVar, @NotNull f[] fVarArr, @NotNull Function0<String> function0) {
        z(obj, fVar, eVar, Log.Level.WARN, function0, fVarArr);
    }

    public final void P(@NotNull Object obj, @NotNull f fVar, @NotNull Function0<String> function0) {
        R(this, obj, fVar, (e) null, (f[]) null, function0, 6, (Object) null);
    }

    public final void Q(@NotNull Object obj, @NotNull Function0<String> function0) {
        R(this, obj, (f) null, (e) null, (f[]) null, function0, 7, (Object) null);
    }

    public final void c(@NotNull Object obj, @NotNull f fVar, @NotNull e eVar, @NotNull f[] fVarArr, @NotNull Function0<String> function0) {
        z(obj, fVar, eVar, Log.Level.DEBUG, function0, fVarArr);
    }

    public final void d(@NotNull Object obj, @NotNull f fVar, @NotNull Function0<String> function0) {
        f(this, obj, fVar, (e) null, (f[]) null, function0, 6, (Object) null);
    }

    public final void e(@NotNull Object obj, @NotNull Function0<String> function0) {
        f(this, obj, (f) null, (e) null, (f[]) null, function0, 7, (Object) null);
    }

    public final void g(@NotNull Object obj, @NotNull f fVar, @NotNull e eVar, @NotNull Function0<String> function0) {
        k(this, obj, fVar, eVar, (f[]) null, function0, 4, (Object) null);
    }

    public final void h(@NotNull Object obj, @NotNull f fVar, @NotNull e eVar, @NotNull f[] fVarArr, @NotNull Function0<String> function0) {
        z(obj, fVar, eVar, Log.Level.FAIL, function0, fVarArr);
    }

    public final void i(@NotNull Object obj, @NotNull f fVar, @NotNull Function0<String> function0) {
        k(this, obj, fVar, (e) null, (f[]) null, function0, 6, (Object) null);
    }

    public final void j(@NotNull Object obj, @NotNull Function0<String> function0) {
        k(this, obj, (f) null, (e) null, (f[]) null, function0, 7, (Object) null);
    }

    public final void r(@NotNull Object obj, @NotNull f fVar, @NotNull e eVar, @NotNull Function0<String> function0) {
        v(this, obj, fVar, eVar, (f[]) null, function0, 4, (Object) null);
    }

    public final void s(@NotNull Object obj, @NotNull f fVar, @NotNull e eVar, @NotNull f[] fVarArr, @NotNull Function0<String> function0) {
        z(obj, fVar, eVar, Log.Level.INFO, function0, fVarArr);
    }

    public final void t(@NotNull Object obj, @NotNull f fVar, @NotNull Function0<String> function0) {
        v(this, obj, fVar, (e) null, (f[]) null, function0, 6, (Object) null);
    }

    public final void u(@NotNull Object obj, @NotNull Function0<String> function0) {
        v(this, obj, (f) null, (e) null, (f[]) null, function0, 7, (Object) null);
    }
}

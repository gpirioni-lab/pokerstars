package on;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.Intrinsics;
import ln.e1;
import ln.r;
import org.jetbrains.annotations.NotNull;
import pn.p;
import qn.h0;
import sk.t;

public class c0<T> extends pn.b<e0> implements w<T>, f, p<T> {

    /* renamed from: e  reason: collision with root package name */
    private final int f44376e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final int f44377f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final nn.a f44378g;

    /* renamed from: h  reason: collision with root package name */
    private Object[] f44379h;

    /* renamed from: i  reason: collision with root package name */
    private long f44380i;

    /* renamed from: j  reason: collision with root package name */
    private long f44381j;

    /* renamed from: k  reason: collision with root package name */
    private int f44382k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f44383l;

    private static final class a implements e1 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final c0<?> f44384a;

        /* renamed from: b  reason: collision with root package name */
        public long f44385b;

        /* renamed from: c  reason: collision with root package name */
        public final Object f44386c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public final d<Unit> f44387d;

        public a(@NotNull c0<?> c0Var, long j10, Object obj, @NotNull d<? super Unit> dVar) {
            this.f44384a = c0Var;
            this.f44385b = j10;
            this.f44386c = obj;
            this.f44387d = dVar;
        }

        public void dispose() {
            this.f44384a.z(this);
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f44388a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                nn.a[] r0 = nn.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                nn.a r1 = nn.a.SUSPEND     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                nn.a r1 = nn.a.DROP_LATEST     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                nn.a r1 = nn.a.DROP_OLDEST     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f44388a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: on.c0.b.<clinit>():void");
        }
    }

    @f(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {372, 379, 382}, m = "collect$suspendImpl")
    static final class c<T> extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f44389q;

        /* renamed from: r  reason: collision with root package name */
        Object f44390r;

        /* renamed from: s  reason: collision with root package name */
        Object f44391s;

        /* renamed from: t  reason: collision with root package name */
        Object f44392t;

        /* renamed from: u  reason: collision with root package name */
        /* synthetic */ Object f44393u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ c0<T> f44394v;

        /* renamed from: w  reason: collision with root package name */
        int f44395w;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(c0<T> c0Var, d<? super c> dVar) {
            super(dVar);
            this.f44394v = c0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44393u = obj;
            this.f44395w |= Integer.MIN_VALUE;
            return c0.B(this.f44394v, (g) null, this);
        }
    }

    public c0(int i10, int i11, @NotNull nn.a aVar) {
        this.f44376e = i10;
        this.f44377f = i11;
        this.f44378g = aVar;
    }

    private final void A() {
        if (this.f44377f != 0 || this.f44383l > 1) {
            Object[] objArr = this.f44379h;
            while (this.f44383l > 0 && d0.f(objArr, (L() + ((long) Q())) - 1) == d0.f44397a) {
                this.f44383l--;
                d0.g(objArr, L() + ((long) Q()), (Object) null);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: on.e0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ab A[Catch:{ all -> 0x00d2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bc A[Catch:{ all -> 0x00d2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ <T> java.lang.Object B(on.c0<T> r8, on.g<? super T> r9, kotlin.coroutines.d<?> r10) {
        /*
            boolean r0 = r10 instanceof on.c0.c
            if (r0 == 0) goto L_0x0013
            r0 = r10
            on.c0$c r0 = (on.c0.c) r0
            int r1 = r0.f44395w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44395w = r1
            goto L_0x0018
        L_0x0013:
            on.c0$c r0 = new on.c0$c
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f44393u
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44395w
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0075
            if (r2 == r5) goto L_0x005e
            if (r2 == r4) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            java.lang.Object r8 = r0.f44392t
            ln.y1 r8 = (ln.y1) r8
            java.lang.Object r9 = r0.f44391s
            on.e0 r9 = (on.e0) r9
            java.lang.Object r2 = r0.f44390r
            on.g r2 = (on.g) r2
            java.lang.Object r5 = r0.f44389q
            on.c0 r5 = (on.c0) r5
            goto L_0x0054
        L_0x003c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0044:
            java.lang.Object r8 = r0.f44392t
            ln.y1 r8 = (ln.y1) r8
            java.lang.Object r9 = r0.f44391s
            on.e0 r9 = (on.e0) r9
            java.lang.Object r2 = r0.f44390r
            on.g r2 = (on.g) r2
            java.lang.Object r5 = r0.f44389q
            on.c0 r5 = (on.c0) r5
        L_0x0054:
            sk.u.b(r10)     // Catch:{ all -> 0x005b }
            r10 = r2
            r2 = r8
            r8 = r5
            goto L_0x00a3
        L_0x005b:
            r8 = move-exception
            goto L_0x00da
        L_0x005e:
            java.lang.Object r8 = r0.f44391s
            r9 = r8
            on.e0 r9 = (on.e0) r9
            java.lang.Object r8 = r0.f44390r
            on.g r8 = (on.g) r8
            java.lang.Object r2 = r0.f44389q
            on.c0 r2 = (on.c0) r2
            sk.u.b(r10)     // Catch:{ all -> 0x0071 }
            r10 = r8
            r8 = r2
            goto L_0x0097
        L_0x0071:
            r8 = move-exception
            r5 = r2
            goto L_0x00da
        L_0x0075:
            sk.u.b(r10)
            pn.d r10 = r8.g()
            on.e0 r10 = (on.e0) r10
            boolean r2 = r9 instanceof on.p0     // Catch:{ all -> 0x00d6 }
            if (r2 == 0) goto L_0x0094
            r2 = r9
            on.p0 r2 = (on.p0) r2     // Catch:{ all -> 0x00d6 }
            r0.f44389q = r8     // Catch:{ all -> 0x00d6 }
            r0.f44390r = r9     // Catch:{ all -> 0x00d6 }
            r0.f44391s = r10     // Catch:{ all -> 0x00d6 }
            r0.f44395w = r5     // Catch:{ all -> 0x00d6 }
            java.lang.Object r2 = r2.b(r0)     // Catch:{ all -> 0x00d6 }
            if (r2 != r1) goto L_0x0094
            return r1
        L_0x0094:
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x0097:
            kotlin.coroutines.CoroutineContext r2 = r0.getContext()     // Catch:{ all -> 0x00d2 }
            ln.y1$b r5 = ln.y1.f43843c0     // Catch:{ all -> 0x00d2 }
            kotlin.coroutines.CoroutineContext$Element r2 = r2.get(r5)     // Catch:{ all -> 0x00d2 }
            ln.y1 r2 = (ln.y1) r2     // Catch:{ all -> 0x00d2 }
        L_0x00a3:
            java.lang.Object r5 = r8.V(r9)     // Catch:{ all -> 0x00d2 }
            qn.h0 r6 = on.d0.f44397a     // Catch:{ all -> 0x00d2 }
            if (r5 != r6) goto L_0x00bc
            r0.f44389q = r8     // Catch:{ all -> 0x00d2 }
            r0.f44390r = r10     // Catch:{ all -> 0x00d2 }
            r0.f44391s = r9     // Catch:{ all -> 0x00d2 }
            r0.f44392t = r2     // Catch:{ all -> 0x00d2 }
            r0.f44395w = r4     // Catch:{ all -> 0x00d2 }
            java.lang.Object r5 = r8.y(r9, r0)     // Catch:{ all -> 0x00d2 }
            if (r5 != r1) goto L_0x00a3
            return r1
        L_0x00bc:
            if (r2 == 0) goto L_0x00c1
            ln.c2.j(r2)     // Catch:{ all -> 0x00d2 }
        L_0x00c1:
            r0.f44389q = r8     // Catch:{ all -> 0x00d2 }
            r0.f44390r = r10     // Catch:{ all -> 0x00d2 }
            r0.f44391s = r9     // Catch:{ all -> 0x00d2 }
            r0.f44392t = r2     // Catch:{ all -> 0x00d2 }
            r0.f44395w = r3     // Catch:{ all -> 0x00d2 }
            java.lang.Object r5 = r10.emit(r5, r0)     // Catch:{ all -> 0x00d2 }
            if (r5 != r1) goto L_0x00a3
            return r1
        L_0x00d2:
            r10 = move-exception
            r5 = r8
            r8 = r10
            goto L_0x00da
        L_0x00d6:
            r9 = move-exception
            r5 = r8
            r8 = r9
            r9 = r10
        L_0x00da:
            r5.l(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: on.c0.B(on.c0, on.g, kotlin.coroutines.d):java.lang.Object");
    }

    private final void C(long j10) {
        pn.d[] f10;
        if (!(this.f45605b == 0 || (f10 = this.f45604a) == null)) {
            for (pn.d dVar : f10) {
                if (dVar != null) {
                    e0 e0Var = (e0) dVar;
                    long j11 = e0Var.f44407a;
                    if (j11 >= 0 && j11 < j10) {
                        e0Var.f44407a = j10;
                    }
                }
            }
        }
        this.f44381j = j10;
    }

    private final void F() {
        d0.g(this.f44379h, L(), (Object) null);
        this.f44382k--;
        long L = L() + 1;
        if (this.f44380i < L) {
            this.f44380i = L;
        }
        if (this.f44381j < L) {
            C(L);
        }
    }

    static /* synthetic */ <T> Object G(c0<T> c0Var, T t10, d<? super Unit> dVar) {
        if (c0Var.a(t10)) {
            return Unit.f39065a;
        }
        Object H = c0Var.H(t10, dVar);
        if (H == d.f()) {
            return H;
        }
        return Unit.f39065a;
    }

    private final Object H(T t10, d<? super Unit> dVar) {
        d<Unit>[] dVarArr;
        a aVar;
        ln.p pVar = new ln.p(c.d(dVar), 1);
        pVar.C();
        d<Unit>[] dVarArr2 = pn.c.f45608a;
        synchronized (this) {
            if (S(t10)) {
                t.a aVar2 = t.f39789b;
                pVar.resumeWith(t.b(Unit.f39065a));
                dVarArr = J(dVarArr2);
                aVar = null;
            } else {
                a aVar3 = new a(this, ((long) Q()) + L(), t10, pVar);
                I(aVar3);
                this.f44383l = this.f44383l + 1;
                if (this.f44377f == 0) {
                    dVarArr2 = J(dVarArr2);
                }
                dVarArr = dVarArr2;
                aVar = aVar3;
            }
        }
        if (aVar != null) {
            r.a(pVar, aVar);
        }
        for (d<Unit> dVar2 : dVarArr) {
            if (dVar2 != null) {
                t.a aVar4 = t.f39789b;
                dVar2.resumeWith(t.b(Unit.f39065a));
            }
        }
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            h.c(dVar);
        }
        if (z10 == d.f()) {
            return z10;
        }
        return Unit.f39065a;
    }

    /* access modifiers changed from: private */
    public final void I(Object obj) {
        int Q = Q();
        Object[] objArr = this.f44379h;
        if (objArr == null) {
            objArr = R((Object[]) null, 0, 2);
        } else if (Q >= objArr.length) {
            objArr = R(objArr, Q, objArr.length * 2);
        }
        d0.g(objArr, L() + ((long) Q), obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: kotlin.coroutines.d<kotlin.Unit>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: kotlin.coroutines.d<kotlin.Unit>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: kotlin.coroutines.d<kotlin.Unit>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: kotlin.coroutines.d<kotlin.Unit>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v10, resolved type: kotlin.coroutines.d<kotlin.Unit>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v11, resolved type: kotlin.coroutines.d<kotlin.Unit>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v12, resolved type: kotlin.coroutines.d<kotlin.Unit>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v13, resolved type: kotlin.coroutines.d<kotlin.Unit>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v14, resolved type: kotlin.coroutines.d<kotlin.Unit>[]} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0040, code lost:
        r12 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0040, code lost:
        r12 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        r4 = (on.e0) r4;
     */
    /* JADX WARNING: Incorrect type for immutable var: ssa=kotlin.coroutines.d<kotlin.Unit>[], code=java.lang.Object[], for r12v0, types: [kotlin.coroutines.d<kotlin.Unit>[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.coroutines.d<kotlin.Unit>[] J(java.lang.Object[] r12) {
        /*
            r11 = this;
            int r0 = r12.length
            int r1 = r11.f45605b
            if (r1 == 0) goto L_0x0043
            pn.d[] r1 = r11.f45604a
            if (r1 == 0) goto L_0x0043
            r2 = 0
            int r3 = r1.length
        L_0x000f:
            if (r2 >= r3) goto L_0x0043
            r4 = r1[r2]
            if (r4 == 0) goto L_0x0040
            on.e0 r4 = (on.e0) r4
            kotlin.coroutines.d<? super kotlin.Unit> r5 = r4.f44408b
            if (r5 != 0) goto L_0x001c
            goto L_0x0040
        L_0x001c:
            long r6 = r11.U(r4)
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x0040
            int r6 = r12.length
            if (r0 < r6) goto L_0x0035
            int r6 = r12.length
            r7 = 2
            int r6 = r6 * 2
            int r6 = java.lang.Math.max(r7, r6)
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r6)
        L_0x0035:
            r6 = r12
            kotlin.coroutines.d[] r6 = (kotlin.coroutines.d[]) r6
            int r7 = r0 + 1
            r6[r0] = r5
            r0 = 0
            r4.f44408b = r0
            r0 = r7
        L_0x0040:
            int r2 = r2 + 1
            goto L_0x000f
        L_0x0043:
            kotlin.coroutines.d[] r12 = (kotlin.coroutines.d[]) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: on.c0.J(kotlin.coroutines.d[]):kotlin.coroutines.d[]");
    }

    private final long K() {
        return L() + ((long) this.f44382k);
    }

    /* access modifiers changed from: private */
    public final long L() {
        return Math.min(this.f44381j, this.f44380i);
    }

    private final Object N(long j10) {
        Object c10 = d0.f(this.f44379h, j10);
        if (c10 instanceof a) {
            return ((a) c10).f44386c;
        }
        return c10;
    }

    private final long O() {
        return L() + ((long) this.f44382k) + ((long) this.f44383l);
    }

    private final int P() {
        return (int) ((L() + ((long) this.f44382k)) - this.f44380i);
    }

    /* access modifiers changed from: private */
    public final int Q() {
        return this.f44382k + this.f44383l;
    }

    private final Object[] R(Object[] objArr, int i10, int i11) {
        boolean z10;
        if (i11 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Object[] objArr2 = new Object[i11];
            this.f44379h = objArr2;
            if (objArr == null) {
                return objArr2;
            }
            long L = L();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + L;
                d0.g(objArr2, j10, d0.f(objArr, j10));
            }
            return objArr2;
        }
        throw new IllegalStateException("Buffer size overflow".toString());
    }

    /* access modifiers changed from: private */
    public final boolean S(T t10) {
        if (m() == 0) {
            return T(t10);
        }
        if (this.f44382k >= this.f44377f && this.f44381j <= this.f44380i) {
            int i10 = b.f44388a[this.f44378g.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
        }
        I(t10);
        int i11 = this.f44382k + 1;
        this.f44382k = i11;
        if (i11 > this.f44377f) {
            F();
        }
        if (P() > this.f44376e) {
            W(this.f44380i + 1, this.f44381j, K(), O());
        }
        return true;
    }

    private final boolean T(T t10) {
        if (this.f44376e == 0) {
            return true;
        }
        I(t10);
        int i10 = this.f44382k + 1;
        this.f44382k = i10;
        if (i10 > this.f44376e) {
            F();
        }
        this.f44381j = L() + ((long) this.f44382k);
        return true;
    }

    /* access modifiers changed from: private */
    public final long U(e0 e0Var) {
        long j10 = e0Var.f44407a;
        if (j10 < K()) {
            return j10;
        }
        if (this.f44377f <= 0 && j10 <= L() && this.f44383l != 0) {
            return j10;
        }
        return -1;
    }

    private final Object V(e0 e0Var) {
        Object obj;
        d<Unit>[] dVarArr = pn.c.f45608a;
        synchronized (this) {
            long U = U(e0Var);
            if (U < 0) {
                obj = d0.f44397a;
            } else {
                long j10 = e0Var.f44407a;
                Object N = N(U);
                e0Var.f44407a = U + 1;
                Object obj2 = N;
                dVarArr = X(j10);
                obj = obj2;
            }
        }
        for (d<Unit> dVar : dVarArr) {
            if (dVar != null) {
                t.a aVar = t.f39789b;
                dVar.resumeWith(t.b(Unit.f39065a));
            }
        }
        return obj;
    }

    private final void W(long j10, long j11, long j12, long j13) {
        long min = Math.min(j11, j10);
        for (long L = L(); L < min; L++) {
            d0.g(this.f44379h, L, (Object) null);
        }
        this.f44380i = j10;
        this.f44381j = j11;
        this.f44382k = (int) (j12 - min);
        this.f44383l = (int) (j13 - j12);
    }

    private final Object y(e0 e0Var, d<? super Unit> dVar) {
        ln.p pVar = new ln.p(c.d(dVar), 1);
        pVar.C();
        synchronized (this) {
            if (U(e0Var) < 0) {
                e0Var.f44408b = pVar;
            } else {
                t.a aVar = t.f39789b;
                pVar.resumeWith(t.b(Unit.f39065a));
            }
            Unit unit = Unit.f39065a;
        }
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            h.c(dVar);
        }
        if (z10 == d.f()) {
            return z10;
        }
        return Unit.f39065a;
    }

    /* access modifiers changed from: private */
    public final void z(a aVar) {
        synchronized (this) {
            if (aVar.f44385b >= L()) {
                Object[] objArr = this.f44379h;
                if (d0.f(objArr, aVar.f44385b) == aVar) {
                    d0.g(objArr, aVar.f44385b, d0.f44397a);
                    A();
                    Unit unit = Unit.f39065a;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: D */
    public e0 h() {
        return new e0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E */
    public e0[] i(int i10) {
        return new e0[i10];
    }

    /* access modifiers changed from: protected */
    public final T M() {
        return d0.f(this.f44379h, (this.f44380i + ((long) P())) - 1);
    }

    @NotNull
    public final d<Unit>[] X(long j10) {
        int i10;
        long j11;
        long j12;
        long j13;
        boolean z10;
        long j14;
        pn.d[] f10;
        if (j10 > this.f44381j) {
            return pn.c.f45608a;
        }
        long L = L();
        long j15 = ((long) this.f44382k) + L;
        if (this.f44377f == 0 && this.f44383l > 0) {
            j15++;
        }
        if (!(this.f45605b == 0 || (f10 = this.f45604a) == null)) {
            for (pn.d dVar : f10) {
                if (dVar != null) {
                    long j16 = ((e0) dVar).f44407a;
                    if (j16 >= 0 && j16 < j15) {
                        j15 = j16;
                    }
                }
            }
        }
        if (j15 <= this.f44381j) {
            return pn.c.f45608a;
        }
        long K = K();
        if (m() > 0) {
            i10 = Math.min(this.f44383l, this.f44377f - ((int) (K - j15)));
        } else {
            i10 = this.f44383l;
        }
        d<Unit>[] dVarArr = pn.c.f45608a;
        long j17 = ((long) this.f44383l) + K;
        if (i10 > 0) {
            dVarArr = new d[i10];
            Object[] objArr = this.f44379h;
            long j18 = K;
            int i11 = 0;
            while (true) {
                if (K >= j17) {
                    j12 = j15;
                    j11 = j17;
                    break;
                }
                Object c10 = d0.f(objArr, K);
                j12 = j15;
                h0 h0Var = d0.f44397a;
                if (c10 != h0Var) {
                    a aVar = (a) c10;
                    int i12 = i11 + 1;
                    j11 = j17;
                    dVarArr[i11] = aVar.f44387d;
                    d0.g(objArr, K, h0Var);
                    d0.g(objArr, j18, aVar.f44386c);
                    j14 = 1;
                    j18++;
                    if (i12 >= i10) {
                        break;
                    }
                    i11 = i12;
                } else {
                    j11 = j17;
                    j14 = 1;
                }
                K += j14;
                j15 = j12;
                j17 = j11;
            }
            K = j18;
        } else {
            j12 = j15;
            j11 = j17;
        }
        int i13 = (int) (K - L);
        if (m() == 0) {
            j13 = K;
        } else {
            j13 = j12;
        }
        long max = Math.max(this.f44380i, K - ((long) Math.min(this.f44376e, i13)));
        if (this.f44377f == 0 && max < j11 && Intrinsics.a(d0.f(this.f44379h, max), d0.f44397a)) {
            K++;
            max++;
        }
        W(max, j13, K, j11);
        A();
        if (dVarArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return J(dVarArr);
        }
        return dVarArr;
    }

    public final long Y() {
        long j10 = this.f44380i;
        if (j10 < this.f44381j) {
            this.f44381j = j10;
        }
        return j10;
    }

    public boolean a(T t10) {
        int i10;
        boolean z10;
        d<Unit>[] dVarArr = pn.c.f45608a;
        synchronized (this) {
            if (S(t10)) {
                dVarArr = J(dVarArr);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (d<Unit> dVar : dVarArr) {
            if (dVar != null) {
                t.a aVar = t.f39789b;
                dVar.resumeWith(t.b(Unit.f39065a));
            }
        }
        return z10;
    }

    @NotNull
    public List<T> b() {
        synchronized (this) {
            int P = P();
            if (P == 0) {
                List<T> j10 = r.j();
                return j10;
            }
            ArrayList arrayList = new ArrayList(P);
            Object[] objArr = this.f44379h;
            for (int i10 = 0; i10 < P; i10++) {
                arrayList.add(d0.f(objArr, this.f44380i + ((long) i10)));
            }
            return arrayList;
        }
    }

    public Object collect(@NotNull g<? super T> gVar, @NotNull d<?> dVar) {
        return B(this, gVar, dVar);
    }

    @NotNull
    public f<T> d(@NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar) {
        return d0.e(this, coroutineContext, i10, aVar);
    }

    public Object emit(T t10, @NotNull d<? super Unit> dVar) {
        return G(this, t10, dVar);
    }

    public void k() {
        synchronized (this) {
            W(K(), this.f44381j, K(), O());
            Unit unit = Unit.f39065a;
        }
    }
}

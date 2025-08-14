package on;

import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;
import pn.b;
import pn.p;
import pn.s;

final class m0<T> extends b<o0> implements x<T>, f, p<T> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f44465f = AtomicReferenceFieldUpdater.newUpdater(m0.class, Object.class, "_state");
    private volatile Object _state;

    /* renamed from: e  reason: collision with root package name */
    private int f44466e;

    @f(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {384, 396, 401}, m = "collect")
    static final class a extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f44467q;

        /* renamed from: r  reason: collision with root package name */
        Object f44468r;

        /* renamed from: s  reason: collision with root package name */
        Object f44469s;

        /* renamed from: t  reason: collision with root package name */
        Object f44470t;

        /* renamed from: u  reason: collision with root package name */
        Object f44471u;

        /* renamed from: v  reason: collision with root package name */
        /* synthetic */ Object f44472v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ m0<T> f44473w;

        /* renamed from: x  reason: collision with root package name */
        int f44474x;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(m0<T> m0Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f44473w = m0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44472v = obj;
            this.f44474x |= Integer.MIN_VALUE;
            return this.f44473w.collect((g) null, this);
        }
    }

    public m0(@NotNull Object obj) {
        this._state = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002e, code lost:
        r8 = (on.o0[]) r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0030, code lost:
        if (r8 == null) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0032, code lost:
        r0 = r8.length;
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0034, code lost:
        if (r3 >= r0) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0036, code lost:
        r4 = r8[r3];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0038, code lost:
        if (r4 == null) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003a, code lost:
        r4.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x003d, code lost:
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0040, code lost:
        monitor-enter(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r8 = r6.f44466e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0043, code lost:
        if (r8 != r7) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0045, code lost:
        r6.f44466e = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0048, code lost:
        monitor-exit(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0049, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r7 = n();
        r0 = kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0050, code lost:
        monitor-exit(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0051, code lost:
        r5 = r8;
        r8 = r7;
        r7 = r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean q(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f44465f     // Catch:{ all -> 0x005e }
            java.lang.Object r1 = r0.get(r6)     // Catch:{ all -> 0x005e }
            r2 = 0
            if (r7 == 0) goto L_0x0012
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r1, r7)     // Catch:{ all -> 0x005e }
            if (r7 != 0) goto L_0x0012
            monitor-exit(r6)
            return r2
        L_0x0012:
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r1, r8)     // Catch:{ all -> 0x005e }
            r1 = 1
            if (r7 == 0) goto L_0x001b
            monitor-exit(r6)
            return r1
        L_0x001b:
            r0.set(r6, r8)     // Catch:{ all -> 0x005e }
            int r7 = r6.f44466e     // Catch:{ all -> 0x005e }
            r8 = r7 & 1
            if (r8 != 0) goto L_0x0058
            int r7 = r7 + r1
            r6.f44466e = r7     // Catch:{ all -> 0x005e }
            pn.d[] r8 = r6.n()     // Catch:{ all -> 0x005e }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x005e }
            monitor-exit(r6)
        L_0x002e:
            on.o0[] r8 = (on.o0[]) r8
            if (r8 == 0) goto L_0x0040
            int r0 = r8.length
            r3 = 0
        L_0x0034:
            if (r3 >= r0) goto L_0x0040
            r4 = r8[r3]
            if (r4 == 0) goto L_0x003d
            r4.g()
        L_0x003d:
            int r3 = r3 + 1
            goto L_0x0034
        L_0x0040:
            monitor-enter(r6)
            int r8 = r6.f44466e     // Catch:{ all -> 0x0055 }
            if (r8 != r7) goto L_0x004a
            int r7 = r7 + r1
            r6.f44466e = r7     // Catch:{ all -> 0x0055 }
            monitor-exit(r6)
            return r1
        L_0x004a:
            pn.d[] r7 = r6.n()     // Catch:{ all -> 0x0055 }
            kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0055 }
            monitor-exit(r6)
            r5 = r8
            r8 = r7
            r7 = r5
            goto L_0x002e
        L_0x0055:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        L_0x0058:
            int r7 = r7 + 2
            r6.f44466e = r7     // Catch:{ all -> 0x005e }
            monitor-exit(r6)
            return r1
        L_0x005e:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: on.m0.q(java.lang.Object, java.lang.Object):boolean");
    }

    public boolean a(T t10) {
        setValue(t10);
        return true;
    }

    @NotNull
    public List<T> b() {
        return q.e(getValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: on.o0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: on.m0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ae A[Catch:{ all -> 0x0073 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00bd A[Catch:{ all -> 0x0073 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00bf A[Catch:{ all -> 0x0073 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00d2 A[Catch:{ all -> 0x0073 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d3 A[Catch:{ all -> 0x0073 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00da A[Catch:{ all -> 0x0073 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object collect(@org.jetbrains.annotations.NotNull on.g<? super T> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<?> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof on.m0.a
            if (r0 == 0) goto L_0x0013
            r0 = r12
            on.m0$a r0 = (on.m0.a) r0
            int r1 = r0.f44474x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44474x = r1
            goto L_0x0018
        L_0x0013:
            on.m0$a r0 = new on.m0$a
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f44472v
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44474x
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x0076
            if (r2 == r6) goto L_0x0061
            if (r2 == r5) goto L_0x004a
            if (r2 != r4) goto L_0x0042
            java.lang.Object r11 = r0.f44471u
            java.lang.Object r2 = r0.f44470t
            ln.y1 r2 = (ln.y1) r2
            java.lang.Object r6 = r0.f44469s
            on.o0 r6 = (on.o0) r6
            java.lang.Object r7 = r0.f44468r
            on.g r7 = (on.g) r7
            java.lang.Object r8 = r0.f44467q
            on.m0 r8 = (on.m0) r8
            sk.u.b(r12)     // Catch:{ all -> 0x0073 }
            goto L_0x00a6
        L_0x0042:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x004a:
            java.lang.Object r11 = r0.f44471u
            java.lang.Object r2 = r0.f44470t
            ln.y1 r2 = (ln.y1) r2
            java.lang.Object r6 = r0.f44469s
            on.o0 r6 = (on.o0) r6
            java.lang.Object r7 = r0.f44468r
            on.g r7 = (on.g) r7
            java.lang.Object r8 = r0.f44467q
            on.m0 r8 = (on.m0) r8
            sk.u.b(r12)     // Catch:{ all -> 0x0073 }
            goto L_0x00d4
        L_0x0061:
            java.lang.Object r11 = r0.f44469s
            r6 = r11
            on.o0 r6 = (on.o0) r6
            java.lang.Object r11 = r0.f44468r
            on.g r11 = (on.g) r11
            java.lang.Object r2 = r0.f44467q
            r8 = r2
            on.m0 r8 = (on.m0) r8
            sk.u.b(r12)     // Catch:{ all -> 0x0073 }
            goto L_0x0097
        L_0x0073:
            r11 = move-exception
            goto L_0x00f0
        L_0x0076:
            sk.u.b(r12)
            pn.d r12 = r10.g()
            on.o0 r12 = (on.o0) r12
            boolean r2 = r11 instanceof on.p0     // Catch:{ all -> 0x00ed }
            if (r2 == 0) goto L_0x0095
            r2 = r11
            on.p0 r2 = (on.p0) r2     // Catch:{ all -> 0x00ed }
            r0.f44467q = r10     // Catch:{ all -> 0x00ed }
            r0.f44468r = r11     // Catch:{ all -> 0x00ed }
            r0.f44469s = r12     // Catch:{ all -> 0x00ed }
            r0.f44474x = r6     // Catch:{ all -> 0x00ed }
            java.lang.Object r2 = r2.b(r0)     // Catch:{ all -> 0x00ed }
            if (r2 != r1) goto L_0x0095
            return r1
        L_0x0095:
            r8 = r10
            r6 = r12
        L_0x0097:
            kotlin.coroutines.CoroutineContext r12 = r0.getContext()     // Catch:{ all -> 0x0073 }
            ln.y1$b r2 = ln.y1.f43843c0     // Catch:{ all -> 0x0073 }
            kotlin.coroutines.CoroutineContext$Element r12 = r12.get(r2)     // Catch:{ all -> 0x0073 }
            ln.y1 r12 = (ln.y1) r12     // Catch:{ all -> 0x0073 }
            r7 = r11
            r2 = r12
            r11 = r3
        L_0x00a6:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = f44465f     // Catch:{ all -> 0x0073 }
            java.lang.Object r12 = r12.get(r8)     // Catch:{ all -> 0x0073 }
            if (r2 == 0) goto L_0x00b1
            ln.c2.j(r2)     // Catch:{ all -> 0x0073 }
        L_0x00b1:
            if (r11 == 0) goto L_0x00b9
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ all -> 0x0073 }
            if (r9 != 0) goto L_0x00d4
        L_0x00b9:
            qn.h0 r11 = pn.s.f45672a     // Catch:{ all -> 0x0073 }
            if (r12 != r11) goto L_0x00bf
            r11 = r3
            goto L_0x00c0
        L_0x00bf:
            r11 = r12
        L_0x00c0:
            r0.f44467q = r8     // Catch:{ all -> 0x0073 }
            r0.f44468r = r7     // Catch:{ all -> 0x0073 }
            r0.f44469s = r6     // Catch:{ all -> 0x0073 }
            r0.f44470t = r2     // Catch:{ all -> 0x0073 }
            r0.f44471u = r12     // Catch:{ all -> 0x0073 }
            r0.f44474x = r5     // Catch:{ all -> 0x0073 }
            java.lang.Object r11 = r7.emit(r11, r0)     // Catch:{ all -> 0x0073 }
            if (r11 != r1) goto L_0x00d3
            return r1
        L_0x00d3:
            r11 = r12
        L_0x00d4:
            boolean r12 = r6.h()     // Catch:{ all -> 0x0073 }
            if (r12 != 0) goto L_0x00a6
            r0.f44467q = r8     // Catch:{ all -> 0x0073 }
            r0.f44468r = r7     // Catch:{ all -> 0x0073 }
            r0.f44469s = r6     // Catch:{ all -> 0x0073 }
            r0.f44470t = r2     // Catch:{ all -> 0x0073 }
            r0.f44471u = r11     // Catch:{ all -> 0x0073 }
            r0.f44474x = r4     // Catch:{ all -> 0x0073 }
            java.lang.Object r12 = r6.e(r0)     // Catch:{ all -> 0x0073 }
            if (r12 != r1) goto L_0x00a6
            return r1
        L_0x00ed:
            r11 = move-exception
            r8 = r10
            r6 = r12
        L_0x00f0:
            r8.l(r6)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: on.m0.collect(on.g, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public f<T> d(@NotNull CoroutineContext coroutineContext, int i10, @NotNull nn.a aVar) {
        return n0.d(this, coroutineContext, i10, aVar);
    }

    public Object emit(T t10, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        setValue(t10);
        return Unit.f39065a;
    }

    public T getValue() {
        T t10 = s.f45672a;
        T t11 = f44465f.get(this);
        if (t11 == t10) {
            return null;
        }
        return t11;
    }

    public boolean j(T t10, T t11) {
        if (t10 == null) {
            t10 = s.f45672a;
        }
        if (t11 == null) {
            t11 = s.f45672a;
        }
        return q(t10, t11);
    }

    public void k() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: o */
    public o0 h() {
        return new o0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: p */
    public o0[] i(int i10) {
        return new o0[i10];
    }

    public void setValue(T t10) {
        if (t10 == null) {
            t10 = s.f45672a;
        }
        q((Object) null, t10);
    }
}

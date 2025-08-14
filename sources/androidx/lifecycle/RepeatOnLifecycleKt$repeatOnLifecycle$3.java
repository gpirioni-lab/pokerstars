package androidx.lifecycle;

import androidx.lifecycle.m;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.i;
import ln.k2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {84}, m = "invokeSuspend")
final class RepeatOnLifecycleKt$repeatOnLifecycle$3 extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: q  reason: collision with root package name */
    int f5866q;

    /* renamed from: r  reason: collision with root package name */
    private /* synthetic */ Object f5867r;

    /* renamed from: s  reason: collision with root package name */
    final /* synthetic */ m f5868s;

    /* renamed from: t  reason: collision with root package name */
    final /* synthetic */ m.b f5869t;

    /* renamed from: u  reason: collision with root package name */
    final /* synthetic */ Function2<m0, d<? super Unit>, Object> f5870u;

    @f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {166}, m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1  reason: invalid class name */
    static final class AnonymousClass1 extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f5871q;

        /* renamed from: r  reason: collision with root package name */
        Object f5872r;

        /* renamed from: s  reason: collision with root package name */
        Object f5873s;

        /* renamed from: t  reason: collision with root package name */
        Object f5874t;

        /* renamed from: u  reason: collision with root package name */
        Object f5875u;

        /* renamed from: v  reason: collision with root package name */
        Object f5876v;

        /* renamed from: w  reason: collision with root package name */
        int f5877w;

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new AnonymousClass1(mVar, bVar, m0Var, function2, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((AnonymousClass1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: kotlin.jvm.internal.m0} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: kotlin.jvm.internal.m0} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
            /*
                r16 = this;
                r1 = r16
                java.lang.Object r0 = vk.d.f()
                int r2 = r1.f5877w
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L_0x0038
                if (r2 != r4) goto L_0x0030
                java.lang.Object r0 = r1.f5876v
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                java.lang.Object r0 = r1.f5875u
                ln.m0 r0 = (ln.m0) r0
                java.lang.Object r0 = r1.f5874t
                androidx.lifecycle.m r0 = (androidx.lifecycle.m) r0
                java.lang.Object r0 = r1.f5873s
                androidx.lifecycle.m$b r0 = (androidx.lifecycle.m.b) r0
                java.lang.Object r0 = r1.f5872r
                r2 = r0
                kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
                java.lang.Object r0 = r1.f5871q
                r5 = r0
                kotlin.jvm.internal.m0 r5 = (kotlin.jvm.internal.m0) r5
                sk.u.b(r17)     // Catch:{ all -> 0x002d }
                goto L_0x00a7
            L_0x002d:
                r0 = move-exception
                goto L_0x00c2
            L_0x0030:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r2)
                throw r0
            L_0x0038:
                sk.u.b(r17)
                androidx.lifecycle.m r2 = r4
                androidx.lifecycle.m$b r2 = r2.b()
                androidx.lifecycle.m$b r5 = androidx.lifecycle.m.b.DESTROYED
                if (r2 != r5) goto L_0x0048
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x0048:
                kotlin.jvm.internal.m0 r2 = new kotlin.jvm.internal.m0
                r2.<init>()
                kotlin.jvm.internal.m0 r13 = new kotlin.jvm.internal.m0
                r13.<init>()
                androidx.lifecycle.m$b r5 = r5     // Catch:{ all -> 0x00bf }
                androidx.lifecycle.m r14 = r4     // Catch:{ all -> 0x00bf }
                ln.m0 r8 = r6     // Catch:{ all -> 0x00bf }
                kotlin.jvm.functions.Function2<ln.m0, kotlin.coroutines.d<? super kotlin.Unit>, java.lang.Object> r12 = r7     // Catch:{ all -> 0x00bf }
                r1.f5871q = r2     // Catch:{ all -> 0x00bf }
                r1.f5872r = r13     // Catch:{ all -> 0x00bf }
                r1.f5873s = r5     // Catch:{ all -> 0x00bf }
                r1.f5874t = r14     // Catch:{ all -> 0x00bf }
                r1.f5875u = r8     // Catch:{ all -> 0x00bf }
                r1.f5876v = r12     // Catch:{ all -> 0x00bf }
                r1.f5877w = r4     // Catch:{ all -> 0x00bf }
                ln.p r15 = new ln.p     // Catch:{ all -> 0x00bf }
                kotlin.coroutines.d r6 = vk.c.d(r16)     // Catch:{ all -> 0x00bf }
                r15.<init>(r6, r4)     // Catch:{ all -> 0x00bf }
                r15.C()     // Catch:{ all -> 0x00bf }
                androidx.lifecycle.m$a$a r6 = androidx.lifecycle.m.a.Companion     // Catch:{ all -> 0x00bf }
                androidx.lifecycle.m$a r7 = r6.d(r5)     // Catch:{ all -> 0x00bf }
                androidx.lifecycle.m$a r9 = r6.a(r5)     // Catch:{ all -> 0x00bf }
                r5 = 0
                un.a r11 = un.c.b(r5, r4, r3)     // Catch:{ all -> 0x00bf }
                androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 r10 = new androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1     // Catch:{ all -> 0x00bf }
                r5 = r10
                r6 = r7
                r7 = r2
                r3 = r10
                r10 = r15
                r5.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x00bf }
                r13.f39149a = r3     // Catch:{ all -> 0x00bf }
                r10 = r3
                androidx.lifecycle.s r10 = (androidx.lifecycle.s) r10     // Catch:{ all -> 0x00bf }
                r14.a(r10)     // Catch:{ all -> 0x00bf }
                java.lang.Object r3 = r15.z()     // Catch:{ all -> 0x00bf }
                java.lang.Object r5 = vk.d.f()     // Catch:{ all -> 0x00bf }
                if (r3 != r5) goto L_0x00a2
                kotlin.coroutines.jvm.internal.h.c(r16)     // Catch:{ all -> 0x00bf }
            L_0x00a2:
                if (r3 != r0) goto L_0x00a5
                return r0
            L_0x00a5:
                r5 = r2
                r2 = r13
            L_0x00a7:
                T r0 = r5.f39149a
                ln.y1 r0 = (ln.y1) r0
                if (r0 == 0) goto L_0x00b1
                r3 = 0
                ln.y1.a.a(r0, r3, r4, r3)
            L_0x00b1:
                T r0 = r2.f39149a
                androidx.lifecycle.s r0 = (androidx.lifecycle.s) r0
                if (r0 == 0) goto L_0x00bc
                androidx.lifecycle.m r2 = r4
                r2.d(r0)
            L_0x00bc:
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            L_0x00bf:
                r0 = move-exception
                r5 = r2
                r2 = r13
            L_0x00c2:
                T r3 = r5.f39149a
                ln.y1 r3 = (ln.y1) r3
                if (r3 == 0) goto L_0x00cc
                r5 = 0
                ln.y1.a.a(r3, r5, r4, r5)
            L_0x00cc:
                T r2 = r2.f39149a
                androidx.lifecycle.s r2 = (androidx.lifecycle.s) r2
                if (r2 == 0) goto L_0x00d7
                androidx.lifecycle.m r3 = r4
                r3.d(r2)
            L_0x00d7:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RepeatOnLifecycleKt$repeatOnLifecycle$3(m mVar, m.b bVar, Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2, d<? super RepeatOnLifecycleKt$repeatOnLifecycle$3> dVar) {
        super(2, dVar);
        this.f5868s = mVar;
        this.f5869t = bVar;
        this.f5870u = function2;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3 repeatOnLifecycleKt$repeatOnLifecycle$3 = new RepeatOnLifecycleKt$repeatOnLifecycle$3(this.f5868s, this.f5869t, this.f5870u, dVar);
        repeatOnLifecycleKt$repeatOnLifecycle$3.f5867r = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3;
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f5866q;
        if (i10 == 0) {
            u.b(obj);
            final m0 m0Var = (m0) this.f5867r;
            k2 b12 = c1.c().b1();
            final m mVar = this.f5868s;
            final m.b bVar = this.f5869t;
            final Function2<m0, d<? super Unit>, Object> function2 = this.f5870u;
            AnonymousClass1 r32 = new AnonymousClass1((d<? super AnonymousClass1>) null);
            this.f5866q = 1;
            if (i.g(b12, r32, this) == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f39065a;
    }
}

package ln;

import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import rn.b;

public final class c3 {

    @f(c = "kotlinx.coroutines.TimeoutKt", f = "Timeout.kt", l = {104}, m = "withTimeoutOrNull")
    static final class a<T> extends d {

        /* renamed from: q  reason: collision with root package name */
        long f43731q;

        /* renamed from: r  reason: collision with root package name */
        Object f43732r;

        /* renamed from: s  reason: collision with root package name */
        Object f43733s;

        /* renamed from: t  reason: collision with root package name */
        /* synthetic */ Object f43734t;

        /* renamed from: u  reason: collision with root package name */
        int f43735u;

        a(kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f43734t = obj;
            this.f43735u |= Integer.MIN_VALUE;
            return c3.d(0, (Function2) null, this);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0016, code lost:
        if (r4 == null) goto L_0x0018;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final ln.a3 a(long r2, @org.jetbrains.annotations.NotNull ln.v0 r4, @org.jetbrains.annotations.NotNull ln.y1 r5) {
        /*
            boolean r0 = r4 instanceof ln.x0
            if (r0 == 0) goto L_0x0007
            ln.x0 r4 = (ln.x0) r4
            goto L_0x0008
        L_0x0007:
            r4 = 0
        L_0x0008:
            if (r4 == 0) goto L_0x0018
            kn.a$a r0 = kn.a.f42521b
            kn.d r0 = kn.d.MILLISECONDS
            long r0 = kn.c.t(r2, r0)
            java.lang.String r4 = r4.g0(r0)
            if (r4 != 0) goto L_0x002e
        L_0x0018:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "Timed out waiting for "
            r4.append(r0)
            r4.append(r2)
            java.lang.String r2 = " ms"
            r4.append(r2)
            java.lang.String r4 = r4.toString()
        L_0x002e:
            ln.a3 r2 = new ln.a3
            r2.<init>(r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ln.c3.a(long, ln.v0, ln.y1):ln.a3");
    }

    private static final <U, T extends U> Object b(b3<U, ? super T> b3Var, Function2<? super m0, ? super kotlin.coroutines.d<? super T>, ? extends Object> function2) {
        c2.h(b3Var, w0.b(b3Var.f45843d.getContext()).W(b3Var.f43724e, b3Var, b3Var.getContext()));
        return b.d(b3Var, b3Var, function2);
    }

    public static final <T> Object c(long j10, @NotNull Function2<? super m0, ? super kotlin.coroutines.d<? super T>, ? extends Object> function2, @NotNull kotlin.coroutines.d<? super T> dVar) {
        if (j10 > 0) {
            Object b10 = b(new b3(j10, dVar), function2);
            if (b10 == d.f()) {
                h.c(dVar);
            }
            return b10;
        }
        throw new a3("Timed out immediately");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object d(long r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super ln.m0, ? super kotlin.coroutines.d<? super T>, ? extends java.lang.Object> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r10) {
        /*
            boolean r0 = r10 instanceof ln.c3.a
            if (r0 == 0) goto L_0x0013
            r0 = r10
            ln.c3$a r0 = (ln.c3.a) r0
            int r1 = r0.f43735u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f43735u = r1
            goto L_0x0018
        L_0x0013:
            ln.c3$a r0 = new ln.c3$a
            r0.<init>(r10)
        L_0x0018:
            java.lang.Object r10 = r0.f43734t
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f43735u
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r4) goto L_0x0034
            java.lang.Object r7 = r0.f43733s
            kotlin.jvm.internal.m0 r7 = (kotlin.jvm.internal.m0) r7
            java.lang.Object r8 = r0.f43732r
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            sk.u.b(r10)     // Catch:{ a3 -> 0x0032 }
            goto L_0x006b
        L_0x0032:
            r8 = move-exception
            goto L_0x006e
        L_0x0034:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003c:
            sk.u.b(r10)
            r5 = 0
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 > 0) goto L_0x0046
            return r3
        L_0x0046:
            kotlin.jvm.internal.m0 r10 = new kotlin.jvm.internal.m0
            r10.<init>()
            r0.f43732r = r9     // Catch:{ a3 -> 0x006c }
            r0.f43733s = r10     // Catch:{ a3 -> 0x006c }
            r0.f43731q = r7     // Catch:{ a3 -> 0x006c }
            r0.f43735u = r4     // Catch:{ a3 -> 0x006c }
            ln.b3 r2 = new ln.b3     // Catch:{ a3 -> 0x006c }
            r2.<init>(r7, r0)     // Catch:{ a3 -> 0x006c }
            r10.f39149a = r2     // Catch:{ a3 -> 0x006c }
            java.lang.Object r7 = b(r2, r9)     // Catch:{ a3 -> 0x006c }
            java.lang.Object r8 = vk.d.f()     // Catch:{ a3 -> 0x006c }
            if (r7 != r8) goto L_0x0067
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch:{ a3 -> 0x006c }
        L_0x0067:
            if (r7 != r1) goto L_0x006a
            return r1
        L_0x006a:
            r10 = r7
        L_0x006b:
            return r10
        L_0x006c:
            r8 = move-exception
            r7 = r10
        L_0x006e:
            ln.y1 r9 = r8.f43716a
            T r7 = r7.f39149a
            if (r9 != r7) goto L_0x0075
            return r3
        L_0x0075:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ln.c3.d(long, kotlin.jvm.functions.Function2, kotlin.coroutines.d):java.lang.Object");
    }
}

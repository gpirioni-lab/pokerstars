package on;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nn.t;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class j {

    @f(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {36, 37}, m = "emitAllImpl$FlowKt__ChannelsKt")
    static final class a<T> extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f44418q;

        /* renamed from: r  reason: collision with root package name */
        Object f44419r;

        /* renamed from: s  reason: collision with root package name */
        Object f44420s;

        /* renamed from: t  reason: collision with root package name */
        boolean f44421t;

        /* renamed from: u  reason: collision with root package name */
        /* synthetic */ Object f44422u;

        /* renamed from: v  reason: collision with root package name */
        int f44423v;

        a(kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44422u = obj;
            this.f44423v |= Integer.MIN_VALUE;
            return j.c((g) null, (t) null, false, this);
        }
    }

    public static final <T> Object b(@NotNull g<? super T> gVar, @NotNull t<? extends T> tVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object c10 = c(gVar, tVar, true, dVar);
        return c10 == d.f() ? c10 : Unit.f39065a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x009d, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009e, code lost:
        if (r9 != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a0, code lost:
        nn.j.a(r8, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a3, code lost:
        throw r10;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0070 A[Catch:{ all -> 0x009d }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0071 A[Catch:{ all -> 0x009d }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007e A[Catch:{ all -> 0x009d }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.Object c(on.g<? super T> r7, nn.t<? extends T> r8, boolean r9, kotlin.coroutines.d<? super kotlin.Unit> r10) {
        /*
            boolean r0 = r10 instanceof on.j.a
            if (r0 == 0) goto L_0x0013
            r0 = r10
            on.j$a r0 = (on.j.a) r0
            int r1 = r0.f44423v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44423v = r1
            goto L_0x0018
        L_0x0013:
            on.j$a r0 = new on.j$a
            r0.<init>(r10)
        L_0x0018:
            java.lang.Object r10 = r0.f44422u
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44423v
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0056
            if (r2 == r4) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            boolean r9 = r0.f44421t
            java.lang.Object r7 = r0.f44420s
            nn.f r7 = (nn.f) r7
            java.lang.Object r8 = r0.f44419r
            nn.t r8 = (nn.t) r8
            java.lang.Object r2 = r0.f44418q
            on.g r2 = (on.g) r2
            sk.u.b(r10)     // Catch:{ all -> 0x009b }
        L_0x0039:
            r10 = r7
            r7 = r2
            goto L_0x0060
        L_0x003c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0044:
            boolean r9 = r0.f44421t
            java.lang.Object r7 = r0.f44420s
            nn.f r7 = (nn.f) r7
            java.lang.Object r8 = r0.f44419r
            nn.t r8 = (nn.t) r8
            java.lang.Object r2 = r0.f44418q
            on.g r2 = (on.g) r2
            sk.u.b(r10)     // Catch:{ all -> 0x009b }
            goto L_0x0075
        L_0x0056:
            sk.u.b(r10)
            on.h.v(r7)
            nn.f r10 = r8.iterator()     // Catch:{ all -> 0x009b }
        L_0x0060:
            r0.f44418q = r7     // Catch:{ all -> 0x009b }
            r0.f44419r = r8     // Catch:{ all -> 0x009b }
            r0.f44420s = r10     // Catch:{ all -> 0x009b }
            r0.f44421t = r9     // Catch:{ all -> 0x009b }
            r0.f44423v = r4     // Catch:{ all -> 0x009b }
            java.lang.Object r2 = r10.a(r0)     // Catch:{ all -> 0x009b }
            if (r2 != r1) goto L_0x0071
            return r1
        L_0x0071:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L_0x0075:
            r5 = 0
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x009b }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x009b }
            if (r10 == 0) goto L_0x0093
            java.lang.Object r10 = r7.next()     // Catch:{ all -> 0x009b }
            r0.f44418q = r2     // Catch:{ all -> 0x009b }
            r0.f44419r = r8     // Catch:{ all -> 0x009b }
            r0.f44420s = r7     // Catch:{ all -> 0x009b }
            r0.f44421t = r9     // Catch:{ all -> 0x009b }
            r0.f44423v = r3     // Catch:{ all -> 0x009b }
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch:{ all -> 0x009b }
            if (r10 != r1) goto L_0x0039
            return r1
        L_0x0093:
            if (r9 == 0) goto L_0x0098
            nn.j.a(r8, r5)
        L_0x0098:
            kotlin.Unit r7 = kotlin.Unit.f39065a
            return r7
        L_0x009b:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x009d }
        L_0x009d:
            r10 = move-exception
            if (r9 == 0) goto L_0x00a3
            nn.j.a(r8, r7)
        L_0x00a3:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: on.j.c(on.g, nn.t, boolean, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public static final <T> f<T> d(@NotNull t<? extends T> tVar) {
        return new c(tVar, false, (CoroutineContext) null, 0, (nn.a) null, 28, (DefaultConstructorMarker) null);
    }
}

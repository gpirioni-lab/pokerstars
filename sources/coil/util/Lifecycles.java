package coil.util;

import androidx.lifecycle.m;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/m;", "", "a", "(Landroidx/lifecycle/m;Lkotlin/coroutines/d;)Ljava/lang/Object;", "coil-base_release"}, k = 2, mv = {1, 4, 0})
/* renamed from: coil.util.-Lifecycles  reason: invalid class name */
public final class Lifecycles {

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H@"}, d2 = {"Landroidx/lifecycle/m;", "Lkotlin/coroutines/d;", "", "continuation", "", "observeStarted"}, k = 3, mv = {1, 4, 0})
    @f(c = "coil.util.-Lifecycles", f = "Lifecycles.kt", l = {44}, m = "observeStarted")
    /* renamed from: coil.util.-Lifecycles$a */
    static final class a extends d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f8559q;

        /* renamed from: r  reason: collision with root package name */
        int f8560r;

        /* renamed from: s  reason: collision with root package name */
        Object f8561s;

        /* renamed from: t  reason: collision with root package name */
        Object f8562t;

        a(kotlin.coroutines.d dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f8559q = obj;
            this.f8560r |= Integer.MIN_VALUE;
            return Lifecycles.a((m) null, this);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(@org.jetbrains.annotations.NotNull androidx.lifecycle.m r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof coil.util.Lifecycles.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            coil.util.-Lifecycles$a r0 = (coil.util.Lifecycles.a) r0
            int r1 = r0.f8560r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f8560r = r1
            goto L_0x0018
        L_0x0013:
            coil.util.-Lifecycles$a r0 = new coil.util.-Lifecycles$a
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.f8559q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f8560r
            r3 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r3) goto L_0x0033
            java.lang.Object r6 = r0.f8562t
            kotlin.jvm.internal.m0 r6 = (kotlin.jvm.internal.m0) r6
            java.lang.Object r0 = r0.f8561s
            androidx.lifecycle.m r0 = (androidx.lifecycle.m) r0
            sk.u.b(r7)     // Catch:{ all -> 0x0031 }
            goto L_0x0076
        L_0x0031:
            r7 = move-exception
            goto L_0x0087
        L_0x0033:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003b:
            sk.u.b(r7)
            kotlin.jvm.internal.m0 r7 = new kotlin.jvm.internal.m0
            r7.<init>()
            r2 = 0
            r7.f39149a = r2
            r0.f8561s = r6     // Catch:{ all -> 0x0082 }
            r0.f8562t = r7     // Catch:{ all -> 0x0082 }
            r0.f8560r = r3     // Catch:{ all -> 0x0082 }
            ln.p r2 = new ln.p     // Catch:{ all -> 0x0082 }
            kotlin.coroutines.d r4 = vk.c.d(r0)     // Catch:{ all -> 0x0082 }
            r2.<init>(r4, r3)     // Catch:{ all -> 0x0082 }
            r2.C()     // Catch:{ all -> 0x0082 }
            coil.util.-Lifecycles$observeStarted$2$1 r3 = new coil.util.-Lifecycles$observeStarted$2$1     // Catch:{ all -> 0x0082 }
            r3.<init>(r2)     // Catch:{ all -> 0x0082 }
            r7.f39149a = r3     // Catch:{ all -> 0x0082 }
            androidx.lifecycle.u r3 = (androidx.lifecycle.u) r3     // Catch:{ all -> 0x0082 }
            r6.a(r3)     // Catch:{ all -> 0x0082 }
            java.lang.Object r2 = r2.z()     // Catch:{ all -> 0x0082 }
            java.lang.Object r3 = vk.d.f()     // Catch:{ all -> 0x0082 }
            if (r2 != r3) goto L_0x0071
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch:{ all -> 0x0082 }
        L_0x0071:
            if (r2 != r1) goto L_0x0074
            return r1
        L_0x0074:
            r0 = r6
            r6 = r7
        L_0x0076:
            T r6 = r6.f39149a
            androidx.lifecycle.u r6 = (androidx.lifecycle.u) r6
            if (r6 == 0) goto L_0x007f
            r0.d(r6)
        L_0x007f:
            kotlin.Unit r6 = kotlin.Unit.f39065a
            return r6
        L_0x0082:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L_0x0087:
            T r6 = r6.f39149a
            androidx.lifecycle.u r6 = (androidx.lifecycle.u) r6
            if (r6 == 0) goto L_0x0090
            r0.d(r6)
        L_0x0090:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.util.Lifecycles.a(androidx.lifecycle.m, kotlin.coroutines.d):java.lang.Object");
    }
}

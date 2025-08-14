package on;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public abstract class a<T> implements f<T> {

    @f(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {230}, m = "collect")
    /* renamed from: on.a$a  reason: collision with other inner class name */
    static final class C0825a extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f44363q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f44364r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ a<T> f44365s;

        /* renamed from: t  reason: collision with root package name */
        int f44366t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0825a(a<T> aVar, kotlin.coroutines.d<? super C0825a> dVar) {
            super(dVar);
            this.f44365s = aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f44364r = obj;
            this.f44366t |= Integer.MIN_VALUE;
            return this.f44365s.collect((g) null, this);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object collect(@org.jetbrains.annotations.NotNull on.g<? super T> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof on.a.C0825a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            on.a$a r0 = (on.a.C0825a) r0
            int r1 = r0.f44366t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f44366t = r1
            goto L_0x0018
        L_0x0013:
            on.a$a r0 = new on.a$a
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f44364r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f44366t
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r6 = r0.f44363q
            pn.t r6 = (pn.t) r6
            sk.u.b(r7)     // Catch:{ all -> 0x002d }
            goto L_0x004f
        L_0x002d:
            r7 = move-exception
            goto L_0x0059
        L_0x002f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0037:
            sk.u.b(r7)
            pn.t r7 = new pn.t
            kotlin.coroutines.CoroutineContext r2 = r0.getContext()
            r7.<init>(r6, r2)
            r0.f44363q = r7     // Catch:{ all -> 0x0055 }
            r0.f44366t = r3     // Catch:{ all -> 0x0055 }
            java.lang.Object r6 = r5.collectSafely(r7, r0)     // Catch:{ all -> 0x0055 }
            if (r6 != r1) goto L_0x004e
            return r1
        L_0x004e:
            r6 = r7
        L_0x004f:
            r6.releaseIntercepted()
            kotlin.Unit r6 = kotlin.Unit.f39065a
            return r6
        L_0x0055:
            r6 = move-exception
            r4 = r7
            r7 = r6
            r6 = r4
        L_0x0059:
            r6.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: on.a.collect(on.g, kotlin.coroutines.d):java.lang.Object");
    }

    public abstract Object collectSafely(@NotNull g<? super T> gVar, @NotNull kotlin.coroutines.d<? super Unit> dVar);
}

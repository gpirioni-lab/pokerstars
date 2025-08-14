package on;

import cl.n;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import sk.u;

final class k0 implements h0 {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final long f44434b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final long f44435c;

    @f(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {178, 180, 182, 183, 185}, m = "invokeSuspend")
    static final class a extends l implements n<g<? super f0>, Integer, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f44436q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f44437r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ int f44438s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ k0 f44439t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(k0 k0Var, d<? super a> dVar) {
            super(3, dVar);
            this.f44439t = k0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return l((g) obj, ((Number) obj2).intValue(), (d) obj3);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: on.g} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x008d A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x009b A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r9.f44436q
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L_0x003c
                if (r1 == r6) goto L_0x0038
                if (r1 == r5) goto L_0x0030
                if (r1 == r4) goto L_0x0028
                if (r1 == r3) goto L_0x0020
                if (r1 != r2) goto L_0x0018
                goto L_0x0038
            L_0x0018:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L_0x0020:
                java.lang.Object r1 = r9.f44437r
                on.g r1 = (on.g) r1
                sk.u.b(r10)
                goto L_0x008e
            L_0x0028:
                java.lang.Object r1 = r9.f44437r
                on.g r1 = (on.g) r1
                sk.u.b(r10)
                goto L_0x007d
            L_0x0030:
                java.lang.Object r1 = r9.f44437r
                on.g r1 = (on.g) r1
                sk.u.b(r10)
                goto L_0x0064
            L_0x0038:
                sk.u.b(r10)
                goto L_0x009c
            L_0x003c:
                sk.u.b(r10)
                java.lang.Object r10 = r9.f44437r
                r1 = r10
                on.g r1 = (on.g) r1
                int r10 = r9.f44438s
                if (r10 <= 0) goto L_0x0053
                on.f0 r10 = on.f0.START
                r9.f44436q = r6
                java.lang.Object r10 = r1.emit(r10, r9)
                if (r10 != r0) goto L_0x009c
                return r0
            L_0x0053:
                on.k0 r10 = r9.f44439t
                long r6 = r10.f44434b
                r9.f44437r = r1
                r9.f44436q = r5
                java.lang.Object r10 = ln.w0.a(r6, r9)
                if (r10 != r0) goto L_0x0064
                return r0
            L_0x0064:
                on.k0 r10 = r9.f44439t
                long r5 = r10.f44435c
                r7 = 0
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 <= 0) goto L_0x008e
                on.f0 r10 = on.f0.STOP
                r9.f44437r = r1
                r9.f44436q = r4
                java.lang.Object r10 = r1.emit(r10, r9)
                if (r10 != r0) goto L_0x007d
                return r0
            L_0x007d:
                on.k0 r10 = r9.f44439t
                long r4 = r10.f44435c
                r9.f44437r = r1
                r9.f44436q = r3
                java.lang.Object r10 = ln.w0.a(r4, r9)
                if (r10 != r0) goto L_0x008e
                return r0
            L_0x008e:
                on.f0 r10 = on.f0.STOP_AND_RESET_REPLAY_CACHE
                r3 = 0
                r9.f44437r = r3
                r9.f44436q = r2
                java.lang.Object r10 = r1.emit(r10, r9)
                if (r10 != r0) goto L_0x009c
                return r0
            L_0x009c:
                kotlin.Unit r10 = kotlin.Unit.f39065a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: on.k0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object l(@NotNull g<? super f0> gVar, int i10, d<? super Unit> dVar) {
            a aVar = new a(this.f44439t, dVar);
            aVar.f44437r = gVar;
            aVar.f44438s = i10;
            return aVar.invokeSuspend(Unit.f39065a);
        }
    }

    @f(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", l = {}, m = "invokeSuspend")
    static final class b extends l implements Function2<f0, d<? super Boolean>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f44440q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f44441r;

        b(d<? super b> dVar) {
            super(2, dVar);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            b bVar = new b(dVar);
            bVar.f44441r = obj;
            return bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f44440q == 0) {
                u.b(obj);
                return kotlin.coroutines.jvm.internal.b.a(((f0) this.f44441r) != f0.START);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: l */
        public final Object invoke(@NotNull f0 f0Var, d<? super Boolean> dVar) {
            return ((b) create(f0Var, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    public k0(long j10, long j11) {
        boolean z10;
        this.f44434b = j10;
        this.f44435c = j11;
        boolean z11 = true;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!(j11 < 0 ? false : z11)) {
                throw new IllegalArgumentException(("replayExpiration(" + j11 + " ms) cannot be negative").toString());
            }
            return;
        }
        throw new IllegalArgumentException(("stopTimeout(" + j10 + " ms) cannot be negative").toString());
    }

    @NotNull
    public f<f0> a(@NotNull l0<Integer> l0Var) {
        return h.q(h.s(h.P(l0Var, new a(this, (d<? super a>) null)), new b((d<? super b>) null)));
    }

    public boolean equals(Object obj) {
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            if (this.f44434b == k0Var.f44434b && this.f44435c == k0Var.f44435c) {
                return true;
            }
            return false;
        }
        return false;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.topics.d.a(this.f44434b) * 31) + androidx.privacysandbox.ads.adservices.topics.d.a(this.f44435c);
    }

    @NotNull
    public String toString() {
        List d10 = q.d(2);
        if (this.f44434b > 0) {
            d10.add("stopTimeout=" + this.f44434b + "ms");
        }
        if (this.f44435c < Long.MAX_VALUE) {
            d10.add("replayExpiration=" + this.f44435c + "ms");
        }
        List a10 = q.a(d10);
        return "SharingStarted.WhileSubscribed(" + z.r0(a10, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) + ')';
    }
}

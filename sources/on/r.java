package on;

import cl.n;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import pn.i;
import qn.i0;

final /* synthetic */ class r {

    /* renamed from: a  reason: collision with root package name */
    private static final int f44546a = i0.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    @f(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", f = "Merge.kt", l = {217, 217}, m = "invokeSuspend")
    static final class a extends l implements n<g<? super R>, T, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f44547q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f44548r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f44549s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ Function2<T, d<? super R>, Object> f44550t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Function2<? super T, ? super d<? super R>, ? extends Object> function2, d<? super a> dVar) {
            super(3, dVar);
            this.f44550t = function2;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: on.g} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r5.f44547q
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0022
                if (r1 == r3) goto L_0x001a
                if (r1 != r2) goto L_0x0012
                sk.u.b(r6)
                goto L_0x0045
            L_0x0012:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x001a:
                java.lang.Object r1 = r5.f44548r
                on.g r1 = (on.g) r1
                sk.u.b(r6)
                goto L_0x0039
            L_0x0022:
                sk.u.b(r6)
                java.lang.Object r6 = r5.f44548r
                r1 = r6
                on.g r1 = (on.g) r1
                java.lang.Object r6 = r5.f44549s
                kotlin.jvm.functions.Function2<T, kotlin.coroutines.d<? super R>, java.lang.Object> r4 = r5.f44550t
                r5.f44548r = r1
                r5.f44547q = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L_0x0039
                return r0
            L_0x0039:
                r3 = 0
                r5.f44548r = r3
                r5.f44547q = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L_0x0045
                return r0
            L_0x0045:
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: on.r.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: l */
        public final Object invoke(@NotNull g<? super R> gVar, T t10, d<? super Unit> dVar) {
            a aVar = new a(this.f44550t, dVar);
            aVar.f44548r = gVar;
            aVar.f44549s = t10;
            return aVar.invokeSuspend(Unit.f39065a);
        }
    }

    @NotNull
    public static final <T, R> f<R> a(@NotNull f<? extends T> fVar, @NotNull Function2<? super T, ? super d<? super R>, ? extends Object> function2) {
        return h.P(fVar, new a(function2, (d<? super a>) null));
    }

    @NotNull
    public static final <T, R> f<R> b(@NotNull f<? extends T> fVar, @NotNull n<? super g<? super R>, ? super T, ? super d<? super Unit>, ? extends Object> nVar) {
        return new i(nVar, fVar, (CoroutineContext) null, 0, (nn.a) null, 28, (DefaultConstructorMarker) null);
    }
}

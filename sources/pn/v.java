package pn;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import qn.d0;

public final class v {

    static final class a extends t implements Function2<Integer, CoroutineContext.Element, Integer> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ t<?> f45683l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(t<?> tVar) {
            super(2);
            this.f45683l = tVar;
        }

        @NotNull
        public final Integer a(int i10, @NotNull CoroutineContext.Element element) {
            int i11;
            CoroutineContext.b key = element.getKey();
            CoroutineContext.Element element2 = this.f45683l.f45676r.get(key);
            if (key != y1.f43843c0) {
                if (element != element2) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i11 = i10 + 1;
                }
                return Integer.valueOf(i11);
            }
            y1 y1Var = (y1) element2;
            y1 b10 = v.b((y1) element, y1Var);
            if (b10 == y1Var) {
                if (y1Var != null) {
                    i10++;
                }
                return Integer.valueOf(i10);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + b10 + ", expected child of " + y1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (CoroutineContext.Element) obj2);
        }
    }

    public static final void a(@NotNull t<?> tVar, @NotNull CoroutineContext coroutineContext) {
        if (((Number) coroutineContext.fold(0, new a(tVar))).intValue() != tVar.f45677s) {
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + tVar.f45676r + ",\n\t\tbut emission happened in " + coroutineContext + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
        }
    }

    public static final y1 b(y1 y1Var, y1 y1Var2) {
        while (y1Var != null) {
            if (y1Var == y1Var2 || !(y1Var instanceof d0)) {
                return y1Var;
            }
            y1Var = y1Var.getParent();
        }
        return null;
    }
}

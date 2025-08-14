package ln;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.e;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class j {
    public static final <T> T a(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super m0, ? super d<? super T>, ? extends Object> function2) throws InterruptedException {
        CoroutineContext coroutineContext2;
        i1 i1Var;
        i1 i1Var2;
        Thread currentThread = Thread.currentThread();
        e eVar = (e) coroutineContext.get(e.V);
        if (eVar == null) {
            i1Var = x2.f43840a.b();
            coroutineContext2 = i0.e(r1.f43825a, coroutineContext.plus(i1Var));
        } else {
            i1 i1Var3 = null;
            if (eVar instanceof i1) {
                i1Var2 = (i1) eVar;
            } else {
                i1Var2 = null;
            }
            if (i1Var2 != null) {
                if (i1Var2.m1()) {
                    i1Var3 = i1Var2;
                }
                if (i1Var3 != null) {
                    i1Var = i1Var3;
                    coroutineContext2 = i0.e(r1.f43825a, coroutineContext);
                }
            }
            i1Var = x2.f43840a.a();
            coroutineContext2 = i0.e(r1.f43825a, coroutineContext);
        }
        g gVar = new g(coroutineContext2, currentThread, i1Var);
        gVar.U0(o0.DEFAULT, gVar, function2);
        return gVar.V0();
    }

    public static /* synthetic */ Object b(CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) throws InterruptedException {
        if ((i10 & 1) != 0) {
            coroutineContext = g.f39114a;
        }
        return i.e(coroutineContext, function2);
    }
}

package vf;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class j0 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f40240a;

    public /* synthetic */ j0(Function1 function1) {
        this.f40240a = function1;
    }

    public final boolean test(Object obj) {
        return k0.W(this.f40240a, obj);
    }
}

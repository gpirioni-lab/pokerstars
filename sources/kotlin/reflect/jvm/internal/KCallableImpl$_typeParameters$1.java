package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import pl.f1;

final class KCallableImpl$_typeParameters$1 extends t implements Function0<List<? extends v>> {
    final /* synthetic */ KCallableImpl<R> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KCallableImpl$_typeParameters$1(KCallableImpl<? extends R> kCallableImpl) {
        super(0);
        this.this$0 = kCallableImpl;
    }

    public final List<v> invoke() {
        List<f1> typeParameters = this.this$0.A().getTypeParameters();
        KCallableImpl<R> kCallableImpl = this.this$0;
        ArrayList arrayList = new ArrayList(s.u(typeParameters, 10));
        for (f1 vVar : typeParameters) {
            arrayList.add(new v(kCallableImpl, vVar));
        }
        return arrayList;
    }
}

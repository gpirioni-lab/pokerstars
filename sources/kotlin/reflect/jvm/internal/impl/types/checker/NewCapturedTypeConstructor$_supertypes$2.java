package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.u1;

final class NewCapturedTypeConstructor$_supertypes$2 extends t implements Function0<List<? extends u1>> {
    final /* synthetic */ NewCapturedTypeConstructor this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NewCapturedTypeConstructor$_supertypes$2(NewCapturedTypeConstructor newCapturedTypeConstructor) {
        super(0);
        this.this$0 = newCapturedTypeConstructor;
    }

    public final List<u1> invoke() {
        Function0 b10 = this.this$0.f42942b;
        if (b10 != null) {
            return (List) b10.invoke();
        }
        return null;
    }
}

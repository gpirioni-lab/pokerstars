package u;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import w.b;

@Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class c1 extends t implements Function1<String, Boolean> {

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ a1 f15111l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c1(a1 a1Var) {
        super(1);
        this.f15111l = a1Var;
    }

    public Object invoke(Object obj) {
        boolean z10;
        String str = (String) obj;
        b T0 = this.f15111l.T0();
        T0.getClass();
        if (str == null) {
            z10 = false;
        } else {
            z10 = T0.C.g(str);
        }
        return Boolean.valueOf(z10);
    }
}

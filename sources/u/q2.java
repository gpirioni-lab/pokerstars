package u;

import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import u.k2;

@Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "vendorId", "", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class q2 extends t implements Function1<String, Unit> {

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ k2 f15263l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q2(k2 k2Var) {
        super(1);
        this.f15263l = k2Var;
    }

    public Object invoke(Object obj) {
        k2 k2Var = this.f15263l;
        k2.a aVar = k2.f15206f0;
        k2Var.A0((String) obj, OTVendorListMode.GENERAL);
        return Unit.f39065a;
    }
}

package u;

import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "id", "", "isChecked", "", "invoke", "(Ljava/lang/String;Z)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class p2 extends t implements Function2<String, Boolean, Unit> {

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ k2 f15254l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p2(k2 k2Var) {
        super(2);
        this.f15254l = k2Var;
    }

    public Object invoke(Object obj, Object obj2) {
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        k2.H0(this.f15254l, (String) obj, booleanValue, OTVendorListMode.GENERAL);
        return Unit.f39065a;
    }
}

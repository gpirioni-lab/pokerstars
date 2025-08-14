package u;

import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import w.b;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "id", "", "isChecked", "", "invoke", "(Ljava/lang/String;Z)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class b1 extends t implements Function2<String, Boolean, Unit> {

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ a1 f15104l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b1(a1 a1Var) {
        super(2);
        this.f15104l = a1Var;
    }

    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        b T0 = this.f15104l.T0();
        T0.getClass();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = T0.I;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateSDKConsentStatus(str, booleanValue);
        }
        T0.Y.add(str);
        String c10 = T0.T.c(str);
        if (c10 != null) {
            List put = T0.Z.put(c10, T0.Y);
        }
        T0.b();
        if (booleanValue) {
            T0.d();
        } else {
            T0.f15932i0.setValue(Boolean.FALSE);
        }
        return Unit.f39065a;
    }
}

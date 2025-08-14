package g;

import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OTCallback f11386a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OTResponse f11387b;

    public /* synthetic */ g(OTCallback oTCallback, OTResponse oTResponse) {
        this.f11386a = oTCallback;
        this.f11387b = oTResponse;
    }

    public final void run() {
        this.f11386a.onSuccess(this.f11387b);
    }
}

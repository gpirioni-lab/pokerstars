package g;

import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OTCallback f11356a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OTResponse f11357b;

    public /* synthetic */ b(OTCallback oTCallback, OTResponse oTResponse) {
        this.f11356a = oTCallback;
        this.f11357b = oTResponse;
    }

    public final void run() {
        this.f11356a.onSuccess(this.f11357b);
    }
}

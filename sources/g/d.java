package g;

import android.os.Handler;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import g.e;
import retrofit2.u;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e.a f11364a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f11365b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f11366c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ OTCallback f11367d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Handler f11368e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ OTPublishersHeadlessSDK f11369f;

    public /* synthetic */ d(e.a aVar, u uVar, String str, OTCallback oTCallback, Handler handler, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.f11364a = aVar;
        this.f11365b = uVar;
        this.f11366c = str;
        this.f11367d = oTCallback;
        this.f11368e = handler;
        this.f11369f = oTPublishersHeadlessSDK;
    }

    public final void run() {
        this.f11364a.b(this.f11365b, this.f11366c, this.f11367d, this.f11368e, this.f11369f);
    }
}

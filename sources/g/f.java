package g;

import android.os.Handler;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import g.e;
import retrofit2.u;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e.b f11381a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f11382b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OTCallback f11383c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Handler f11384d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ OTResponse f11385e;

    public /* synthetic */ f(e.b bVar, u uVar, OTCallback oTCallback, Handler handler, OTResponse oTResponse) {
        this.f11381a = bVar;
        this.f11382b = uVar;
        this.f11383c = oTCallback;
        this.f11384d = handler;
        this.f11385e = oTResponse;
    }

    public final void run() {
        this.f11381a.c(this.f11382b, this.f11383c, this.f11384d, this.f11385e);
    }
}

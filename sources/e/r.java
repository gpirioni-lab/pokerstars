package e;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.concurrent.TimeUnit;
import retrofit2.b;
import retrofit2.d;
import retrofit2.u;

public class r implements d<String> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f11028a;

    public r(s sVar) {
        this.f11028a = sVar;
    }

    public void onFailure(b<String> bVar, Throwable th2) {
        OTLogger.a(6, "GoogleVendorHelper", "Google Vendor list Api Failed :  " + th2.getMessage());
    }

    public void onResponse(@NonNull b<String> bVar, @NonNull u<String> uVar) {
        OTLogger.a(4, "GoogleVendorHelper", "Google Vendor list Api Success : " + uVar.a());
        s sVar = this.f11028a;
        long receivedResponseAtMillis = uVar.h().receivedResponseAtMillis();
        long sentRequestAtMillis = uVar.h().sentRequestAtMillis();
        sVar.getClass();
        OTLogger.a(2, "GoogleVendorHelper", "Google vendor api response time : " + receivedResponseAtMillis + "," + sentRequestAtMillis);
        long j10 = receivedResponseAtMillis - sentRequestAtMillis;
        OTLogger.a(3, "OneTrust", String.format("%s %d.%d s", new Object[]{"Time taken for Google Vendor data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j10)), Long.valueOf(j10 % 1000)}));
        s sVar2 = this.f11028a;
        sVar2.d(sVar2.f11029a, uVar.a());
    }
}

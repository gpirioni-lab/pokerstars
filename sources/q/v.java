package q;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONObject;
import p.e;
import retrofit2.b;
import retrofit2.d;
import retrofit2.u;

public class v implements d<String> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f13719a;

    public v(z zVar) {
        this.f13719a = zVar;
    }

    /* access modifiers changed from: private */
    public void b(u uVar) {
        try {
            if (uVar.a() != null) {
                JSONObject B0 = this.f13719a.B0(e.b(), new JSONObject((String) uVar.a()));
                z zVar = this.f13719a;
                zVar.f13734p0.f12958f = B0;
                zVar.f13741w0 = 1;
            }
        } catch (Exception e10) {
            OTLogger.a(6, "TV Vendor", "Error while fetching IAB Vendor Disclosure details:  " + e10.getMessage());
        }
    }

    public void onFailure(@NonNull b<String> bVar, @NonNull Throwable th2) {
        OTLogger.a(6, "TV Vendor", "IAB Vendor Disclosure API Failed :  " + th2.getMessage());
    }

    public void onResponse(@NonNull b<String> bVar, @NonNull u<String> uVar) {
        OTLogger.a(4, "TV Vendor", "IAB Vendor Disclosure API Success");
        new Thread(new u(this, uVar)).start();
    }
}

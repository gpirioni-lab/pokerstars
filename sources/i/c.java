package i;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;

public class c implements OTCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OTCallback f11621a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f11622b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OTPublishersHeadlessSDK f11623c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e f11624d;

    public c(e eVar, OTCallback oTCallback, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.f11624d = eVar;
        this.f11621a = oTCallback;
        this.f11622b = str;
        this.f11623c = oTPublishersHeadlessSDK;
    }

    public void onFailure(@NonNull OTResponse oTResponse) {
        this.f11624d.c(this.f11622b, this.f11623c, this.f11621a);
    }

    public void onSuccess(@NonNull OTResponse oTResponse) {
        OTLogger.a(3, "MultiprofileConsent", "Switch profile with data download successful, returning app callback.");
        OTCallback oTCallback = this.f11621a;
        if (oTCallback != null) {
            oTCallback.onSuccess(oTResponse);
        }
    }
}

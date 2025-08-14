package j;

import android.view.View;
import androidx.fragment.app.s;
import com.google.android.material.snackbar.Snackbar;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OTPublishersHeadlessSDK f11692a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f11693b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OTConfiguration f11694c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Snackbar f11695d;

    public /* synthetic */ b(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, s sVar, OTConfiguration oTConfiguration, Snackbar snackbar) {
        this.f11692a = oTPublishersHeadlessSDK;
        this.f11693b = sVar;
        this.f11694c = oTConfiguration;
        this.f11695d = snackbar;
    }

    public final void onClick(View view) {
        d.g(this.f11692a, this.f11693b, this.f11694c, this.f11695d, view);
    }
}

package j;

import android.view.View;
import androidx.fragment.app.s;
import com.google.android.material.snackbar.Snackbar;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;

public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OTPublishersHeadlessSDK f11710a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f11711b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OTConfiguration f11712c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Snackbar f11713d;

    public /* synthetic */ f(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, s sVar, OTConfiguration oTConfiguration, Snackbar snackbar) {
        this.f11710a = oTPublishersHeadlessSDK;
        this.f11711b = sVar;
        this.f11712c = oTConfiguration;
        this.f11713d = snackbar;
    }

    public final void onClick(View view) {
        j.j(this.f11710a, this.f11711b, this.f11712c, this.f11713d, view);
    }
}

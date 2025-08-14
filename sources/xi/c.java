package xi;

import com.urbanairship.PrivacyManager;
import com.urbanairship.remotedata.RemoteData;

public final /* synthetic */ class c implements PrivacyManager.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RemoteData f40804a;

    public /* synthetic */ c(RemoteData remoteData) {
        this.f40804a = remoteData;
    }

    public final void onEnabledFeaturesChanged() {
        RemoteData.l(this.f40804a);
    }
}

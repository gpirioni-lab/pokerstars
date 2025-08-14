package wi;

import com.urbanairship.PrivacyManager;
import com.urbanairship.remoteconfig.RemoteConfigManager;

public final /* synthetic */ class a implements PrivacyManager.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RemoteConfigManager f40790a;

    public /* synthetic */ a(RemoteConfigManager remoteConfigManager) {
        this.f40790a = remoteConfigManager;
    }

    public final void onEnabledFeaturesChanged() {
        RemoteConfigManager.h(this.f40790a);
    }
}

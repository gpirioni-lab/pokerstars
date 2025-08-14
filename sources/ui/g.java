package ui;

import com.urbanairship.PrivacyManager;
import com.urbanairship.push.PushManager;

public final /* synthetic */ class g implements PrivacyManager.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PushManager f40075a;

    public /* synthetic */ g(PushManager pushManager) {
        this.f40075a = pushManager;
    }

    public final void onEnabledFeaturesChanged() {
        this.f40075a.y();
    }
}

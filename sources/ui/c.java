package ui;

import com.urbanairship.PrivacyManager;
import com.urbanairship.push.PushManager;

public final /* synthetic */ class c implements PrivacyManager.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PushManager f40071a;

    public /* synthetic */ c(PushManager pushManager) {
        this.f40071a = pushManager;
    }

    public final void onEnabledFeaturesChanged() {
        this.f40071a.o();
    }
}

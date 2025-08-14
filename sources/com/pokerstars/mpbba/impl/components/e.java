package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.utils.Notifications;

public final /* synthetic */ class e implements Notifications.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseWebViewContainer f32002a;

    public /* synthetic */ e(BaseWebViewContainer baseWebViewContainer) {
        this.f32002a = baseWebViewContainer;
    }

    public final void onNotification(Bundle bundle, Fragment fragment) {
        this.f32002a.lambda$new$0(bundle, fragment);
    }
}

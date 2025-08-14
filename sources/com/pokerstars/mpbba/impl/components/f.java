package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.utils.Notifications;

public final /* synthetic */ class f implements Notifications.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseWebViewContainer f32005a;

    public /* synthetic */ f(BaseWebViewContainer baseWebViewContainer) {
        this.f32005a = baseWebViewContainer;
    }

    public final void onNotification(Bundle bundle, Fragment fragment) {
        this.f32005a.lambda$new$1(bundle, fragment);
    }
}

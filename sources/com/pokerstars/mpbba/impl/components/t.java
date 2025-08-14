package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.utils.Notifications;

public final /* synthetic */ class t implements Notifications.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MessageBoxFragmentImpl f32020a;

    public /* synthetic */ t(MessageBoxFragmentImpl messageBoxFragmentImpl) {
        this.f32020a = messageBoxFragmentImpl;
    }

    public final void onNotification(Bundle bundle, Fragment fragment) {
        this.f32020a.lambda$createOnLogoutListener$1(bundle, fragment);
    }
}

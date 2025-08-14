package com.pokerstars.casinog.analytics.reporting;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.utils.Notifications;

public final /* synthetic */ class a implements Notifications.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MfAppHealthClient f23759a;

    public /* synthetic */ a(MfAppHealthClient mfAppHealthClient) {
        this.f23759a = mfAppHealthClient;
    }

    public final void onNotification(Bundle bundle, Fragment fragment) {
        MfAppHealthClient._init_$lambda$0(this.f23759a, bundle, fragment);
    }
}

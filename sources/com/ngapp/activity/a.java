package com.ngapp.activity;

import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.ngapp.activity.UpdaterActivity;

public final /* synthetic */ class a implements InstallStateUpdatedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UpdaterActivity f21175a;

    public /* synthetic */ a(UpdaterActivity updaterActivity) {
        this.f21175a = updaterActivity;
    }

    public final void onStateUpdate(Object obj) {
        UpdaterActivity.b.c(this.f21175a, (InstallState) obj);
    }
}

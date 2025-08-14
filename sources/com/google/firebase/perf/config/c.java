package com.google.firebase.perf.config;

import com.google.android.gms.tasks.OnFailureListener;

public final /* synthetic */ class c implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RemoteConfigManager f17896a;

    public /* synthetic */ c(RemoteConfigManager remoteConfigManager) {
        this.f17896a = remoteConfigManager;
    }

    public final void onFailure(Exception exc) {
        this.f17896a.lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$1(exc);
    }
}

package com.google.firebase.perf.config;

import com.google.android.gms.tasks.OnSuccessListener;

public final /* synthetic */ class b implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RemoteConfigManager f17895a;

    public /* synthetic */ b(RemoteConfigManager remoteConfigManager) {
        this.f17895a = remoteConfigManager;
    }

    public final void onSuccess(Object obj) {
        this.f17895a.lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$0((Boolean) obj);
    }
}

package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class d implements SuccessContinuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigCacheClient f17953a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f17954b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ConfigContainer f17955c;

    public /* synthetic */ d(ConfigCacheClient configCacheClient, boolean z10, ConfigContainer configContainer) {
        this.f17953a = configCacheClient;
        this.f17954b = z10;
        this.f17955c = configContainer;
    }

    public final Task then(Object obj) {
        return this.f17953a.lambda$put$1(this.f17954b, this.f17955c, (Void) obj);
    }
}

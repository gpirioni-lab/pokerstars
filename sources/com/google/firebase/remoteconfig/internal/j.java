package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.common.util.BiConsumer;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BiConsumer f17969a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17970b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ConfigContainer f17971c;

    public /* synthetic */ j(BiConsumer biConsumer, String str, ConfigContainer configContainer) {
        this.f17969a = biConsumer;
        this.f17970b = str;
        this.f17971c = configContainer;
    }

    public final void run() {
        this.f17969a.accept(this.f17970b, this.f17971c);
    }
}

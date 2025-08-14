package com.google.common.cache;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RemovalListener f17634a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemovalNotification f17635b;

    public /* synthetic */ a(RemovalListener removalListener, RemovalNotification removalNotification) {
        this.f17634a = removalListener;
        this.f17635b = removalNotification;
    }

    public final void run() {
        this.f17634a.onRemoval(this.f17635b);
    }
}

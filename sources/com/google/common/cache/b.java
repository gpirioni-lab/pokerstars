package com.google.common.cache;

import java.util.concurrent.Executor;

public final /* synthetic */ class b implements RemovalListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Executor f17636a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemovalListener f17637b;

    public /* synthetic */ b(Executor executor, RemovalListener removalListener) {
        this.f17636a = executor;
        this.f17637b = removalListener;
    }

    public final void onRemoval(RemovalNotification removalNotification) {
        this.f17636a.execute(new a(this.f17637b, removalNotification));
    }
}

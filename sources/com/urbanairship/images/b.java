package com.urbanairship.images;

import android.widget.ImageView;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f37372a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageView f37373b;

    public /* synthetic */ b(e eVar, ImageView imageView) {
        this.f37372a = eVar;
        this.f37373b = imageView;
    }

    public final void run() {
        this.f37372a.l(this.f37373b);
    }
}

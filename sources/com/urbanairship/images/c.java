package com.urbanairship.images;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f37374a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Drawable f37375b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ImageView f37376c;

    public /* synthetic */ c(e eVar, Drawable drawable, ImageView imageView) {
        this.f37374a = eVar;
        this.f37375b = drawable;
        this.f37376c = imageView;
    }

    public final void run() {
        this.f37374a.k(this.f37375b, this.f37376c);
    }
}

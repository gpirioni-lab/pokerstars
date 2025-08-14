package com.urbanairship.images;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f37377a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Drawable f37378b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ImageView f37379c;

    public /* synthetic */ d(e eVar, Drawable drawable, ImageView imageView) {
        this.f37377a = eVar;
        this.f37378b = drawable;
        this.f37379c = imageView;
    }

    public final void run() {
        this.f37377a.j(this.f37378b, this.f37379c);
    }
}

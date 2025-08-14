package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.concurrent.Callable;

public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DataSourceBitmapLoader f17030a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Uri f17031b;

    public /* synthetic */ g(DataSourceBitmapLoader dataSourceBitmapLoader, Uri uri) {
        this.f17030a = dataSourceBitmapLoader;
        this.f17031b = uri;
    }

    public final Object call() {
        return this.f17030a.lambda$loadBitmap$2(this.f17031b);
    }
}

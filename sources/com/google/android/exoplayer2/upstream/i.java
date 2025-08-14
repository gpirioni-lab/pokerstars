package com.google.android.exoplayer2.upstream;

import java.util.concurrent.Callable;

public final /* synthetic */ class i implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ byte[] f17032a;

    public /* synthetic */ i(byte[] bArr) {
        this.f17032a = bArr;
    }

    public final Object call() {
        return DataSourceBitmapLoader.decode(this.f17032a);
    }
}

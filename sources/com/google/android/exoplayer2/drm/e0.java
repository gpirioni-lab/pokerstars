package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.Format;
import com.google.common.util.concurrent.SettableFuture;

public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OfflineLicenseHelper f16640a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16641b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ byte[] f16642c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SettableFuture f16643d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Format f16644e;

    public /* synthetic */ e0(OfflineLicenseHelper offlineLicenseHelper, int i10, byte[] bArr, SettableFuture settableFuture, Format format) {
        this.f16640a = offlineLicenseHelper;
        this.f16641b = i10;
        this.f16642c = bArr;
        this.f16643d = settableFuture;
        this.f16644e = format;
    }

    public final void run() {
        this.f16640a.lambda$acquireFirstSessionOnHandlerThread$2(this.f16641b, this.f16642c, this.f16643d, this.f16644e);
    }
}

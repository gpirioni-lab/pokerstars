package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Uploader f10677a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10678b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f10679c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Runnable f10680d;

    public /* synthetic */ e(Uploader uploader, TransportContext transportContext, int i10, Runnable runnable) {
        this.f10677a = uploader;
        this.f10678b = transportContext;
        this.f10679c = i10;
        this.f10680d = runnable;
    }

    public final void run() {
        this.f10677a.lambda$upload$1(this.f10678b, this.f10679c, this.f10680d);
    }
}

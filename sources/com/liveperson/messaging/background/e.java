package com.liveperson.messaging.background;

import com.liveperson.messaging.background.d;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.f f21148a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f21149b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f21150c;

    public /* synthetic */ e(d.f fVar, String str, String str2) {
        this.f21148a = fVar;
        this.f21149b = str;
        this.f21150c = str2;
    }

    public final void run() {
        this.f21148a.d(this.f21149b, this.f21150c);
    }
}

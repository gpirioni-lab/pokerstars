package com.liveperson.messaging.background;

import com.liveperson.messaging.background.d;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.a f21104a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f21105b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ua.d f21106c;

    public /* synthetic */ c(d.a aVar, String str, ua.d dVar) {
        this.f21104a = aVar;
        this.f21105b = str;
        this.f21106c = dVar;
    }

    public final void run() {
        this.f21104a.e(this.f21105b, this.f21106c);
    }
}

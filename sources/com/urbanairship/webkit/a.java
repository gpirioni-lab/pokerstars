package com.urbanairship.webkit;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AirshipWebView f38139a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38140b;

    public /* synthetic */ a(AirshipWebView airshipWebView, String str) {
        this.f38139a = airshipWebView;
        this.f38140b = str;
    }

    public final void run() {
        this.f38139a.n(this.f38140b);
    }
}

package com.urbanairship.webkit;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AirshipWebView f38147a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38148b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f38149c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f38150d;

    public /* synthetic */ c(AirshipWebView airshipWebView, String str, String str2, String str3) {
        this.f38147a = airshipWebView;
        this.f38148b = str;
        this.f38149c = str2;
        this.f38150d = str3;
    }

    public final void run() {
        this.f38147a.l(this.f38148b, this.f38149c, this.f38150d);
    }
}

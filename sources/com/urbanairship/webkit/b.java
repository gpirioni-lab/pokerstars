package com.urbanairship.webkit;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AirshipWebView f38141a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38142b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f38143c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f38144d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f38145e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f38146f;

    public /* synthetic */ b(AirshipWebView airshipWebView, String str, String str2, String str3, String str4, String str5) {
        this.f38141a = airshipWebView;
        this.f38142b = str;
        this.f38143c = str2;
        this.f38144d = str3;
        this.f38145e = str4;
        this.f38146f = str5;
    }

    public final void run() {
        this.f38141a.m(this.f38142b, this.f38143c, this.f38144d, this.f38145e, this.f38146f);
    }
}

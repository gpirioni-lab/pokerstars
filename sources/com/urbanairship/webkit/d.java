package com.urbanairship.webkit;

import java.util.Map;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AirshipWebView f38151a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38152b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f38153c;

    public /* synthetic */ d(AirshipWebView airshipWebView, String str, Map map) {
        this.f38151a = airshipWebView;
        this.f38152b = str;
        this.f38153c = map;
    }

    public final void run() {
        this.f38151a.o(this.f38152b, this.f38153c);
    }
}

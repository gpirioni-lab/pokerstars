package com.pokerstars.casinog.fragments;

import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.utils.UrlUtils;

public final /* synthetic */ class r3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f24400a;

    public /* synthetic */ r3(String str) {
        this.f24400a = str;
    }

    public final void run() {
        PlatformApplication.getInstance().handleApplicationURL(UrlUtils.safeParseUri("AsyncRequestHandler", this.f24400a), (Fragment) null);
    }
}

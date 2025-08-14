package com.pokerstars.mpbba.impl;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;

public final /* synthetic */ class q implements PlatformApplicationImpl.URLProcessingMethod {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlatformApplicationImpl f32041a;

    public /* synthetic */ q(PlatformApplicationImpl platformApplicationImpl) {
        this.f32041a = platformApplicationImpl;
    }

    public final boolean process(Uri uri, String str, String str2, Fragment fragment) {
        return this.f32041a.lambda$initUrlResolverListener$4(uri, str, str2, fragment);
    }
}

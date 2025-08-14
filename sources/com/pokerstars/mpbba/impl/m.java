package com.pokerstars.mpbba.impl;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;

public final /* synthetic */ class m implements PlatformApplicationImpl.URLProcessingMethod {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlatformApplicationImpl f32040a;

    public /* synthetic */ m(PlatformApplicationImpl platformApplicationImpl) {
        this.f32040a = platformApplicationImpl;
    }

    public final boolean process(Uri uri, String str, String str2, Fragment fragment) {
        return this.f32040a.lambda$initUrlResolverListener$0(uri, str, str2, fragment);
    }
}

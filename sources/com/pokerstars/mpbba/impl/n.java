package com.pokerstars.mpbba.impl;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;

public final /* synthetic */ class n implements PlatformApplicationImpl.URLProcessingMethod {
    public final boolean process(Uri uri, String str, String str2, Fragment fragment) {
        return PlatformApplicationImpl.lambda$initUrlResolverListener$1(uri, str, str2, fragment);
    }
}

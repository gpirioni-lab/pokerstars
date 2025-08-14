package com.pokerstars.mpbba.impl.utils;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.utils.HtmlCompat;

public final /* synthetic */ class o {
    public static HtmlCompat.CustomURLSpan a(HtmlCompat.HtmlCompatCustomURLSpanFactory htmlCompatCustomURLSpanFactory, @Nullable Fragment fragment, String str) {
        return new HtmlCompat.CustomURLSpan(str, fragment);
    }
}

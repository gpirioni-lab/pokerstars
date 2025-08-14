package com.urbanairship.util;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public class ColorUtils {
    @NonNull
    public static String convertToString(int i10) {
        StringBuilder sb2 = new StringBuilder(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX);
        sb2.append(Integer.toHexString(i10));
        while (sb2.length() < 9) {
            sb2.append(SessionDescription.SUPPORTED_SDP_VERSION);
        }
        return sb2.toString();
    }
}

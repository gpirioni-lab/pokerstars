package com.google.android.gms.tagmanager;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

final class zzfx {
    static String zza(String str) throws UnsupportedEncodingException {
        return URLEncoder.encode(str, WebComponentsConstants.UTF_8).replaceAll("\\+", "%20");
    }
}

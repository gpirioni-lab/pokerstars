package com.pokerstars.mpbba.api;

import com.pokerstars.mpsrv.Translation;

public class TranslationHelper {
    public static String translate(String str, String... strArr) {
        if (str == null || !str.startsWith("TXT")) {
            return str;
        }
        int length = strArr.length;
        if (length == 0) {
            return Translation.translate(str);
        }
        if (length == 1) {
            return Translation.translate(str, strArr[0]);
        }
        if (length != 2) {
            return Translation.translate(str, strArr[0], strArr[1], strArr[2]);
        }
        return Translation.translate(str, strArr[0], strArr[1]);
    }
}

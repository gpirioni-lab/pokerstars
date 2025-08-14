package com.pokerstars.mpbba.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Logger;

public class LogUtils {
    public static void logException(boolean z10, @NonNull Throwable th2) {
        logExceptionWithMessage(z10, (String) null, th2);
    }

    public static void logExceptionWithMessage(boolean z10, @Nullable String str, @NonNull Throwable th2) {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(str);
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
        sb2.append("An exception was caught: ");
        sb2.append(th2.toString());
        if (th2.getCause() != null) {
            sb2.append(th2.getCause().toString());
        }
        Logger.log(z10, sb2.toString());
    }
}

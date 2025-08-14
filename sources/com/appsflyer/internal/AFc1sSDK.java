package com.appsflyer.internal;

import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.concurrent.ExecutorService;

public class AFc1sSDK implements AFc1tSDK, AFc1uSDK, AFd1vSDK {
    @VisibleForTesting
    private static String AFKeystoreWrapper;
    @VisibleForTesting
    private static String values;
    private final AFc1lSDK AFInAppEventParameterName;
    private final ExecutorService valueOf;

    public AFc1sSDK() {
    }

    public AFc1sSDK(AFc1lSDK aFc1lSDK, ExecutorService executorService) {
        this.AFInAppEventParameterName = aFc1lSDK;
        this.valueOf = executorService;
    }

    public static void AFInAppEventParameterName(String str) {
        AFKeystoreWrapper = str;
        if (str != null) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < str.length(); i10++) {
                if (i10 == 0 || i10 == str.length() - 1) {
                    sb2.append(str.charAt(i10));
                } else {
                    sb2.append(StyleConstants.SpecialSymbols.WILD_CARD);
                }
            }
            values = sb2.toString();
        }
    }

    public static void values(String str) {
        if (AFKeystoreWrapper == null) {
            AFInAppEventParameterName(AFa1bSDK.values().valueOf().getLevel().values);
        }
        String str2 = AFKeystoreWrapper;
        if (str2 != null) {
            AFLogger.afInfoLog(str.replace(str2, values));
        }
    }

    public <T> AFc1qSDK<T> values(AFb1zSDK aFb1zSDK, AFc1gSDK<T> aFc1gSDK) {
        return new AFc1qSDK<>(aFb1zSDK, this.valueOf, this.AFInAppEventParameterName, aFc1gSDK);
    }
}

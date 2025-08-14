package com.appsflyer;

import android.util.Log;
import androidx.annotation.NonNull;
import com.appsflyer.internal.AFa1bSDK;
import com.pokerstars.mpsrv.mpsrvConstants;

public class AFLogger {
    private static final long AFInAppEventType = System.currentTimeMillis();

    public enum LogLevel {
        NONE(0),
        ERROR(1),
        WARNING(2),
        INFO(3),
        DEBUG(4),
        VERBOSE(5);
        
        private int AFKeystoreWrapper;

        private LogLevel(int i10) {
            this.AFKeystoreWrapper = i10;
        }

        public final int getLevel() {
            return this.AFKeystoreWrapper;
        }
    }

    @NonNull
    private static String AFInAppEventParameterName(String str, boolean z10) {
        if (str == null) {
            str = "null";
        }
        if (!z10 && LogLevel.VERBOSE.getLevel() > AppsFlyerProperties.getInstance().getInt("logLevel", LogLevel.NONE.getLevel())) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(System.currentTimeMillis() - AFInAppEventType);
        sb2.append(") [");
        sb2.append(Thread.currentThread().getName());
        sb2.append("] ");
        sb2.append(str);
        return sb2.toString();
    }

    public static void AFInAppEventType(String str) {
        if (!AFInAppEventType()) {
            Log.d("AppsFlyer_6.12.3", AFInAppEventParameterName(str, false));
        }
        AFa1bSDK.values().valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName(mpsrvConstants.PYRGenderFemale, str);
    }

    public static void AFKeystoreWrapper(String str) {
        if (valueOf(LogLevel.WARNING)) {
            Log.w("AppsFlyer_6.12.3", AFInAppEventParameterName(str, false));
        }
        AFa1bSDK.values().valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("W", AFInAppEventParameterName(str, true));
    }

    public static void afDebugLog(String str) {
        if (valueOf(LogLevel.DEBUG)) {
            Log.d("AppsFlyer_6.12.3", AFInAppEventParameterName(str, false));
        }
        AFa1bSDK.values().valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("D", AFInAppEventParameterName(str, true));
    }

    public static void afErrorLog(String str, Throwable th2, boolean z10, boolean z11, boolean z12) {
        if (str == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(th2.getClass().getSimpleName());
            sb2.append(" at ");
            sb2.append(th2.getStackTrace()[0].toString());
            str = sb2.toString();
        }
        if (valueOf(LogLevel.ERROR)) {
            String AFInAppEventParameterName = AFInAppEventParameterName(str, false);
            if (z11) {
                Log.e("AppsFlyer_6.12.3", AFInAppEventParameterName, th2);
            } else if (z10) {
                Log.d("AppsFlyer_6.12.3", AFInAppEventParameterName);
            }
        }
        AFa1bSDK.values().valueOf().afErrorLogForExcManagerOnly().AFInAppEventType(th2);
        if (z12) {
            AFa1bSDK.values().valueOf().onResponseErrorNative().values(th2, str);
        }
    }

    public static void afErrorLogForExcManagerOnly(String str, Throwable th2) {
        afErrorLogForExcManagerOnly(str, th2, false);
    }

    public static void afInfoLog(String str, boolean z10) {
        if (valueOf(LogLevel.INFO)) {
            Log.i("AppsFlyer_6.12.3", AFInAppEventParameterName(str, false));
        }
        if (z10) {
            AFa1bSDK.values().valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("I", AFInAppEventParameterName(str, true));
        }
    }

    public static void afRDLog(String str) {
        if (valueOf(LogLevel.VERBOSE)) {
            Log.v("AppsFlyer_6.12.3", AFInAppEventParameterName(str, false));
        }
        AFa1bSDK.values().valueOf().afErrorLogForExcManagerOnly().AFInAppEventParameterName("V", AFInAppEventParameterName(str, true));
    }

    public static void afWarnLog(String str) {
        AFKeystoreWrapper(str);
    }

    private static boolean valueOf(LogLevel logLevel) {
        if (logLevel.getLevel() <= AppsFlyerProperties.getInstance().getInt("logLevel", LogLevel.NONE.getLevel())) {
            return true;
        }
        return false;
    }

    public static void afErrorLogForExcManagerOnly(String str, Throwable th2, boolean z10) {
        afErrorLog(str, th2, false, false, !z10);
    }

    private static boolean AFInAppEventType() {
        return AppsFlyerProperties.getInstance().isLogsDisabledCompletely();
    }

    public static void afInfoLog(String str) {
        afInfoLog(str, true);
    }

    public static void afErrorLog(String str, Throwable th2) {
        afErrorLog(str, th2, true, false, true);
    }

    public static void afErrorLog(String str, Throwable th2, boolean z10) {
        afErrorLog(str, th2, true, z10, true);
    }

    public static void afErrorLog(String str, Throwable th2, boolean z10, boolean z11) {
        afErrorLog(str, th2, true, z10, z11);
    }

    @Deprecated
    public static void afErrorLog(Throwable th2) {
        afErrorLogForExcManagerOnly(mpsrvConstants.PYRStatusUnknown, th2);
    }
}

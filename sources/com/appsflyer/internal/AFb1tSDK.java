package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class AFb1tSDK {
    private final PackageManager AFInAppEventParameterName;
    @NotNull
    private final Map<String, Object> AFKeystoreWrapper;
    @NotNull
    private final String values;

    public AFb1tSDK() {
    }

    public AFb1tSDK(AFc1zSDK aFc1zSDK, AFb1gSDK aFb1gSDK) {
        PackageManager packageManager;
        this.AFKeystoreWrapper = new LinkedHashMap();
        Context context = aFc1zSDK.values;
        if (context != null) {
            packageManager = context.getPackageManager();
        } else {
            packageManager = null;
        }
        this.AFInAppEventParameterName = packageManager;
        this.values = aFb1gSDK.values.values.getPackageName();
    }

    public static boolean AFInAppEventParameterName(@Nullable String str) {
        return str == null || str.trim().length() == 0;
    }

    public static boolean AFKeystoreWrapper(@Nullable String str) {
        return str == null || str.length() == 0;
    }

    @NotNull
    public final Map<String, Object> AFKeystoreWrapper() {
        InstallSourceInfo a10;
        String installerPackageName;
        if (this.AFKeystoreWrapper.isEmpty()) {
            try {
                PackageManager packageManager = this.AFInAppEventParameterName;
                if (!(packageManager == null || (installerPackageName = packageManager.getInstallerPackageName(this.values)) == null)) {
                    this.AFKeystoreWrapper.put("installer_package", installerPackageName);
                }
            } catch (Exception e10) {
                AFLogger.afErrorLog("Exception while getting the app's installer package. ", e10);
            }
            if (Build.VERSION.SDK_INT >= 30) {
                Map<String, Object> map = this.AFKeystoreWrapper;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = this.values;
                PackageManager packageManager2 = this.AFInAppEventParameterName;
                if (!(packageManager2 == null || (a10 = packageManager2.getInstallSourceInfo(str)) == null)) {
                    linkedHashMap = new LinkedHashMap();
                    String initiatingPackageName = a10.getInitiatingPackageName();
                    if (initiatingPackageName != null) {
                        linkedHashMap.put("initiating_package", initiatingPackageName);
                    }
                    String installingPackageName = a10.getInstallingPackageName();
                    if (installingPackageName != null) {
                        linkedHashMap.put("installing_package", installingPackageName);
                    }
                    String originatingPackageName = a10.getOriginatingPackageName();
                    if (originatingPackageName != null) {
                        linkedHashMap.put("originating_package", originatingPackageName);
                    }
                }
                map.put("install_source_info", linkedHashMap);
            }
        }
        return this.AFKeystoreWrapper;
    }
}

package com.pokerstars.mpsrv;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import java.io.File;

public class RootDetectionUtils {
    private static final String[] BINARY_NAMES = {"su", "magisk"};
    private static final String[] KNOWN_DANGEROUS_APPS_PACKAGES = {"com.koushikdutta.rommanager", "com.koushikdutta.rommanager.license", "com.dimonvideo.luckypatcher", "com.chelpus.lackypatch", "com.ramdroid.appquarantine", "com.ramdroid.appquarantinepro", "com.android.vending.billing.InAppBillingService.COIN", "com.android.vending.billing.InAppBillingService.LUCK", "com.chelpus.luckypatcher", "com.blackmartalpha", "org.blackmart.market", "com.allinone.free", "com.repodroid.app", "org.creeplays.hack", "com.baseappfull.fwd", "com.zmapp", "com.dv.marketmod.installer", "org.mobilism.android", "com.android.wp.net.log", "com.android.camera.update", "cc.madkite.freedom", "com.solohsu.android.edxp.manager", "org.meowcat.edxposed.manager", "com.xmodgame", "com.cih.game_cih", "com.charles.lpoqasert", "catch_.me_.if_.you_.can_"};
    private static final String[] KNOWN_ROOT_APPS_PACKAGES = {"com.noshufou.android.su", "com.noshufou.android.su.elite", "eu.chainfire.supersu", "com.koushikdutta.superuser", "com.thirdparty.superuser", "com.yellowes.su", "com.topjohnwu.magisk", "com.kingroot.kinguser", "com.kingo.root", "com.smedialink.oneclickroot", "com.zhiqupk.root.global", "com.alephzain.framaroot"};
    private static final String[] KNOWN_ROOT_CLOAKING_PACKAGES = {"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "de.robv.android.xposed.installer", "com.saurik.substrate", "com.zachspong.temprootremovejb", "com.amphoras.hidemyroot", "com.amphoras.hidemyrootadfree", "com.formyhm.hiderootPremium", "com.formyhm.hideroot"};
    private static final String[] SEARCH_PATHS = {"/data/local/", "/data/local/bin/", "/data/local/xbin/", "/sbin/", "/su/bin/", "/system/bin/", "/system/bin/.ext/", "/system/bin/failsafe/", "/system/sd/xbin/", "/system/usr/we-need-root/", "/system/xbin/", "/cache", "/data", "/dev"};

    private static boolean checkForBinaries() {
        for (String checkForBinary : BINARY_NAMES) {
            if (checkForBinary(checkForBinary)) {
                return true;
            }
        }
        return false;
    }

    private static boolean checkForBinary(String str) {
        for (String file : SEARCH_PATHS) {
            if (new File(file, str).exists()) {
                return true;
            }
        }
        return false;
    }

    private static boolean detectPotentiallyDangerousApps(Context context) {
        return isAnyPackageFromListInstalled(context, KNOWN_DANGEROUS_APPS_PACKAGES);
    }

    private static boolean detectRootCloakingApps(Context context) {
        return isAnyPackageFromListInstalled(context, KNOWN_ROOT_CLOAKING_PACKAGES);
    }

    private static boolean detectRootManagementApps(Context context) {
        return isAnyPackageFromListInstalled(context, KNOWN_ROOT_APPS_PACKAGES);
    }

    private static boolean detectTestKeys() {
        String str = Build.TAGS;
        if (str == null || !str.contains("test-keys")) {
            return false;
        }
        return true;
    }

    private static boolean isAnyPackageFromListInstalled(Context context, String[] strArr) {
        PackageManager packageManager = context.getPackageManager();
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            try {
                packageManager.getPackageInfo(strArr[i10], 0);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                i10++;
            }
        }
        return false;
    }

    public static boolean isProbablyRooted(@NonNull Context context) {
        try {
            if (detectRootManagementApps(context) || detectPotentiallyDangerousApps(context) || detectRootCloakingApps(context) || checkForBinaries() || detectTestKeys()) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}

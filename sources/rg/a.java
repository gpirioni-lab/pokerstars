package rg;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import eg.h;
import qg.i;

public class a {
    @NonNull
    private ActivityManager.MemoryInfo g(@NonNull Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    private static Object p(Object obj, String str, Class[] clsArr, Object... objArr) throws Exception {
        return q(obj.getClass(), str, obj, clsArr, objArr);
    }

    private static Object q(Class cls, String str, Object obj, Class[] clsArr, Object... objArr) throws Exception {
        return cls.getMethod(str, clsArr).invoke(obj, objArr);
    }

    private static Object r(String str, String str2, Class[] clsArr, Object... objArr) throws Exception {
        return q(Class.forName(str), str2, (Object) null, clsArr, objArr);
    }

    @Nullable
    public String a(@NonNull Context context) {
        try {
            Object r10 = r("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", new Class[]{Context.class}, context);
            if (((Boolean) p(r10, "isLimitAdTrackingEnabled", (Class[]) null, new Object[0])).booleanValue()) {
                return "";
            }
            return (String) p(r10, "getId", (Class[]) null, new Object[0]);
        } catch (Exception e10) {
            i.b(h.f38327s, "Exception getting the Advertising ID: %s", e10.toString());
            return null;
        }
    }

    public long b() {
        return new StatFs(Environment.getDataDirectory().getPath()).getFreeBytes();
    }

    @Nullable
    public Pair<String, Integer> c(@NonNull Context context) {
        String str = null;
        Intent registerReceiver = context.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return null;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        int intExtra2 = registerReceiver.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
        int intExtra3 = registerReceiver.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1 || intExtra3 == -1) {
            return null;
        }
        if (intExtra != 1) {
            if (intExtra == 2) {
                str = "charging";
            } else if (intExtra != 5) {
                str = "unplugged";
            } else {
                str = OTBannerHeightRatio.FULL;
            }
        }
        return new Pair<>(str, Integer.valueOf((int) (((float) (intExtra2 * 100)) / ((float) intExtra3))));
    }

    @Nullable
    public String d(@NonNull Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return null;
        }
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        if (!networkOperatorName.equals("")) {
            return networkOperatorName;
        }
        return null;
    }

    @NonNull
    public String e() {
        return Build.MODEL;
    }

    @NonNull
    public String f() {
        return Build.MANUFACTURER;
    }

    @Nullable
    public NetworkInfo h(@NonNull Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return null;
            }
            return activeNetworkInfo;
        } catch (SecurityException e10) {
            i.b(h.f38327s, "Security exception getting NetworkInfo: %s", e10.toString());
            return null;
        }
    }

    @Nullable
    public String i(@Nullable NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.getTypeName().equalsIgnoreCase("MOBILE")) {
            return null;
        }
        return networkInfo.getSubtypeName();
    }

    @NonNull
    public String j(@Nullable NetworkInfo networkInfo) {
        if (networkInfo != null) {
            String lowerCase = networkInfo.getTypeName().toLowerCase();
            lowerCase.hashCode();
            if (lowerCase.equals("mobile") || lowerCase.equals("wifi")) {
                return lowerCase;
            }
        }
        return "offline";
    }

    @NonNull
    public String k() {
        return "android";
    }

    @NonNull
    public String l() {
        return Build.VERSION.RELEASE;
    }

    public long m(@NonNull Context context) {
        return g(context).totalMem;
    }

    public long n(@NonNull Context context) {
        return g(context).availMem;
    }

    public long o() {
        return new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes();
    }
}

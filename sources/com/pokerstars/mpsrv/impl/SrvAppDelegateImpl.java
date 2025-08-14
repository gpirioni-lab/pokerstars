package com.pokerstars.mpsrv.impl;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailability;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Display;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.PYRConnectionStatus;
import com.pokerstars.mpsrv.PYRTimeZone;
import com.pokerstars.mpsrv.RootDetectionUtils;
import com.pokerstars.mpsrv.SrvAppDelegate;
import com.pokerstars.mpsrv.VectorDisplay;
import com.pokerstars.mpsrv.api.StringUtils;
import com.pokerstars.mpsrv.impl.Log;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.sumsub.sentry.android.c;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;

public class SrvAppDelegateImpl extends SrvAppDelegate {
    private static final String LOGCAT_FILENAME = "logcat.txt";
    public static final int MILLIS_IN_MINUTE = 60000;
    private static final long STOP_REACTION_DELAY = 500;
    private static final String UNKNOWN = "UNKNOWN";
    private static final String USER_PROFILE_BASE64 = "user_profile_base64";
    protected AppLifecycleTracker appLifecycleTracker;
    @NonNull
    protected SrvApplicationImpl application;
    @Nullable
    private SrvNetworkCallback cellNetworkListener;
    private SharedPreferences defaultSharedPreferences;
    @Nullable
    private Boolean isEmulator = null;
    private boolean isLimitedAdTracking = false;
    @Nullable
    private String machineId;
    @Nullable
    private SrvNetworkCallback wifiNetworkListener;

    protected class AppLifecycleTracker implements Application.ActivityLifecycleCallbacks {
        private Handler handler = new Handler(Looper.getMainLooper());
        private int numResumed = 0;
        private int numStarted = 0;
        private final ArrayList<WeakReference<Window>> windows = new ArrayList<>();

        protected AppLifecycleTracker() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onActivityStopped$0() {
            int i10 = this.numStarted - 1;
            this.numStarted = i10;
            if (i10 == 0) {
                SrvAppDelegateImpl.this.notifyApplicationPause();
            }
        }

        public int getNumStarted() {
            return this.numStarted;
        }

        public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
            this.windows.add(new WeakReference(activity.getWindow()));
        }

        public void onActivityDestroyed(@NonNull Activity activity) {
            Window window = activity.getWindow();
            ArrayList arrayList = new ArrayList();
            Iterator<WeakReference<Window>> it = this.windows.iterator();
            while (it.hasNext()) {
                WeakReference next = it.next();
                Window window2 = (Window) next.get();
                if (window == window2 || window2 == null) {
                    arrayList.add(next);
                }
            }
            this.windows.removeAll(arrayList);
        }

        public void onActivityPaused(@NonNull Activity activity) {
        }

        public void onActivityPrePaused(@NonNull Activity activity) {
            updateNumResumed(-1);
        }

        public void onActivityResumed(@NonNull Activity activity) {
            updateNumResumed(1);
        }

        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        public void onActivityStarted(@NonNull Activity activity) {
            if (this.numStarted == 0) {
                SrvAppDelegateImpl.this.notifyApplicationResume();
            }
            this.numStarted++;
        }

        public void onActivityStopped(@NonNull Activity activity) {
            this.handler.postDelayed(new c(this), 500);
        }

        /* access modifiers changed from: protected */
        public void setWindowSecureMode(@Nullable Window window, boolean z10) {
            if (window != null) {
                if (z10) {
                    window.setFlags(8192, 8192);
                } else {
                    window.clearFlags(8192);
                }
                Logger.log(true, "SRV: setWindowSecureMode " + z10 + " window " + window);
            }
        }

        /* access modifiers changed from: protected */
        public void updateNumResumed(int i10) {
            boolean z10;
            int i11 = this.numResumed + i10;
            this.numResumed = i11;
            if (i11 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Iterator<WeakReference<Window>> it = this.windows.iterator();
            while (it.hasNext()) {
                setWindowSecureMode((Window) it.next().get(), z10);
            }
        }
    }

    public static class CheckAdvertisingIdClientAsyncTask extends SrvAppDelegateAsyncTask<CheckAdvertisingIdClientData> {
        public CheckAdvertisingIdClientAsyncTask(SrvAppDelegateImpl srvAppDelegateImpl) {
            super();
        }

        /* access modifiers changed from: protected */
        public CheckAdvertisingIdClientData doInBackground() {
            CheckAdvertisingIdClientData checkAdvertisingIdClientData = new CheckAdvertisingIdClientData();
            SrvAppDelegateImpl srvAppDelegateImpl = this.srvAppDelegateWeakReference.get();
            if (srvAppDelegateImpl != null && GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(srvAppDelegateImpl.application.getApplicationContext()) == 0) {
                try {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(srvAppDelegateImpl.application.getApplicationContext());
                    checkAdvertisingIdClientData.isLimitedAdTracking = advertisingIdInfo.isLimitAdTrackingEnabled();
                    checkAdvertisingIdClientData.adId = advertisingIdInfo.getId();
                } catch (Throwable th2) {
                    String str = "CheckLimitedAdTrackingEnabledAsyncTask AdvertisingIdClient.isLimitedAdvertisingTracking() failed " + th2.getMessage();
                    srvAppDelegateImpl.reportError(str, th2);
                    if (Configuration.isInternalBuild()) {
                        Logger.log(false, str);
                    }
                }
            }
            return checkAdvertisingIdClientData;
        }

        /* access modifiers changed from: protected */
        public void setResult(CheckAdvertisingIdClientData checkAdvertisingIdClientData, @NonNull SrvAppDelegateImpl srvAppDelegateImpl) {
            srvAppDelegateImpl.setLimitedAdTracking(checkAdvertisingIdClientData.isLimitedAdTracking);
            srvAppDelegateImpl.setMachineId(checkAdvertisingIdClientData.adId);
            if (Configuration.isInternalBuild()) {
                Logger.log(false, "AdvertisingId: isLimitedAdTracking: " + checkAdvertisingIdClientData.isLimitedAdTracking + " ad id:" + checkAdvertisingIdClientData.adId);
            }
        }
    }

    public static class CheckAdvertisingIdClientData {
        public String adId = "";
        public boolean isLimitedAdTracking = false;
    }

    private static class CheckRootedAsyncTask extends SrvAppDelegateAsyncTask<Boolean> {
        private CheckRootedAsyncTask(SrvAppDelegateImpl srvAppDelegateImpl) {
            super();
        }

        /* access modifiers changed from: protected */
        public Boolean doInBackground() {
            SrvAppDelegateImpl srvAppDelegateImpl = this.srvAppDelegateWeakReference.get();
            if (srvAppDelegateImpl != null) {
                return Boolean.valueOf(RootDetectionUtils.isProbablyRooted(srvAppDelegateImpl.application.getApplicationContext()));
            }
            return Boolean.FALSE;
        }

        /* access modifiers changed from: protected */
        public void setResult(Boolean bool, @NonNull SrvAppDelegateImpl srvAppDelegateImpl) {
            srvAppDelegateImpl.setDeviceProbablyRooted(bool != null && bool.booleanValue());
        }
    }

    @SuppressLint({"InlinedApi"})
    public enum NetworkType {
        UNKNOWN(-1, "?"),
        GPRS(1, "2G"),
        EDGE(2, "2G"),
        CDMA(4, "2G"),
        RTT(7, "2G"),
        IDEN(11, "2G"),
        GSM(16, "2G"),
        UMTS(3, "3G"),
        EVDO_0(5, "3G"),
        EVDO_A(6, "3G"),
        HSDPA(8, "3G"),
        HSUPA(9, "3G"),
        HSPA(10, "3G"),
        EVDO_B(12, "3G"),
        EHRPD(14, "3G"),
        HSPAP(15, "3G"),
        SCDMA(17, "3G"),
        LTE(13, "4G"),
        IWLAN(18, "4G"),
        NR(20, "5G");
        
        private static HashMap<Integer, NetworkType> map;
        final String networkCategory;
        final int networkType;

        static {
            map = null;
        }

        private NetworkType(int i10, String str) {
            this.networkType = i10;
            this.networkCategory = str;
        }

        @NonNull
        public static NetworkType getNetworkType(int i10) {
            if (map == null) {
                map = new HashMap<>();
                for (NetworkType networkType2 : values()) {
                    map.put(Integer.valueOf(networkType2.networkType), networkType2);
                }
            }
            NetworkType networkType3 = map.get(Integer.valueOf(i10));
            if (networkType3 == null) {
                return UNKNOWN;
            }
            return networkType3;
        }

        public String toString() {
            return name() + " - " + this.networkCategory;
        }
    }

    private static abstract class SrvAppDelegateAsyncTask<Result> {
        private Result result;
        protected WeakReference<SrvAppDelegateImpl> srvAppDelegateWeakReference;

        private SrvAppDelegateAsyncTask(SrvAppDelegateImpl srvAppDelegateImpl) {
            this.srvAppDelegateWeakReference = new WeakReference<>(srvAppDelegateImpl);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$execute$0() {
            this.result = doInBackground();
        }

        /* access modifiers changed from: protected */
        public abstract Result doInBackground();

        /* access modifiers changed from: package-private */
        public void execute() {
            SrvApplicationImpl.executeAsync(new e(this), new f(this));
        }

        /* access modifiers changed from: protected */
        public Application getApp() {
            SrvAppDelegateImpl srvAppDelegateImpl = this.srvAppDelegateWeakReference.get();
            if (srvAppDelegateImpl != null) {
                return srvAppDelegateImpl.application.getApplicationInstance();
            }
            return null;
        }

        /* access modifiers changed from: protected */
        public void onPostExecute() {
            SrvAppDelegateImpl srvAppDelegateImpl = this.srvAppDelegateWeakReference.get();
            if (srvAppDelegateImpl != null) {
                setResult(this.result, srvAppDelegateImpl);
            }
        }

        /* access modifiers changed from: protected */
        public abstract void setResult(Result result2, @NonNull SrvAppDelegateImpl srvAppDelegateImpl);
    }

    private static class SrvNetworkCallback extends ConnectivityManager.NetworkCallback {
        /* access modifiers changed from: private */
        public boolean isAvailable = false;
        private final String name;

        public SrvNetworkCallback(int i10) {
            if (i10 == 0) {
                this.name = "CELLULAR";
            } else if (i10 == 1) {
                this.name = "WIFI";
            } else if (i10 == 2) {
                this.name = "BLUETOOTH";
            } else if (i10 != 3) {
                this.name = SrvAppDelegateImpl.UNKNOWN;
            } else {
                this.name = "ETHERNET";
            }
        }

        public void onAvailable(@NonNull Network network) {
            this.isAvailable = true;
            Logger.logEvent("SRV", "Network: " + this.name + " is available");
            Logger.logTechSpecsInfo();
        }

        public void onLost(@NonNull Network network) {
            this.isAvailable = false;
            Logger.logEvent("SRV", "Network: " + this.name + " is lost");
            Logger.logTechSpecsInfo();
        }
    }

    public SrvAppDelegateImpl(@NonNull SrvApplicationImpl srvApplicationImpl) {
        this.application = srvApplicationImpl;
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        if (connectivityManager != null) {
            this.wifiNetworkListener = createNetworkListener(connectivityManager, 1);
            this.cellNetworkListener = createNetworkListener(connectivityManager, 0);
        }
        this.defaultSharedPreferences = srvApplicationImpl.getApplicationInstance().getSharedPreferences(srvApplicationImpl.getApplicationInstance().getPackageName() + "_preferences", 0);
        updateLimitAdTrackingEnabled();
        this.appLifecycleTracker = new AppLifecycleTracker();
        srvApplicationImpl.getApplicationInstance().registerActivityLifecycleCallbacks(this.appLifecycleTracker);
    }

    private static Locale buildLocaleFromString(String str) {
        String[] split = str.split("_", -1);
        if (split.length == 1) {
            return new Locale(split[0]);
        }
        if (split.length == 2 || (split.length == 3 && split[2].startsWith(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX))) {
            return new Locale(split[0], split[1]);
        }
        return new Locale(split[0], split[1], split[2]);
    }

    @Nullable
    private SrvNetworkCallback createNetworkListener(ConnectivityManager connectivityManager, int i10) {
        try {
            SrvNetworkCallback srvNetworkCallback = new SrvNetworkCallback(i10);
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(i10).build(), srvNetworkCallback);
            return srvNetworkCallback;
        } catch (Throwable th2) {
            reportError("createNetworkListener failed", th2);
            return null;
        }
    }

    @Nullable
    private PackageInfo getAppPackageInfo() {
        try {
            return getPackageManager().getPackageInfo(getApplicationInfo().packageName, 4096);
        } catch (PackageManager.NameNotFoundException e10) {
            Logger.log(false, "getAppPackageInfo() failed " + e10.getMessage());
            return null;
        }
    }

    private ApplicationInfo getApplicationInfo() {
        return this.application.getApplicationInstance().getApplicationInfo();
    }

    @NonNull
    private static String safeString(String str) {
        return str == null ? "" : str;
    }

    public boolean areVoiceCallsSupported() {
        TelephonyManager telephonyManager = (TelephonyManager) getSystemService("phone");
        if (telephonyManager == null) {
            return false;
        }
        try {
            if (telephonyManager.getPhoneType() == 0 || telephonyManager.getPhoneType() == 3) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean createLogcatFile() {
        try {
            new File(getCachePath() + "Mail" + File.separator).mkdirs();
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(getLogcatFileName()));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("logcat -d").getInputStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    bufferedWriter.append(readLine + "\n");
                } else {
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    return true;
                }
            }
        } catch (Exception e10) {
            Logger.log(true, "Problem creating logcat file " + e10.getMessage());
            return false;
        }
    }

    @NonNull
    public String formatDateTimeWithSecTZ(@NonNull String str) {
        DateFormat dateFormat;
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("America/New_York"));
            Date parse = simpleDateFormat.parse(str);
            String systemLocale = getSystemLocale();
            String localeCode = Configuration.getLocaleCode();
            if (!TextUtils.isEmpty(localeCode)) {
                if (!systemLocale.startsWith(localeCode)) {
                    dateFormat = DateFormat.getDateTimeInstance(2, 0, new Locale(localeCode));
                    return dateFormat.format(parse);
                }
            }
            dateFormat = DateFormat.getDateTimeInstance(2, 0);
            return dateFormat.format(parse);
        } catch (Exception e10) {
            Logger.log(false, "formatDateTimeWithSecTZ() failed " + e10.getMessage());
            return str;
        }
    }

    public long getAppInstallTime() {
        PackageInfo appPackageInfo = getAppPackageInfo();
        if (appPackageInfo != null) {
            return appPackageInfo.firstInstallTime;
        }
        return 0;
    }

    @NonNull
    public String getAppName() {
        CharSequence applicationLabel = getPackageManager().getApplicationLabel(getApplicationInfo());
        if (applicationLabel != null) {
            return applicationLabel.toString();
        }
        return "";
    }

    @NonNull
    public String getAppVersion() {
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(this.application.getApplicationInstance().getPackageName(), 0);
            String str = packageInfo.versionName;
            return str + "." + packageInfo.versionCode;
        } catch (Exception unused) {
            return "";
        }
    }

    public Object getAssetManager() {
        return this.application.getApplicationInstance().getAssets();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0064 A[SYNTHETIC, Splitter:B:19:0x0064] */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getBytesForFile(@androidx.annotation.NonNull java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Could not close file "
            java.io.File r1 = new java.io.File
            r1.<init>(r7)
            boolean r2 = r1.exists()
            r3 = 0
            if (r2 != 0) goto L_0x0023
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Could not find file "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.reportError(r7)
            return r3
        L_0x0023:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ all -> 0x004c }
            r2.<init>(r1)     // Catch:{ all -> 0x004c }
            int r1 = r2.available()     // Catch:{ all -> 0x004a }
            byte[] r1 = new byte[r1]     // Catch:{ all -> 0x004a }
            r2.read(r1)     // Catch:{ all -> 0x004a }
            r2.close()     // Catch:{ IOException -> 0x0035 }
            goto L_0x0048
        L_0x0035:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            r6.reportError(r7, r2)
        L_0x0048:
            r3 = r1
            goto L_0x007b
        L_0x004a:
            r1 = move-exception
            goto L_0x004e
        L_0x004c:
            r1 = move-exception
            r2 = r3
        L_0x004e:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x007c }
            r4.<init>()     // Catch:{ all -> 0x007c }
            java.lang.String r5 = "Fail to read file "
            r4.append(r5)     // Catch:{ all -> 0x007c }
            r4.append(r7)     // Catch:{ all -> 0x007c }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x007c }
            r6.reportError(r4, r1)     // Catch:{ all -> 0x007c }
            if (r2 == 0) goto L_0x007b
            r2.close()     // Catch:{ IOException -> 0x0068 }
            goto L_0x007b
        L_0x0068:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r6.reportError(r7, r1)
        L_0x007b:
            return r3
        L_0x007c:
            r1 = move-exception
            if (r2 == 0) goto L_0x0096
            r2.close()     // Catch:{ IOException -> 0x0083 }
            goto L_0x0096
        L_0x0083:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            r6.reportError(r7, r2)
        L_0x0096:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpsrv.impl.SrvAppDelegateImpl.getBytesForFile(java.lang.String):byte[]");
    }

    @NonNull
    public String getCachePath() {
        return this.application.getApplicationInstance().getCacheDir() + File.separator;
    }

    public PYRConnectionStatus getConnectionStatus() {
        SrvNetworkCallback srvNetworkCallback = this.wifiNetworkListener;
        if (srvNetworkCallback != null && srvNetworkCallback.isAvailable) {
            return PYRConnectionStatus.PYRCS_ReachableViaWiFi;
        }
        SrvNetworkCallback srvNetworkCallback2 = this.cellNetworkListener;
        if (srvNetworkCallback2 == null || !srvNetworkCallback2.isAvailable) {
            return PYRConnectionStatus.PYRCS_Unknown;
        }
        return PYRConnectionStatus.PYRCS_ReachableViaWWAN;
    }

    @NonNull
    public String getCurrentNetworkConnectionType() {
        SrvNetworkCallback srvNetworkCallback = this.wifiNetworkListener;
        if (srvNetworkCallback != null && srvNetworkCallback.isAvailable) {
            return "WiFi";
        }
        SrvNetworkCallback srvNetworkCallback2 = this.cellNetworkListener;
        if (srvNetworkCallback2 == null || !srvNetworkCallback2.isAvailable) {
            return UNKNOWN;
        }
        return mpsrvConstants.PYRConnectionStatusCellular;
    }

    @NonNull
    public String getCurrentNetworkConnectionTypeSubName() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return UNKNOWN;
        }
        return NetworkType.getNetworkType(activeNetworkInfo.getSubtype()).toString();
    }

    /* access modifiers changed from: protected */
    public Point getDefaultDisplaySize() {
        WindowManager windowManager = (WindowManager) getSystemService("window");
        Point point = new Point();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getRealSize(point);
        }
        return point;
    }

    @NonNull
    public String getDeviceBatch() {
        return Build.FINGERPRINT;
    }

    @NonNull
    public String getDeviceModel() {
        return Build.BOARD;
    }

    @NonNull
    public String getDeviceModelName() {
        return getModel();
    }

    public VectorDisplay getDisplays() {
        Point defaultDisplaySize = getDefaultDisplaySize();
        Display display = new Display();
        display.setWidth((long) defaultDisplaySize.x);
        display.setHeight((long) defaultDisplaySize.y);
        display.setColorDepth(32);
        VectorDisplay vectorDisplay = new VectorDisplay();
        vectorDisplay.add(display);
        return vectorDisplay;
    }

    @NonNull
    public String getHttpsProxy() {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (TextUtils.isEmpty(property) || TextUtils.isEmpty(property2)) {
            return "";
        }
        return property + ":" + property2;
    }

    public int getInteger(@Nullable String str, int i10) {
        return this.defaultSharedPreferences.getInt(str, i10);
    }

    @NonNull
    public String getKbdLanguage() {
        try {
            return getLocaleRepresentation(buildLocaleFromString(((InputMethodManager) getSystemService("input_method")).getCurrentInputMethodSubtype().getLocale()));
        } catch (Exception unused) {
            return "";
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String getLocaleRepresentation(@Nullable Locale locale) {
        return locale == null ? "" : locale.getDisplayName(Locale.ENGLISH);
    }

    @NonNull
    public String getLogcatFileName() {
        return getCachePath() + LOGCAT_FILENAME;
    }

    @SuppressLint({"HardwareIds"})
    @NonNull
    public String getMachineId() {
        if (TextUtils.isEmpty(this.machineId)) {
            this.machineId = Settings.Secure.getString(this.application.getApplicationInstance().getContentResolver(), "android_id");
        }
        if (this.machineId == null) {
            this.machineId = "";
        }
        return this.machineId;
    }

    @NonNull
    public String getMake() {
        return Build.MANUFACTURER;
    }

    @NonNull
    public String getModel() {
        return Build.MODEL + " (" + Build.PRODUCT + ")";
    }

    @NonNull
    public String getNetworkCarrierName() {
        TelephonyManager telephonyManager = (TelephonyManager) getSystemService("phone");
        if (telephonyManager == null) {
            return UNKNOWN;
        }
        try {
            if (telephonyManager.getSimState() == 5) {
                return telephonyManager.getSimOperatorName();
            }
            return UNKNOWN;
        } catch (Exception unused) {
            return UNKNOWN;
        }
    }

    public long getOSInstallTime() {
        return Build.TIME;
    }

    @NonNull
    public String getOSLanguage() {
        return getLocaleRepresentation(Locale.getDefault());
    }

    @NonNull
    public String getOSVersion() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    @NonNull
    public String getOsBrand() {
        return Build.BRAND;
    }

    /* access modifiers changed from: protected */
    public PackageManager getPackageManager() {
        return this.application.getApplicationInstance().getPackageManager();
    }

    public long getPhysicalMemory() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        return memoryInfo.totalMem;
    }

    public double getScreenSize() {
        Point defaultDisplaySize = getDefaultDisplaySize();
        DisplayMetrics displayMetrics = this.application.getApplicationInstance().getResources().getDisplayMetrics();
        double d10 = (double) (((float) defaultDisplaySize.x) / displayMetrics.xdpi);
        double d11 = (double) (((float) defaultDisplaySize.y) / displayMetrics.ydpi);
        return ((double) ((int) (Math.sqrt((d10 * d10) + (d11 * d11)) * 10.0d))) / 10.0d;
    }

    @NonNull
    public String getString(@Nullable String str) {
        return safeString(this.defaultSharedPreferences.getString(str, ""));
    }

    @NonNull
    public String getSystemLocale() {
        String language = Locale.getDefault().getLanguage();
        String country = Locale.getDefault().getCountry();
        if (language.indexOf(45) != -1 || country == null || country.length() != 2) {
            return language;
        }
        return language + "-" + country.toUpperCase(Locale.getDefault());
    }

    /* access modifiers changed from: protected */
    public Object getSystemService(String str) {
        return this.application.getApplicationInstance().getSystemService(str);
    }

    public int getTimeOffsetMinutes() {
        return Calendar.getInstance().getTimeZone().getRawOffset() / MILLIS_IN_MINUTE;
    }

    @NonNull
    public PYRTimeZone getTimeZoneFromSystem() {
        TimeZone timeZone = TimeZone.getDefault();
        return Configuration.getTimeZoneFromSystemTimeZone((long) timeZone.getRawOffset(), (long) timeZone.getOffset(System.currentTimeMillis()), timeZone.useDaylightTime(), timeZone.getDisplayName(Locale.US));
    }

    @NonNull
    public String getTimeZoneFullName() {
        return TimeZone.getDefault().getDisplayName(Locale.US);
    }

    @NonNull
    public String getTimeZoneString() {
        return Calendar.getInstance().getTimeZone().getDisplayName(false, 0);
    }

    public boolean isApplicationResumed() {
        return this.appLifecycleTracker.getNumStarted() > 0;
    }

    public boolean isEmulator() {
        boolean z10;
        if (this.isEmulator == null) {
            String str = Build.FINGERPRINT;
            if (!str.startsWith("generic") && !str.contains(c.f32749k)) {
                String str2 = Build.MODEL;
                if (!str2.contains("google_sdk") && !StringUtils.safeToLowerCase(str2).contains("droid4x") && !str2.contains("Emulator") && !str2.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion")) {
                    String str3 = Build.HARDWARE;
                    if (!str3.equals("goldfish") && !str3.equals("vbox86")) {
                        String str4 = Build.PRODUCT;
                        if (!str4.equals("sdk") && !str4.equals("google_sdk") && !str4.equals("sdk_x86") && !str4.equals("vbox86p") && !StringUtils.safeToLowerCase(Build.BOARD).contains("nox") && !StringUtils.safeToLowerCase(Build.BOOTLOADER).contains("nox") && !StringUtils.safeToLowerCase(str3).contains("nox") && !StringUtils.safeToLowerCase(str4).contains("nox") && (!Build.BRAND.startsWith("generic") || !Build.DEVICE.startsWith("generic"))) {
                            z10 = false;
                            this.isEmulator = Boolean.valueOf(z10);
                        }
                    }
                }
            }
            z10 = true;
            this.isEmulator = Boolean.valueOf(z10);
        }
        return this.isEmulator.booleanValue();
    }

    public boolean isLimitedAdvertisingTracking() {
        return this.isLimitedAdTracking;
    }

    public boolean isTabletDevice() {
        return (this.application.getApplicationInstance().getResources().getConfiguration().screenLayout & 15) >= 4;
    }

    @NonNull
    public String loadProfile() {
        return safeString(this.defaultSharedPreferences.getString(USER_PROFILE_BASE64, (String) null));
    }

    public void logEvent(@NonNull String str, @NonNull String str2) {
        if (!TextUtils.isEmpty(str)) {
            str2 = str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str2;
        }
        if (!TextUtils.isEmpty(str2)) {
            Logger.log(false, str2);
        }
    }

    public void logFormattedInfo(@NonNull String str, @NonNull String str2) {
        Log.log(Log.Level.INFO, "SRV", "%s %s", str, str2);
    }

    public void performDeviceModdedCheck() {
        new CheckRootedAsyncTask().execute();
    }

    public void postInvoke() {
        this.application.post(new b(this));
    }

    public void remove(@Nullable String str) {
        this.defaultSharedPreferences.edit().remove(str).apply();
    }

    public void reportError(@NonNull String str) {
        reportError(str, (Throwable) null);
    }

    public void saveProfile(@NonNull String str) {
        this.defaultSharedPreferences.edit().putString(USER_PROFILE_BASE64, str).apply();
    }

    public void setInteger(@Nullable String str, int i10) {
        this.defaultSharedPreferences.edit().putInt(str, i10).apply();
    }

    public void setLimitedAdTracking(boolean z10) {
        this.isLimitedAdTracking = z10;
    }

    public void setMachineId(@Nullable String str) {
        if (str != null) {
            this.machineId = str;
        }
    }

    public void setString(@Nullable String str, @Nullable String str2) {
        this.defaultSharedPreferences.edit().putString(str, str2).apply();
    }

    /* access modifiers changed from: protected */
    public void updateLimitAdTrackingEnabled() {
        new CheckAdvertisingIdClientAsyncTask(this).execute();
    }

    public void reportError(@NonNull String str, @Nullable Throwable th2) {
        if (!TextUtils.isEmpty(str)) {
            if (th2 == null) {
                th2 = new Throwable(str);
            }
            this.application.onReportError(str, th2);
        }
    }
}

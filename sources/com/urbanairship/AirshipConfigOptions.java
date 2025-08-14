package com.urbanairship;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.push.PushProvider;
import com.urbanairship.util.PropertiesConfigParser;
import com.urbanairship.util.UAStringUtil;
import com.urbanairship.util.XmlConfigParser;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Properties;
import java.util.regex.Pattern;

public class AirshipConfigOptions {
    @NonNull
    public static final String ADM_TRANSPORT = "ADM";
    @NonNull
    public static final String FCM_TRANSPORT = "FCM";
    @NonNull
    public static final String FEATURE_ALL = "all";
    @NonNull
    public static final String FEATURE_ANALYTICS = "analytics";
    @NonNull
    public static final String FEATURE_CONTACTS = "contacts";
    @NonNull
    public static final String FEATURE_IN_APP_AUTOMATION = "in_app_automation";
    @NonNull
    public static final String FEATURE_MESSAGE_CENTER = "message_center";
    @NonNull
    public static final String FEATURE_NONE = "none";
    @NonNull
    public static final String FEATURE_PUSH = "push";
    @NonNull
    public static final String FEATURE_TAGS_AND_ATTRIBUTES = "tags_and_attributes";
    @NonNull
    public static final String HMS_TRANSPORT = "HMS";
    @NonNull
    public static final String SITE_EU = "EU";
    @NonNull
    public static final String SITE_US = "US";

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f36182c = Pattern.compile("^[a-zA-Z0-9\\-_]{22}$");

    /* renamed from: a  reason: collision with root package name */
    final boolean f36183a;
    @NonNull
    public final List<String> allowedTransports;
    public final boolean analyticsEnabled;
    @NonNull
    public final String analyticsUrl;
    @NonNull
    public final String appKey;
    @NonNull
    public final String appSecret;
    @Nullable
    public final Uri appStoreUri;
    public final boolean autoLaunchApplication;
    public final boolean autoPauseInAppAutomationOnLaunch;

    /* renamed from: b  reason: collision with root package name */
    final boolean f36184b;
    public final long backgroundReportingIntervalMS;
    public final boolean channelCaptureEnabled;
    public final boolean channelCreationDelayEnabled;
    @Nullable
    public final PushProvider customPushProvider;
    @Deprecated
    public final boolean dataCollectionOptInEnabled;
    @NonNull
    public final String deviceUrl;
    public final int enabledFeatures;
    public final boolean extendedBroadcastsEnabled;
    @Nullable
    public final String fcmFirebaseAppName;
    public final boolean inProduction;
    @Nullable
    public final String initialConfigUrl;
    public final boolean isPromptForPermissionOnUserNotificationsEnabled;
    public final int logLevel;
    public final int notificationAccentColor;
    @Nullable
    public final String notificationChannel;
    public final int notificationIcon;
    public final int notificationLargeIcon;
    @NonNull
    public final String remoteDataUrl;
    public final boolean requireInitialRemoteConfigEnabled;
    @NonNull
    public final List<String> urlAllowList;
    @NonNull
    public final List<String> urlAllowListScopeJavaScriptInterface;
    @NonNull
    public final List<String> urlAllowListScopeOpenUrl;
    @NonNull
    public final String walletUrl;

    public static class ConfigException extends Exception {
        public ConfigException(@NonNull String str, @Nullable Throwable th2) {
            super(str, th2);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Site {
    }

    private static <T> List<T> b(@Nullable List<T> list) {
        if (list == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(list);
    }

    private static int c(Integer... numArr) {
        for (Integer num : numArr) {
            if (num != null) {
                return num.intValue();
            }
        }
        return 0;
    }

    @NonNull
    private static String d(@NonNull String... strArr) {
        for (String str : strArr) {
            if (!UAStringUtil.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    /* access modifiers changed from: private */
    @NonNull
    public static String e(String str) {
        if (SITE_EU.equalsIgnoreCase(str)) {
            return SITE_EU;
        }
        if (SITE_US.equalsIgnoreCase(str)) {
            return SITE_US;
        }
        throw new IllegalArgumentException("Invalid site: " + str);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    public void validate() {
        String str;
        if (this.inProduction) {
            str = "production";
        } else {
            str = "development";
        }
        Pattern pattern = f36182c;
        if (!pattern.matcher(this.appKey).matches()) {
            throw new IllegalArgumentException("AirshipConfigOptions: " + this.appKey + " is not a valid " + str + " app key");
        } else if (pattern.matcher(this.appSecret).matches()) {
            long j10 = this.backgroundReportingIntervalMS;
            if (j10 < 60000) {
                UALog.w("AirshipConfigOptions - The backgroundReportingIntervalMS %s may decrease battery life.", Long.valueOf(j10));
            } else if (j10 > 86400000) {
                UALog.w("AirshipConfigOptions - The backgroundReportingIntervalMS %s may provide less detailed analytic reports.", Long.valueOf(j10));
            }
        } else {
            throw new IllegalArgumentException("AirshipConfigOptions: " + this.appSecret + " is not a valid " + str + " app secret");
        }
    }

    public static final class Builder {
        /* access modifiers changed from: private */
        public int A = 0;
        /* access modifiers changed from: private */
        public String B;
        /* access modifiers changed from: private */
        public String C;
        /* access modifiers changed from: private */
        public PushProvider D;
        /* access modifiers changed from: private */
        public Uri E;
        /* access modifiers changed from: private */
        public boolean F;
        /* access modifiers changed from: private */
        public boolean G;
        /* access modifiers changed from: private */
        public String H = AirshipConfigOptions.SITE_US;
        /* access modifiers changed from: private */
        public boolean I = true;
        /* access modifiers changed from: private */
        public String J;
        /* access modifiers changed from: private */
        public String K;
        /* access modifiers changed from: private */
        public boolean L = true;
        /* access modifiers changed from: private */
        public boolean M = false;
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f36185a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f36186b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public String f36187c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public String f36188d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public String f36189e;
        public int enabledFeatures = 119;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public String f36190f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public String f36191g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public String f36192h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public String f36193i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public List<String> f36194j = new ArrayList(Arrays.asList(new String[]{AirshipConfigOptions.ADM_TRANSPORT, "FCM", AirshipConfigOptions.HMS_TRANSPORT}));
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public List<String> f36195k = null;
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public List<String> f36196l = null;
        /* access modifiers changed from: private */

        /* renamed from: m  reason: collision with root package name */
        public List<String> f36197m = null;
        /* access modifiers changed from: private */

        /* renamed from: n  reason: collision with root package name */
        public boolean f36198n = false;
        /* access modifiers changed from: private */

        /* renamed from: o  reason: collision with root package name */
        public boolean f36199o = false;
        /* access modifiers changed from: private */

        /* renamed from: p  reason: collision with root package name */
        public Boolean f36200p = null;
        /* access modifiers changed from: private */

        /* renamed from: q  reason: collision with root package name */
        public boolean f36201q = true;
        /* access modifiers changed from: private */

        /* renamed from: r  reason: collision with root package name */
        public long f36202r = 86400000;
        /* access modifiers changed from: private */

        /* renamed from: s  reason: collision with root package name */
        public Integer f36203s;
        /* access modifiers changed from: private */

        /* renamed from: t  reason: collision with root package name */
        public Integer f36204t;
        /* access modifiers changed from: private */

        /* renamed from: u  reason: collision with root package name */
        public Integer f36205u;
        /* access modifiers changed from: private */

        /* renamed from: v  reason: collision with root package name */
        public boolean f36206v = true;
        /* access modifiers changed from: private */

        /* renamed from: w  reason: collision with root package name */
        public boolean f36207w = false;
        /* access modifiers changed from: private */

        /* renamed from: x  reason: collision with root package name */
        public boolean f36208x = true;
        /* access modifiers changed from: private */

        /* renamed from: y  reason: collision with root package name */
        public int f36209y;
        /* access modifiers changed from: private */

        /* renamed from: z  reason: collision with root package name */
        public int f36210z;

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void N(android.content.Context r9, com.urbanairship.util.ConfigParser r10) {
            /*
                r8 = this;
                r0 = 0
                r1 = 0
            L_0x0002:
                int r2 = r10.getCount()
                if (r1 >= r2) goto L_0x0450
                r2 = 1
                java.lang.String r3 = r10.getName(r1)     // Catch:{ Exception -> 0x043e }
                if (r3 != 0) goto L_0x0011
                goto L_0x044c
            L_0x0011:
                int r4 = r3.hashCode()     // Catch:{ Exception -> 0x043e }
                r5 = 3
                r6 = 6
                r7 = -1
                switch(r4) {
                    case -2131444128: goto L_0x0235;
                    case -1829910004: goto L_0x022a;
                    case -1776171144: goto L_0x0220;
                    case -1720015653: goto L_0x0215;
                    case -1666958035: goto L_0x020a;
                    case -1653850041: goto L_0x01ff;
                    case -1597596356: goto L_0x01f4;
                    case -1565695247: goto L_0x01e9;
                    case -1565320553: goto L_0x01df;
                    case -1554123216: goto L_0x01d3;
                    case -1411093378: goto L_0x01c8;
                    case -1387253559: goto L_0x01bc;
                    case -1285301710: goto L_0x01b0;
                    case -1266098791: goto L_0x01a5;
                    case -1249058386: goto L_0x0199;
                    case -1106202922: goto L_0x018d;
                    case -1049518103: goto L_0x0181;
                    case -874660855: goto L_0x0175;
                    case -516160866: goto L_0x0169;
                    case -398391045: goto L_0x015d;
                    case -361592578: goto L_0x0151;
                    case -318159706: goto L_0x0145;
                    case -187695495: goto L_0x0139;
                    case -116200981: goto L_0x012d;
                    case -93122203: goto L_0x0121;
                    case 3530567: goto L_0x0115;
                    case 24145854: goto L_0x0109;
                    case 25200441: goto L_0x00fe;
                    case 233293225: goto L_0x00f2;
                    case 282201398: goto L_0x00e7;
                    case 476084841: goto L_0x00db;
                    case 770975322: goto L_0x00cf;
                    case 988154272: goto L_0x00c3;
                    case 1065256263: goto L_0x00b7;
                    case 1098683047: goto L_0x00ac;
                    case 1465076406: goto L_0x00a0;
                    case 1485559857: goto L_0x0095;
                    case 1505552078: goto L_0x0089;
                    case 1579823829: goto L_0x007d;
                    case 1611189252: goto L_0x0071;
                    case 1779744152: goto L_0x0065;
                    case 1790788391: goto L_0x0059;
                    case 1855914712: goto L_0x004d;
                    case 1958618687: goto L_0x0041;
                    case 1958619711: goto L_0x0035;
                    case 1995731616: goto L_0x0029;
                    case 2016746238: goto L_0x001d;
                    default: goto L_0x001b;
                }     // Catch:{ Exception -> 0x043e }
            L_0x001b:
                goto L_0x0240
            L_0x001d:
                java.lang.String r4 = "autoPauseInAppAutomationOnLaunch"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 45
                goto L_0x0241
            L_0x0029:
                java.lang.String r4 = "logLevel"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 24
                goto L_0x0241
            L_0x0035:
                java.lang.String r4 = "remoteDataUrl"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 11
                goto L_0x0241
            L_0x0041:
                java.lang.String r4 = "remoteDataURL"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 10
                goto L_0x0241
            L_0x004d:
                java.lang.String r4 = "urlAllowList"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 16
                goto L_0x0241
            L_0x0059:
                java.lang.String r4 = "productionFcmSenderId"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 35
                goto L_0x0241
            L_0x0065:
                java.lang.String r4 = "notificationChannel"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 32
                goto L_0x0241
            L_0x0071:
                java.lang.String r4 = "notificationIcon"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 28
                goto L_0x0241
            L_0x007d:
                java.lang.String r4 = "fcmFirebaseAppName"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 36
                goto L_0x0241
            L_0x0089:
                java.lang.String r4 = "notificationAccentColor"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 30
                goto L_0x0241
            L_0x0095:
                java.lang.String r4 = "appSecret"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 1
                goto L_0x0241
            L_0x00a0:
                java.lang.String r4 = "walletUrl"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 31
                goto L_0x0241
            L_0x00ac:
                java.lang.String r4 = "hostURL"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 6
                goto L_0x0241
            L_0x00b7:
                java.lang.String r4 = "enableUrlWhitelisting"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 37
                goto L_0x0241
            L_0x00c3:
                java.lang.String r4 = "fcmSenderId"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 33
                goto L_0x0241
            L_0x00cf:
                java.lang.String r4 = "requireInitialRemoteConfigEnabled"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 43
                goto L_0x0241
            L_0x00db:
                java.lang.String r4 = "analyticsServer"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 8
                goto L_0x0241
            L_0x00e7:
                java.lang.String r4 = "developmentAppSecret"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 5
                goto L_0x0241
            L_0x00f2:
                java.lang.String r4 = "notificationLargeIcon"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 29
                goto L_0x0241
            L_0x00fe:
                java.lang.String r4 = "deviceUrl"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 7
                goto L_0x0241
            L_0x0109:
                java.lang.String r4 = "inProduction"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 19
                goto L_0x0241
            L_0x0115:
                java.lang.String r4 = "site"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 40
                goto L_0x0241
            L_0x0121:
                java.lang.String r4 = "developmentFcmSenderId"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 34
                goto L_0x0241
            L_0x012d:
                java.lang.String r4 = "backgroundReportingIntervalMS"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 21
                goto L_0x0241
            L_0x0139:
                java.lang.String r4 = "productionLogLevel"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 23
                goto L_0x0241
            L_0x0145:
                java.lang.String r4 = "gcmSender"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 13
                goto L_0x0241
            L_0x0151:
                java.lang.String r4 = "channelCaptureEnabled"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 27
                goto L_0x0241
            L_0x015d:
                java.lang.String r4 = "developmentLogLevel"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 22
                goto L_0x0241
            L_0x0169:
                java.lang.String r4 = "enabledFeatures"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 46
                goto L_0x0241
            L_0x0175:
                java.lang.String r4 = "analyticsUrl"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 9
                goto L_0x0241
            L_0x0181:
                java.lang.String r4 = "initialConfigUrl"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 12
                goto L_0x0241
            L_0x018d:
                java.lang.String r4 = "extendedBroadcastsEnabled"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 42
                goto L_0x0241
            L_0x0199:
                java.lang.String r4 = "autoLaunchApplication"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 25
                goto L_0x0241
            L_0x01a5:
                java.lang.String r4 = "developmentAppKey"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 4
                goto L_0x0241
            L_0x01b0:
                java.lang.String r4 = "allowedTransports"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 14
                goto L_0x0241
            L_0x01bc:
                java.lang.String r4 = "urlAllowListScopeOpenUrl"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 18
                goto L_0x0241
            L_0x01c8:
                java.lang.String r4 = "appKey"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 0
                goto L_0x0241
            L_0x01d3:
                java.lang.String r4 = "urlAllowListScopeJavaScriptInterface"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 17
                goto L_0x0241
            L_0x01df:
                java.lang.String r4 = "productionAppKey"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 2
                goto L_0x0241
            L_0x01e9:
                java.lang.String r4 = "dataCollectionOptInEnabled"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 41
                goto L_0x0241
            L_0x01f4:
                java.lang.String r4 = "customPushProvider"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 38
                goto L_0x0241
            L_0x01ff:
                java.lang.String r4 = "whitelist"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 15
                goto L_0x0241
            L_0x020a:
                java.lang.String r4 = "isPromptForPermissionOnUserNotificationsEnabled"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 44
                goto L_0x0241
            L_0x0215:
                java.lang.String r4 = "analyticsEnabled"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 20
                goto L_0x0241
            L_0x0220:
                java.lang.String r4 = "productionAppSecret"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 3
                goto L_0x0241
            L_0x022a:
                java.lang.String r4 = "appStoreUri"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 39
                goto L_0x0241
            L_0x0235:
                java.lang.String r4 = "channelCreationDelayEnabled"
                boolean r4 = r3.equals(r4)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x0240
                r4 = 26
                goto L_0x0241
            L_0x0240:
                r4 = -1
            L_0x0241:
                switch(r4) {
                    case 0: goto L_0x0436;
                    case 1: goto L_0x042e;
                    case 2: goto L_0x0426;
                    case 3: goto L_0x041e;
                    case 4: goto L_0x0416;
                    case 5: goto L_0x040e;
                    case 6: goto L_0x0404;
                    case 7: goto L_0x0404;
                    case 8: goto L_0x03fa;
                    case 9: goto L_0x03fa;
                    case 10: goto L_0x03f0;
                    case 11: goto L_0x03f0;
                    case 12: goto L_0x03e7;
                    case 13: goto L_0x03df;
                    case 14: goto L_0x03d6;
                    case 15: goto L_0x03c6;
                    case 16: goto L_0x03bd;
                    case 17: goto L_0x03b4;
                    case 18: goto L_0x03ab;
                    case 19: goto L_0x0395;
                    case 20: goto L_0x038a;
                    case 21: goto L_0x037f;
                    case 22: goto L_0x0372;
                    case 23: goto L_0x0365;
                    case 24: goto L_0x0358;
                    case 25: goto L_0x034d;
                    case 26: goto L_0x0342;
                    case 27: goto L_0x0337;
                    case 28: goto L_0x032e;
                    case 29: goto L_0x0325;
                    case 30: goto L_0x031a;
                    case 31: goto L_0x030f;
                    case 32: goto L_0x0306;
                    case 33: goto L_0x02fd;
                    case 34: goto L_0x02fd;
                    case 35: goto L_0x02fd;
                    case 36: goto L_0x02f4;
                    case 37: goto L_0x02eb;
                    case 38: goto L_0x02cd;
                    case 39: goto L_0x02c0;
                    case 40: goto L_0x02b3;
                    case 41: goto L_0x02aa;
                    case 42: goto L_0x02a1;
                    case 43: goto L_0x0298;
                    case 44: goto L_0x028f;
                    case 45: goto L_0x0286;
                    case 46: goto L_0x0246;
                    default: goto L_0x0244;
                }
            L_0x0244:
                goto L_0x044c
            L_0x0246:
                int r4 = r10.getInt(r3, r7)     // Catch:{ Exception -> 0x024b }
                goto L_0x024d
            L_0x024b:
                r4 = -1
            L_0x024d:
                if (r4 == r7) goto L_0x0258
                int[] r3 = new int[r2]     // Catch:{ Exception -> 0x043e }
                r3[r0] = r4     // Catch:{ Exception -> 0x043e }
                r8.setEnabledFeatures(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0258:
                java.lang.String[] r4 = r10.getStringArray(r3)     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x026b
                int r3 = r8.O(r4)     // Catch:{ Exception -> 0x043e }
                int[] r4 = new int[r2]     // Catch:{ Exception -> 0x043e }
                r4[r0] = r3     // Catch:{ Exception -> 0x043e }
                r8.setEnabledFeatures(r4)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x026b:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x043e }
                java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x043e }
                r5.<init>()     // Catch:{ Exception -> 0x043e }
                java.lang.String r6 = "Unable to parse enableFeatures: "
                r5.append(r6)     // Catch:{ Exception -> 0x043e }
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                r5.append(r3)     // Catch:{ Exception -> 0x043e }
                java.lang.String r3 = r5.toString()     // Catch:{ Exception -> 0x043e }
                r4.<init>(r3)     // Catch:{ Exception -> 0x043e }
                throw r4     // Catch:{ Exception -> 0x043e }
            L_0x0286:
                boolean r3 = r10.getBoolean(r3, r0)     // Catch:{ Exception -> 0x043e }
                r8.setAutoPauseInAppAutomationOnLaunch(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x028f:
                boolean r3 = r10.getBoolean(r3, r2)     // Catch:{ Exception -> 0x043e }
                r8.setIsPromptForPermissionOnUserNotificationsEnabled(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0298:
                boolean r3 = r10.getBoolean(r3, r0)     // Catch:{ Exception -> 0x043e }
                r8.setRequireInitialRemoteConfigEnabled(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x02a1:
                boolean r3 = r10.getBoolean(r3, r0)     // Catch:{ Exception -> 0x043e }
                r8.setExtendedBroadcastsEnabled(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x02aa:
                boolean r3 = r10.getBoolean(r3, r0)     // Catch:{ Exception -> 0x043e }
                r8.setDataCollectionOptInEnabled(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x02b3:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                java.lang.String r3 = com.urbanairship.AirshipConfigOptions.e(r3)     // Catch:{ Exception -> 0x043e }
                r8.setSite(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x02c0:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch:{ Exception -> 0x043e }
                r8.setAppStoreUri(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x02cd:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                java.lang.String r4 = "Missing custom push provider class name"
                com.urbanairship.util.Checks.checkNotNull(r3, r4)     // Catch:{ Exception -> 0x043e }
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ Exception -> 0x043e }
                java.lang.Class<com.urbanairship.push.PushProvider> r4 = com.urbanairship.push.PushProvider.class
                java.lang.Class r3 = r3.asSubclass(r4)     // Catch:{ Exception -> 0x043e }
                java.lang.Object r3 = r3.newInstance()     // Catch:{ Exception -> 0x043e }
                com.urbanairship.push.PushProvider r3 = (com.urbanairship.push.PushProvider) r3     // Catch:{ Exception -> 0x043e }
                r8.setCustomPushProvider(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x02eb:
                java.lang.String r3 = "Parameter enableUrlWhitelisting has been removed. See urlAllowListScopeJavaScriptBridge and urlAllowListScopeOpen instead."
                java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch:{ Exception -> 0x043e }
                com.urbanairship.UALog.e((java.lang.String) r3, (java.lang.Object[]) r4)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x02f4:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                r8.setFcmFirebaseAppName(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x02fd:
                java.lang.String r3 = "Support for Sender ID override has been removed. Configure a FirebaseApp and use fcmFirebaseAppName instead."
                java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch:{ Exception -> 0x043e }
                com.urbanairship.UALog.e((java.lang.String) r3, (java.lang.Object[]) r4)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0306:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                r8.setNotificationChannel(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x030f:
                java.lang.String r4 = r8.B     // Catch:{ Exception -> 0x043e }
                java.lang.String r3 = r10.getString(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setWalletUrl(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x031a:
                int r4 = r8.A     // Catch:{ Exception -> 0x043e }
                int r3 = r10.getColor(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setNotificationAccentColor(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0325:
                int r3 = r10.getDrawableResourceId(r3)     // Catch:{ Exception -> 0x043e }
                r8.setNotificationLargeIcon(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x032e:
                int r3 = r10.getDrawableResourceId(r3)     // Catch:{ Exception -> 0x043e }
                r8.setNotificationIcon(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0337:
                boolean r4 = r8.f36208x     // Catch:{ Exception -> 0x043e }
                boolean r3 = r10.getBoolean(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setChannelCaptureEnabled(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0342:
                boolean r4 = r8.f36207w     // Catch:{ Exception -> 0x043e }
                boolean r3 = r10.getBoolean(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setChannelCreationDelayEnabled(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x034d:
                boolean r4 = r8.f36206v     // Catch:{ Exception -> 0x043e }
                boolean r3 = r10.getBoolean(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setAutoLaunchApplication(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0358:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                int r3 = com.urbanairship.UALog.parseLogLevel(r3, r6)     // Catch:{ Exception -> 0x043e }
                r8.setLogLevel(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0365:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                int r3 = com.urbanairship.UALog.parseLogLevel(r3, r6)     // Catch:{ Exception -> 0x043e }
                r8.setProductionLogLevel(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0372:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                int r3 = com.urbanairship.UALog.parseLogLevel(r3, r5)     // Catch:{ Exception -> 0x043e }
                r8.setDevelopmentLogLevel(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x037f:
                long r4 = r8.f36202r     // Catch:{ Exception -> 0x043e }
                long r3 = r10.getLong(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setBackgroundReportingIntervalMS(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x038a:
                boolean r4 = r8.f36201q     // Catch:{ Exception -> 0x043e }
                boolean r3 = r10.getBoolean(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setAnalyticsEnabled(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0395:
                java.lang.Boolean r4 = r8.f36200p     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x03a1
                boolean r4 = r4.booleanValue()     // Catch:{ Exception -> 0x043e }
                if (r4 == 0) goto L_0x03a1
                r4 = 1
                goto L_0x03a2
            L_0x03a1:
                r4 = 0
            L_0x03a2:
                boolean r3 = r10.getBoolean(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setInProduction(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x03ab:
                java.lang.String[] r3 = r10.getStringArray(r3)     // Catch:{ Exception -> 0x043e }
                r8.setUrlAllowListScopeOpenUrl(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x03b4:
                java.lang.String[] r3 = r10.getStringArray(r3)     // Catch:{ Exception -> 0x043e }
                r8.setUrlAllowListScopeJavaScriptInterface(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x03bd:
                java.lang.String[] r3 = r10.getStringArray(r3)     // Catch:{ Exception -> 0x043e }
                r8.setUrlAllowList(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x03c6:
                java.lang.String r4 = "Parameter whitelist is deprecated and will be removed in a future version of the SDK. Use urlAllowList instead."
                java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch:{ Exception -> 0x043e }
                com.urbanairship.UALog.e((java.lang.String) r4, (java.lang.Object[]) r5)     // Catch:{ Exception -> 0x043e }
                java.lang.String[] r3 = r10.getStringArray(r3)     // Catch:{ Exception -> 0x043e }
                r8.setUrlAllowList(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x03d6:
                java.lang.String[] r3 = r10.getStringArray(r3)     // Catch:{ Exception -> 0x043e }
                r8.setAllowedTransports(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x03df:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x043e }
                java.lang.String r4 = "gcmSender no longer supported. Please use fcmSender or remove it to allow the Airship SDK to pull from the google-services.json."
                r3.<init>(r4)     // Catch:{ Exception -> 0x043e }
                throw r3     // Catch:{ Exception -> 0x043e }
            L_0x03e7:
                r4 = 0
                java.lang.String r3 = r10.getString(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setInitialConfigUrl(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x03f0:
                java.lang.String r4 = r8.f36193i     // Catch:{ Exception -> 0x043e }
                java.lang.String r3 = r10.getString(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setRemoteDataUrl(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x03fa:
                java.lang.String r4 = r8.f36192h     // Catch:{ Exception -> 0x043e }
                java.lang.String r3 = r10.getString(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setAnalyticsUrl(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0404:
                java.lang.String r4 = r8.f36191g     // Catch:{ Exception -> 0x043e }
                java.lang.String r3 = r10.getString(r3, r4)     // Catch:{ Exception -> 0x043e }
                r8.setDeviceUrl(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x040e:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                r8.setDevelopmentAppSecret(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0416:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                r8.setDevelopmentAppKey(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x041e:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                r8.setProductionAppSecret(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0426:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                r8.setProductionAppKey(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x042e:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                r8.setAppSecret(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x0436:
                java.lang.String r3 = r10.getString(r3)     // Catch:{ Exception -> 0x043e }
                r8.setAppKey(r3)     // Catch:{ Exception -> 0x043e }
                goto L_0x044c
            L_0x043e:
                r3 = move-exception
                java.lang.Object[] r2 = new java.lang.Object[r2]
                java.lang.String r4 = r10.getName(r1)
                r2[r0] = r4
                java.lang.String r4 = "Unable to set config field '%s' due to invalid configuration value."
                com.urbanairship.UALog.e(r3, r4, r2)
            L_0x044c:
                int r1 = r1 + 1
                goto L_0x0002
            L_0x0450:
                java.lang.Boolean r10 = r8.f36200p
                if (r10 != 0) goto L_0x0457
                r8.detectProvisioningMode(r9)
            L_0x0457:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.AirshipConfigOptions.Builder.N(android.content.Context, com.urbanairship.util.ConfigParser):void");
        }

        private int O(@NonNull String[] strArr) {
            int i10 = 0;
            for (String str : strArr) {
                if (str != null && !str.isEmpty()) {
                    char c10 = 65535;
                    switch (str.hashCode()) {
                        case -1693017210:
                            if (str.equals(AirshipConfigOptions.FEATURE_ANALYTICS)) {
                                c10 = 0;
                                break;
                            }
                            break;
                        case -567451565:
                            if (str.equals(AirshipConfigOptions.FEATURE_CONTACTS)) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case -63122353:
                            if (str.equals(AirshipConfigOptions.FEATURE_IN_APP_AUTOMATION)) {
                                c10 = 2;
                                break;
                            }
                            break;
                        case 96673:
                            if (str.equals("all")) {
                                c10 = 3;
                                break;
                            }
                            break;
                        case 3452698:
                            if (str.equals(AirshipConfigOptions.FEATURE_PUSH)) {
                                c10 = 4;
                                break;
                            }
                            break;
                        case 536871821:
                            if (str.equals(AirshipConfigOptions.FEATURE_MESSAGE_CENTER)) {
                                c10 = 5;
                                break;
                            }
                            break;
                        case 965553573:
                            if (str.equals(AirshipConfigOptions.FEATURE_TAGS_AND_ATTRIBUTES)) {
                                c10 = 6;
                                break;
                            }
                            break;
                    }
                    switch (c10) {
                        case 0:
                            i10 |= 16;
                            break;
                        case 1:
                            i10 |= 64;
                            break;
                        case 2:
                            i10 |= 1;
                            break;
                        case 3:
                            i10 |= 119;
                            break;
                        case 4:
                            i10 |= 4;
                            break;
                        case 5:
                            i10 |= 2;
                            break;
                        case 6:
                            i10 |= 32;
                            break;
                    }
                }
            }
            return i10;
        }

        @NonNull
        public Builder applyConfig(@NonNull Context context, int i10) {
            try {
                tryApplyConfig(context, i10);
            } catch (Exception e10) {
                UALog.e(e10);
            }
            return this;
        }

        @NonNull
        public Builder applyDefaultProperties(@NonNull Context context) {
            return applyProperties(context, "airshipconfig.properties");
        }

        @NonNull
        public Builder applyProperties(@NonNull Context context, @NonNull String str) {
            try {
                tryApplyProperties(context, str);
            } catch (Exception e10) {
                UALog.e(e10);
            }
            return this;
        }

        @NonNull
        public AirshipConfigOptions build() {
            if (this.f36200p == null) {
                this.f36200p = Boolean.FALSE;
            }
            String str = this.f36187c;
            if (str != null && str.equals(this.f36189e)) {
                UALog.w("Production App Key matches Development App Key", new Object[0]);
            }
            String str2 = this.f36188d;
            if (str2 != null && str2.equals(this.f36190f)) {
                UALog.w("Production App Secret matches Development App Secret", new Object[0]);
            }
            if (this.F) {
                UALog.w("dataCollectionOptInEnabled is deprecated. Use enabledFeatures instead.", new Object[0]);
                if (this.enabledFeatures == 119) {
                    this.enabledFeatures = 0;
                }
            }
            return new AirshipConfigOptions(this);
        }

        @NonNull
        public Builder detectProvisioningMode(@NonNull Context context) {
            boolean z10;
            try {
                if (!((Boolean) Class.forName(context.getPackageName() + ".BuildConfig").getField("DEBUG").get((Object) null)).booleanValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f36200p = Boolean.valueOf(z10);
            } catch (Exception unused) {
                UALog.w("AirshipConfigOptions - Unable to determine the build mode. Defaulting to debug.", new Object[0]);
                this.f36200p = Boolean.FALSE;
            }
            return this;
        }

        @NonNull
        public Builder setAllowedTransports(@Nullable String[] strArr) {
            this.f36194j.clear();
            if (strArr != null) {
                this.f36194j.addAll(Arrays.asList(strArr));
            }
            return this;
        }

        @NonNull
        public Builder setAnalyticsEnabled(boolean z10) {
            this.f36201q = z10;
            return this;
        }

        @NonNull
        public Builder setAnalyticsUrl(@NonNull String str) {
            this.f36192h = str;
            return this;
        }

        @NonNull
        public Builder setAppKey(@Nullable String str) {
            this.f36185a = str;
            return this;
        }

        @NonNull
        public Builder setAppSecret(@Nullable String str) {
            this.f36186b = str;
            return this;
        }

        @NonNull
        public Builder setAppStoreUri(@Nullable Uri uri) {
            this.E = uri;
            return this;
        }

        @NonNull
        public Builder setAutoLaunchApplication(boolean z10) {
            this.f36206v = z10;
            return this;
        }

        @NonNull
        public Builder setAutoPauseInAppAutomationOnLaunch(boolean z10) {
            this.M = z10;
            return this;
        }

        @NonNull
        public Builder setBackgroundReportingIntervalMS(long j10) {
            this.f36202r = j10;
            return this;
        }

        @NonNull
        public Builder setChannelCaptureEnabled(boolean z10) {
            this.f36208x = z10;
            return this;
        }

        @NonNull
        public Builder setChannelCreationDelayEnabled(boolean z10) {
            this.f36207w = z10;
            return this;
        }

        @NonNull
        public Builder setCustomPushProvider(@Nullable PushProvider pushProvider) {
            this.D = pushProvider;
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setDataCollectionOptInEnabled(boolean z10) {
            this.F = z10;
            return this;
        }

        @NonNull
        public Builder setDevelopmentAppKey(@Nullable String str) {
            this.f36189e = str;
            return this;
        }

        @NonNull
        public Builder setDevelopmentAppSecret(@Nullable String str) {
            this.f36190f = str;
            return this;
        }

        @NonNull
        public Builder setDevelopmentLogLevel(int i10) {
            this.f36203s = Integer.valueOf(i10);
            return this;
        }

        @NonNull
        public Builder setDeviceUrl(@NonNull String str) {
            this.f36191g = str;
            return this;
        }

        @NonNull
        public Builder setEnabledFeatures(int... iArr) {
            this.enabledFeatures = PrivacyManager.a(iArr);
            return this;
        }

        @NonNull
        public Builder setExtendedBroadcastsEnabled(boolean z10) {
            this.G = z10;
            return this;
        }

        @NonNull
        public Builder setFcmFirebaseAppName(@Nullable String str) {
            this.J = str;
            return this;
        }

        @NonNull
        public Builder setInProduction(boolean z10) {
            this.f36200p = Boolean.valueOf(z10);
            return this;
        }

        @NonNull
        public Builder setInitialConfigUrl(@Nullable String str) {
            this.K = str;
            return this;
        }

        @NonNull
        public Builder setIsPromptForPermissionOnUserNotificationsEnabled(boolean z10) {
            this.L = z10;
            return this;
        }

        @NonNull
        public Builder setLogLevel(int i10) {
            this.f36205u = Integer.valueOf(i10);
            return this;
        }

        @NonNull
        public Builder setNotificationAccentColor(int i10) {
            this.A = i10;
            return this;
        }

        @NonNull
        public Builder setNotificationChannel(@Nullable String str) {
            this.C = str;
            return this;
        }

        @NonNull
        public Builder setNotificationIcon(int i10) {
            this.f36209y = i10;
            return this;
        }

        @NonNull
        public Builder setNotificationLargeIcon(int i10) {
            this.f36210z = i10;
            return this;
        }

        @NonNull
        public Builder setProductionAppKey(@Nullable String str) {
            this.f36187c = str;
            return this;
        }

        @NonNull
        public Builder setProductionAppSecret(@Nullable String str) {
            this.f36188d = str;
            return this;
        }

        @NonNull
        public Builder setProductionLogLevel(int i10) {
            this.f36204t = Integer.valueOf(i10);
            return this;
        }

        @NonNull
        public Builder setRemoteDataUrl(@Nullable String str) {
            this.f36193i = str;
            return this;
        }

        @NonNull
        public Builder setRequireInitialRemoteConfigEnabled(boolean z10) {
            this.I = z10;
            return this;
        }

        @NonNull
        public Builder setSite(@NonNull String str) {
            this.H = str;
            return this;
        }

        @NonNull
        public Builder setUrlAllowList(@Nullable String[] strArr) {
            if (strArr != null) {
                this.f36195k = Arrays.asList(strArr);
            } else {
                this.f36195k = null;
            }
            this.f36199o = true;
            return this;
        }

        @NonNull
        public Builder setUrlAllowListScopeJavaScriptInterface(@Nullable String[] strArr) {
            if (strArr != null) {
                this.f36196l = Arrays.asList(strArr);
            } else {
                this.f36196l = null;
            }
            return this;
        }

        @NonNull
        public Builder setUrlAllowListScopeOpenUrl(@Nullable String[] strArr) {
            if (strArr != null) {
                this.f36197m = Arrays.asList(strArr);
            } else {
                this.f36197m = null;
            }
            this.f36198n = true;
            return this;
        }

        @NonNull
        public Builder setWalletUrl(@NonNull String str) {
            this.B = str;
            return this;
        }

        @NonNull
        public Builder tryApplyConfig(@NonNull Context context, int i10) throws Exception {
            XmlConfigParser xmlConfigParser = null;
            try {
                xmlConfigParser = XmlConfigParser.parseElement(context, i10, "AirshipConfigOptions");
                N(context, xmlConfigParser);
                if (xmlConfigParser != null) {
                    xmlConfigParser.close();
                }
                return this;
            } catch (Exception e10) {
                throw new ConfigException("Unable to apply config from xml.", e10);
            } catch (Throwable th2) {
                if (xmlConfigParser != null) {
                    xmlConfigParser.close();
                }
                throw th2;
            }
        }

        @NonNull
        public Builder tryApplyDefaultProperties(@NonNull Context context) throws ConfigException {
            return tryApplyProperties(context, "airshipconfig.properties");
        }

        @NonNull
        public Builder tryApplyProperties(@NonNull Context context, @NonNull String str) throws ConfigException {
            try {
                N(context, PropertiesConfigParser.fromAssets(context, str));
                return this;
            } catch (Exception e10) {
                throw new ConfigException("Unable to apply config from file " + str, e10);
            }
        }

        @NonNull
        public Builder applyProperties(@NonNull Context context, @NonNull Properties properties) {
            try {
                N(context, PropertiesConfigParser.fromProperties(context, properties));
            } catch (Exception e10) {
                UALog.e(e10);
            }
            return this;
        }

        @NonNull
        public Builder tryApplyProperties(@NonNull Context context, @NonNull Properties properties) throws ConfigException {
            try {
                N(context, PropertiesConfigParser.fromProperties(context, properties));
                return this;
            } catch (Exception e10) {
                throw new ConfigException("Unable to apply config.", e10);
            }
        }
    }

    private AirshipConfigOptions(@NonNull Builder builder) {
        if (builder.f36200p.booleanValue()) {
            this.appKey = d(builder.f36187c, builder.f36185a);
            this.appSecret = d(builder.f36188d, builder.f36186b);
            this.logLevel = c(builder.f36204t, builder.f36205u, 6);
        } else {
            this.appKey = d(builder.f36189e, builder.f36185a);
            this.appSecret = d(builder.f36190f, builder.f36186b);
            this.logLevel = c(builder.f36203s, builder.f36205u, 3);
        }
        String c10 = builder.H;
        char c11 = 65535;
        int hashCode = c10.hashCode();
        if (hashCode != 2224) {
            if (hashCode == 2718 && c10.equals(SITE_US)) {
                c11 = 1;
            }
        } else if (c10.equals(SITE_EU)) {
            c11 = 0;
        }
        if (c11 != 0) {
            this.deviceUrl = d(builder.f36191g, "https://device-api.urbanairship.com/");
            this.analyticsUrl = d(builder.f36192h, "https://combine.urbanairship.com/");
            this.remoteDataUrl = d(builder.f36193i, "https://remote-data.urbanairship.com/");
            this.walletUrl = d(builder.B, "https://wallet-api.urbanairship.com");
        } else {
            this.deviceUrl = d(builder.f36191g, "https://device-api.asnapieu.com/");
            this.analyticsUrl = d(builder.f36192h, "https://combine.asnapieu.com/");
            this.remoteDataUrl = d(builder.f36193i, "https://remote-data.asnapieu.com/");
            this.walletUrl = d(builder.B, "https://wallet-api.asnapieu.com");
        }
        this.allowedTransports = Collections.unmodifiableList(new ArrayList(builder.f36194j));
        this.urlAllowList = b(builder.f36195k);
        this.urlAllowListScopeJavaScriptInterface = b(builder.f36196l);
        this.urlAllowListScopeOpenUrl = b(builder.f36197m);
        this.f36183a = builder.f36198n;
        this.f36184b = builder.f36199o;
        this.inProduction = builder.f36200p.booleanValue();
        this.analyticsEnabled = builder.f36201q;
        this.backgroundReportingIntervalMS = builder.f36202r;
        this.autoLaunchApplication = builder.f36206v;
        this.channelCreationDelayEnabled = builder.f36207w;
        this.channelCaptureEnabled = builder.f36208x;
        this.notificationIcon = builder.f36209y;
        this.notificationLargeIcon = builder.f36210z;
        this.notificationAccentColor = builder.A;
        this.notificationChannel = builder.C;
        this.customPushProvider = builder.D;
        this.appStoreUri = builder.E;
        this.dataCollectionOptInEnabled = builder.F;
        this.enabledFeatures = builder.enabledFeatures;
        this.extendedBroadcastsEnabled = builder.G;
        this.requireInitialRemoteConfigEnabled = builder.I;
        this.fcmFirebaseAppName = builder.J;
        this.initialConfigUrl = builder.K;
        this.isPromptForPermissionOnUserNotificationsEnabled = builder.L;
        this.autoPauseInAppAutomationOnLaunch = builder.M;
    }
}

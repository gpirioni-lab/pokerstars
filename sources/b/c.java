package b;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import e.a0;
import e.x;
import h.f;
import i.e;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q.j;
import u.a1;
import u.f1;
import u.g0;
import u.j0;
import u.k2;
import u.m0;
import u.q;
import u.y2;
import v.b;

public class c {
    public static int b(@NonNull JSONArray jSONArray, int i10) {
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            if (i10 == jSONArray.getInt(i11)) {
                return i11;
            }
        }
        return -1;
    }

    @NonNull
    public static String c(boolean z10) {
        return z10 ? "Iab2V2Data" : "IabV2Data";
    }

    @Nullable
    public static Date d(@NonNull String str) {
        try {
            return new Date(str);
        } catch (Exception e10) {
            OTLogger.a(6, "OTUtils", "Error on converting tc string date on update, message = " + e10.getMessage());
            return null;
        }
    }

    @Nullable
    public static Date e(@NonNull String str, @NonNull String str2) {
        String str3;
        try {
            return new SimpleDateFormat(str2).parse(str);
        } catch (ParseException e10) {
            str3 = "Error on converting tc string date, message = " + e10.getMessage();
            OTLogger.a(6, "OTUtils", str3);
            return null;
        } catch (Exception e11) {
            str3 = "Error on converting date. Error msg = " + e11.getMessage();
            OTLogger.a(6, "OTUtils", str3);
            return null;
        }
    }

    @NonNull
    public static Date f(@Nullable Date date) {
        Date date2 = new Date();
        return new Date(date2.getTime() - (date2.getTime() % 86400000));
    }

    public static void i(@NonNull Context context, @NonNull JSONObject jSONObject) {
        SharedPreferences.Editor edit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).edit();
        edit.putString("OTT_UX_PARAMS_JSON", jSONObject.toString());
        edit.apply();
    }

    public static boolean j(Fragment fragment, @NonNull String str) {
        if (str.equals("LAYER_1")) {
            return (fragment instanceof q) || (fragment instanceof j0) || (fragment instanceof j);
        }
        if (str.equals("LAYER_2")) {
            return (fragment instanceof g0) || (fragment instanceof k2);
        }
        if (str.equals("LAYER_3")) {
            return (fragment instanceof y2) || (fragment instanceof a1) || (fragment instanceof m0) || (fragment instanceof f1);
        }
        return false;
    }

    public static boolean k(@NonNull s sVar, @NonNull String str) {
        Fragment n02 = sVar.getSupportFragmentManager().n0(str);
        return j(n02, "LAYER_1") || j(n02, "LAYER_2") || j(n02, "LAYER_3");
    }

    public static boolean l(@Nullable String str, boolean z10) {
        return o(str) ? z10 : Boolean.parseBoolean(str);
    }

    public static void n(@NonNull Context context, @NonNull String str) {
        String str2;
        try {
            Uri parse = Uri.parse(str);
            d a10 = new d.b().a();
            if (b.i(context, "OT_BANNERloadExternalURL")) {
                a10.a(context, parse);
            }
        } catch (ActivityNotFoundException unused) {
            str2 = "Could not load the url : URL passed may be invalid " + str;
            OTLogger.a(6, "OneTrust", str2);
        } catch (Exception unused2) {
            str2 = "Could not find class androidx.browser.customtabs.CustomTabsIntent$Builder, add implementation 'androidx.browser:browser:{version}' to gradle file";
            OTLogger.a(6, "OneTrust", str2);
        }
    }

    public static boolean o(@Nullable String str) {
        return str == null || str.length() == 0;
    }

    public static boolean p(@NonNull String str, @Nullable String str2) {
        if (o(str2)) {
            return false;
        }
        Locale locale = Locale.ENGLISH;
        return new JSONObject(str2.toLowerCase(locale)).has(str.toLowerCase(locale));
    }

    @NonNull
    public static OTSdkParams q(@NonNull Context context) {
        f fVar;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OTT_REGION_CODE", (String) null);
        String string2 = sharedPreferences.getString("OTT_COUNTRY_CODE", (String) null);
        String string3 = sharedPreferences.getString("OTT_CREATE_CONSENT_PROFILE_STRING", (String) null);
        String string4 = sharedPreferences.getString("OTT_PROFILE_SYNC_PROFILE_STRING", (String) null);
        String string5 = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", (String) null);
        String string6 = sharedPreferences.getString("OTT_IDENTIFIER_TYPE", (String) null);
        String string7 = sharedPreferences.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", (String) null);
        String string8 = sharedPreferences.getString("OTT_PROFILE_TENANT_ID", (String) null);
        String string9 = sharedPreferences.getString("OTT_PROFILE_SYNC_GROUP_ID", (String) null);
        OTProfileSyncParams.OTProfileSyncParamsBuilder newInstance = OTProfileSyncParams.OTProfileSyncParamsBuilder.newInstance();
        if (string4 != null) {
            newInstance = newInstance.setSyncProfile(string4);
        }
        if (string5 != null) {
            newInstance = newInstance.setIdentifier(string5);
        }
        if (string6 != null) {
            newInstance = newInstance.setIdentifierType(string6);
        }
        if (string7 != null) {
            newInstance = newInstance.setSyncProfileAuth(string7);
        }
        if (string8 != null) {
            newInstance = newInstance.setTenantId(string8);
        }
        if (string9 != null) {
            newInstance = newInstance.setSyncGroupId(string9);
        }
        OTSdkParams.SdkParamsBuilder profileSyncParams = OTSdkParams.SdkParamsBuilder.newInstance().setProfileSyncParams(newInstance.build());
        if (string3 != null) {
            profileSyncParams = profileSyncParams.shouldCreateProfile(string3);
        }
        String string10 = sharedPreferences.getString("OTT_SDK_API_VERSION", (String) null);
        if (string10 != null) {
            profileSyncParams = profileSyncParams.setAPIVersion(string10);
        }
        if (string != null) {
            profileSyncParams = profileSyncParams.setOTRegionCode(string);
        }
        if (string2 != null) {
            profileSyncParams = profileSyncParams.setOTCountryCode(string2);
        }
        return profileSyncParams.build();
    }

    public static void r(@NonNull Context context, @NonNull String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).edit();
        edit.putString("OT_UX_SDK_THEME", str);
        edit.apply();
    }

    public static boolean s(@Nullable String str) {
        if (o(str)) {
            return false;
        }
        return "IAB2V2".equalsIgnoreCase(str);
    }

    public static boolean u(@NonNull String str) {
        return str.equals("IAB2_FEATURE") || str.equals("IAB2V2_FEATURE");
    }

    public static boolean w(@NonNull String str) {
        return str.equals("IAB2_SPL_PURPOSE") || str.equals("IAB2V2_SPL_PURPOSE");
    }

    public static boolean x(@NonNull Context context) {
        boolean z10;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (packageInfo != null) {
                String[] strArr = packageInfo.requestedPermissions;
                if (strArr == null) {
                    OTLogger.a(3, "OTUtils", "App requestedPermissionsList is empty.");
                } else {
                    int length = strArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        } else if ("com.google.android.gms.permission.AD_ID".equalsIgnoreCase(strArr[i10])) {
                            z10 = true;
                            break;
                        } else {
                            i10++;
                        }
                    }
                    OTLogger.a(3, "GoogleAdInfo", "Is appRequestedGoogleAdPermission = " + z10);
                    return z10;
                }
                z10 = false;
                OTLogger.a(3, "GoogleAdInfo", "Is appRequestedGoogleAdPermission = " + z10);
                return z10;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            OTLogger.a(6, "GoogleAdInfo", "Issue on reading PackageInfo for google ad permission. Error = " + e10.getMessage());
        }
        return false;
    }

    public static boolean y(@Nullable String str) {
        if (o(str) || str.length() == 3) {
            return false;
        }
        HashSet hashSet = new HashSet(Arrays.asList(Locale.getISOLanguages()));
        HashSet hashSet2 = new HashSet(Arrays.asList(Locale.getISOCountries()));
        Locale[] availableLocales = Locale.getAvailableLocales();
        String[] strArr = new String[(availableLocales.length + 1)];
        for (int i10 = 0; i10 < availableLocales.length; i10++) {
            strArr[i10] = availableLocales[i10].toString().replace("_", "-").trim();
        }
        HashSet hashSet3 = new HashSet(Arrays.asList(strArr));
        if (!str.contains("-")) {
            String lowerCase = str.toLowerCase(Locale.ENGLISH);
            if (hashSet3.contains(lowerCase) || hashSet.contains(lowerCase)) {
                return true;
            }
            return false;
        }
        try {
            String str2 = str.split("-")[1];
            Locale locale = Locale.ENGLISH;
            String upperCase = str2.toUpperCase(locale);
            if (!hashSet.contains(str.split("-")[0].toLowerCase(locale)) || !hashSet2.contains(upperCase)) {
                return false;
            }
        } catch (ArrayIndexOutOfBoundsException e10) {
            OTLogger.a(3, "OTUtils", "Exception while validating language code, err: " + e10.getMessage());
            return false;
        }
        return true;
    }

    @NonNull
    public static SimpleDateFormat z(String str) {
        return Build.VERSION.SDK_INT >= 24 ? new SimpleDateFormat(str, Locale.getDefault(Locale.Category.FORMAT)) : new SimpleDateFormat(str);
    }

    public boolean A(@NonNull Context context) {
        f fVar;
        boolean z10;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
            z10 = false;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        return sharedPreferences.getBoolean("IS_IAB2_TEMPLATE", false);
    }

    public boolean B(@NonNull Context context) {
        boolean z10;
        f fVar;
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
        if (o(string)) {
            string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
        }
        boolean equalsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string);
        if (!equalsIgnoreCase) {
            String string2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (o(string2)) {
                string2 = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            equalsIgnoreCase = OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN.equalsIgnoreCase(string2);
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z10 = true;
        } else {
            fVar = null;
            z10 = false;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        String string3 = sharedPreferences.getString("OT_MOBILE_DATA_OVERRIDE_THEME", (String) null);
        if (!o(string3)) {
            OTLogger.a(3, "OTUtils", "Mobile data, overrideTheme = " + string3);
            if (OTThemeConstants.NO_SDK_THEME_OVERRIDE.equalsIgnoreCase(string3)) {
                return false;
            }
            if (OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR.equalsIgnoreCase(string3)) {
                return true;
            }
        }
        return equalsIgnoreCase;
    }

    public void C(Context context) {
        try {
            new e(context).d();
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error on clearing multi-profile files. Error = " + e10.getMessage());
        }
        h(context, "OTT_DEFAULT_USER");
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        new h.d(context, "OTT_DEFAULT_USER");
        if (defaultSharedPreferences.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
            OTLogger.a(4, "IABCCPA_Consent", "CCPA String deleted");
        }
        new y.b(context).a();
        SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context);
        if (defaultSharedPreferences2.contains(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT)) {
            defaultSharedPreferences2.edit().remove(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT).apply();
        }
        boolean A = new h.e(context).A();
        if (!o(a0.b(A).h(context).toString())) {
            a0.b(A).getClass();
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
            Iterator<String> it = a0.f10980b.iterator();
            String str = "";
            while (it.hasNext()) {
                String next = it.next();
                String str2 = ".int";
                if (!next.endsWith(str2)) {
                    str2 = ".string";
                    if (!next.endsWith(str2)) {
                        edit.remove(str);
                    }
                }
                str = next.replace(str2, "");
                edit.remove(str);
            }
            edit.apply();
        }
        g(context, -1);
    }

    @NonNull
    public int a(@NonNull Context context) {
        f fVar;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        return sharedPreferences.getInt("OneTrustBannerShownToUser", -1);
    }

    @NonNull
    public void g(@NonNull Context context, int i10) {
        f fVar;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        sharedPreferences.edit().putInt("OneTrustBannerShownToUser", i10).apply();
    }

    public void h(@NonNull Context context, @NonNull String str) {
        context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str, 0).edit().clear().apply();
    }

    @NonNull
    public String m(@NonNull Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String string = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        if (o(string)) {
            string = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        }
        return o(string) ? "" : string;
    }

    @NonNull
    public String t(@NonNull Context context) {
        f fVar;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OT_SCRIPT_TYPE", "");
        if (o(string)) {
            return "";
        }
        return string;
    }

    @NonNull
    public String v(@NonNull Context context) {
        f fVar;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OT_SYNC_GROUP_ID", "");
        if (o(string)) {
            return "";
        }
        return string;
    }
}

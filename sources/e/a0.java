package e;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Base64;
import androidx.annotation.NonNull;
import b.c;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.RequestConfiguration;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.pokerstars.mpsrv.mpsrvConstants;
import h.d;
import h.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y.b;

public class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static a0 f10979a;

    /* renamed from: b  reason: collision with root package name */
    public static ArrayList<String> f10980b;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f10981c;

    public static int a(JSONArray jSONArray) {
        int i10 = 0;
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            try {
                if (jSONArray.getInt(i11) > i10) {
                    i10 = jSONArray.getInt(i11);
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "TCF2Encoder", "error while getting max int : " + e10.getMessage());
            }
        }
        return i10;
    }

    public static synchronized a0 b(boolean z10) {
        a0 a0Var;
        synchronized (a0.class) {
            if (f10979a == null) {
                f10981c = z10;
                f10979a = new a0();
                ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(new String[]{"IABTCF_CmpSdkID.int", "IABTCF_CmpSdkVersion.int", "IABTCF_PolicyVersion.int", "IABTCF_gdprApplies.int", "IABTCF_PublisherCC.string", "IABTCF_PurposeOneTreatment.int", "IABTCF_TCString.string", "IABTCF_VendorConsents.string", "IABTCF_VendorLegitimateInterests.string", "IABTCF_PurposeConsents.string", "IABTCF_PurposeLegitimateInterests.string", "IABTCF_SpecialFeaturesOptIns.string", "IABTCF_PublisherConsent.string", "IABTCF_PublisherLegitimateInterests.string", "IABTCF_PublisherCustomPurposesConsents.string", "IABTCF_PublisherCustomPurposesLegitimateInterests.string", "IABTCF_PublisherRestrictions1.string", "IABTCF_PublisherRestrictions2.string", "IABTCF_PublisherRestrictions3.string", "IABTCF_PublisherRestrictions4.string", "IABTCF_PublisherRestrictions5.string", "IABTCF_PublisherRestrictions6.string", "IABTCF_PublisherRestrictions7.string", "IABTCF_PublisherRestrictions8.string", "IABTCF_PublisherRestrictions9.string", "IABTCF_PublisherRestrictions10.string"}));
                f10980b = arrayList;
                arrayList.add(f10981c ? "IABTCF_UseNonStandardTexts.int" : "IABTCF_UseNonStandardStacks.int");
            }
            a0Var = f10979a;
        }
        return a0Var;
    }

    public static String c(Integer num, Integer num2) {
        String binaryString = Integer.toBinaryString(num.intValue());
        StringBuilder sb2 = new StringBuilder();
        for (int intValue = num2.intValue() - binaryString.length(); intValue > 0; intValue--) {
            sb2.append('0');
        }
        sb2.append(binaryString);
        return sb2.toString();
    }

    public static String d(String str) {
        int length = str.length() % 8;
        if (length > 0) {
            StringBuilder sb2 = new StringBuilder(str);
            for (int i10 = 8 - length; i10 > 0; i10--) {
                sb2.append('0');
            }
            str = sb2.toString();
        }
        int length2 = str.length() / 8;
        byte[] bArr = new byte[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            int i12 = i11 * 8;
            bArr[i11] = Integer.valueOf(Integer.parseInt(str.substring(i12, i12 + 8), 2)).byteValue();
        }
        return new String(Base64.encode(bArr, 2)).replace("+", "-").replace("/", "_").replace("=", "");
    }

    @NonNull
    public static String e(@NonNull Date date, @NonNull Integer num) {
        String binaryString = Long.toBinaryString(Long.valueOf(date.getTime() / 100).longValue());
        StringBuilder sb2 = new StringBuilder();
        for (int intValue = num.intValue() - binaryString.length(); intValue > 0; intValue--) {
            sb2.append('0');
        }
        sb2.append(binaryString);
        return sb2.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x040a  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0492  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x029b A[SYNTHETIC, Splitter:B:40:0x029b] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0345 A[Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String g(org.json.JSONObject r34, android.content.SharedPreferences.Editor r35, boolean r36, boolean r37) {
        /*
            r8 = r34
            r9 = r35
            java.lang.String r1 = "vendors"
            java.lang.String r2 = "restrictionType"
            java.lang.String r3 = "TCF2Encoder"
            java.lang.String r4 = "purposeID"
            java.lang.String r10 = ""
            org.json.JSONArray r11 = new org.json.JSONArray
            r11.<init>()
            java.lang.String r0 = "Version"
            int r0 = r8.getInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5 = 6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.String r0 = c(r0, r6)
            r11.put(r0)
            java.lang.String r0 = "Created"
            java.lang.Object r0 = r8.get(r0)
            java.util.Date r0 = (java.util.Date) r0
            r7 = 36
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r0 = e(r0, r7)
            r11.put(r0)
            java.lang.String r0 = "LastUpdated"
            java.lang.Object r0 = r8.get(r0)
            java.util.Date r0 = (java.util.Date) r0
            java.lang.String r0 = e(r0, r7)
            r11.put(r0)
            java.lang.String r7 = "CmpId"
            int r0 = r8.getInt(r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r12 = 12
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r0 = c(r0, r12)
            r11.put(r0)
            java.lang.String r13 = "CmpVersion"
            int r0 = r8.getInt(r13)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = c(r0, r12)
            r11.put(r0)
            java.lang.String r0 = "ConsentScreen"
            int r0 = r8.getInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = c(r0, r6)
            r11.put(r0)
            java.lang.String r0 = "ConsentLanguage"
            java.lang.String r0 = r8.getString(r0)
            java.lang.String r0 = m(r0)
            r11.put(r0)
            java.lang.String r0 = "VendorListVersion"
            int r0 = r8.getInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = c(r0, r12)
            r11.put(r0)
            java.lang.String r14 = "TcfPolicyVersion"
            int r0 = r8.getInt(r14)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = c(r0, r6)
            r11.put(r0)
            java.lang.String r0 = "IsServiceSpecific"
            int r0 = r8.getInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r15 = 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r15)
            java.lang.String r0 = c(r0, r5)
            r11.put(r0)
            java.lang.String r15 = "UseNonStandardStacks"
            int r0 = r8.getInt(r15)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = c(r0, r5)
            r11.put(r0)
            java.lang.String r0 = "SpecialFeatureOptins"
            org.json.JSONArray r0 = r8.getJSONArray(r0)
            r17 = r15
            java.lang.String r15 = n(r0, r12)
            r11.put(r15)
            java.lang.String r0 = "PurposesConsent"
            org.json.JSONArray r0 = r8.getJSONArray(r0)
            r18 = 24
            r19 = r15
            java.lang.Integer r15 = java.lang.Integer.valueOf(r18)
            r18 = r14
            java.lang.String r14 = n(r0, r15)
            r11.put(r14)
            java.lang.String r0 = "PurposesLITransparency"
            org.json.JSONArray r0 = r8.getJSONArray(r0)
            java.lang.String r15 = n(r0, r15)
            r11.put(r15)
            r20 = r15
            java.lang.String r15 = "PurposeOneTreatment"
            int r0 = r8.getInt(r15)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = c(r0, r5)
            r11.put(r0)
            r21 = r15
            java.lang.String r15 = "PublisherCC"
            java.lang.String r0 = r8.getString(r15)
            java.lang.String r0 = m(r0)
            r11.put(r0)
            java.lang.String r0 = "VendorConsents"
            org.json.JSONArray r22 = r8.getJSONArray(r0)
            int r22 = a(r22)
            r23 = r15
            java.lang.Integer r15 = java.lang.Integer.valueOf(r22)
            r22 = 16
            r24 = r14
            java.lang.Integer r14 = java.lang.Integer.valueOf(r22)
            r22 = r13
            java.lang.String r13 = c(r15, r14)
            r11.put(r13)
            r13 = 0
            r25 = r7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r13)
            java.lang.String r13 = c(r7, r5)
            r11.put(r13)
            org.json.JSONArray r0 = r8.getJSONArray(r0)
            java.lang.String r13 = n(r0, r15)
            r11.put(r13)
            java.lang.String r0 = "VendorLegitimateInterest"
            org.json.JSONArray r15 = r8.getJSONArray(r0)
            int r15 = a(r15)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r26 = r13
            java.lang.String r13 = c(r15, r14)
            r11.put(r13)
            java.lang.String r13 = c(r7, r5)
            r11.put(r13)
            org.json.JSONArray r0 = r8.getJSONArray(r0)
            java.lang.String r13 = n(r0, r15)
            r11.put(r13)
            java.lang.String r15 = "PublisherRestrictions"
            org.json.JSONObject r0 = r8.getJSONObject(r15)
            r27 = r13
            org.json.JSONArray r13 = new org.json.JSONArray
            r13.<init>()
            org.json.JSONArray r9 = new org.json.JSONArray
            r9.<init>()
            r28 = r10
            int r10 = r0.length()     // Catch:{ JSONException -> 0x0266 }
            r29 = r15
            r15 = 0
        L_0x01af:
            if (r15 >= r10) goto L_0x0228
            r30 = r10
            org.json.JSONArray r10 = r0.names()     // Catch:{ JSONException -> 0x0222 }
            java.lang.String r10 = r10.getString(r15)     // Catch:{ JSONException -> 0x0222 }
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0222 }
            r8.<init>()     // Catch:{ JSONException -> 0x0222 }
            r8.put(r4, r10)     // Catch:{ JSONException -> 0x0222 }
            r31 = r14
            java.lang.String r14 = "0"
            r32 = r5
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0264 }
            r5.<init>()     // Catch:{ JSONException -> 0x0264 }
            r8.put(r14, r5)     // Catch:{ JSONException -> 0x0264 }
            java.lang.String r5 = "1"
            org.json.JSONArray r14 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0264 }
            r14.<init>()     // Catch:{ JSONException -> 0x0264 }
            r8.put(r5, r14)     // Catch:{ JSONException -> 0x0264 }
            java.lang.String r5 = "2"
            org.json.JSONArray r14 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0264 }
            r14.<init>()     // Catch:{ JSONException -> 0x0264 }
            r8.put(r5, r14)     // Catch:{ JSONException -> 0x0264 }
            java.lang.Object r5 = r0.get(r10)     // Catch:{ JSONException -> 0x0264 }
            org.json.JSONObject r5 = (org.json.JSONObject) r5     // Catch:{ JSONException -> 0x0264 }
            r10 = 0
        L_0x01ec:
            int r14 = r5.length()     // Catch:{ JSONException -> 0x0264 }
            if (r10 >= r14) goto L_0x0210
            org.json.JSONArray r14 = r5.names()     // Catch:{ JSONException -> 0x0264 }
            java.lang.String r14 = r14.getString(r10)     // Catch:{ JSONException -> 0x0264 }
            r33 = r0
            java.lang.String r0 = r5.getString(r14)     // Catch:{ JSONException -> 0x0264 }
            org.json.JSONArray r0 = r8.getJSONArray(r0)     // Catch:{ JSONException -> 0x0264 }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ JSONException -> 0x0264 }
            r0.put(r14)     // Catch:{ JSONException -> 0x0264 }
            int r10 = r10 + 1
            r0 = r33
            goto L_0x01ec
        L_0x0210:
            r33 = r0
            r9.put(r8)     // Catch:{ JSONException -> 0x0264 }
            int r15 = r15 + 1
            r8 = r34
            r10 = r30
            r14 = r31
            r5 = r32
            r0 = r33
            goto L_0x01af
        L_0x0222:
            r0 = move-exception
            r32 = r5
            r31 = r14
            goto L_0x026d
        L_0x0228:
            r32 = r5
            r31 = r14
            r0 = 0
        L_0x022d:
            int r5 = r9.length()     // Catch:{ JSONException -> 0x0264 }
            if (r0 >= r5) goto L_0x0286
            org.json.JSONObject r5 = r9.getJSONObject(r0)     // Catch:{ JSONException -> 0x0264 }
            java.lang.String r8 = r5.getString(r4)     // Catch:{ JSONException -> 0x0264 }
            r10 = 0
        L_0x023c:
            r14 = 3
            if (r10 >= r14) goto L_0x0261
            java.lang.String r14 = java.lang.String.valueOf(r10)     // Catch:{ JSONException -> 0x0264 }
            org.json.JSONArray r14 = r5.getJSONArray(r14)     // Catch:{ JSONException -> 0x0264 }
            int r15 = r14.length()     // Catch:{ JSONException -> 0x0264 }
            if (r15 <= 0) goto L_0x025e
            org.json.JSONObject r15 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0264 }
            r15.<init>()     // Catch:{ JSONException -> 0x0264 }
            r15.put(r4, r8)     // Catch:{ JSONException -> 0x0264 }
            r15.put(r2, r10)     // Catch:{ JSONException -> 0x0264 }
            r15.put(r1, r14)     // Catch:{ JSONException -> 0x0264 }
            r13.put(r15)     // Catch:{ JSONException -> 0x0264 }
        L_0x025e:
            int r10 = r10 + 1
            goto L_0x023c
        L_0x0261:
            int r0 = r0 + 1
            goto L_0x022d
        L_0x0264:
            r0 = move-exception
            goto L_0x026d
        L_0x0266:
            r0 = move-exception
            r32 = r5
            r31 = r14
            r29 = r15
        L_0x026d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r8 = "error while organizePublisherRestrictions : "
            r5.append(r8)
            java.lang.String r0 = r0.getMessage()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r5 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r3, r0)
        L_0x0286:
            int r0 = r13.length()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = c(r0, r12)
            r11.put(r0)
            int r0 = r13.length()
            if (r0 <= 0) goto L_0x032d
            int r0 = r13.length()     // Catch:{ JSONException -> 0x0313 }
            if (r0 != 0) goto L_0x02a3
            goto L_0x032d
        L_0x02a3:
            r0 = 0
        L_0x02a4:
            int r5 = r13.length()     // Catch:{ JSONException -> 0x0313 }
            if (r0 >= r5) goto L_0x032d
            org.json.JSONObject r5 = r13.getJSONObject(r0)     // Catch:{ JSONException -> 0x0313 }
            java.lang.String r8 = r5.getString(r4)     // Catch:{ JSONException -> 0x0313 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ JSONException -> 0x0313 }
            java.lang.String r8 = c(r8, r6)     // Catch:{ JSONException -> 0x0313 }
            r11.put(r8)     // Catch:{ JSONException -> 0x0313 }
            int r8 = r5.getInt(r2)     // Catch:{ JSONException -> 0x0313 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ JSONException -> 0x0313 }
            r9 = 2
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ JSONException -> 0x0313 }
            java.lang.String r8 = c(r8, r9)     // Catch:{ JSONException -> 0x0313 }
            r11.put(r8)     // Catch:{ JSONException -> 0x0313 }
            org.json.JSONArray r5 = r5.getJSONArray(r1)     // Catch:{ JSONException -> 0x0313 }
            int r8 = r5.length()     // Catch:{ JSONException -> 0x0313 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ JSONException -> 0x0313 }
            java.lang.String r8 = c(r8, r12)     // Catch:{ JSONException -> 0x0313 }
            r11.put(r8)     // Catch:{ JSONException -> 0x0313 }
            r8 = 0
        L_0x02e5:
            int r9 = r5.length()     // Catch:{ JSONException -> 0x0313 }
            if (r8 >= r9) goto L_0x030c
            r9 = r32
            java.lang.String r10 = c(r7, r9)     // Catch:{ JSONException -> 0x0313 }
            r11.put(r10)     // Catch:{ JSONException -> 0x0313 }
            int r10 = r5.getInt(r8)     // Catch:{ JSONException -> 0x0313 }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ JSONException -> 0x0313 }
            r14 = r31
            java.lang.String r10 = c(r10, r14)     // Catch:{ JSONException -> 0x0313 }
            r11.put(r10)     // Catch:{ JSONException -> 0x0313 }
            int r8 = r8 + 1
            r32 = r9
            r31 = r14
            goto L_0x02e5
        L_0x030c:
            r14 = r31
            r9 = r32
            int r0 = r0 + 1
            goto L_0x02a4
        L_0x0313:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "error while encodePublisherRestrictionsWithData : "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r3, r0)
        L_0x032d:
            java.lang.String r0 = "maxVendorIDFromVendorList"
            r8 = r34
            int r0 = r8.getInt(r0)
            r1 = r29
            org.json.JSONObject r1 = r8.getJSONObject(r1)
            j(r35)     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            int r2 = r1.length()     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            r4 = 0
        L_0x0343:
            if (r4 >= r2) goto L_0x03d5
            org.json.JSONArray r5 = r1.names()     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            java.lang.String r5 = r5.getString(r4)     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            r6.<init>()     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            r7 = 0
        L_0x0353:
            if (r7 >= r0) goto L_0x035d
            java.lang.String r9 = "_"
            r6.add(r9)     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            int r7 = r7 + 1
            goto L_0x0353
        L_0x035d:
            java.lang.Object r7 = r1.get(r5)     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            org.json.JSONObject r7 = (org.json.JSONObject) r7     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            r9 = 0
        L_0x0364:
            int r10 = r7.length()     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            if (r9 >= r10) goto L_0x038a
            org.json.JSONArray r10 = r7.names()     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            java.lang.String r10 = r10.getString(r9)     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            java.lang.String r12 = r7.getString(r10)     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            int r10 = java.lang.Integer.parseInt(r10)     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            r13 = 1
            int r10 = r10 - r13
            if (r10 < 0) goto L_0x0387
            int r14 = r6.size()     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            if (r10 >= r14) goto L_0x0387
            r6.set(r10, r12)     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
        L_0x0387:
            int r9 = r9 + 1
            goto L_0x0364
        L_0x038a:
            r13 = 1
            java.lang.String r7 = "IABTCF_PublisherRestrictions"
            if (r36 == 0) goto L_0x0392
            java.lang.String r9 = "IABGPP_TCFEU2_PublisherRestrictions"
            goto L_0x0393
        L_0x0392:
            r9 = r7
        L_0x0393:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            r10.<init>()     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            r10.append(r9)     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            r10.append(r5)     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            java.lang.String r9 = r10.toString()     // Catch:{ JSONException -> 0x03ea, Exception -> 0x03da }
            r10 = r28
            java.lang.String r6 = android.text.TextUtils.join(r10, r6)     // Catch:{ JSONException -> 0x03d1, Exception -> 0x03cd }
            r12 = r35
            r12.putString(r9, r6)     // Catch:{ JSONException -> 0x03cb, Exception -> 0x03c9 }
            if (r36 == 0) goto L_0x03c3
            if (r37 == 0) goto L_0x03c3
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x03cb, Exception -> 0x03c9 }
            r9.<init>()     // Catch:{ JSONException -> 0x03cb, Exception -> 0x03c9 }
            r9.append(r7)     // Catch:{ JSONException -> 0x03cb, Exception -> 0x03c9 }
            r9.append(r5)     // Catch:{ JSONException -> 0x03cb, Exception -> 0x03c9 }
            java.lang.String r5 = r9.toString()     // Catch:{ JSONException -> 0x03cb, Exception -> 0x03c9 }
            r12.putString(r5, r6)     // Catch:{ JSONException -> 0x03cb, Exception -> 0x03c9 }
        L_0x03c3:
            int r4 = r4 + 1
            r28 = r10
            goto L_0x0343
        L_0x03c9:
            r0 = move-exception
            goto L_0x03df
        L_0x03cb:
            r0 = move-exception
            goto L_0x03ef
        L_0x03cd:
            r0 = move-exception
            r12 = r35
            goto L_0x03df
        L_0x03d1:
            r0 = move-exception
            r12 = r35
            goto L_0x03ef
        L_0x03d5:
            r12 = r35
            r10 = r28
            goto L_0x0408
        L_0x03da:
            r0 = move-exception
            r12 = r35
            r10 = r28
        L_0x03df:
            java.lang.String r0 = r0.toString()
            r1 = 4
            java.lang.String r2 = "error while write_IABTCF_PublisherRestrictions_toDisk ex: "
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
            goto L_0x0408
        L_0x03ea:
            r0 = move-exception
            r12 = r35
            r10 = r28
        L_0x03ef:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "error while write_IABTCF_PublisherRestrictions_toDisk : "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r3, r0)
        L_0x0408:
            if (r36 == 0) goto L_0x0492
            java.lang.String r0 = "gdprApplies"
            int r0 = r8.getInt(r0)
            java.lang.String r1 = "IABGPP_TCFEU2_gdprApplies"
            r12.putInt(r1, r0)
            r1 = r25
            int r0 = r8.getInt(r1)
            java.lang.String r1 = "IABGPP_TCFEU2_CmpSdkID"
            r12.putInt(r1, r0)
            r1 = r22
            int r0 = r8.getInt(r1)
            java.lang.String r1 = "IABGPP_TCFEU2_CmpSdkVersion"
            r12.putInt(r1, r0)
            r1 = r18
            int r0 = r8.getInt(r1)
            java.lang.String r1 = "IABGPP_TCFEU2_PolicyVersion"
            r12.putInt(r1, r0)
            boolean r0 = f10981c
            r1 = r17
            if (r0 == 0) goto L_0x0443
            int r0 = r8.getInt(r1)
            java.lang.String r1 = "IABGPP_TCFEU2_UseNonStandardTexts"
            goto L_0x0449
        L_0x0443:
            int r0 = r8.getInt(r1)
            java.lang.String r1 = "IABGPP_TCFEU2_UseNonStandardStacks"
        L_0x0449:
            r12.putInt(r1, r0)
            java.lang.String r0 = "IABGPP_TCFEU2_SpecialFeaturesOptIns"
            r9 = r19
            r12.putString(r0, r9)
            java.lang.String r0 = "IABGPP_TCFEU2_PurposeConsents"
            r13 = r24
            r12.putString(r0, r13)
            java.lang.String r0 = "IABGPP_TCFEU2_PublisherConsent"
            r12.putString(r0, r13)
            java.lang.String r0 = "IABGPP_TCFEU2_PurposeLegitimateInterests"
            r14 = r20
            r12.putString(r0, r14)
            java.lang.String r0 = "IABGPP_TCFEU2_PublisherLegitimateInterests"
            r12.putString(r0, r14)
            r1 = r21
            int r0 = r8.getInt(r1)
            java.lang.String r1 = "IABGPP_TCFEU2_PurposeOneTreatment"
            r12.putInt(r1, r0)
            r1 = r23
            java.lang.String r0 = r8.getString(r1)
            java.lang.String r1 = "IABGPP_TCFEU2_PublisherCC"
            r12.putString(r1, r0)
            java.lang.String r0 = "IABGPP_TCFEU2_VendorConsents"
            r15 = r26
            r12.putString(r0, r15)
            java.lang.String r0 = "IABGPP_TCFEU2_VendorLegitimateInterests"
            r7 = r27
            r12.putString(r0, r7)
            r16 = r7
            goto L_0x04a9
        L_0x0492:
            r9 = r19
            r14 = r20
            r13 = r24
            r15 = r26
            r7 = r27
            r1 = r34
            r2 = r35
            r3 = r9
            r4 = r13
            r5 = r14
            r6 = r15
            r16 = r7
            k(r1, r2, r3, r4, r5, r6, r7)
        L_0x04a9:
            if (r36 == 0) goto L_0x04ba
            if (r37 == 0) goto L_0x04ba
            r1 = r34
            r2 = r35
            r3 = r9
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            k(r1, r2, r3, r4, r5, r6, r7)
        L_0x04ba:
            java.lang.String r0 = r11.toString()
            java.lang.String r1 = ","
            java.lang.String r0 = r0.replace(r1, r10)
            java.lang.String r1 = "\""
            java.lang.String r0 = r0.replace(r1, r10)
            java.lang.String r1 = "["
            java.lang.String r0 = r0.replace(r1, r10)
            java.lang.String r1 = "]"
            java.lang.String r0 = r0.replace(r1, r10)
            java.lang.String r0 = d(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e.a0.g(org.json.JSONObject, android.content.SharedPreferences$Editor, boolean, boolean):java.lang.String");
    }

    public static JSONObject i(@NonNull Context context, @NonNull SharedPreferences sharedPreferences) {
        JSONObject jSONObject = new JSONObject();
        Map<String, Integer> map = new b(context).f16180b;
        if (map.keySet().isEmpty()) {
            return jSONObject;
        }
        for (String next : map.keySet()) {
            if (!c.o(next)) {
                Integer num = map.get(next);
                if (Objects.equals(num, b.f16177d)) {
                    jSONObject.put(next, sharedPreferences.getInt(next, -1));
                } else if (Objects.equals(num, b.f16178e)) {
                    jSONObject.put(next, sharedPreferences.getString(next, ""));
                }
            }
        }
        return jSONObject;
    }

    public static void j(SharedPreferences.Editor editor) {
        editor.remove("IABTCF_PublisherRestrictions1");
        editor.remove("IABTCF_PublisherRestrictions2");
        editor.remove("IABTCF_PublisherRestrictions3");
        editor.remove("IABTCF_PublisherRestrictions4");
        editor.remove("IABTCF_PublisherRestrictions5");
        editor.remove("IABTCF_PublisherRestrictions6");
        editor.remove("IABTCF_PublisherRestrictions7");
        editor.remove("IABTCF_PublisherRestrictions8");
        editor.remove("IABTCF_PublisherRestrictions9");
        editor.remove("IABTCF_PublisherRestrictions10");
        editor.apply();
    }

    public static void k(JSONObject jSONObject, SharedPreferences.Editor editor, String str, String str2, String str3, String str4, String str5) {
        String str6;
        int i10;
        editor.putInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, jSONObject.getInt("gdprApplies"));
        editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKID, jSONObject.getInt("CmpId"));
        editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, jSONObject.getInt("CmpVersion"));
        editor.putInt(OTIABTCFKeys.IABTCF_POLICYVERSION, jSONObject.getInt("TcfPolicyVersion"));
        if (f10981c) {
            i10 = jSONObject.getInt("UseNonStandardStacks");
            str6 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
        } else {
            i10 = jSONObject.getInt("UseNonStandardStacks");
            str6 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
        }
        editor.putInt(str6, i10);
        editor.putString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, str);
        editor.putString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, str2);
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, str2);
        editor.putString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, str3);
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, str3);
        editor.putInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, jSONObject.getInt("PurposeOneTreatment"));
        editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCC, jSONObject.getString("PublisherCC"));
        editor.putString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, str4);
        editor.putString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, str5);
    }

    public static boolean l(JSONArray jSONArray, Integer num) {
        int i10 = 0;
        while (i10 < jSONArray.length()) {
            try {
                if (jSONArray.getInt(i10) == num.intValue()) {
                    return true;
                }
                i10++;
            } catch (JSONException e10) {
                OTLogger.a(6, "TCF2Encoder", "error while getting Array Integer : " + e10.getMessage());
            }
        }
        return false;
    }

    public static String m(String str) {
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList(Arrays.asList(new String[]{"A", "B", "C", "D", "E", mpsrvConstants.PYRGenderFemale, RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "I", "J", "K", "L", mpsrvConstants.PYRGenderMale, "N", "O", "P", "Q", "R", "S", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "U", "V", "W", "X", "Y", "Z"}));
        for (int i10 = 0; i10 < upperCase.length(); i10++) {
            sb2.append(c(Integer.valueOf(arrayList.indexOf(String.valueOf(upperCase.charAt(i10)))), 6));
        }
        return sb2.toString();
    }

    public static String n(JSONArray jSONArray, Integer num) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < num.intValue()) {
            i10++;
            sb2.append(l(jSONArray, Integer.valueOf(i10)) ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
        }
        return sb2.toString();
    }

    public static String o(JSONObject jSONObject, SharedPreferences.Editor editor, boolean z10, boolean z11) {
        String str;
        String str2;
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(c(3, 3));
        jSONArray.put(n(jSONObject.getJSONArray("PurposesConsent"), 24));
        jSONArray.put(n(jSONObject.getJSONArray("PurposesLITransparency"), 24));
        int i10 = jSONObject.getInt("NumCustomPurposes");
        jSONArray.put(c(Integer.valueOf(i10), 6));
        if (z10) {
            str2 = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS;
            str = OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
        } else {
            str = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS;
            str2 = OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS;
        }
        if (i10 > 0) {
            jSONArray.put(n(jSONObject.getJSONArray("CustomPurposesConsent"), Integer.valueOf(i10)));
            editor.putString(str2, jSONArray.getString(jSONArray.length() - 1));
            if (z10 && z11) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, jSONArray.getString(jSONArray.length() - 1));
            }
            jSONArray.put(n(jSONObject.getJSONArray("CustomPurposesLITransparency"), Integer.valueOf(i10)));
            editor.putString(str, jSONArray.getString(jSONArray.length() - 1));
            if (z10 && z11) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, jSONArray.getString(jSONArray.length() - 1));
            }
        } else {
            editor.putString(str2, "");
            editor.putString(str, "");
            if (z10 && z11) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, "");
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, "");
            }
        }
        return d(jSONArray.toString().replace(",", "").replace("\"", "").replace("[", "").replace("]", ""));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: android.content.SharedPreferences} */
    /* JADX WARNING: type inference failed for: r5v3, types: [android.content.SharedPreferences] */
    /* JADX WARNING: type inference failed for: r5v4 */
    /* JADX WARNING: type inference failed for: r7v5, types: [h.f] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0097  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String f(org.json.JSONObject r10, android.content.Context r11) {
        /*
            r9 = this;
            java.lang.String r0 = "OTT_DEFAULT_USER"
            java.lang.String r1 = "IABTCF_TCString"
            android.content.SharedPreferences r2 = android.preference.PreferenceManager.getDefaultSharedPreferences(r11)
            r3 = 0
            android.content.SharedPreferences$Editor r4 = r2.edit()     // Catch:{ all -> 0x0094 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0091 }
            r5.<init>()     // Catch:{ all -> 0x0091 }
            java.lang.String r6 = "com.onetrust.otpublishers.headless.preference"
            r5.append(r6)     // Catch:{ all -> 0x0091 }
            r5.append(r0)     // Catch:{ all -> 0x0091 }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0091 }
            r6 = 0
            android.content.SharedPreferences r5 = r11.getSharedPreferences(r5, r6)     // Catch:{ all -> 0x0091 }
            h.d r7 = new h.d     // Catch:{ all -> 0x0091 }
            r7.<init>(r11, r0, r6)     // Catch:{ all -> 0x0091 }
            android.content.SharedPreferences r0 = r7.a()     // Catch:{ all -> 0x0091 }
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0091 }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x0091 }
            java.lang.String r8 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r0 = r0.getString(r8, r7)     // Catch:{ all -> 0x0091 }
            boolean r0 = e.x.v(r0, r6)     // Catch:{ all -> 0x0091 }
            if (r0 == 0) goto L_0x004e
            r0 = 1
            java.lang.String r3 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r7 = ""
            java.lang.String r3 = r5.getString(r3, r7)     // Catch:{ all -> 0x0091 }
            h.f r7 = new h.f     // Catch:{ all -> 0x0091 }
            r7.<init>(r11, r5, r3)     // Catch:{ all -> 0x0091 }
            r3 = r7
            goto L_0x004f
        L_0x004e:
            r0 = 0
        L_0x004f:
            y.b r7 = new y.b     // Catch:{ all -> 0x0091 }
            r7.<init>(r11)     // Catch:{ all -> 0x0091 }
            if (r0 == 0) goto L_0x0057
            r5 = r3
        L_0x0057:
            java.lang.String r11 = "OT_GPP_IS_ENABLED"
            boolean r11 = r5.getBoolean(r11, r6)     // Catch:{ all -> 0x0091 }
            boolean r0 = r2.contains(r1)     // Catch:{ all -> 0x0091 }
            java.lang.String r2 = g(r10, r4, r11, r0)     // Catch:{ all -> 0x0091 }
            java.lang.String r10 = o(r10, r4, r11, r0)     // Catch:{ all -> 0x0091 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0091 }
            r3.<init>()     // Catch:{ all -> 0x0091 }
            r3.append(r2)     // Catch:{ all -> 0x0091 }
            java.lang.String r2 = "."
            r3.append(r2)     // Catch:{ all -> 0x0091 }
            r3.append(r10)     // Catch:{ all -> 0x0091 }
            java.lang.String r10 = r3.toString()     // Catch:{ all -> 0x0091 }
            if (r11 == 0) goto L_0x0082
            java.lang.String r2 = "IABGPP_2_String"
            goto L_0x0083
        L_0x0082:
            r2 = r1
        L_0x0083:
            r4.putString(r2, r10)     // Catch:{ all -> 0x0091 }
            if (r11 == 0) goto L_0x008d
            if (r0 == 0) goto L_0x008d
            r4.putString(r1, r10)     // Catch:{ all -> 0x0091 }
        L_0x008d:
            r4.apply()
            return r10
        L_0x0091:
            r10 = move-exception
            r3 = r4
            goto L_0x0095
        L_0x0094:
            r10 = move-exception
        L_0x0095:
            if (r3 == 0) goto L_0x009a
            r3.apply()
        L_0x009a:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: e.a0.f(org.json.JSONObject, android.content.Context):java.lang.String");
    }

    public JSONObject h(Context context) {
        f fVar;
        boolean z10;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        JSONObject jSONObject = new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
            z10 = false;
        }
        new b(context);
        if (z10) {
            sharedPreferences = fVar;
        }
        if (sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false)) {
            try {
                return i(context, defaultSharedPreferences);
            } catch (JSONException e10) {
                OTLogger.a(6, "TCF2Encoder", "error while getting all string : " + e10.getMessage());
            }
        } else {
            Iterator<String> it = f10980b.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next.endsWith(".int")) {
                    String replace = next.replace(".int", "");
                    jSONObject.put(replace, defaultSharedPreferences.getInt(replace, -1));
                } else if (next.endsWith(".string")) {
                    String replace2 = next.replace(".string", "");
                    jSONObject.put(replace2, defaultSharedPreferences.getString(replace2, ""));
                }
            }
            return jSONObject;
        }
    }
}

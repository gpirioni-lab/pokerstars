package com.onetrust.otpublishers.headless.Public.uiutils;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import e.n;
import e.t;
import h.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class OTVendorUtils {
    public static final String CONSENT_TYPE = "consent";
    public static final String LEGITIMATE_CONSENT_TYPE = "legIntStatus";

    /* renamed from: a  reason: collision with root package name */
    public ItemListener f21420a;

    /* renamed from: b  reason: collision with root package name */
    public JSONObject f21421b = new JSONObject();

    /* renamed from: c  reason: collision with root package name */
    public JSONObject f21422c;

    /* renamed from: d  reason: collision with root package name */
    public JSONObject f21423d = new JSONObject();

    /* renamed from: e  reason: collision with root package name */
    public JSONObject f21424e;

    /* renamed from: f  reason: collision with root package name */
    public JSONObject f21425f;

    /* renamed from: g  reason: collision with root package name */
    public JSONObject f21426g;
    public n generalVendorStatus;

    /* renamed from: h  reason: collision with root package name */
    public JSONObject f21427h;

    /* renamed from: i  reason: collision with root package name */
    public JSONObject f21428i;

    public interface ItemListener {
        void onItemClick(@NonNull String str, boolean z10);
    }

    public OTVendorUtils(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3) {
        if (jSONObject != null) {
            this.f21421b = jSONObject;
        }
        if (jSONObject2 != null) {
            this.f21423d = jSONObject2;
        }
        if (jSONObject3 != null) {
            this.f21425f = jSONObject3;
            this.generalVendorStatus = new n(jSONObject3);
        }
    }

    public static void a(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray) {
        if (jSONObject2.getJSONArray(str2).length() > 0) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (jSONArray.getString(i10).equals(str)) {
                    jSONObject.put(str3, jSONObject2);
                }
            }
        }
    }

    @NonNull
    public static JSONObject getVendorsListObject(@NonNull JSONObject jSONObject, @NonNull String str) {
        return jSONObject.has(str) ? jSONObject.getJSONObject(str) : new JSONObject();
    }

    @Nullable
    public final JSONObject a(@NonNull String str) {
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            return this.f21426g;
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            return this.f21427h;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return this.f21428i;
        }
        return null;
    }

    public final boolean a(@NonNull String str, @NonNull String str2, boolean z10) {
        try {
            JSONObject vendorListWithUserSelection = getVendorListWithUserSelection(str);
            if (!vendorListWithUserSelection.has(str2) || !z10) {
                if (!vendorListWithUserSelection.has(str2) || z10 || vendorListWithUserSelection.getJSONObject(str2).getInt(CONSENT_TYPE) <= -1) {
                    return false;
                }
            } else if (vendorListWithUserSelection.getJSONObject(str2).getInt(LEGITIMATE_CONSENT_TYPE) <= -1) {
                return false;
            }
            return true;
        } catch (Exception e10) {
            OTLogger.a(6, "VendorArray", "unable to get vendor status " + e10.getMessage());
            return false;
        }
    }

    @Nullable
    public final JSONObject b(@NonNull String str) {
        JSONObject a10 = a(str);
        return a10 == null ? OTVendorListMode.GOOGLE.equalsIgnoreCase(str) ? this.f21423d : OTVendorListMode.IAB.equalsIgnoreCase(str) ? this.f21421b : OTVendorListMode.GENERAL.equalsIgnoreCase(str) ? this.f21425f : a10 : a10;
    }

    public void clearValues(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f21421b = jSONObject;
        this.f21422c = null;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        this.f21423d = jSONObject2;
        this.f21424e = null;
        if (this.f21425f == null) {
            this.f21425f = new JSONObject();
            this.generalVendorStatus.f11022a = new JSONObject();
        } else {
            this.f21425f = jSONObject3;
            this.generalVendorStatus.f11022a = jSONObject3;
        }
        this.generalVendorStatus.b((JSONObject) null);
    }

    @NonNull
    public JSONObject getVendorListWithUserSelection(@NonNull String str) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            JSONObject jSONObject = this.f21424e;
            if (jSONObject == null) {
                return this.f21423d;
            }
            return jSONObject;
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            JSONObject jSONObject2 = this.f21422c;
            if (jSONObject2 == null) {
                return this.f21421b;
            }
            return jSONObject2;
        } else {
            n nVar = this.generalVendorStatus;
            JSONObject jSONObject3 = nVar.f11023b;
            if (jSONObject3 == null) {
                return nVar.f11022a;
            }
            return jSONObject3;
        }
    }

    @Nullable
    public JSONObject getVendorListWithUserSelectionWithoutFallback(@NonNull String str) {
        return OTVendorListMode.GOOGLE.equalsIgnoreCase(str) ? this.f21424e : OTVendorListMode.IAB.equalsIgnoreCase(str) ? this.f21422c : this.generalVendorStatus.f11023b;
    }

    @NonNull
    public JSONObject getVendorsByPurpose(@NonNull Map<String, String> map, @Nullable JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        for (Map.Entry next : map.entrySet()) {
            String r10 = t.r((String) next.getKey());
            String str2 = (String) next.getValue();
            str2.hashCode();
            char c10 = 65535;
            switch (str2.hashCode()) {
                case -1962799749:
                    if (str2.equals("IAB2V2_FEATURE")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1707240697:
                    if (str2.equals("IAB2_PURPOSE")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1398924213:
                    if (str2.equals("IAB2V2_SPL_FEATURE")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -1204056157:
                    if (str2.equals("IAB2V2_PURPOSE")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -780650931:
                    if (str2.equals("IAB2V2_STACK")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case -640180621:
                    if (str2.equals("IAB2V2_SPL_PURPOSE")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case -311964241:
                    if (str2.equals("IAB2_SPL_FEATURE")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 304857777:
                    if (str2.equals("IAB2_STACK")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 446779351:
                    if (str2.equals("IAB2_SPL_PURPOSE")) {
                        c10 = 8;
                        break;
                    }
                    break;
                case 1828983007:
                    if (str2.equals("IAB2_FEATURE")) {
                        c10 = 9;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                case 9:
                    str = "features";
                    break;
                case 1:
                case 3:
                    str = "purposes";
                    break;
                case 2:
                case 6:
                    str = "specialFeatures";
                    break;
                case 4:
                case 7:
                    str = "stacks";
                    break;
                case 5:
                case 8:
                    str = "specialPurposes";
                    break;
                default:
                    str = null;
                    break;
            }
            if (str != null) {
                try {
                    a(jSONObject, jSONObject2, r10, str);
                } catch (Exception e10) {
                    OTLogger.a(6, "VendorArray", "Vendors purpose list data error " + e10.getMessage());
                }
            }
        }
        return jSONObject2;
    }

    @NonNull
    public JSONObject getVendorsListObject(@NonNull String str) {
        return OTVendorListMode.GOOGLE.equalsIgnoreCase(str) ? this.f21423d : OTVendorListMode.IAB.equalsIgnoreCase(str) ? this.f21421b : this.f21425f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x005d A[LOOP:0: B:3:0x0008->B:16:0x005d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isAllVendorEnabled(@androidx.annotation.NonNull org.json.JSONObject r9) {
        /*
            r8 = this;
            org.json.JSONArray r0 = r9.names()
            r1 = 0
            if (r0 == 0) goto L_0x0061
            r2 = 0
        L_0x0008:
            int r3 = r0.length()
            r4 = 1
            if (r2 >= r3) goto L_0x0060
            java.lang.String r3 = r0.getString(r2)     // Catch:{ JSONException -> 0x003d }
            org.json.JSONObject r5 = r9.getJSONObject(r3)     // Catch:{ JSONException -> 0x003d }
            java.lang.String r6 = "consent"
            java.lang.String r5 = r5.getString(r6)     // Catch:{ JSONException -> 0x003d }
            java.lang.String r6 = "0"
            boolean r5 = r6.equalsIgnoreCase(r5)     // Catch:{ JSONException -> 0x003d }
            if (r5 == 0) goto L_0x0059
            java.lang.String r5 = "VendorArray"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x003d }
            r6.<init>()     // Catch:{ JSONException -> 0x003d }
            java.lang.String r7 = "consent status 0 for vendorID = "
            r6.append(r7)     // Catch:{ JSONException -> 0x003d }
            r6.append(r3)     // Catch:{ JSONException -> 0x003d }
            java.lang.String r3 = r6.toString()     // Catch:{ JSONException -> 0x003d }
            r6 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r5, r3)     // Catch:{ JSONException -> 0x003d }
            goto L_0x005a
        L_0x003d:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Vendor list data error "
            r4.append(r5)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r4 = 6
            java.lang.String r5 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r5, r3)
        L_0x0059:
            r4 = 0
        L_0x005a:
            if (r4 == 0) goto L_0x005d
            return r1
        L_0x005d:
            int r2 = r2 + 1
            goto L_0x0008
        L_0x0060:
            return r4
        L_0x0061:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.isAllVendorEnabled(org.json.JSONObject):boolean");
    }

    public void refreshList(@NonNull String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str) && (jSONObject2 = this.f21424e) != null) {
            this.f21423d = jSONObject2;
        } else if (!OTVendorListMode.IAB.equalsIgnoreCase(str) || (jSONObject = this.f21422c) == null) {
            this.f21425f = this.generalVendorStatus.f11023b;
        } else {
            this.f21421b = jSONObject;
        }
    }

    public void saveVendorConsentStatus(@NonNull SharedPreferences sharedPreferences, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        if (jSONObject != null) {
            sharedPreferences.edit().putString("OT_IAB_ACTIVE_VENDORLIST", jSONObject.toString()).apply();
        }
        if (jSONObject2 != null) {
            sharedPreferences.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", jSONObject2.toString()).apply();
        }
        n nVar = this.generalVendorStatus;
        nVar.getClass();
        OTLogger.a(4, "GeneralVendors", "General Vendors saved as " + nVar.f11022a);
        sharedPreferences.edit().putString("OT_GENERAL_VENDORS", nVar.f11022a.toString()).apply();
    }

    public void setFilteredList(@NotNull String str, @NotNull JSONObject jSONObject, boolean z10) {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            this.f21427h = jSONObject;
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            this.f21426g = jSONObject;
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            this.f21428i = jSONObject;
        }
        if (z10) {
            updateSelectAllButtonStatus(str);
        }
    }

    public void setSelectAllButtonListener(@Nullable ItemListener itemListener) {
        this.f21420a = itemListener;
    }

    public void setVendorsListObject(@NonNull String str, @NonNull JSONObject jSONObject, boolean z10) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            this.f21423d = jSONObject;
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            this.f21421b = jSONObject;
        } else {
            this.f21425f = jSONObject;
        }
        if (z10) {
            updateSelectAllButtonStatus(str);
        }
    }

    public void updateAllGeneralVendorState(boolean z10, @NonNull String str, @NonNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        JSONArray names;
        if (jSONObject2 != null && (names = jSONObject2.names()) != null) {
            for (int i10 = 0; i10 < names.length(); i10++) {
                try {
                    String string = names.getString(i10);
                    if (jSONObject.has(string)) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                        updateGeneralVendorsConsent(z10, str, jSONObject3);
                        jSONObject.put(string, jSONObject3);
                    }
                } catch (JSONException e10) {
                    OTLogger.a(6, "VendorArray", "error in reading string from JSONObject, error = " + e10.getMessage());
                }
            }
        }
    }

    public void updateAllVendorState(boolean z10, @NonNull String str, @NonNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        JSONArray names;
        if (jSONObject2 != null && (names = jSONObject2.names()) != null) {
            for (int i10 = 0; i10 < names.length(); i10++) {
                try {
                    String string = names.getString(i10);
                    if (jSONObject.has(string)) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                        updateVendorsConsent(z10, str, jSONObject3);
                        jSONObject.put(string, jSONObject3);
                    }
                } catch (JSONException e10) {
                    OTLogger.a(6, "VendorArray", "error in reading string from JSONObject, error = " + e10.getMessage());
                }
            }
        }
    }

    public void updateAllVendorsConsentLocal(@NonNull String str, boolean z10) {
        JSONObject b10;
        JSONObject jSONObject;
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            b10 = b(str);
            jSONObject = this.f21423d;
        } else {
            boolean equalsIgnoreCase = OTVendorListMode.IAB.equalsIgnoreCase(str);
            b10 = b(str);
            if (equalsIgnoreCase) {
                jSONObject = this.f21421b;
            } else {
                updateAllGeneralVendorState(z10, CONSENT_TYPE, this.generalVendorStatus.f11022a, b10);
                return;
            }
        }
        updateAllVendorState(z10, CONSENT_TYPE, jSONObject, b10);
    }

    public void updateGeneralVendorsConsent(boolean z10, @NonNull String str, @NonNull JSONObject jSONObject) {
        if (jSONObject.getInt(str) > -1 && jSONObject.getInt(str) != 2) {
            jSONObject.putOpt(str, z10 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
        }
    }

    public void updateSelectAllButtonStatus(@NonNull String str) {
        JSONObject a10 = a(str);
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (a10 == null) {
                a10 = this.f21425f;
            }
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            if (a10 == null) {
                a10 = this.f21423d;
            }
        } else if (a10 == null) {
            a10 = this.f21421b;
        }
        ItemListener itemListener = this.f21420a;
        if (itemListener != null) {
            itemListener.onItemClick(str, isAllVendorEnabled(a10));
        }
    }

    public void updateVendorConsentStatus(@NonNull String str, @NonNull String str2, boolean z10) {
        try {
            if (a(str, str2, false)) {
                OTLogger.a(4, "VendorArray", "Vendor (" + str2 + ") consent updated to " + z10 + ".");
                a(str, CONSENT_TYPE, str2, z10);
                return;
            }
            OTLogger.a(6, "VendorArray", "Not updated consent for Vendor (" + str2 + "), Consent not configured for this vendor Id.");
        } catch (JSONException e10) {
            OTLogger.a(6, "VendorArray", "JSON exception on category status map put call. Error msg = " + e10.getMessage());
        }
    }

    public void updateVendorConsentStatusBasedOnCategoryStatus(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z10, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            HashMap hashMap = new HashMap();
            hashMap.put(str2, "COOKIE");
            JSONObject jSONObject = new JSONObject(str3);
            if (jSONObject.has(str2)) {
                JSONArray jSONArray = jSONObject.getJSONArray(str2);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    hashMap.put(jSONArray.get(i10).toString(), "COOKIE");
                }
            }
            JSONArray names = b.b(hashMap, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.GENERAL)).names();
            if (names != null) {
                for (int i11 = 0; i11 < names.length(); i11++) {
                    oTPublishersHeadlessSDK.updateVendorConsent(str, names.getString(i11), z10);
                }
            }
        }
    }

    public void updateVendorLegitInterest(@NonNull String str, @NonNull String str2, boolean z10) {
        try {
            if (a(str, str2, true)) {
                a(str, LEGITIMATE_CONSENT_TYPE, str2, z10);
                OTLogger.a(4, "VendorArray", "Vendor (" + str2 + ")  legit interest updated to " + z10 + ".");
                return;
            }
            OTLogger.a(6, "VendorArray", "Not updated LI for Vendor (" + str2 + "), LI not configured for this vendor Id.");
        } catch (JSONException e10) {
            OTLogger.a(6, "VendorArray", "JSON exception on category status map put call. Error msg = " + e10.getMessage());
        }
    }

    public void updateVendorObjectLocalState(@NonNull String str) {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                n nVar = this.generalVendorStatus;
                new JSONObject();
                nVar.f11023b = nVar.f11022a;
            }
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                this.f21424e = this.f21423d;
            }
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str) && getVendorListWithUserSelectionWithoutFallback(str) == null) {
            this.f21422c = this.f21421b;
        }
    }

    public void updateVendorsConsent(boolean z10, @NonNull String str, @NonNull JSONObject jSONObject) {
        if (jSONObject.getInt(str) > -1) {
            jSONObject.putOpt(str, z10 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
        }
    }

    public static void a(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str, @NonNull String str2) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject jSONObject3 = jSONObject.getJSONObject(next);
            Objects.requireNonNull(str2);
            if (str2.equals("purposes")) {
                a(jSONObject2, str, str2, next, jSONObject3, jSONObject3.getJSONArray("purposes"));
                if (jSONObject3.getJSONArray("legIntPurposes").length() > 0 && jSONObject3.getInt(LEGITIMATE_CONSENT_TYPE) >= 0) {
                    for (int i10 = 0; i10 < jSONObject3.getJSONArray("legIntPurposes").length(); i10++) {
                        if (jSONObject3.getJSONArray("legIntPurposes").getString(i10).equals(str)) {
                            jSONObject2.put(next, jSONObject3);
                        }
                    }
                }
            } else {
                a(jSONObject2, str, str2, next, jSONObject3, jSONObject3.getJSONArray(str2));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002b, code lost:
        if (r9 != false) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        if (r9 != false) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0036, code lost:
        r3 = com.google.android.exoplayer2.source.rtsp.SessionDescription.SUPPORTED_SDP_VERSION;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@androidx.annotation.NonNull java.lang.String r6, @androidx.annotation.NonNull java.lang.String r7, @androidx.annotation.NonNull java.lang.String r8, boolean r9) {
        /*
            r5 = this;
            org.json.JSONObject r0 = r5.getVendorsListObject(r6)
            boolean r1 = r0.has(r8)
            java.lang.String r2 = "general"
            if (r1 == 0) goto L_0x003d
            org.json.JSONObject r1 = r0.getJSONObject(r8)
            java.lang.String r3 = "consent"
            boolean r3 = r3.equalsIgnoreCase(r7)
            if (r3 == 0) goto L_0x002e
            boolean r3 = r2.equalsIgnoreCase(r6)
            if (r3 == 0) goto L_0x002e
            boolean r3 = r1.has(r7)
            if (r3 == 0) goto L_0x0045
            int r3 = r1.getInt(r7)
            r4 = 2
            if (r3 == r4) goto L_0x0045
            if (r9 == 0) goto L_0x0036
            goto L_0x0030
        L_0x002e:
            if (r9 == 0) goto L_0x0036
        L_0x0030:
            java.lang.String r3 = "1"
        L_0x0032:
            r1.putOpt(r7, r3)
            goto L_0x0039
        L_0x0036:
            java.lang.String r3 = "0"
            goto L_0x0032
        L_0x0039:
            r0.put(r8, r1)
            goto L_0x0045
        L_0x003d:
            r0 = 5
            java.lang.String r1 = "VendorArray"
            java.lang.String r3 = "update state called for non rendered vendorId."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r1, r3)
        L_0x0045:
            boolean r0 = r2.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x0062
            org.json.JSONObject r6 = r5.getVendorListWithUserSelectionWithoutFallback(r6)
            if (r6 != 0) goto L_0x005c
            e.n r6 = r5.generalVendorStatus
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            org.json.JSONObject r7 = r6.f11022a
            r6.f11023b = r7
        L_0x005c:
            e.n r6 = r5.generalVendorStatus
            r6.a(r8, r9)
            goto L_0x008f
        L_0x0062:
            java.lang.String r0 = "google"
            boolean r0 = r0.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x007a
            org.json.JSONObject r6 = r5.getVendorListWithUserSelectionWithoutFallback(r6)
            if (r6 != 0) goto L_0x0074
            org.json.JSONObject r6 = r5.f21423d
            r5.f21424e = r6
        L_0x0074:
            org.json.JSONObject r6 = r5.f21424e
        L_0x0076:
            a((org.json.JSONObject) r6, (java.lang.String) r7, (java.lang.String) r8, (boolean) r9)
            goto L_0x008f
        L_0x007a:
            java.lang.String r0 = "iab"
            boolean r0 = r0.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x008f
            org.json.JSONObject r6 = r5.getVendorListWithUserSelectionWithoutFallback(r6)
            if (r6 != 0) goto L_0x008c
            org.json.JSONObject r6 = r5.f21421b
            r5.f21422c = r6
        L_0x008c:
            org.json.JSONObject r6 = r5.f21422c
            goto L_0x0076
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.a(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    public static void a(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, boolean z10) {
        if (jSONObject.has(str2)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
            jSONObject2.putOpt(str, z10 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
            jSONObject.put(str2, jSONObject2);
            return;
        }
        OTLogger.a(5, "VendorArray", "update state called for non rendered vendorId.");
    }
}

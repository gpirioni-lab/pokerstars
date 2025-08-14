package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzu;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final String f8652a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f8653b;

    /* renamed from: c  reason: collision with root package name */
    private final String f8654c;

    /* renamed from: d  reason: collision with root package name */
    private final String f8655d;

    /* renamed from: e  reason: collision with root package name */
    private final String f8656e;

    /* renamed from: f  reason: collision with root package name */
    private final String f8657f;

    /* renamed from: g  reason: collision with root package name */
    private final String f8658g;

    /* renamed from: h  reason: collision with root package name */
    private final String f8659h;

    /* renamed from: i  reason: collision with root package name */
    private final String f8660i;

    /* renamed from: j  reason: collision with root package name */
    private final String f8661j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private final String f8662k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private final List f8663l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private final List f8664m;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f8665a;

        /* renamed from: b  reason: collision with root package name */
        private final long f8666b;

        /* renamed from: c  reason: collision with root package name */
        private final String f8667c;

        /* renamed from: d  reason: collision with root package name */
        private final String f8668d;

        /* renamed from: e  reason: collision with root package name */
        private final String f8669e;

        /* renamed from: f  reason: collision with root package name */
        private final zzu f8670f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private final Long f8671g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private final s f8672h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        private final u f8673i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        private final t f8674j;

        a(JSONObject jSONObject) throws JSONException {
            Long l10;
            s sVar;
            u uVar;
            this.f8665a = jSONObject.optString("formattedPrice");
            this.f8666b = jSONObject.optLong("priceAmountMicros");
            this.f8667c = jSONObject.optString("priceCurrencyCode");
            this.f8668d = jSONObject.optString("offerIdToken");
            this.f8669e = jSONObject.optString("offerId");
            jSONObject.optInt("offerType");
            JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.getString(i10));
                }
            }
            this.f8670f = zzu.zzj(arrayList);
            t tVar = null;
            if (jSONObject.has("fullPriceMicros")) {
                l10 = Long.valueOf(jSONObject.optLong("fullPriceMicros"));
            } else {
                l10 = null;
            }
            this.f8671g = l10;
            JSONObject optJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            if (optJSONObject == null) {
                sVar = null;
            } else {
                sVar = new s(optJSONObject);
            }
            this.f8672h = sVar;
            JSONObject optJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            if (optJSONObject2 == null) {
                uVar = null;
            } else {
                uVar = new u(optJSONObject2);
            }
            this.f8673i = uVar;
            JSONObject optJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f8674j = optJSONObject3 != null ? new t(optJSONObject3) : tVar;
        }

        public long a() {
            return this.f8666b;
        }

        @NonNull
        public String b() {
            return this.f8667c;
        }

        @NonNull
        public final String c() {
            return this.f8668d;
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f8675a;

        /* renamed from: b  reason: collision with root package name */
        private final long f8676b;

        /* renamed from: c  reason: collision with root package name */
        private final String f8677c;

        /* renamed from: d  reason: collision with root package name */
        private final String f8678d;

        /* renamed from: e  reason: collision with root package name */
        private final int f8679e;

        /* renamed from: f  reason: collision with root package name */
        private final int f8680f;

        b(JSONObject jSONObject) {
            this.f8678d = jSONObject.optString("billingPeriod");
            this.f8677c = jSONObject.optString("priceCurrencyCode");
            this.f8675a = jSONObject.optString("formattedPrice");
            this.f8676b = jSONObject.optLong("priceAmountMicros");
            this.f8680f = jSONObject.optInt("recurrenceMode");
            this.f8679e = jSONObject.optInt("billingCycleCount");
        }
    }

    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final List f8681a;

        c(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                    if (optJSONObject != null) {
                        arrayList.add(new b(optJSONObject));
                    }
                }
            }
            this.f8681a = arrayList;
        }
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f8682a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f8683b;

        /* renamed from: c  reason: collision with root package name */
        private final String f8684c;

        /* renamed from: d  reason: collision with root package name */
        private final c f8685d;

        /* renamed from: e  reason: collision with root package name */
        private final List f8686e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private final r f8687f;

        d(JSONObject jSONObject) throws JSONException {
            this.f8682a = jSONObject.optString("basePlanId");
            String optString = jSONObject.optString("offerId");
            r rVar = null;
            this.f8683b = true == optString.isEmpty() ? null : optString;
            this.f8684c = jSONObject.getString("offerIdToken");
            this.f8685d = new c(jSONObject.getJSONArray("pricingPhases"));
            JSONObject optJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f8687f = optJSONObject != null ? new r(optJSONObject) : rVar;
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.getString(i10));
                }
            }
            this.f8686e = arrayList;
        }
    }

    f(String str) throws JSONException {
        ArrayList arrayList;
        this.f8652a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f8653b = jSONObject;
        String optString = jSONObject.optString(WebComponentsConstants.PRODUCT_ID);
        this.f8654c = optString;
        String optString2 = jSONObject.optString(SessionDescription.ATTR_TYPE);
        this.f8655d = optString2;
        if (TextUtils.isEmpty(optString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        } else if (!TextUtils.isEmpty(optString2)) {
            this.f8656e = jSONObject.optString("title");
            this.f8657f = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            this.f8658g = jSONObject.optString(OTUXParamsKeys.OT_UX_DESCRIPTION);
            this.f8660i = jSONObject.optString("packageDisplayName");
            this.f8661j = jSONObject.optString("iconUrl");
            this.f8659h = jSONObject.optString("skuDetailsToken");
            this.f8662k = jSONObject.optString("serializedDocid");
            JSONArray optJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
            if (optJSONArray != null) {
                ArrayList arrayList2 = new ArrayList();
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList2.add(new d(optJSONArray.getJSONObject(i10)));
                }
                this.f8663l = arrayList2;
            } else {
                if (optString2.equals("subs") || optString2.equals("play_pass_subs")) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = null;
                }
                this.f8663l = arrayList;
            }
            JSONObject optJSONObject = this.f8653b.optJSONObject("oneTimePurchaseOfferDetails");
            JSONArray optJSONArray2 = this.f8653b.optJSONArray("oneTimePurchaseOfferDetailsList");
            ArrayList arrayList3 = new ArrayList();
            if (optJSONArray2 != null) {
                for (int i11 = 0; i11 < optJSONArray2.length(); i11++) {
                    arrayList3.add(new a(optJSONArray2.getJSONObject(i11)));
                }
                this.f8664m = arrayList3;
            } else if (optJSONObject != null) {
                arrayList3.add(new a(optJSONObject));
                this.f8664m = arrayList3;
            } else {
                this.f8664m = null;
            }
        } else {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
    }

    @Nullable
    public a a() {
        List list = this.f8664m;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (a) this.f8664m.get(0);
    }

    @NonNull
    public String b() {
        return this.f8654c;
    }

    @NonNull
    public String c() {
        return this.f8655d;
    }

    @NonNull
    public final String d() {
        return this.f8653b.optString(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME);
    }

    /* access modifiers changed from: package-private */
    public final String e() {
        return this.f8659h;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        return TextUtils.equals(this.f8652a, ((f) obj).f8652a);
    }

    @Nullable
    public String f() {
        return this.f8662k;
    }

    public int hashCode() {
        return this.f8652a.hashCode();
    }

    @NonNull
    public String toString() {
        String str = this.f8652a;
        String obj = this.f8653b.toString();
        String str2 = this.f8654c;
        String str3 = this.f8655d;
        String str4 = this.f8656e;
        String str5 = this.f8659h;
        String valueOf = String.valueOf(this.f8663l);
        return "ProductDetails{jsonString='" + str + "', parsedJson=" + obj + ", productId='" + str2 + "', productType='" + str3 + "', title='" + str4 + "', productDetailsToken='" + str5 + "', subscriptionOfferDetails=" + valueOf + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}

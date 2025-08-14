package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import org.json.JSONObject;

@Deprecated
public class SkuDetails {

    /* renamed from: a  reason: collision with root package name */
    private final String f8571a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f8572b;

    @NonNull
    public String a() {
        return this.f8572b.optString(WebComponentsConstants.PRODUCT_ID);
    }

    @NonNull
    public String b() {
        return this.f8572b.optString(SessionDescription.ATTR_TYPE);
    }

    public int c() {
        return this.f8572b.optInt("offer_type");
    }

    @NonNull
    public String d() {
        return this.f8572b.optString("offer_id");
    }

    @NonNull
    public String e() {
        String optString = this.f8572b.optString("offerIdToken");
        if (optString.isEmpty()) {
            return this.f8572b.optString("offer_id_token");
        }
        return optString;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuDetails)) {
            return false;
        }
        return TextUtils.equals(this.f8571a, ((SkuDetails) obj).f8571a);
    }

    @NonNull
    public final String f() {
        return this.f8572b.optString(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME);
    }

    @NonNull
    public String g() {
        return this.f8572b.optString("serializedDocid");
    }

    /* access modifiers changed from: package-private */
    public final String h() {
        return this.f8572b.optString("skuDetailsToken");
    }

    public int hashCode() {
        return this.f8571a.hashCode();
    }

    @NonNull
    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.f8571a));
    }
}

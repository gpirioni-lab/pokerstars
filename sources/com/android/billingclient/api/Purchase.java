package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Purchase {

    /* renamed from: a  reason: collision with root package name */
    private final String f8568a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8569b;

    /* renamed from: c  reason: collision with root package name */
    private final JSONObject f8570c;

    public Purchase(@NonNull String str, @NonNull String str2) throws JSONException {
        this.f8568a = str;
        this.f8569b = str2;
        this.f8570c = new JSONObject(str);
    }

    private final ArrayList g() {
        ArrayList arrayList = new ArrayList();
        if (this.f8570c.has("productIds")) {
            JSONArray optJSONArray = this.f8570c.optJSONArray("productIds");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.optString(i10));
                }
            }
        } else if (this.f8570c.has(WebComponentsConstants.PRODUCT_ID)) {
            arrayList.add(this.f8570c.optString(WebComponentsConstants.PRODUCT_ID));
        }
        return arrayList;
    }

    @NonNull
    public String a() {
        return this.f8568a;
    }

    @NonNull
    public List<String> b() {
        return g();
    }

    public int c() {
        return this.f8570c.optInt("purchaseState", 1) != 4 ? 1 : 2;
    }

    @NonNull
    public String d() {
        JSONObject jSONObject = this.f8570c;
        return jSONObject.optString("token", jSONObject.optString(WebComponentsConstants.PURCHASE_TOKEN));
    }

    @NonNull
    public String e() {
        return this.f8569b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purchase)) {
            return false;
        }
        Purchase purchase = (Purchase) obj;
        if (!TextUtils.equals(this.f8568a, purchase.a()) || !TextUtils.equals(this.f8569b, purchase.e())) {
            return false;
        }
        return true;
    }

    public boolean f() {
        return this.f8570c.optBoolean("acknowledged", true);
    }

    public int hashCode() {
        return this.f8568a.hashCode();
    }

    @NonNull
    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f8568a));
    }
}

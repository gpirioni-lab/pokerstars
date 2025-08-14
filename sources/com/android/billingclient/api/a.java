package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import z4.j0;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f8573a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f8574b;

    /* renamed from: c  reason: collision with root package name */
    private final List f8575c;

    /* renamed from: com.android.billingclient.api.a$a  reason: collision with other inner class name */
    public static class C0129a {

        /* renamed from: a  reason: collision with root package name */
        private final String f8576a;

        /* renamed from: b  reason: collision with root package name */
        private final String f8577b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f8578c;

        /* synthetic */ C0129a(JSONObject jSONObject, j0 j0Var) {
            this.f8576a = jSONObject.optString(WebComponentsConstants.PRODUCT_ID);
            this.f8577b = jSONObject.optString("productType");
            String optString = jSONObject.optString("offerToken");
            this.f8578c = true == optString.isEmpty() ? null : optString;
        }

        @NonNull
        public String a() {
            return this.f8576a;
        }

        @Nullable
        public String b() {
            return this.f8578c;
        }

        @NonNull
        public String c() {
            return this.f8577b;
        }

        public final boolean equals(@Nullable Object obj) {
            String str;
            String b10;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0129a)) {
                return false;
            }
            C0129a aVar = (C0129a) obj;
            if (!this.f8576a.equals(aVar.a()) || !this.f8577b.equals(aVar.c()) || ((str = this.f8578c) != (b10 = aVar.b()) && (str == null || !str.equals(b10)))) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f8576a, this.f8577b, this.f8578c});
        }

        @NonNull
        public final String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", new Object[]{this.f8576a, this.f8577b, this.f8578c});
        }
    }

    a(String str) throws JSONException {
        this.f8573a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f8574b = jSONObject;
        JSONArray optJSONArray = jSONObject.optJSONArray("products");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null) {
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i10);
                if (optJSONObject != null) {
                    arrayList.add(new C0129a(optJSONObject, (j0) null));
                }
            }
        }
        this.f8575c = arrayList;
    }
}

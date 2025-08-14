package com.liveperson.api.response.model;

import a7.a;
import gb.z0;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

public class f extends d {

    /* renamed from: j  reason: collision with root package name */
    private long f18010j;

    /* renamed from: k  reason: collision with root package name */
    public p f18011k;

    /* renamed from: l  reason: collision with root package name */
    public g f18012l;

    /* renamed from: m  reason: collision with root package name */
    public long f18013m;

    /* renamed from: n  reason: collision with root package name */
    public String f18014n;

    public f(JSONObject jSONObject, String str) throws JSONException, a {
        super(jSONObject, str);
        boolean z10;
        this.f18010j = jSONObject.optLong("metaDataLastUpdateTs", -1);
        if (this.f18003c != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        z0.G1(z10);
        this.f18011k = null;
        JSONObject optJSONObject = jSONObject.optJSONObject("ttr");
        if (optJSONObject != null) {
            this.f18011k = new p(optJSONObject);
        }
        this.f18012l = null;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("delay");
        if (optJSONObject2 != null) {
            this.f18012l = new g(optJSONObject2);
        }
        this.f18014n = jSONObject.optString("brandId");
        this.f18013m = jSONObject.optLong("manualETTR", -1);
    }

    public String toString() {
        return Arrays.toString(this.f18008h);
    }
}

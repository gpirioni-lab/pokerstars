package com.liveperson.api.response.model;

import android.net.Uri;
import org.json.JSONObject;

public class n {

    /* renamed from: a  reason: collision with root package name */
    public String f18051a;

    /* renamed from: b  reason: collision with root package name */
    public String f18052b;

    public n(JSONObject jSONObject) {
        this.f18051a = jSONObject.optString("temp_url_sig");
        this.f18052b = jSONObject.optString("temp_url_expires");
    }

    public void a(Uri.Builder builder) {
        builder.appendQueryParameter("temp_url_sig", this.f18051a);
        builder.appendQueryParameter("temp_url_expires", this.f18052b);
    }

    public n(Uri uri) {
        this.f18051a = uri.getQueryParameter("temp_url_sig");
        this.f18052b = uri.getQueryParameter("temp_url_expires");
    }
}

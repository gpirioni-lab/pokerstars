package com.liveperson.api.response.model;

import org.json.JSONException;
import org.json.JSONObject;

public class g {

    /* renamed from: a  reason: collision with root package name */
    public String f18015a;

    /* renamed from: b  reason: collision with root package name */
    public long f18016b;

    public g(JSONObject jSONObject) throws JSONException {
        this.f18015a = jSONObject.getString(SessionDescription.ATTR_TYPE);
        this.f18016b = jSONObject.getLong("tillWhen");
    }
}

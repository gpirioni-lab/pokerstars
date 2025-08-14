package com.liveperson.api.response.model;

import org.json.JSONException;
import org.json.JSONObject;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f17998a;

    /* renamed from: b  reason: collision with root package name */
    public o f17999b;

    public a(JSONObject jSONObject) throws JSONException, a7.a {
        this.f17998a = jSONObject.getString(SessionDescription.ATTR_TYPE);
        this.f17999b = new o(jSONObject.getJSONObject("result"));
    }
}

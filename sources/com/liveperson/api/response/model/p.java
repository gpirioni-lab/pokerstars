package com.liveperson.api.response.model;

import org.json.JSONObject;

public class p {

    /* renamed from: a  reason: collision with root package name */
    public String f18056a;

    /* renamed from: b  reason: collision with root package name */
    public int f18057b;

    public p(JSONObject jSONObject) {
        this.f18056a = jSONObject.optString("ttrType");
        this.f18057b = jSONObject.optInt("value", -1);
    }
}

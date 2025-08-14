package com.liveperson.api.response.model;

import android.text.TextUtils;
import org.json.JSONObject;

public abstract class k {

    /* renamed from: a  reason: collision with root package name */
    public a f18040a = a.MESSAGING;

    public enum a {
        MESSAGING,
        COBROWSE;

        public static a parse(String str) {
            a aVar = MESSAGING;
            if (!TextUtils.isEmpty(str)) {
                for (a aVar2 : values()) {
                    if (aVar2.name().equalsIgnoreCase(str)) {
                        aVar = aVar2;
                    }
                }
            }
            return aVar;
        }
    }

    protected k() {
    }

    public static i a(JSONObject jSONObject, String str) {
        if (a.COBROWSE == a.parse(jSONObject.optString("channelType"))) {
            return new b(jSONObject, str);
        }
        return new i(jSONObject, str);
    }

    public a b() {
        return this.f18040a;
    }

    protected k(JSONObject jSONObject) {
        a parse = a.parse(jSONObject.optString("channelType"));
        a aVar = a.COBROWSE;
        if (aVar == parse) {
            this.f18040a = aVar;
        }
    }
}

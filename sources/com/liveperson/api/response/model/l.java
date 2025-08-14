package com.liveperson.api.response.model;

import com.liveperson.api.response.model.m;
import org.json.JSONException;
import org.json.JSONObject;
import r7.a;
import u7.c;

public class l {

    /* renamed from: a  reason: collision with root package name */
    public String f18041a;

    /* renamed from: b  reason: collision with root package name */
    public m.b f18042b;

    public static l a(JSONObject jSONObject) {
        if (jSONObject == null) {
            c.f17176a.a("OriginatorMetadata", "fromJson: no OriginatorMetadata content");
            return null;
        }
        l lVar = new l();
        try {
            lVar.f18041a = jSONObject.getString(TtmlNode.ATTR_ID);
            lVar.f18042b = m.b.valueOf(jSONObject.getString("role"));
            return lVar;
        } catch (JSONException e10) {
            c.f17176a.e("OriginatorMetadata", a.ERR_00000059, "fromJson: missing mandatory information", e10);
            return null;
        }
    }
}

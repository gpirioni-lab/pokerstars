package com.liveperson.api.response.model;

import a7.a;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

public class o {

    /* renamed from: a  reason: collision with root package name */
    public String f18053a;

    /* renamed from: b  reason: collision with root package name */
    public long f18054b;

    /* renamed from: c  reason: collision with root package name */
    public f f18055c;

    public o(JSONObject jSONObject) throws JSONException, a {
        String optString = jSONObject.optString("convId");
        this.f18053a = optString;
        if (!TextUtils.isEmpty(optString)) {
            this.f18055c = null;
            JSONObject optJSONObject = jSONObject.optJSONObject("conversationDetails");
            if (optJSONObject != null) {
                this.f18055c = new f(optJSONObject, this.f18053a);
                this.f18054b = 0;
                return;
            }
            return;
        }
        throw new a("no conversation id");
    }

    public String toString() {
        return "{ conversationId: " + this.f18053a + ", conversationDetails: " + this.f18055c + " }";
    }
}

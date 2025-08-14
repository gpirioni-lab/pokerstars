package com.geocomply.internal;

import org.json.JSONException;
import org.json.JSONObject;

public final class BuildConfig {
    private String BuildConfig = "";
    private String getCode = "";
    private String valueOf = "";
    private String values = "";

    public final void CancelReason(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("errorCode")) {
            this.BuildConfig = jSONObject.getString("errorCode");
        }
        if (jSONObject.has("errorMessage")) {
            this.valueOf = jSONObject.getString("errorMessage");
        }
        if (jSONObject.has("dependencyErrorCode")) {
            this.getCode = jSONObject.getString("dependencyErrorCode");
        }
        if (jSONObject.has("troubleshooter")) {
            this.values = jSONObject.getString("troubleshooter");
        }
    }

    public final String getCode() {
        return this.getCode;
    }

    public final String values() {
        return this.valueOf;
    }

    public final String CancelReason() {
        return this.BuildConfig;
    }
}

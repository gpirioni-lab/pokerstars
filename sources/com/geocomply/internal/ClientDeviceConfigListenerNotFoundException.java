package com.geocomply.internal;

import org.json.JSONException;
import org.json.JSONObject;

public final class ClientDeviceConfigListenerNotFoundException {
    private long getCode = 0;

    public final void getCode(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("expiryDate")) {
            this.getCode = jSONObject.getLong("expiryDate");
        }
    }

    public final long valueOf() {
        return this.getCode;
    }
}

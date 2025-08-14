package com.liveperson.api.response.model;

import com.liveperson.api.response.model.k;
import org.json.JSONObject;

public class b extends i {

    /* renamed from: p  reason: collision with root package name */
    public final String f18000p;

    protected b(JSONObject jSONObject, String str) {
        super(jSONObject, str);
        String str2;
        if (k.a.COBROWSE.equals(this.f18040a)) {
            JSONObject optJSONObject = jSONObject.optJSONObject("metaData");
            if (optJSONObject != null) {
                str2 = optJSONObject.toString();
            } else {
                str2 = null;
            }
            this.f18000p = str2;
            return;
        }
        throw new IllegalArgumentException("Channel passed to CobrowseDialogData was not ChannelType.COBROWSE!");
    }
}

package com.liveperson.api.response.model;

import android.text.TextUtils;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.api.response.model.m;
import f7.a;
import f7.b;
import f7.c;
import f7.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public m f18001a;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    private c f18002b;

    /* renamed from: c  reason: collision with root package name */
    protected c f18003c;

    /* renamed from: d  reason: collision with root package name */
    public long f18004d;

    /* renamed from: e  reason: collision with root package name */
    public long f18005e;

    /* renamed from: f  reason: collision with root package name */
    public a f18006f;

    /* renamed from: g  reason: collision with root package name */
    public b f18007g;

    /* renamed from: h  reason: collision with root package name */
    public i[] f18008h;

    /* renamed from: i  reason: collision with root package name */
    public String f18009i;

    public d(JSONObject jSONObject, String str) throws JSONException, a7.a {
        this.f18005e = jSONObject.optLong("endTs", -1);
        this.f18004d = jSONObject.optLong("startTs", -1);
        str = str == null ? jSONObject.optString("convId") : str;
        this.f18009i = str;
        if (this.f18004d == 0 || this.f18005e == 0) {
            throw new a7.a("Bad startTs/endTs " + this.f18004d + " / " + this.f18005e);
        }
        d(jSONObject);
        this.f18006f = new a(jSONObject);
        JSONArray optJSONArray = jSONObject.optJSONArray("participants");
        if (optJSONArray != null) {
            c(optJSONArray);
        }
        b(jSONObject);
        JSONArray optJSONArray2 = jSONObject.optJSONArray("dialogs");
        optJSONArray2 = optJSONArray2 == null ? new JSONArray() : optJSONArray2;
        if (!TextUtils.isEmpty(str)) {
            this.f18008h = new i[optJSONArray2.length()];
            for (int i10 = 0; i10 < optJSONArray2.length(); i10++) {
                i a10 = k.a(optJSONArray2.getJSONObject(i10), str);
                if (a10.f18031o == null) {
                    a10.f18031o = this.f18007g;
                }
                if (a10.f18018b == null) {
                    a10.f(f.parse(a()));
                }
                this.f18008h[i10] = a10;
            }
            return;
        }
        throw new a7.a("Empty conversation id");
    }

    private void b(JSONObject jSONObject) {
        this.f18007g = b.CONSUMER;
        String optString = jSONObject.optString("closeReason");
        if (optString != null && !TextUtils.isEmpty(optString) && !optString.equals("null")) {
            this.f18007g = b.valueOf(optString);
        }
    }

    private void c(JSONArray jSONArray) {
        this.f18001a = new m();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i10);
                String optString = jSONObject.optString(TtmlNode.ATTR_ID);
                m.b participantRole = m.b.getParticipantRole(jSONObject.optString("role"));
                if (!(participantRole == null || optString == null)) {
                    this.f18001a.b(new String[]{optString}, participantRole);
                }
            } catch (Exception e10) {
                u7.c.f17176a.e("ConversationHistoryDetails", r7.a.ERR_00000069, "Failed to parse participants list.", e10);
            }
        }
    }

    private void d(JSONObject jSONObject) {
        if (jSONObject.has("stage")) {
            this.f18003c = c.parse(jSONObject.optString("stage"));
            u7.c cVar = u7.c.f17176a;
            cVar.a("ConversationHistoryDetails", "This JSON has stage field! JSON: " + jSONObject);
        } else {
            u7.c.f17176a.d("ConversationHistoryDetails", r7.a.ERR_0000006A, "This JSON has NO stage field!");
        }
        String optString = jSONObject.optString(RemoteConfigConstants.ResponseFieldKey.STATE);
        if (!TextUtils.isEmpty(optString)) {
            this.f18002b = c.valueOf(optString);
            return;
        }
        u7.c cVar2 = u7.c.f17176a;
        cVar2.d("ConversationHistoryDetails", r7.a.ERR_0000006B, "parseStage: JSON does not have 'state' value.");
        c cVar3 = this.f18003c;
        if (cVar3 != null) {
            this.f18002b = cVar3;
            cVar2.a("ConversationHistoryDetails", "parseStage: setting state to stage value (" + this.f18003c + ")");
            return;
        }
        cVar2.p("ConversationHistoryDetails", "parseStage: setting state CLOSE");
        this.f18002b = c.CLOSE;
    }

    public c a() {
        c cVar = this.f18003c;
        return cVar == null ? this.f18002b : cVar;
    }
}

package com.liveperson.api.response.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.liveperson.api.response.model.k;
import com.liveperson.api.response.model.m;
import f7.b;
import f7.f;
import f7.g;
import gb.d3;
import gb.f3;
import gb.o3;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import r7.a;
import u7.c;

public class i extends k {

    /* renamed from: b  reason: collision with root package name */
    public f f18018b;

    /* renamed from: c  reason: collision with root package name */
    public String f18019c;

    /* renamed from: d  reason: collision with root package name */
    public String f18020d;

    /* renamed from: e  reason: collision with root package name */
    public String f18021e;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    private String[] f18022f;

    /* renamed from: g  reason: collision with root package name */
    public m f18023g;

    /* renamed from: h  reason: collision with root package name */
    public g f18024h;

    /* renamed from: i  reason: collision with root package name */
    public String f18025i;

    /* renamed from: j  reason: collision with root package name */
    public d3 f18026j;

    /* renamed from: k  reason: collision with root package name */
    public long f18027k;

    /* renamed from: l  reason: collision with root package name */
    public long f18028l;

    /* renamed from: m  reason: collision with root package name */
    public long f18029m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f18030n;

    /* renamed from: o  reason: collision with root package name */
    public b f18031o;

    public i(JSONObject jSONObject) {
        super(jSONObject);
        JSONArray optJSONArray = jSONObject.optJSONArray("participants");
        optJSONArray = optJSONArray == null ? new JSONArray() : optJSONArray;
        this.f18022f = new String[optJSONArray.length()];
        boolean z10 = false;
        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
            String optString = optJSONArray.optString(i10);
            if (!TextUtils.isEmpty(optString)) {
                this.f18022f[i10] = optString;
            }
        }
        e(jSONObject);
        JSONObject optJSONObject = jSONObject.optJSONObject("metaData");
        if (optJSONObject != null) {
            this.f18026j = new d3(optJSONObject);
        }
        this.f18020d = jSONObject.optString("dialogId");
        this.f18031o = b.parse(jSONObject.optString("closedBy"));
        this.f18027k = jSONObject.optLong("creationTs", -1);
        this.f18028l = jSONObject.optLong("metaDataLastUpdateTs", -1);
        this.f18029m = jSONObject.optLong("endTs", -1);
        this.f18025i = jSONObject.optString("closedCause");
        this.f18024h = g.parse(jSONObject.optString("dialogType"));
        this.f18040a = k.a.parse(jSONObject.optString("channelType"));
        f parse = f.parse(jSONObject.optString(RemoteConfigConstants.ResponseFieldKey.STATE));
        this.f18018b = parse;
        this.f18030n = parse == f.OPEN ? true : z10;
    }

    public static String c(f3 f3Var) {
        i iVar;
        i[] iVarArr = f3Var.f25612h;
        if (iVarArr == null || iVarArr.length <= 0 || (iVar = iVarArr[0]) == null) {
            return f3Var.f25605a;
        }
        return iVar.f18020d;
    }

    public static i[] d(f3 f3Var) {
        i[] iVarArr = f3Var.f25612h;
        if (iVarArr != null && iVarArr.length != 0) {
            return iVarArr;
        }
        if (iVarArr == null) {
            c.f17176a.d("DialogData", a.ERR_0000005E, "Missing dialogs array! Creating a new one from the conversation's data.");
        } else {
            c.f17176a.d("DialogData", a.ERR_0000005F, "Dialogs array is empty! Creating a new one from the conversation's data.");
        }
        return new i[]{new i(f3Var)};
    }

    private void e(JSONObject jSONObject) {
        m.b parse;
        JSONArray optJSONArray = jSONObject.optJSONArray("participantsDetails");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            c.f17176a.d("DialogData", a.ERR_0000005D, "The 'participantsDetails' is empty / missing, is the server's version too old?");
            return;
        }
        this.f18023g = new m();
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i10);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString(TtmlNode.ATTR_ID);
                String upperCase = optJSONObject.optString("role").toUpperCase();
                if (!TextUtils.isEmpty(optString) && (parse = m.b.parse(upperCase)) != null) {
                    if (((ArrayList) hashMap.get(parse)) == null) {
                        hashMap.put(parse, new ArrayList());
                    }
                    ((ArrayList) hashMap.get(parse)).add(optString);
                }
            }
        }
        for (m.b bVar : hashMap.keySet()) {
            this.f18023g.a((ArrayList) hashMap.get(bVar), bVar);
        }
    }

    public void f(f fVar) {
        boolean z10;
        this.f18018b = fVar;
        if (fVar == f.OPEN) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f18030n = z10;
    }

    public String toString() {
        return "{ dialogId: " + this.f18020d + ", creationTs: " + this.f18027k + ", endTs: " + this.f18029m + " }";
    }

    protected i(JSONObject jSONObject, @Nullable String str) {
        this(jSONObject);
        if (TextUtils.isEmpty(str)) {
            str = jSONObject.optString("convId");
            if (TextUtils.isEmpty(str)) {
                str = this.f18020d;
            }
        }
        this.f18021e = str;
        if (TextUtils.isEmpty(this.f18020d)) {
            this.f18020d = this.f18021e;
        }
    }

    @Deprecated
    protected i(f3 f3Var) {
        this(new JSONObject(), f3Var.f25605a);
        this.f18022f = f3Var.f25611g.c();
        this.f18023g = f3Var.f25611g;
        this.f18024h = g.MAIN;
        this.f18040a = k.a.MESSAGING;
        this.f18031o = f3Var.f25614j;
        f(f.parse(f3Var.f25609e));
        this.f18019c = f3Var.c();
    }

    public i(o3 o3Var) {
        this.f18019c = o3Var.a();
        m k10 = o3Var.k();
        this.f18023g = k10;
        this.f18022f = k10.c();
        this.f18040a = o3Var.c();
        this.f18024h = o3Var.h();
        this.f18021e = o3Var.e();
        this.f18020d = o3Var.g();
        this.f18031o = o3Var.d();
        this.f18029m = o3Var.i();
        this.f18027k = o3Var.n();
        f o10 = o3Var.o();
        this.f18018b = o10;
        this.f18030n = o10 == f.OPEN;
    }
}

package com.liveperson.api.response.model;

import android.webkit.URLUtil;
import c7.d;
import c7.g;
import c7.h;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import f7.e;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sa.n0;
import u7.c;

public class j {

    /* renamed from: a  reason: collision with root package name */
    public b f18032a;

    /* renamed from: b  reason: collision with root package name */
    public String f18033b;

    /* renamed from: c  reason: collision with root package name */
    public c7.a f18034c;

    /* renamed from: d  reason: collision with root package name */
    public p8.b f18035d;

    /* renamed from: e  reason: collision with root package name */
    public e f18036e;

    /* renamed from: f  reason: collision with root package name */
    public int[] f18037f;

    /* renamed from: g  reason: collision with root package name */
    public String f18038g;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18039a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.liveperson.api.response.model.j$b[] r0 = com.liveperson.api.response.model.j.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18039a = r0
                com.liveperson.api.response.model.j$b r1 = com.liveperson.api.response.model.j.b.AcceptStatusEvent     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18039a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.liveperson.api.response.model.j$b r1 = com.liveperson.api.response.model.j.b.ChatStateEvent     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18039a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.liveperson.api.response.model.j$b r1 = com.liveperson.api.response.model.j.b.ContentEvent     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18039a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.liveperson.api.response.model.j$b r1 = com.liveperson.api.response.model.j.b.RichContentEvent     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.liveperson.api.response.model.j.a.<clinit>():void");
        }
    }

    public enum b {
        AcceptStatusEvent,
        ChatStateEvent,
        ContentEvent,
        RichContentEvent
    }

    public j(JSONObject jSONObject) throws JSONException, a7.b {
        if (jSONObject == null) {
            c.f17176a.p("Event", "No EVENT content!");
            return;
        }
        b valueOf = b.valueOf(jSONObject.getString(SessionDescription.ATTR_TYPE));
        this.f18032a = valueOf;
        int i10 = a.f18039a[valueOf.ordinal()];
        if (i10 == 1) {
            String optString = jSONObject.optString("status");
            try {
                this.f18036e = e.valueOf(optString);
                JSONArray optJSONArray = jSONObject.optJSONArray("sequenceList");
                optJSONArray = optJSONArray == null ? new JSONArray() : optJSONArray;
                this.f18037f = new int[optJSONArray.length()];
                for (int i11 = 0; i11 < optJSONArray.length(); i11++) {
                    this.f18037f[i11] = optJSONArray.getInt(i11);
                }
            } catch (IllegalArgumentException unused) {
                throw new a7.b("Bad Accept Status: " + optString);
            }
        } else if (i10 == 2) {
            this.f18035d = p8.b.valueOf(jSONObject.optString("chatState", "GONE"));
        } else if (i10 == 3) {
            String optString2 = jSONObject.optString("contentType");
            this.f18033b = optString2;
            c fromString = c.fromString(optString2);
            if (fromString.isFile()) {
                JSONObject optJSONObject = jSONObject.optJSONObject(WebComponentsConstants.StarsWebConstants.MESSAGE);
                if (optJSONObject != null) {
                    c.f17176a.a("Event", "Event: parsing file message");
                    this.f18034c = new c7.b(optJSONObject);
                }
            } else if (fromString.isSimpleText()) {
                String optString3 = jSONObject.optString(WebComponentsConstants.StarsWebConstants.MESSAGE);
                String[] a10 = a(optString3);
                if (a10.length <= 0) {
                    this.f18034c = new h(jSONObject.optString(WebComponentsConstants.StarsWebConstants.MESSAGE));
                } else {
                    c.f17176a.a("Event", "Event: parsing url message");
                    this.f18034c = new c7.e(optString3, a10[0]);
                }
            } else if (fromString.isFormInvitation()) {
                JSONObject optJSONObject2 = jSONObject.optJSONObject(WebComponentsConstants.StarsWebConstants.MESSAGE);
                if (optJSONObject2 != null) {
                    c.f17176a.a("Event", "Event: parsing form invitation message");
                    this.f18034c = new c7.c(optJSONObject2);
                }
            } else if (fromString.isFormSubmission()) {
                JSONObject optJSONObject3 = jSONObject.optJSONObject(WebComponentsConstants.StarsWebConstants.MESSAGE);
                if (optJSONObject3 != null) {
                    c.f17176a.a("Event", "Event: parsing form Submission message");
                    this.f18034c = new d(optJSONObject3);
                }
            } else {
                c.f17176a.p("Event", "Event: received an unsupported message type");
                this.f18034c = new h("Message Type Not supported");
            }
            b(jSONObject);
        } else if (i10 == 4) {
            if (n0.b().a().b0()) {
                c.f17176a.a("Event", "Event: parsing RichContentEvent");
                this.f18034c = new g(jSONObject.optString("content"));
                b(jSONObject);
                return;
            }
            c.f17176a.a("Event", "Event: got RichContentEvent but was not parsed since the feature is disabled in branding");
        }
    }

    private String[] a(String str) {
        String replaceAll = str.replaceAll("​", "").replaceAll("‌", "").replaceAll("‍", "").replaceAll("﻿", "").trim().replaceAll("\n", "");
        ArrayList arrayList = new ArrayList();
        String[] split = replaceAll.split("\\s+");
        for (int i10 = 0; i10 < split.length; i10++) {
            if (URLUtil.isValidUrl(split[i10])) {
                arrayList.add(split[i10]);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private void b(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("quickReplies");
        if (optJSONObject != null) {
            this.f18038g = optJSONObject.toString();
        }
    }
}

package com.liveperson.api.response.model;

import android.text.TextUtils;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import org.json.JSONException;
import org.json.JSONObject;

public class q {

    /* renamed from: a  reason: collision with root package name */
    private String f18058a;

    /* renamed from: b  reason: collision with root package name */
    private String f18059b;

    /* renamed from: c  reason: collision with root package name */
    private String f18060c;

    /* renamed from: d  reason: collision with root package name */
    private b f18061d;

    /* renamed from: e  reason: collision with root package name */
    private long f18062e;

    /* renamed from: f  reason: collision with root package name */
    private String f18063f;

    /* renamed from: g  reason: collision with root package name */
    private String f18064g;

    /* renamed from: h  reason: collision with root package name */
    private String f18065h;

    /* renamed from: i  reason: collision with root package name */
    private String f18066i;

    /* renamed from: j  reason: collision with root package name */
    private String f18067j;

    /* renamed from: k  reason: collision with root package name */
    private long f18068k;

    /* renamed from: l  reason: collision with root package name */
    private a f18069l;

    public enum b {
        CONSUMER,
        AGENT,
        CONTROLLER
    }

    public q(String str, String str2, b bVar) {
        r(str);
        s(str2);
        A(bVar);
        x(new a("", ""));
    }

    public void A(b bVar) {
        this.f18061d = bVar;
    }

    public String a() {
        return this.f18064g;
    }

    public String b() {
        return this.f18066i;
    }

    public String c() {
        return this.f18067j;
    }

    public String d() {
        return this.f18058a;
    }

    public String e() {
        return d() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + f();
    }

    public String f() {
        return this.f18059b;
    }

    public long g() {
        return this.f18062e;
    }

    public String h() {
        return this.f18060c;
    }

    public String i() {
        return this.f18063f;
    }

    public a j() {
        return this.f18069l;
    }

    public long k() {
        return this.f18068k;
    }

    public String l() {
        return this.f18065h;
    }

    public b m() {
        return this.f18061d;
    }

    public void n(String str) {
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase("null")) {
            str = "";
        }
        this.f18064g = str;
    }

    public void o(String str) {
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase("null")) {
            str = "";
        }
        this.f18066i = str;
    }

    public void p(String str) {
        this.f18067j = str;
    }

    public void q(String str) {
        this.f18069l.f18071b = str;
    }

    public void r(String str) {
        this.f18058a = str;
    }

    public void s(String str) {
        this.f18059b = str;
    }

    public void t(long j10) {
        this.f18062e = j10;
    }

    public void u(String str) {
        this.f18069l.f18070a = str;
    }

    public void v(String str) {
        this.f18060c = str;
    }

    public void w(String str) {
        this.f18063f = str;
    }

    public void x(a aVar) {
        this.f18069l = aVar;
    }

    public void y(long j10) {
        this.f18068k = j10;
    }

    public void z(String str) {
        this.f18065h = str;
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f18070a;

        /* renamed from: b  reason: collision with root package name */
        public String f18071b;

        public a(String str, String str2) {
            this.f18070a = str;
            this.f18071b = str2;
        }

        public a(JSONObject jSONObject) throws JSONException {
            this.f18070a = jSONObject.getString("mobileNum");
            this.f18071b = jSONObject.getString("mail");
        }
    }

    public q(JSONObject jSONObject) throws JSONException {
        w(jSONObject.getString("userId"));
        if (!TextUtils.isEmpty(this.f18063f)) {
            r(jSONObject.getString("firstName"));
            s(jSONObject.getString("lastName"));
            n(jSONObject.getString("avatarUrl"));
            z(jSONObject.getString("role"));
            o(jSONObject.getString("backgndImgUri"));
            p(jSONObject.getString(OTUXParamsKeys.OT_UX_DESCRIPTION));
            if (!jSONObject.isNull("privateData")) {
                x(new a(jSONObject.getJSONObject("privateData")));
                return;
            }
            return;
        }
        throw new JSONException("no originator id");
    }
}

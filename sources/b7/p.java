package b7;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class p extends a {

    /* renamed from: b  reason: collision with root package name */
    private String f17275b;

    /* renamed from: c  reason: collision with root package name */
    private long f17276c;

    /* renamed from: d  reason: collision with root package name */
    private long f17277d;

    /* renamed from: e  reason: collision with root package name */
    private String[] f17278e;

    /* renamed from: f  reason: collision with root package name */
    private String f17279f;

    /* renamed from: g  reason: collision with root package name */
    private int f17280g;

    /* renamed from: h  reason: collision with root package name */
    private String[] f17281h;

    public static class a extends d7.a {

        /* renamed from: b  reason: collision with root package name */
        C0249a f17282b = new C0249a();

        /* renamed from: b7.p$a$a  reason: collision with other inner class name */
        public static class C0249a {

            /* renamed from: a  reason: collision with root package name */
            public String f17283a;
        }

        public a(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject("body");
            this.f17282b.f17283a = jSONObject2.getString("subscriptionId");
            if (TextUtils.isEmpty(this.f17282b.f17283a)) {
                throw new JSONException("no subscription id");
            }
        }

        public Object a() {
            return this.f17282b;
        }
    }

    public p(String str, long j10, long j11, String[] strArr, String str2, int i10, String[] strArr2) {
        this.f17275b = str;
        this.f17276c = j10;
        this.f17277d = j11;
        this.f17278e = strArr;
        this.f17279f = str2;
        this.f17280g = i10;
        this.f17281h = strArr2;
    }

    public String a() {
        return "cqm.SubscribeExConversations";
    }

    /* access modifiers changed from: protected */
    public void b(JSONObject jSONObject) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        JSONObject jSONObject2 = this.f17224a;
        long j10 = this.f17276c;
        if (j10 != -1) {
            obj = Long.valueOf(j10);
        } else {
            obj = JSONObject.NULL;
        }
        jSONObject2.put("maxLastUpdatedTime", obj);
        JSONObject jSONObject3 = this.f17224a;
        long j11 = this.f17277d;
        if (j11 != -1) {
            obj2 = Long.valueOf(j11);
        } else {
            obj2 = JSONObject.NULL;
        }
        jSONObject3.put("minLastUpdatedTime", obj2);
        JSONArray jSONArray = new JSONArray();
        for (String put : this.f17278e) {
            jSONArray.put(put);
        }
        this.f17224a.put("agentIds", jSONArray);
        this.f17224a.put("consumerId", this.f17275b);
        this.f17224a.put("brandId", this.f17279f);
        JSONObject jSONObject4 = this.f17224a;
        int i10 = this.f17280g;
        if (i10 > 0) {
            obj3 = Integer.valueOf(i10);
        } else {
            obj3 = JSONObject.NULL;
        }
        jSONObject4.put("maxETTR", obj3);
        JSONArray jSONArray2 = new JSONArray();
        for (String put2 : this.f17281h) {
            jSONArray2.put(put2);
        }
        this.f17224a.put("convState", jSONArray2);
        this.f17224a.put("stage", jSONArray2);
        jSONObject.put("body", this.f17224a);
    }
}

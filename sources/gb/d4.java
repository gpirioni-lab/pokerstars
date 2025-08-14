package gb;

import android.text.TextUtils;
import e7.a;
import n7.e;
import org.json.JSONException;
import org.json.JSONObject;
import s9.m;
import u7.c;
import w7.b;

public class d4 {

    /* renamed from: g  reason: collision with root package name */
    public static String f25525g = "quick_replies_shared_preferences_key";

    /* renamed from: a  reason: collision with root package name */
    private String f25526a;

    /* renamed from: b  reason: collision with root package name */
    private String f25527b;

    /* renamed from: c  reason: collision with root package name */
    private int f25528c;

    /* renamed from: d  reason: collision with root package name */
    private long f25529d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f25530e;

    /* renamed from: f  reason: collision with root package name */
    private String f25531f;

    public d4(String str, String str2, long j10, String str3, int i10, boolean z10) {
        this.f25526a = str2;
        this.f25529d = j10;
        this.f25527b = str3;
        this.f25528c = i10;
        this.f25530e = z10;
        this.f25531f = str;
    }

    public static void a(String str) {
        b.e().j(f25525g, str);
    }

    public static synchronized d4 b(String str, a aVar) {
        synchronized (d4.class) {
            if (TextUtils.isEmpty(aVar.f18395d.f18038g)) {
                return null;
            }
            d4 d4Var = new d4(str, aVar.f18395d.f18038g, aVar.f18394c, aVar.f18393b, aVar.f18392a, true);
            return d4Var;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0034, code lost:
        return null;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized gb.d4 c(java.lang.String r10, java.lang.String r11) {
        /*
            java.lang.Class<gb.d4> r0 = gb.d4.class
            monitor-enter(r0)
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0032, all -> 0x002f }
            r1.<init>(r11)     // Catch:{ JSONException -> 0x0032, all -> 0x002f }
            gb.d4 r11 = new gb.d4     // Catch:{ JSONException -> 0x0032, all -> 0x002f }
            java.lang.String r2 = "quick_replies_key"
            java.lang.String r4 = r1.getString(r2)     // Catch:{ JSONException -> 0x0032, all -> 0x002f }
            java.lang.String r2 = "timestamp_key"
            long r5 = r1.getLong(r2)     // Catch:{ JSONException -> 0x0032, all -> 0x002f }
            java.lang.String r2 = "originator_id_key"
            java.lang.String r7 = r1.getString(r2)     // Catch:{ JSONException -> 0x0032, all -> 0x002f }
            java.lang.String r2 = "sequence_key"
            int r8 = r1.getInt(r2)     // Catch:{ JSONException -> 0x0032, all -> 0x002f }
            java.lang.String r2 = "show_key"
            boolean r9 = r1.getBoolean(r2)     // Catch:{ JSONException -> 0x0032, all -> 0x002f }
            r2 = r11
            r3 = r10
            r2.<init>(r3, r4, r5, r7, r8, r9)     // Catch:{ JSONException -> 0x0032, all -> 0x002f }
            monitor-exit(r0)
            return r11
        L_0x002f:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        L_0x0032:
            r10 = 0
            monitor-exit(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.d4.c(java.lang.String, java.lang.String):gb.d4");
    }

    public static synchronized d4 i(String str) {
        synchronized (d4.class) {
            String a10 = e.a(m.VERSION_1, b.e().i(f25525g, str, (String) null));
            if (a10 == null) {
                return null;
            }
            d4 c10 = c(str, a10);
            return c10;
        }
    }

    public static void m(String str, String str2) {
        b.e().n(f25525g, str, str2);
    }

    public String d() {
        if (this.f25526a == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("quick_replies_key", this.f25526a);
            jSONObject.put("timestamp_key", this.f25529d);
            jSONObject.put("originator_id_key", this.f25527b);
            jSONObject.put("sequence_key", this.f25528c);
            jSONObject.put("show_key", this.f25530e);
            return jSONObject.toString();
        } catch (JSONException e10) {
            c.f17176a.q("QuickRepliesMessageHolder", "getJsonString: error parsing quick reply json", e10);
            return "";
        }
    }

    public String e() {
        return this.f25526a;
    }

    public int f() {
        return this.f25528c;
    }

    public boolean g() {
        return n8.b.e(e());
    }

    public boolean h() {
        return this.f25526a != null && this.f25530e;
    }

    public boolean j(d4 d4Var) {
        return d4Var == null || this.f25528c >= d4Var.f25528c;
    }

    public boolean k(d4 d4Var) {
        return d4Var == null || this.f25528c > d4Var.f25528c;
    }

    public void l(boolean z10) {
        this.f25530e = z10;
        n();
    }

    public void n() {
        if (j(i(this.f25531f))) {
            b.e().n(f25525g, this.f25531f, e.b(m.VERSION_1, d()));
        }
    }

    public String toString() {
        return "QuickRepliesMessageHolder{mQuickRepliesString='" + this.f25526a + '\'' + ", mOriginatorId='" + this.f25527b + '\'' + ", mSequence=" + this.f25528c + ", mTimestamp=" + this.f25529d + ", mShow=" + this.f25530e + ", mBrandId='" + this.f25531f + '\'' + '}';
    }
}

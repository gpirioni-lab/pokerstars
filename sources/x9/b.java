package x9;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private boolean f28821a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f28822b = false;

    /* renamed from: c  reason: collision with root package name */
    private Integer f28823c = null;

    /* renamed from: d  reason: collision with root package name */
    private a f28824d;

    /* renamed from: e  reason: collision with root package name */
    private Integer f28825e;

    /* renamed from: f  reason: collision with root package name */
    private Integer f28826f;

    /* renamed from: g  reason: collision with root package name */
    private Integer f28827g;

    public enum a {
        small,
        medium,
        large
    }

    public b(JSONObject jSONObject) {
        h();
        if (jSONObject != null) {
            this.f28821a = jSONObject.optBoolean(TtmlNode.BOLD, false);
            this.f28822b = jSONObject.optBoolean(TtmlNode.ITALIC, false);
            try {
                this.f28823c = fa.a.a(jSONObject.getString("color"));
            } catch (JSONException unused) {
            }
            try {
                this.f28825e = fa.a.a(jSONObject.getString("background-color"));
            } catch (JSONException unused2) {
            }
            try {
                this.f28826f = fa.a.a(jSONObject.getString("border-color"));
            } catch (JSONException unused3) {
            }
            try {
                this.f28827g = Integer.valueOf(jSONObject.getInt("border-radius"));
            } catch (JSONException unused4) {
            }
            try {
                this.f28824d = a.valueOf(jSONObject.getString("size").toLowerCase());
            } catch (IllegalArgumentException | JSONException unused5) {
                this.f28824d = a.small;
            }
        }
    }

    @Nullable
    public Integer a() {
        return this.f28825e;
    }

    @Nullable
    public Integer b() {
        return this.f28826f;
    }

    @Nullable
    public Integer c() {
        return this.f28827g;
    }

    public a d() {
        return this.f28824d;
    }

    @Nullable
    public Integer e() {
        return this.f28823c;
    }

    public boolean f() {
        return this.f28821a;
    }

    public boolean g() {
        return this.f28822b;
    }

    /* access modifiers changed from: protected */
    public void h() {
        this.f28821a = false;
        this.f28822b = false;
        this.f28825e = null;
        this.f28826f = null;
        this.f28824d = a.small;
        this.f28827g = null;
    }
}

package x8;

import org.json.JSONException;
import org.json.JSONObject;
import x8.b;

public abstract class a<DATA, REQUEST extends b> {

    /* renamed from: a  reason: collision with root package name */
    private REQUEST f18892a;

    public abstract String a();

    /* access modifiers changed from: protected */
    public REQUEST b() {
        return this.f18892a;
    }

    public a c(String str) {
        return this;
    }

    /* access modifiers changed from: protected */
    public a d(String str) {
        return null;
    }

    /* access modifiers changed from: protected */
    public void e() {
    }

    /* access modifiers changed from: protected */
    public abstract boolean f(DATA data);

    /* JADX WARNING: type inference failed for: r1v0, types: [T, REQUEST] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T extends REQUEST> void g(T r1) {
        /*
            r0 = this;
            r0.f18892a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.a.g(x8.b):void");
    }

    /* access modifiers changed from: protected */
    public abstract DATA h(JSONObject jSONObject) throws JSONException;
}

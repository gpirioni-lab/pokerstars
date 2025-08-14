package lb;

import b7.b;
import b7.l;
import org.json.JSONException;
import org.json.JSONObject;

public class c extends b<l.b, c> {

    /* renamed from: d  reason: collision with root package name */
    private String f26499d;

    /* renamed from: e  reason: collision with root package name */
    private String f26500e;

    /* renamed from: f  reason: collision with root package name */
    private l.c f26501f = l.c.ChatStateEvent;

    /* renamed from: g  reason: collision with root package name */
    private p8.b f26502g;

    class a extends x8.a<l.b, c> {
        a() {
        }

        public String a() {
            return "ms.PublishEventResponse";
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(l.b bVar) {
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public l.b h(JSONObject jSONObject) throws JSONException {
            return new l.b(jSONObject);
        }
    }

    public c(String str, String str2, String str3, p8.b bVar) {
        super(str);
        this.f26499d = str2;
        this.f26500e = str3;
        this.f26502g = bVar;
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new l(this.f26499d, this.f26500e, this.f26501f, this.f26502g).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "ChatStateChangeRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<l.b, c> h() {
        return new a();
    }
}

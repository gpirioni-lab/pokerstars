package lb;

import android.text.TextUtils;
import b7.b;
import b7.j;
import com.liveperson.api.response.model.q;
import f7.f;
import gb.a4;
import gb.o3;
import org.json.JSONException;
import org.json.JSONObject;
import sa.j0;
import u7.c;

public class j extends b<j.a, j> {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final String f26526d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final j0 f26527e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f26528f = "";
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public q.b f26529g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public String f26530h = "";

    class a extends x8.a<j.a, j> {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void k(a4 a4Var, o3 o3Var) {
            if (TextUtils.equals(o3Var.a(), j.this.f26528f) && o3Var.o() == f.OPEN) {
                c.f17176a.a("GetUserProfile", "onResult: Calling agent details callback");
                j.this.f26527e.u0(a4Var, o3Var.v());
            }
            c cVar = c.f17176a;
            cVar.a("GetUserProfile", "got user details (" + cVar.m(j.this.f26528f) + ") related to conversation: " + j.this.f26530h);
            j.this.f26527e.f28012c.a3(j.this.f26530h);
        }

        public String a() {
            return "userprofile.GetUserProfileResponse";
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public boolean f(j.a aVar) {
            aVar.a().A(j.this.f26529g);
            a4 a4Var = new a4(aVar.a());
            a4Var.E(j.this.f26526d);
            j.this.f26527e.f28012c.J2(a4Var);
            j.this.f26527e.f28015f.l0(a4Var);
            if (j.this.f26529g != q.b.AGENT) {
                return true;
            }
            j.this.f26527e.f28014e.n1(j.this.f26530h).g(new i(this, a4Var)).c();
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: l */
        public j.a h(JSONObject jSONObject) throws JSONException {
            return new j.a(jSONObject);
        }
    }

    public j(j0 j0Var, String str, q.b bVar) {
        super(j0Var.f28011b.g(str));
        this.f26527e = j0Var;
        this.f26526d = str;
        this.f26529g = bVar;
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new b7.j(this.f26528f).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "GetUserProfile";
    }

    /* access modifiers changed from: protected */
    public x8.a<j.a, j> h() {
        return new a();
    }
}

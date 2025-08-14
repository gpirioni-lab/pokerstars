package gb;

import android.text.TextUtils;
import com.liveperson.api.response.model.q;
import s9.m;

public class a4 extends q {

    /* renamed from: m  reason: collision with root package name */
    private String f25459m;

    /* renamed from: n  reason: collision with root package name */
    private m f25460n;

    public a4(String str, String str2, q.b bVar) {
        super(str, str2, bVar);
    }

    public String B() {
        return this.f25459m;
    }

    public m C() {
        return this.f25460n;
    }

    public boolean D() {
        return TextUtils.isEmpty(d()) && TextUtils.isEmpty(f()) && TextUtils.isEmpty(h());
    }

    public void E(String str) {
        this.f25459m = str;
    }

    public void F(m mVar) {
        this.f25460n = mVar;
    }

    public a4(q qVar) {
        super(qVar.d(), qVar.f(), qVar.m());
        t(qVar.g());
        w(qVar.i());
        n(qVar.a());
        z(qVar.l());
        o(qVar.b());
        p(qVar.c());
        y(qVar.k());
        x(qVar.j());
    }
}

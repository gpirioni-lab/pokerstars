package ad;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.h;
import com.nimbusds.jose.shaded.gson.o;
import com.nimbusds.jose.shaded.gson.p;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import java.io.IOException;

public final class l<T> extends k<T> {

    /* renamed from: a  reason: collision with root package name */
    private final p<T> f19107a;

    /* renamed from: b  reason: collision with root package name */
    private final h<T> f19108b;

    /* renamed from: c  reason: collision with root package name */
    final e f19109c;

    /* renamed from: d  reason: collision with root package name */
    private final dd.a<T> f19110d;

    /* renamed from: e  reason: collision with root package name */
    private final v f19111e;

    /* renamed from: f  reason: collision with root package name */
    private final l<T>.b f19112f = new b();

    /* renamed from: g  reason: collision with root package name */
    private final boolean f19113g;

    /* renamed from: h  reason: collision with root package name */
    private volatile u<T> f19114h;

    private final class b implements o {
        private b() {
        }
    }

    public l(p<T> pVar, h<T> hVar, e eVar, dd.a<T> aVar, v vVar, boolean z10) {
        this.f19107a = pVar;
        this.f19108b = hVar;
        this.f19109c = eVar;
        this.f19110d = aVar;
        this.f19111e = vVar;
        this.f19113g = z10;
    }

    private u<T> e() {
        u<T> uVar = this.f19114h;
        if (uVar != null) {
            return uVar;
        }
        u<T> h10 = this.f19109c.h(this.f19111e, this.f19110d);
        this.f19114h = h10;
        return h10;
    }

    public void c(ed.b bVar, T t10) throws IOException {
        p<T> pVar = this.f19107a;
        if (pVar == null) {
            e().c(bVar, t10);
        } else if (!this.f19113g || t10 != null) {
            zc.l.a(pVar.a(t10, this.f19110d.d(), this.f19112f), bVar);
        } else {
            bVar.X();
        }
    }

    public u<T> d() {
        return this.f19107a != null ? this : e();
    }
}

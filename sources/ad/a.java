package ad;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import zc.b;

public final class a<E> extends u<Object> {

    /* renamed from: c  reason: collision with root package name */
    public static final v f19053c = new C0273a();

    /* renamed from: a  reason: collision with root package name */
    private final Class<E> f19054a;

    /* renamed from: b  reason: collision with root package name */
    private final u<E> f19055b;

    /* renamed from: ad.a$a  reason: collision with other inner class name */
    class C0273a implements v {
        C0273a() {
        }

        public <T> u<T> a(e eVar, dd.a<T> aVar) {
            Type d10 = aVar.d();
            if (!(d10 instanceof GenericArrayType) && (!(d10 instanceof Class) || !((Class) d10).isArray())) {
                return null;
            }
            Type g10 = b.g(d10);
            return new a(eVar, eVar.f(dd.a.b(g10)), b.k(g10));
        }
    }

    public a(e eVar, u<E> uVar, Class<E> cls) {
        this.f19055b = new m(eVar, uVar, cls);
        this.f19054a = cls;
    }

    public void c(ed.b bVar, Object obj) throws IOException {
        if (obj == null) {
            bVar.X();
            return;
        }
        bVar.d();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f19055b.c(bVar, Array.get(obj, i10));
        }
        bVar.p();
    }
}

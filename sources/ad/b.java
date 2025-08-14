package ad;

import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import zc.c;
import zc.h;

public final class b implements v {

    /* renamed from: a  reason: collision with root package name */
    private final c f19056a;

    private static final class a<E> extends u<Collection<E>> {

        /* renamed from: a  reason: collision with root package name */
        private final u<E> f19057a;

        /* renamed from: b  reason: collision with root package name */
        private final h<? extends Collection<E>> f19058b;

        public a(e eVar, Type type, u<E> uVar, h<? extends Collection<E>> hVar) {
            this.f19057a = new m(eVar, uVar, type);
            this.f19058b = hVar;
        }

        /* renamed from: d */
        public void c(ed.b bVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                bVar.X();
                return;
            }
            bVar.d();
            for (E c10 : collection) {
                this.f19057a.c(bVar, c10);
            }
            bVar.p();
        }
    }

    public b(c cVar) {
        this.f19056a = cVar;
    }

    public <T> u<T> a(e eVar, dd.a<T> aVar) {
        Type d10 = aVar.d();
        Class<? super T> c10 = aVar.c();
        if (!Collection.class.isAssignableFrom(c10)) {
            return null;
        }
        Type h10 = zc.b.h(d10, c10);
        return new a(eVar, h10, eVar.f(dd.a.b(h10)), this.f19056a.b(aVar));
    }
}

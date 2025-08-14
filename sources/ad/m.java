package ad;

import ad.j;
import com.nimbusds.jose.shaded.gson.e;
import com.nimbusds.jose.shaded.gson.u;
import dd.a;
import ed.b;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

final class m<T> extends u<T> {

    /* renamed from: a  reason: collision with root package name */
    private final e f19116a;

    /* renamed from: b  reason: collision with root package name */
    private final u<T> f19117b;

    /* renamed from: c  reason: collision with root package name */
    private final Type f19118c;

    m(e eVar, u<T> uVar, Type type) {
        this.f19116a = eVar;
        this.f19117b = uVar;
        this.f19118c = type;
    }

    private static Type d(Type type, Object obj) {
        if (obj == null) {
            return type;
        }
        if ((type instanceof Class) || (type instanceof TypeVariable)) {
            return obj.getClass();
        }
        return type;
    }

    private static boolean e(u<?> uVar) {
        u<?> d10;
        while ((uVar instanceof k) && (d10 = ((k) uVar).d()) != uVar) {
            uVar = d10;
        }
        return uVar instanceof j.b;
    }

    public void c(b bVar, T t10) throws IOException {
        u<T> uVar = this.f19117b;
        Type d10 = d(this.f19118c, t10);
        if (d10 != this.f19118c) {
            uVar = this.f19116a.f(a.b(d10));
            if ((uVar instanceof j.b) && !e(this.f19117b)) {
                uVar = this.f19117b;
            }
        }
        uVar.c(bVar, t10);
    }
}

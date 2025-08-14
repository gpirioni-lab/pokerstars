package ul;

import em.a;
import em.i;
import em.j;
import em.x;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import nm.c;
import org.jetbrains.annotations.NotNull;
import ul.z;

public final class n extends z implements j {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Type f46622b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final i f46623c;

    public n(@NotNull Type type) {
        i iVar;
        this.f46622b = type;
        Type O = O();
        if (O instanceof Class) {
            iVar = new l((Class) O);
        } else if (O instanceof TypeVariable) {
            iVar = new a0((TypeVariable) O);
        } else if (O instanceof ParameterizedType) {
            iVar = new l((Class) ((ParameterizedType) O).getRawType());
        } else {
            throw new IllegalStateException("Not a classifier type (" + O.getClass() + "): " + O);
        }
        this.f46623c = iVar;
    }

    public boolean C() {
        return false;
    }

    @NotNull
    public String D() {
        return O().toString();
    }

    @NotNull
    public String G() {
        throw new UnsupportedOperationException("Type not found: " + O());
    }

    @NotNull
    public Type O() {
        return this.f46622b;
    }

    public a a(@NotNull c cVar) {
        return null;
    }

    @NotNull
    public i c() {
        return this.f46623c;
    }

    @NotNull
    public Collection<a> getAnnotations() {
        return r.j();
    }

    public boolean s() {
        Type O = O();
        if (!(O instanceof Class)) {
            return false;
        }
        return (((Class) O).getTypeParameters().length == 0) ^ true;
    }

    @NotNull
    public List<x> y() {
        List<Type> c10 = d.c(O());
        z.a aVar = z.f46634a;
        ArrayList arrayList = new ArrayList(s.u(c10, 10));
        for (Type a10 : c10) {
            arrayList.add(aVar.a(a10));
        }
        return arrayList;
    }
}

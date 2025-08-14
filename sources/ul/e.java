package ul;

import em.a;
import em.b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class e extends p implements a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Annotation f46603a;

    public e(@NotNull Annotation annotation) {
        this.f46603a = annotation;
    }

    public boolean F() {
        return false;
    }

    @NotNull
    public final Annotation O() {
        return this.f46603a;
    }

    @NotNull
    /* renamed from: P */
    public l t() {
        return new l(bl.a.b(bl.a.a(this.f46603a)));
    }

    @NotNull
    public Collection<b> e() {
        Method[] declaredMethods = bl.a.b(bl.a.a(this.f46603a)).getDeclaredMethods();
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            arrayList.add(f.f46604b.a(method.invoke(this.f46603a, new Object[0]), f.m(method.getName())));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && this.f46603a == ((e) obj).f46603a;
    }

    @NotNull
    public nm.b g() {
        return d.a(bl.a.b(bl.a.a(this.f46603a)));
    }

    public int hashCode() {
        return System.identityHashCode(this.f46603a);
    }

    public boolean k() {
        return false;
    }

    @NotNull
    public String toString() {
        return e.class.getName() + ": " + this.f46603a;
    }
}

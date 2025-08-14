package ul;

import em.y;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class a0 extends p implements h, y {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final TypeVariable<?> f46579a;

    public a0(@NotNull TypeVariable<?> typeVariable) {
        this.f46579a = typeVariable;
    }

    public boolean C() {
        return false;
    }

    @NotNull
    /* renamed from: O */
    public List<n> getUpperBounds() {
        Type type;
        Type[] bounds = this.f46579a.getBounds();
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type nVar : bounds) {
            arrayList.add(new n(nVar));
        }
        n nVar2 = (n) z.J0(arrayList);
        if (nVar2 != null) {
            type = nVar2.O();
        } else {
            type = null;
        }
        if (Intrinsics.a(type, Object.class)) {
            return r.j();
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a0) && Intrinsics.a(this.f46579a, ((a0) obj).f46579a);
    }

    public AnnotatedElement getElement() {
        TypeVariable<?> typeVariable = this.f46579a;
        if (typeVariable instanceof AnnotatedElement) {
            return (AnnotatedElement) typeVariable;
        }
        return null;
    }

    @NotNull
    public f getName() {
        return f.m(this.f46579a.getName());
    }

    public int hashCode() {
        return this.f46579a.hashCode();
    }

    @NotNull
    public String toString() {
        return a0.class.getName() + ": " + this.f46579a;
    }

    public e a(c cVar) {
        Annotation[] declaredAnnotations;
        AnnotatedElement element = getElement();
        if (element == null || (declaredAnnotations = element.getDeclaredAnnotations()) == null) {
            return null;
        }
        return i.a(declaredAnnotations, cVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = ul.i.b((r0 = r0.getDeclaredAnnotations()));
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<ul.e> getAnnotations() {
        /*
            r1 = this;
            java.lang.reflect.AnnotatedElement r0 = r1.getElement()
            if (r0 == 0) goto L_0x0012
            java.lang.annotation.Annotation[] r0 = r0.getDeclaredAnnotations()
            if (r0 == 0) goto L_0x0012
            java.util.List r0 = ul.i.b(r0)
            if (r0 != 0) goto L_0x0016
        L_0x0012:
            java.util.List r0 = kotlin.collections.r.j()
        L_0x0016:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ul.a0.getAnnotations():java.util.List");
    }
}

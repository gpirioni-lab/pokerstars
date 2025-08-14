package kotlin.reflect;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.s;

final class u implements TypeVariable<GenericDeclaration>, Type {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final q f39186a;

    public u(@NotNull q qVar) {
        this.f39186a = qVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) obj;
            return Intrinsics.a(getName(), typeVariable.getName()) && Intrinsics.a(getGenericDeclaration(), typeVariable.getGenericDeclaration());
        }
    }

    @NotNull
    public Type[] getBounds() {
        List<p> upperBounds = this.f39186a.getUpperBounds();
        ArrayList arrayList = new ArrayList(s.u(upperBounds, 10));
        for (p a10 : upperBounds) {
            arrayList.add(v.c(a10, true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @NotNull
    public GenericDeclaration getGenericDeclaration() {
        throw new s("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f39186a));
    }

    @NotNull
    public String getName() {
        return this.f39186a.getName();
    }

    @NotNull
    public String getTypeName() {
        return getName();
    }

    public int hashCode() {
        return getName().hashCode() ^ getGenericDeclaration().hashCode();
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}

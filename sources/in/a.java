package in;

import java.util.Collection;
import java.util.LinkedHashSet;
import jn.f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import org.jetbrains.annotations.NotNull;

public final class a {
    public static final <T> Collection<T> a(Collection<? extends T> collection, @NotNull Collection<? extends T> collection2) {
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    @NotNull
    public static final f<h> b(@NotNull Iterable<? extends h> iterable) {
        boolean z10;
        f<h> fVar = new f<>();
        for (Object next : iterable) {
            h hVar = (h) next;
            if (hVar == null || hVar == h.b.f42914b) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                fVar.add(next);
            }
        }
        return fVar;
    }
}

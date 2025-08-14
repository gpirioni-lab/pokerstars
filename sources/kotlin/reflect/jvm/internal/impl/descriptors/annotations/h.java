package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import nm.c;
import org.jetbrains.annotations.NotNull;

public final class h implements g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f42650a;

    public h(@NotNull List<? extends c> list) {
        this.f42650a = list;
    }

    public c a(@NotNull c cVar) {
        return g.b.a(this, cVar);
    }

    public boolean isEmpty() {
        return this.f42650a.isEmpty();
    }

    @NotNull
    public Iterator<c> iterator() {
        return this.f42650a.iterator();
    }

    public boolean p(@NotNull c cVar) {
        return g.b.b(this, cVar);
    }

    @NotNull
    public String toString() {
        return this.f42650a.toString();
    }
}

package uk;

import java.util.Comparator;
import org.jetbrains.annotations.NotNull;

final class f implements Comparator<Comparable<? super Object>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f f40081a = new f();

    private f() {
    }

    /* renamed from: a */
    public int compare(@NotNull Comparable<Object> comparable, @NotNull Comparable<Object> comparable2) {
        return comparable2.compareTo(comparable);
    }

    @NotNull
    public final Comparator<Comparable<Object>> reversed() {
        return e.f40080a;
    }
}

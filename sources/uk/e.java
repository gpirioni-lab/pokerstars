package uk;

import java.util.Comparator;
import org.jetbrains.annotations.NotNull;

final class e implements Comparator<Comparable<? super Object>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f40080a = new e();

    private e() {
    }

    /* renamed from: a */
    public int compare(@NotNull Comparable<Object> comparable, @NotNull Comparable<Object> comparable2) {
        return comparable.compareTo(comparable2);
    }

    @NotNull
    public final Comparator<Comparable<Object>> reversed() {
        return f.f40081a;
    }
}

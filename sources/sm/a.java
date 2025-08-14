package sm;

import org.jetbrains.annotations.NotNull;

public abstract class a implements Comparable<a> {
    /* renamed from: a */
    public int compareTo(@NotNull a aVar) {
        int compareTo = c().compareTo(aVar.c());
        if (compareTo != 0 || d() || !aVar.d()) {
            return compareTo;
        }
        return 1;
    }

    @NotNull
    public abstract b c();

    public abstract boolean d();
}

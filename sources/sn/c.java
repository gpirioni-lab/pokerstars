package sn;

import ln.j0;
import org.jetbrains.annotations.NotNull;
import qn.p;

public final class c extends f {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final c f46447h = new c();

    private c() {
        super(l.f46460c, l.f46461d, l.f46462e, l.f46458a);
    }

    @NotNull
    public j0 a1(int i10) {
        p.a(i10);
        if (i10 >= l.f46460c) {
            return this;
        }
        return super.a1(i10);
    }

    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @NotNull
    public String toString() {
        return "Dispatchers.Default";
    }
}

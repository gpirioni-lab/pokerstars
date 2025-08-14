package ro;

import org.joda.time.h;
import org.joda.time.i;

public class e extends c {
    private static final long serialVersionUID = 8019982251647420015L;

    /* renamed from: b  reason: collision with root package name */
    private final h f46383b;

    public e(h hVar, i iVar) {
        super(iVar);
        if (hVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        } else if (hVar.o()) {
            this.f46383b = hVar;
        } else {
            throw new IllegalArgumentException("The field must be supported");
        }
    }

    public long m() {
        return this.f46383b.m();
    }

    public boolean n() {
        return this.f46383b.n();
    }

    public final h t() {
        return this.f46383b;
    }
}

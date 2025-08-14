package gm;

import an.f;
import mm.e;
import org.jetbrains.annotations.NotNull;
import pl.b1;
import ym.s;

public final class u implements f {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final s f41709b;

    /* renamed from: c  reason: collision with root package name */
    private final s<e> f41710c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f41711d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final an.e f41712e;

    public u(@NotNull s sVar, s<e> sVar2, boolean z10, @NotNull an.e eVar) {
        this.f41709b = sVar;
        this.f41710c = sVar2;
        this.f41711d = z10;
        this.f41712e = eVar;
    }

    @NotNull
    public String a() {
        return "Class '" + this.f41709b.g().b().b() + '\'';
    }

    @NotNull
    public b1 b() {
        return b1.f45490a;
    }

    @NotNull
    public final s d() {
        return this.f41709b;
    }

    @NotNull
    public String toString() {
        return u.class.getSimpleName() + ": " + this.f41709b;
    }
}

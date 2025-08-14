package am;

import bn.n;
import cm.d;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import sk.m;
import xl.y;

public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f41036a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final k f41037b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m<y> f41038c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m f41039d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d f41040e;

    public g(@NotNull b bVar, @NotNull k kVar, @NotNull m<y> mVar) {
        this.f41036a = bVar;
        this.f41037b = kVar;
        this.f41038c = mVar;
        this.f41039d = mVar;
        this.f41040e = new d(this, kVar);
    }

    @NotNull
    public final b a() {
        return this.f41036a;
    }

    public final y b() {
        return (y) this.f41039d.getValue();
    }

    @NotNull
    public final m<y> c() {
        return this.f41038c;
    }

    @NotNull
    public final h0 d() {
        return this.f41036a.m();
    }

    @NotNull
    public final n e() {
        return this.f41036a.u();
    }

    @NotNull
    public final k f() {
        return this.f41037b;
    }

    @NotNull
    public final d g() {
        return this.f41040e;
    }
}

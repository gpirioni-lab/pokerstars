package s4;

import r4.d;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private final a f14819a;

    /* renamed from: b  reason: collision with root package name */
    private final r4.h f14820b;

    /* renamed from: c  reason: collision with root package name */
    private final d f14821c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f14822d;

    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public h(a aVar, r4.h hVar, d dVar, boolean z10) {
        this.f14819a = aVar;
        this.f14820b = hVar;
        this.f14821c = dVar;
        this.f14822d = z10;
    }

    public a a() {
        return this.f14819a;
    }

    public r4.h b() {
        return this.f14820b;
    }

    public d c() {
        return this.f14821c;
    }

    public boolean d() {
        return this.f14822d;
    }
}

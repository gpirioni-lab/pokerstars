package hl;

import org.jetbrains.annotations.NotNull;

final class d implements e<Double> {

    /* renamed from: a  reason: collision with root package name */
    private final double f38717a;

    /* renamed from: b  reason: collision with root package name */
    private final double f38718b;

    public d(double d10, double d11) {
        this.f38717a = d10;
        this.f38718b = d11;
    }

    public boolean a(double d10) {
        return d10 >= this.f38717a && d10 <= this.f38718b;
    }

    public /* bridge */ /* synthetic */ boolean b(Comparable comparable, Comparable comparable2) {
        return f(((Number) comparable).doubleValue(), ((Number) comparable2).doubleValue());
    }

    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return a(((Number) comparable).doubleValue());
    }

    @NotNull
    /* renamed from: d */
    public Double c() {
        return Double.valueOf(this.f38718b);
    }

    @NotNull
    /* renamed from: e */
    public Double getStart() {
        return Double.valueOf(this.f38717a);
    }

    public boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        if (obj instanceof d) {
            if (isEmpty() && ((d) obj).isEmpty()) {
                return true;
            }
            d dVar = (d) obj;
            if (this.f38717a == dVar.f38717a) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (this.f38718b == dVar.f38718b) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean f(double d10, double d11) {
        return d10 <= d11;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Double.doubleToLongBits(this.f38717a) * 31) + Double.doubleToLongBits(this.f38718b);
    }

    public boolean isEmpty() {
        return this.f38717a > this.f38718b;
    }

    @NotNull
    public String toString() {
        return this.f38717a + ".." + this.f38718b;
    }
}

package qe;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f27762a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f27763b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final c f27764c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f27765d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f27766e;

    public d(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, boolean z10, @NotNull String str) {
        this.f27762a = cVar;
        this.f27763b = cVar2;
        this.f27764c = cVar3;
        this.f27765d = z10;
        this.f27766e = str;
    }

    @NotNull
    public final c a() {
        return this.f27762a;
    }

    @NotNull
    public final c b() {
        return this.f27764c;
    }

    public final boolean c() {
        return this.f27765d;
    }

    @NotNull
    public final String d() {
        return this.f27766e;
    }

    @NotNull
    public final c e() {
        return this.f27763b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.a(this.f27762a, dVar.f27762a) && Intrinsics.a(this.f27763b, dVar.f27763b) && Intrinsics.a(this.f27764c, dVar.f27764c) && this.f27765d == dVar.f27765d && Intrinsics.a(this.f27766e, dVar.f27766e);
    }

    public int hashCode() {
        int hashCode = ((((this.f27762a.hashCode() * 31) + this.f27763b.hashCode()) * 31) + this.f27764c.hashCode()) * 31;
        boolean z10 = this.f27765d;
        if (z10) {
            z10 = true;
        }
        return ((hashCode + (z10 ? 1 : 0)) * 31) + this.f27766e.hashCode();
    }

    @NotNull
    public String toString() {
        c cVar = this.f27762a;
        c cVar2 = this.f27763b;
        c cVar3 = this.f27764c;
        boolean z10 = this.f27765d;
        String str = this.f27766e;
        return "DepositLimits(dailyLimitInfo=" + cVar + ", weeklyLimitInfo=" + cVar2 + ", monthlyLimitInfo=" + cVar3 + ", requiredNoLimit=" + z10 + ", requiredWhat=" + str + ")";
    }
}

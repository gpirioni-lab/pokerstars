package oe;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.jetbrains.annotations.NotNull;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final float f27602a;

    /* renamed from: b  reason: collision with root package name */
    private final float f27603b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27604c;

    /* renamed from: d  reason: collision with root package name */
    private final int f27605d;

    public b(@NotNull e eVar, int i10) {
        float d10 = eVar.d();
        this.f27602a = d10;
        this.f27603b = new BigDecimal((double) d10).setScale(2, RoundingMode.HALF_UP).floatValue();
        this.f27604c = eVar.f() * i10;
        this.f27605d = i10 * eVar.e();
    }

    public final float a() {
        return this.f27602a;
    }

    public final int b() {
        return this.f27605d;
    }

    public final float c() {
        return this.f27603b;
    }

    public final int d() {
        return this.f27604c;
    }
}

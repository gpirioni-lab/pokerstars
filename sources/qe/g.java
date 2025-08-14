package qe;

import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wf.u0;

public final class g implements u0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f27779a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27780b;

    /* renamed from: c  reason: collision with root package name */
    private final String f27781c;

    /* renamed from: d  reason: collision with root package name */
    private final BigDecimal f27782d;

    /* renamed from: e  reason: collision with root package name */
    private final BigDecimal f27783e;

    public g(int i10, int i11, String str, BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        this.f27779a = i10;
        this.f27780b = i11;
        this.f27781c = str;
        this.f27782d = bigDecimal;
        this.f27783e = bigDecimal2;
    }

    public final BigDecimal a() {
        return this.f27783e;
    }

    public final BigDecimal b() {
        return this.f27782d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f27779a == gVar.f27779a && this.f27780b == gVar.f27780b && Intrinsics.a(this.f27781c, gVar.f27781c) && Intrinsics.a(this.f27782d, gVar.f27782d) && Intrinsics.a(this.f27783e, gVar.f27783e);
    }

    public int getMax() {
        return this.f27780b;
    }

    public int getMin() {
        return this.f27779a;
    }

    public String getPrefix() {
        return this.f27781c;
    }

    public int hashCode() {
        int i10 = ((this.f27779a * 31) + this.f27780b) * 31;
        String str = this.f27781c;
        int i11 = 0;
        int hashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        BigDecimal bigDecimal = this.f27782d;
        int hashCode2 = (hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
        BigDecimal bigDecimal2 = this.f27783e;
        if (bigDecimal2 != null) {
            i11 = bigDecimal2.hashCode();
        }
        return hashCode2 + i11;
    }

    @NotNull
    public String toString() {
        int i10 = this.f27779a;
        int i11 = this.f27780b;
        String str = this.f27781c;
        BigDecimal bigDecimal = this.f27782d;
        BigDecimal bigDecimal2 = this.f27783e;
        return "MfNumberValidationConfig(min=" + i10 + ", max=" + i11 + ", prefix=" + str + ", minValue=" + bigDecimal + ", maxValue=" + bigDecimal2 + ")";
    }
}

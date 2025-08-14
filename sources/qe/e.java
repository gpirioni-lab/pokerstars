package qe;

import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f27767a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f27768b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f27769c;

    /* renamed from: d  reason: collision with root package name */
    private final int f27770d;

    /* renamed from: e  reason: collision with root package name */
    private final int f27771e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final SimpleDateFormat f27772f;

    public e(@NotNull String str, @NotNull String str2, @NotNull String str3, int i10, int i11) {
        this.f27767a = str;
        this.f27768b = str2;
        this.f27769c = str3;
        this.f27770d = i10;
        this.f27771e = i11;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.getDefault());
        simpleDateFormat.setLenient(false);
        this.f27772f = simpleDateFormat;
    }

    @NotNull
    public final SimpleDateFormat a() {
        return this.f27772f;
    }

    @NotNull
    public final String b() {
        return this.f27768b;
    }

    public final int c() {
        return this.f27771e;
    }

    public final int d() {
        return this.f27770d;
    }

    @NotNull
    public final String e() {
        return this.f27769c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.a(this.f27767a, eVar.f27767a) && Intrinsics.a(this.f27768b, eVar.f27768b) && Intrinsics.a(this.f27769c, eVar.f27769c) && this.f27770d == eVar.f27770d && this.f27771e == eVar.f27771e;
    }

    @NotNull
    public final String f() {
        return this.f27767a;
    }

    public int hashCode() {
        return (((((((this.f27767a.hashCode() * 31) + this.f27768b.hashCode()) * 31) + this.f27769c.hashCode()) * 31) + this.f27770d) * 31) + this.f27771e;
    }

    @NotNull
    public String toString() {
        String str = this.f27767a;
        String str2 = this.f27768b;
        String str3 = this.f27769c;
        int i10 = this.f27770d;
        int i11 = this.f27771e;
        return "MfDateConfig(pattern=" + str + ", hint=" + str2 + ", padding=" + str3 + ", minAge=" + i10 + ", maxAge=" + i11 + ")";
    }
}

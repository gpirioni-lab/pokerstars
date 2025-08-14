package uf;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f40054a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f40055b;
    @SerializedName("long_press")

    /* renamed from: c  reason: collision with root package name */
    private final boolean f40056c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f40057d;

    public a() {
        this(false, false, false, false, 15, (DefaultConstructorMarker) null);
    }

    public a(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f40054a = z10;
        this.f40055b = z11;
        this.f40056c = z12;
        this.f40057d = z13;
    }

    public final boolean a() {
        return this.f40056c;
    }

    public final boolean b() {
        return this.f40055b;
    }

    public final boolean c() {
        return this.f40057d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f40054a == aVar.f40054a && this.f40055b == aVar.f40055b && this.f40056c == aVar.f40056c && this.f40057d == aVar.f40057d;
    }

    public int hashCode() {
        boolean z10 = this.f40054a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f40055b;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.f40056c;
        if (z13) {
            z13 = true;
        }
        int i12 = (i11 + (z13 ? 1 : 0)) * 31;
        boolean z14 = this.f40057d;
        if (!z14) {
            z11 = z14;
        }
        return i12 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        boolean z10 = this.f40054a;
        boolean z11 = this.f40055b;
        boolean z12 = this.f40056c;
        boolean z13 = this.f40057d;
        return "MfPanicConfigData(strict=" + z10 + ", prompt=" + z11 + ", longPress=" + z12 + ", table=" + z13 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(boolean z10, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13);
    }
}

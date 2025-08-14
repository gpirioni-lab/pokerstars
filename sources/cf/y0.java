package cf;

import android.text.style.CharacterStyle;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class y0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f30253a;

    /* renamed from: b  reason: collision with root package name */
    private final int f30254b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Set<CharacterStyle> f30255c;

    public y0(int i10, int i11, @NotNull Set<? extends CharacterStyle> set) {
        this.f30253a = i10;
        this.f30254b = i11;
        this.f30255c = set;
    }

    public final int a() {
        return this.f30254b;
    }

    public final int b() {
        return this.f30253a;
    }

    @NotNull
    public final Set<CharacterStyle> c() {
        return this.f30255c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f30253a == y0Var.f30253a && this.f30254b == y0Var.f30254b && Intrinsics.a(this.f30255c, y0Var.f30255c);
    }

    public int hashCode() {
        return (((this.f30253a * 31) + this.f30254b) * 31) + this.f30255c.hashCode();
    }

    @NotNull
    public String toString() {
        int i10 = this.f30253a;
        int i11 = this.f30254b;
        Set<CharacterStyle> set = this.f30255c;
        return "SpanInfo(start=" + i10 + ", end=" + i11 + ", styles=" + set + ")";
    }
}

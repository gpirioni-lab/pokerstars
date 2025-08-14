package a4;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z3.b;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\t\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"La4/e;", "La4/f;", "Landroid/graphics/drawable/Drawable;", "a", "", "b", "Lz3/b;", "c", "drawable", "isSampled", "dataSource", "d", "", "toString", "", "hashCode", "", "other", "equals", "Landroid/graphics/drawable/Drawable;", "f", "()Landroid/graphics/drawable/Drawable;", "Z", "()Z", "Lz3/b;", "getDataSource", "()Lz3/b;", "<init>", "(Landroid/graphics/drawable/Drawable;ZLz3/b;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class e extends f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Drawable f293a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f294b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final b f295c;

    public e(@NotNull Drawable drawable, boolean z10, @NotNull b bVar) {
        super((DefaultConstructorMarker) null);
        this.f293a = drawable;
        this.f294b = z10;
        this.f295c = bVar;
    }

    public static /* synthetic */ e e(e eVar, Drawable drawable, boolean z10, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            drawable = eVar.f293a;
        }
        if ((i10 & 2) != 0) {
            z10 = eVar.f294b;
        }
        if ((i10 & 4) != 0) {
            bVar = eVar.f295c;
        }
        return eVar.d(drawable, z10, bVar);
    }

    @NotNull
    public final Drawable a() {
        return this.f293a;
    }

    public final boolean b() {
        return this.f294b;
    }

    @NotNull
    public final b c() {
        return this.f295c;
    }

    @NotNull
    public final e d(@NotNull Drawable drawable, boolean z10, @NotNull b bVar) {
        return new e(drawable, z10, bVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.a(this.f293a, eVar.f293a) && this.f294b == eVar.f294b && Intrinsics.a(this.f295c, eVar.f295c);
    }

    @NotNull
    public final Drawable f() {
        return this.f293a;
    }

    public int hashCode() {
        Drawable drawable = this.f293a;
        int i10 = 0;
        int hashCode = (drawable != null ? drawable.hashCode() : 0) * 31;
        boolean z10 = this.f294b;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode + (z10 ? 1 : 0)) * 31;
        b bVar = this.f295c;
        if (bVar != null) {
            i10 = bVar.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "DrawableResult(drawable=" + this.f293a + ", isSampled=" + this.f294b + ", dataSource=" + this.f295c + ")";
    }
}

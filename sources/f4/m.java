package f4;

import android.graphics.drawable.Drawable;
import f4.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001b"}, d2 = {"Lf4/m;", "Lf4/i;", "", "toString", "", "hashCode", "", "other", "", "equals", "Landroid/graphics/drawable/Drawable;", "a", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "drawable", "Lf4/h;", "b", "Lf4/h;", "()Lf4/h;", "request", "Lf4/i$a;", "c", "Lf4/i$a;", "()Lf4/i$a;", "metadata", "<init>", "(Landroid/graphics/drawable/Drawable;Lf4/h;Lf4/i$a;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class m extends i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Drawable f11254a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final h f11255b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final i.a f11256c;

    public m(@NotNull Drawable drawable, @NotNull h hVar, @NotNull i.a aVar) {
        super((DefaultConstructorMarker) null);
        this.f11254a = drawable;
        this.f11255b = hVar;
        this.f11256c = aVar;
    }

    @NotNull
    public Drawable a() {
        return this.f11254a;
    }

    @NotNull
    public h b() {
        return this.f11255b;
    }

    @NotNull
    public final i.a c() {
        return this.f11256c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.a(a(), mVar.a()) && Intrinsics.a(b(), mVar.b()) && Intrinsics.a(this.f11256c, mVar.f11256c);
    }

    public int hashCode() {
        Drawable a10 = a();
        int i10 = 0;
        int hashCode = (a10 != null ? a10.hashCode() : 0) * 31;
        h b10 = b();
        int hashCode2 = (hashCode + (b10 != null ? b10.hashCode() : 0)) * 31;
        i.a aVar = this.f11256c;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "SuccessResult(drawable=" + a() + ", request=" + b() + ", metadata=" + this.f11256c + ")";
    }
}

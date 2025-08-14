package f4;

import android.graphics.drawable.Drawable;
import d4.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z3.b;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lf4/i;", "", "Landroid/graphics/drawable/Drawable;", "a", "()Landroid/graphics/drawable/Drawable;", "drawable", "Lf4/h;", "b", "()Lf4/h;", "request", "<init>", "()V", "Lf4/m;", "Lf4/f;", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public abstract class i {

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\n\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012¨\u0006\u001c"}, d2 = {"Lf4/i$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Ld4/l;", "a", "Ld4/l;", "getMemoryCacheKey", "()Ld4/l;", "memoryCacheKey", "b", "Z", "isSampled", "()Z", "Lz3/b;", "c", "Lz3/b;", "()Lz3/b;", "dataSource", "d", "isPlaceholderMemoryCacheKeyPresent", "<init>", "(Ld4/l;ZLz3/b;Z)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final l f11243a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f11244b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final b f11245c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f11246d;

        public a(l lVar, boolean z10, @NotNull b bVar, boolean z11) {
            this.f11243a = lVar;
            this.f11244b = z10;
            this.f11245c = bVar;
            this.f11246d = z11;
        }

        @NotNull
        public final b a() {
            return this.f11245c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f11243a, aVar.f11243a) && this.f11244b == aVar.f11244b && Intrinsics.a(this.f11245c, aVar.f11245c) && this.f11246d == aVar.f11246d;
        }

        public int hashCode() {
            l lVar = this.f11243a;
            int i10 = 0;
            int hashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
            boolean z10 = this.f11244b;
            boolean z11 = true;
            if (z10) {
                z10 = true;
            }
            int i11 = (hashCode + (z10 ? 1 : 0)) * 31;
            b bVar = this.f11245c;
            if (bVar != null) {
                i10 = bVar.hashCode();
            }
            int i12 = (i11 + i10) * 31;
            boolean z12 = this.f11246d;
            if (!z12) {
                z11 = z12;
            }
            return i12 + (z11 ? 1 : 0);
        }

        @NotNull
        public String toString() {
            return "Metadata(memoryCacheKey=" + this.f11243a + ", isSampled=" + this.f11244b + ", dataSource=" + this.f11245c + ", isPlaceholderMemoryCacheKeyPresent=" + this.f11246d + ")";
        }
    }

    private i() {
    }

    public /* synthetic */ i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Drawable a();

    @NotNull
    public abstract h b();
}

package f4;

import android.graphics.Bitmap;
import androidx.lifecycle.m;
import androidx.privacysandbox.ads.adservices.topics.a;
import g4.f;
import g4.h;
import j4.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln.j0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001b\u0012\b\u0010%\u001a\u0004\u0018\u00010!\u0012\b\u0010*\u001a\u0004\u0018\u00010&\u0012\b\u0010/\u001a\u0004\u0018\u00010+\u0012\b\u00103\u001a\u0004\u0018\u00010\u0003\u0012\b\u00104\u001a\u0004\u0018\u00010\u0003\u0012\b\u00108\u001a\u0004\u0018\u000105\u0012\b\u00109\u001a\u0004\u0018\u000105\u0012\b\u0010:\u001a\u0004\u0018\u000105¢\u0006\u0004\b;\u0010<J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010%\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010*\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010/\u001a\u0004\u0018\u00010+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u0016\u0010.R\u0019\u00103\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b\n\u00102R\u0019\u00104\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b(\u00101\u001a\u0004\b\u0010\u00102R\u0019\u00108\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\b\u0018\u00106\u001a\u0004\b,\u00107R\u0019\u00109\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\b\u0012\u00106\u001a\u0004\b\u001c\u00107R\u0019\u0010:\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\b#\u00106\u001a\u0004\b0\u00107¨\u0006="}, d2 = {"Lf4/d;", "", "other", "", "equals", "", "hashCode", "", "toString", "Landroidx/lifecycle/m;", "a", "Landroidx/lifecycle/m;", "f", "()Landroidx/lifecycle/m;", "lifecycle", "Lg4/h;", "b", "Lg4/h;", "k", "()Lg4/h;", "sizeResolver", "Lg4/f;", "c", "Lg4/f;", "j", "()Lg4/f;", "scale", "Lln/j0;", "d", "Lln/j0;", "e", "()Lln/j0;", "dispatcher", "Lj4/b;", "Lj4/b;", "l", "()Lj4/b;", "transition", "Lg4/d;", "Lg4/d;", "i", "()Lg4/d;", "precision", "Landroid/graphics/Bitmap$Config;", "g", "Landroid/graphics/Bitmap$Config;", "()Landroid/graphics/Bitmap$Config;", "bitmapConfig", "h", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "allowHardware", "allowRgb565", "Lf4/b;", "Lf4/b;", "()Lf4/b;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "<init>", "(Landroidx/lifecycle/m;Lg4/h;Lg4/f;Lln/j0;Lj4/b;Lg4/d;Landroid/graphics/Bitmap$Config;Ljava/lang/Boolean;Ljava/lang/Boolean;Lf4/b;Lf4/b;Lf4/b;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final m f11173a;

    /* renamed from: b  reason: collision with root package name */
    private final h f11174b;

    /* renamed from: c  reason: collision with root package name */
    private final f f11175c;

    /* renamed from: d  reason: collision with root package name */
    private final j0 f11176d;

    /* renamed from: e  reason: collision with root package name */
    private final b f11177e;

    /* renamed from: f  reason: collision with root package name */
    private final g4.d f11178f;

    /* renamed from: g  reason: collision with root package name */
    private final Bitmap.Config f11179g;

    /* renamed from: h  reason: collision with root package name */
    private final Boolean f11180h;

    /* renamed from: i  reason: collision with root package name */
    private final Boolean f11181i;

    /* renamed from: j  reason: collision with root package name */
    private final b f11182j;

    /* renamed from: k  reason: collision with root package name */
    private final b f11183k;

    /* renamed from: l  reason: collision with root package name */
    private final b f11184l;

    public d(m mVar, h hVar, f fVar, j0 j0Var, b bVar, g4.d dVar, Bitmap.Config config, Boolean bool, Boolean bool2, b bVar2, b bVar3, b bVar4) {
        this.f11173a = mVar;
        this.f11174b = hVar;
        this.f11175c = fVar;
        this.f11176d = j0Var;
        this.f11177e = bVar;
        this.f11178f = dVar;
        this.f11179g = config;
        this.f11180h = bool;
        this.f11181i = bool2;
        this.f11182j = bVar2;
        this.f11183k = bVar3;
        this.f11184l = bVar4;
    }

    public final Boolean a() {
        return this.f11180h;
    }

    public final Boolean b() {
        return this.f11181i;
    }

    public final Bitmap.Config c() {
        return this.f11179g;
    }

    public final b d() {
        return this.f11183k;
    }

    public final j0 e() {
        return this.f11176d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return Intrinsics.a(this.f11173a, dVar.f11173a) && Intrinsics.a(this.f11174b, dVar.f11174b) && this.f11175c == dVar.f11175c && Intrinsics.a(this.f11176d, dVar.f11176d) && Intrinsics.a(this.f11177e, dVar.f11177e) && this.f11178f == dVar.f11178f && this.f11179g == dVar.f11179g && Intrinsics.a(this.f11180h, dVar.f11180h) && Intrinsics.a(this.f11181i, dVar.f11181i) && this.f11182j == dVar.f11182j && this.f11183k == dVar.f11183k && this.f11184l == dVar.f11184l;
        }
    }

    public final m f() {
        return this.f11173a;
    }

    public final b g() {
        return this.f11182j;
    }

    public final b h() {
        return this.f11184l;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        m mVar = this.f11173a;
        int i21 = 0;
        if (mVar != null) {
            i10 = mVar.hashCode();
        } else {
            i10 = 0;
        }
        int i22 = i10 * 31;
        h hVar = this.f11174b;
        if (hVar != null) {
            i11 = hVar.hashCode();
        } else {
            i11 = 0;
        }
        int i23 = (i22 + i11) * 31;
        f fVar = this.f11175c;
        if (fVar != null) {
            i12 = fVar.hashCode();
        } else {
            i12 = 0;
        }
        int i24 = (i23 + i12) * 31;
        j0 j0Var = this.f11176d;
        if (j0Var != null) {
            i13 = j0Var.hashCode();
        } else {
            i13 = 0;
        }
        int i25 = (i24 + i13) * 31;
        b bVar = this.f11177e;
        if (bVar != null) {
            i14 = bVar.hashCode();
        } else {
            i14 = 0;
        }
        int i26 = (i25 + i14) * 31;
        g4.d dVar = this.f11178f;
        if (dVar != null) {
            i15 = dVar.hashCode();
        } else {
            i15 = 0;
        }
        int i27 = (i26 + i15) * 31;
        Bitmap.Config config = this.f11179g;
        if (config != null) {
            i16 = config.hashCode();
        } else {
            i16 = 0;
        }
        int i28 = (i27 + i16) * 31;
        Boolean bool = this.f11180h;
        if (bool != null) {
            i17 = a.a(bool.booleanValue());
        } else {
            i17 = 0;
        }
        int i29 = (i28 + i17) * 31;
        Boolean bool2 = this.f11181i;
        if (bool2 != null) {
            i18 = a.a(bool2.booleanValue());
        } else {
            i18 = 0;
        }
        int i30 = (i29 + i18) * 31;
        b bVar2 = this.f11182j;
        if (bVar2 != null) {
            i19 = bVar2.hashCode();
        } else {
            i19 = 0;
        }
        int i31 = (i30 + i19) * 31;
        b bVar3 = this.f11183k;
        if (bVar3 != null) {
            i20 = bVar3.hashCode();
        } else {
            i20 = 0;
        }
        int i32 = (i31 + i20) * 31;
        b bVar4 = this.f11184l;
        if (bVar4 != null) {
            i21 = bVar4.hashCode();
        }
        return i32 + i21;
    }

    public final g4.d i() {
        return this.f11178f;
    }

    public final f j() {
        return this.f11175c;
    }

    public final h k() {
        return this.f11174b;
    }

    public final b l() {
        return this.f11177e;
    }

    @NotNull
    public String toString() {
        return "DefinedRequestOptions(lifecycle=" + this.f11173a + ", sizeResolver=" + this.f11174b + ", scale=" + this.f11175c + ", " + "dispatcher=" + this.f11176d + ", transition=" + this.f11177e + ", precision=" + this.f11178f + ", bitmapConfig=" + this.f11179g + ", " + "allowHardware=" + this.f11180h + ", allowRgb565=" + this.f11181i + ", memoryCachePolicy=" + this.f11182j + ", " + "diskCachePolicy=" + this.f11183k + ", networkCachePolicy=" + this.f11184l + ')';
    }
}

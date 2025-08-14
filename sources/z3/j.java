package z3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.privacysandbox.ads.adservices.topics.a;
import f4.b;
import f4.l;
import g4.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u001e\u001a\u00020\u001a\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020$\u0012\u0006\u0010.\u001a\u00020)\u0012\u0006\u00103\u001a\u00020/\u0012\u0006\u00105\u001a\u00020/\u0012\u0006\u00107\u001a\u00020/¢\u0006\u0004\b8\u00109J\u0013\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010!\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b\n\u0010 R\u0017\u0010#\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\u0010\u0010 R\u0017\u0010(\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010.\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u00103\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b\u001c\u00100\u001a\u0004\b1\u00102R\u0017\u00105\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b\"\u00102R\u0017\u00107\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b6\u00100\u001a\u0004\b*\u00102¨\u0006:"}, d2 = {"Lz3/j;", "", "other", "", "equals", "", "hashCode", "", "toString", "Landroid/content/Context;", "a", "Landroid/content/Context;", "e", "()Landroid/content/Context;", "context", "Landroid/graphics/Bitmap$Config;", "b", "Landroid/graphics/Bitmap$Config;", "d", "()Landroid/graphics/Bitmap$Config;", "config", "Landroid/graphics/ColorSpace;", "c", "Landroid/graphics/ColorSpace;", "()Landroid/graphics/ColorSpace;", "colorSpace", "Lg4/f;", "Lg4/f;", "i", "()Lg4/f;", "scale", "Z", "()Z", "allowInexactSize", "f", "allowRgb565", "Lokhttp3/Headers;", "g", "Lokhttp3/Headers;", "()Lokhttp3/Headers;", "headers", "Lf4/l;", "h", "Lf4/l;", "getParameters", "()Lf4/l;", "parameters", "Lf4/b;", "Lf4/b;", "getMemoryCachePolicy", "()Lf4/b;", "memoryCachePolicy", "j", "diskCachePolicy", "k", "networkCachePolicy", "<init>", "(Landroid/content/Context;Landroid/graphics/Bitmap$Config;Landroid/graphics/ColorSpace;Lg4/f;ZZLokhttp3/Headers;Lf4/l;Lf4/b;Lf4/b;Lf4/b;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class j {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f16383a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Bitmap.Config f16384b;

    /* renamed from: c  reason: collision with root package name */
    private final ColorSpace f16385c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final f f16386d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f16387e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f16388f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Headers f16389g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final l f16390h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final b f16391i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final b f16392j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final b f16393k;

    public j(@NotNull Context context, @NotNull Bitmap.Config config, ColorSpace colorSpace, @NotNull f fVar, boolean z10, boolean z11, @NotNull Headers headers, @NotNull l lVar, @NotNull b bVar, @NotNull b bVar2, @NotNull b bVar3) {
        this.f16383a = context;
        this.f16384b = config;
        this.f16385c = colorSpace;
        this.f16386d = fVar;
        this.f16387e = z10;
        this.f16388f = z11;
        this.f16389g = headers;
        this.f16390h = lVar;
        this.f16391i = bVar;
        this.f16392j = bVar2;
        this.f16393k = bVar3;
    }

    public final boolean a() {
        return this.f16387e;
    }

    public final boolean b() {
        return this.f16388f;
    }

    public final ColorSpace c() {
        return this.f16385c;
    }

    @NotNull
    public final Bitmap.Config d() {
        return this.f16384b;
    }

    @NotNull
    public final Context e() {
        return this.f16383a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return Intrinsics.a(this.f16383a, jVar.f16383a) && this.f16384b == jVar.f16384b && Intrinsics.a(this.f16385c, jVar.f16385c) && this.f16386d == jVar.f16386d && this.f16387e == jVar.f16387e && this.f16388f == jVar.f16388f && Intrinsics.a(this.f16389g, jVar.f16389g) && Intrinsics.a(this.f16390h, jVar.f16390h) && this.f16391i == jVar.f16391i && this.f16392j == jVar.f16392j && this.f16393k == jVar.f16393k;
        }
    }

    @NotNull
    public final b f() {
        return this.f16392j;
    }

    @NotNull
    public final Headers g() {
        return this.f16389g;
    }

    @NotNull
    public final b h() {
        return this.f16393k;
    }

    public int hashCode() {
        int i10;
        int hashCode = ((this.f16383a.hashCode() * 31) + this.f16384b.hashCode()) * 31;
        ColorSpace colorSpace = this.f16385c;
        if (colorSpace != null) {
            i10 = colorSpace.hashCode();
        } else {
            i10 = 0;
        }
        return ((((((((((((((((hashCode + i10) * 31) + this.f16386d.hashCode()) * 31) + a.a(this.f16387e)) * 31) + a.a(this.f16388f)) * 31) + this.f16389g.hashCode()) * 31) + this.f16390h.hashCode()) * 31) + this.f16391i.hashCode()) * 31) + this.f16392j.hashCode()) * 31) + this.f16393k.hashCode();
    }

    @NotNull
    public final f i() {
        return this.f16386d;
    }

    @NotNull
    public String toString() {
        return "Options(context=" + this.f16383a + ", config=" + this.f16384b + ", colorSpace=" + this.f16385c + ", scale=" + this.f16386d + ", " + "allowInexactSize=" + this.f16387e + ", allowRgb565=" + this.f16388f + ", headers=" + this.f16389g + ", " + "parameters=" + this.f16390h + ", memoryCachePolicy=" + this.f16391i + ", diskCachePolicy=" + this.f16392j + ", " + "networkCachePolicy=" + this.f16393k + ')';
    }
}

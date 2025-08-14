package a4;

import a4.g;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import k4.e;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x3.a;
import z3.b;
import z3.g;
import z3.j;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"La4/d;", "La4/g;", "Landroid/graphics/drawable/Drawable;", "data", "", "f", "Lx3/a;", "pool", "Lg4/g;", "size", "Lz3/j;", "options", "La4/f;", "d", "(Lx3/a;Landroid/graphics/drawable/Drawable;Lg4/g;Lz3/j;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lz3/g;", "a", "Lz3/g;", "drawableDecoder", "<init>", "(Lz3/g;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class d implements g<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    private final g f292a;

    public d(@NotNull g gVar) {
        this.f292a = gVar;
    }

    /* renamed from: d */
    public Object c(@NotNull a aVar, @NotNull Drawable drawable, @NotNull g4.g gVar, @NotNull j jVar, @NotNull kotlin.coroutines.d<? super f> dVar) {
        boolean k10 = e.k(drawable);
        if (k10) {
            drawable = new BitmapDrawable(jVar.e().getResources(), this.f292a.a(drawable, jVar.d(), gVar, jVar.i(), jVar.a()));
        }
        return new e(drawable, k10, b.MEMORY);
    }

    /* renamed from: e */
    public boolean a(@NotNull Drawable drawable) {
        return g.a.a(this, drawable);
    }

    /* renamed from: f */
    public String b(@NotNull Drawable drawable) {
        return null;
    }
}

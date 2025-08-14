package a4;

import a4.g;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import g4.g;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import x3.a;
import z3.j;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"La4/b;", "La4/g;", "Landroid/graphics/Bitmap;", "data", "", "f", "Lx3/a;", "pool", "Lg4/g;", "size", "Lz3/j;", "options", "La4/f;", "d", "(Lx3/a;Landroid/graphics/Bitmap;Lg4/g;Lz3/j;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class b implements g<Bitmap> {
    /* renamed from: d */
    public Object c(@NotNull a aVar, @NotNull Bitmap bitmap, @NotNull g gVar, @NotNull j jVar, @NotNull d<? super f> dVar) {
        return new e(new BitmapDrawable(jVar.e().getResources(), bitmap), false, z3.b.MEMORY);
    }

    /* renamed from: e */
    public boolean a(@NotNull Bitmap bitmap) {
        return g.a.a(this, bitmap);
    }

    /* renamed from: f */
    public String b(@NotNull Bitmap bitmap) {
        return null;
    }
}

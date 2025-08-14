package k4;

import a4.g;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import g4.a;
import g4.i;
import h4.c;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b\"\b\b\u0000\u0010\t*\u00020\b*\u00020\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\u00008@X\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lf4/h;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "resId", "default", "c", "(Lf4/h;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "", "T", "data", "La4/g;", "a", "(Lf4/h;Ljava/lang/Object;)La4/g;", "", "b", "(Lf4/h;)Z", "allowInexactSize", "coil-base_release"}, k = 2, mv = {1, 4, 0})
public final class h {
    public static final <T> g<T> a(@NotNull f4.h hVar, @NotNull T t10) {
        Pair<g<?>, Class<?>> t11 = hVar.t();
        if (t11 == null) {
            return null;
        }
        g<T> a10 = t11.a();
        if (!t11.b().isAssignableFrom(t10.getClass())) {
            throw new IllegalStateException((a10.getClass().getName() + " cannot handle data with type " + t10.getClass().getName() + '.').toString());
        } else if (a10 != null) {
            return a10;
        } else {
            throw new NullPointerException("null cannot be cast to non-null type coil.fetch.Fetcher<T>");
        }
    }

    public static final boolean b(@NotNull f4.h hVar) {
        int i10 = g.f11854a[hVar.D().ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        if (i10 != 3) {
            throw new r();
        } else if ((hVar.G() instanceof c) && (((c) hVar.G()).getView() instanceof ImageView) && (hVar.F() instanceof i) && ((i) hVar.F()).getView() == ((c) hVar.G()).getView()) {
            return true;
        } else {
            if (hVar.o().k() != null || !(hVar.F() instanceof a)) {
                return false;
            }
            return true;
        }
    }

    public static final Drawable c(@NotNull f4.h hVar, Drawable drawable, Integer num, Drawable drawable2) {
        if (drawable != null) {
            return drawable;
        }
        if (num == null) {
            return drawable2;
        }
        if (num.intValue() == 0) {
            return null;
        }
        return c.a(hVar.k(), num.intValue());
    }
}

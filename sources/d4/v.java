package d4;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import f4.i;
import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008Â\u0002X\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lf4/i;", "Landroid/graphics/Bitmap;", "b", "(Lf4/i;)Landroid/graphics/Bitmap;", "bitmap", "coil-base_release"}, k = 2, mv = {1, 4, 0})
public final class v {
    /* access modifiers changed from: private */
    public static final Bitmap b(i iVar) {
        Drawable a10 = iVar.a();
        if (!(a10 instanceof BitmapDrawable)) {
            a10 = null;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) a10;
        if (bitmapDrawable != null) {
            return bitmapDrawable.getBitmap();
        }
        return null;
    }
}

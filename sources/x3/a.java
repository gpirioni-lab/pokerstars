package x3;

import android.graphics.Bitmap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J$\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&J$\u0010\f\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H&¨\u0006\u000f"}, d2 = {"Lx3/a;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "b", "", "width", "height", "Landroid/graphics/Bitmap$Config;", "config", "c", "e", "level", "a", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public interface a {
    void a(int i10);

    void b(@NotNull Bitmap bitmap);

    @NotNull
    Bitmap c(int i10, int i11, @NotNull Bitmap.Config config);

    @NotNull
    Bitmap e(int i10, int i11, @NotNull Bitmap.Config config);
}

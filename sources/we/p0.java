package we;

import android.graphics.Bitmap;
import android.view.View;
import com.pokerstars.mf.d1;
import com.pokerstars.mpbba.api.utils.ViewUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

public final class p0 {
    public static final void a(@NotNull View view, @NotNull File file, @NotNull String str) {
        Bitmap viewBitmap = ViewUtils.getViewBitmap(view);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, str));
            if (viewBitmap != null) {
                viewBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            }
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e10) {
            d1.f(e10);
        } catch (IOException e11) {
            d1.f(e11);
        }
    }
}

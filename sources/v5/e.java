package v5;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

public class e implements d {
    public void a(int i10) {
    }

    public void b(Bitmap bitmap) {
        bitmap.recycle();
    }

    @NonNull
    public Bitmap c(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    public void d() {
    }

    @NonNull
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        return c(i10, i11, config);
    }
}

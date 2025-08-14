package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class g2 {
    @NonNull
    public static g2 a(@NonNull Surface surface, @NonNull Size size, int i10) {
        return new g(surface, size, i10);
    }

    public abstract int b();

    @NonNull
    public abstract Size c();

    @NonNull
    public abstract Surface d();
}

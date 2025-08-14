package androidx.camera.core;

import android.graphics.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.k;
import androidx.camera.core.impl.v2;

@RequiresApi
public interface s1 {
    void a(@NonNull k.b bVar);

    @NonNull
    v2 b();

    int c();

    @NonNull
    Matrix d();

    long getTimestamp();
}

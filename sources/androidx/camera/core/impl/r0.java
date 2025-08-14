package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.common.util.concurrent.ListenableFuture;

@RequiresApi
public interface r0 {
    void a(@NonNull Surface surface, int i10);

    @NonNull
    ListenableFuture<Void> b();

    void c(@NonNull Size size);

    void close();

    void d(@NonNull o1 o1Var);
}

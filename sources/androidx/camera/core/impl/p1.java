package androidx.camera.core.impl;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.v1;
import java.util.concurrent.Executor;

@RequiresApi
public interface p1 {

    public interface a {
        void a(@NonNull p1 p1Var);
    }

    @Nullable
    v1 b();

    int c();

    void close();

    void d();

    int e();

    void f(@NonNull a aVar, @NonNull Executor executor);

    @Nullable
    v1 g();

    int getHeight();

    @Nullable
    Surface getSurface();

    int getWidth();
}

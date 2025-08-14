package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.q0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

@RequiresApi
interface u1 {
    void a(@NonNull List<q0> list);

    void b();

    @NonNull
    ListenableFuture<Void> c(boolean z10);

    void close();

    @NonNull
    List<q0> d();

    @Nullable
    n2 e();

    void f(@Nullable n2 n2Var);

    @NonNull
    ListenableFuture<Void> g(@NonNull n2 n2Var, @NonNull CameraDevice cameraDevice, @NonNull d3 d3Var);
}

package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.k;

@RequiresApi
public interface w {
    void a(@NonNull k.b bVar);

    @NonNull
    v2 b();

    @NonNull
    u c();

    @NonNull
    CaptureResult d();

    @NonNull
    s e();

    @NonNull
    t f();

    @NonNull
    q g();

    long getTimestamp();
}

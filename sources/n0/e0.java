package n0;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import n0.f0;

@RequiresApi
class e0 implements f0.a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    protected final CameraCharacteristics f12440a;

    e0(@NonNull CameraCharacteristics cameraCharacteristics) {
        this.f12440a = cameraCharacteristics;
    }

    @Nullable
    public <T> T a(@NonNull CameraCharacteristics.Key<T> key) {
        return this.f12440a.get(key);
    }
}

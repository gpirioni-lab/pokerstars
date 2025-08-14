package o0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;

@RequiresApi
class h extends f {
    h(int i10, @NonNull Surface surface) {
        this(new OutputConfiguration(i10, surface));
    }

    @RequiresApi
    static h j(@NonNull OutputConfiguration outputConfiguration) {
        return new h(outputConfiguration);
    }

    public void c(@Nullable String str) {
        ((OutputConfiguration) f()).setPhysicalCameraId(str);
    }

    @Nullable
    public String d() {
        return null;
    }

    @NonNull
    public Object f() {
        i.a(this.f13123a instanceof OutputConfiguration);
        return this.f13123a;
    }

    h(@NonNull Object obj) {
        super(obj);
    }
}

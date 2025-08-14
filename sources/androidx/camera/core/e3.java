package androidx.camera.core;

import android.view.Surface;
import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import java.util.concurrent.Executor;

public interface e3 {

    @AutoValue
    public static abstract class a {
        @NonNull
        public static a c(int i10, @NonNull e3 e3Var) {
            return new i(i10, e3Var);
        }

        public abstract int a();

        @NonNull
        public abstract e3 b();
    }

    public enum b {
        USE_SURFACE_TEXTURE_TRANSFORM,
        APPLY_CROP_ROTATE_AND_MIRRORING
    }

    void a(@NonNull float[] fArr, @NonNull float[] fArr2);

    @NonNull
    Surface b(@NonNull Executor executor, @NonNull androidx.core.util.a<a> aVar);

    int c();

    void close();
}

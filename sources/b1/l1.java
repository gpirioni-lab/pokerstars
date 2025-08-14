package b1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.w2;
import androidx.camera.core.o3;

@RequiresApi
public interface l1 {

    public enum a {
        ACTIVE_STREAMING,
        ACTIVE_NON_STREAMING,
        INACTIVE
    }

    void a(@NonNull o3 o3Var);

    void b(@NonNull o3 o3Var, @NonNull w2 w2Var);

    @NonNull
    d2<q> c();

    @NonNull
    d2<z0> d();

    void e(@NonNull a aVar);
}

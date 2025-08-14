package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class g1 {
    @NonNull
    public static g1 a(@NonNull Object obj) {
        return new f(obj);
    }

    @NonNull
    public abstract Object b();
}

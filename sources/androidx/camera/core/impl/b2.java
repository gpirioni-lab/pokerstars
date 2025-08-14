package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi
public class b2<T> extends r2<T> {
    private b2(@Nullable Object obj, boolean z10) {
        super(obj, z10);
    }

    @NonNull
    public static <T> b2<T> i(@Nullable T t10) {
        return new b2<>(t10, false);
    }

    public void h(@Nullable T t10) {
        f(t10);
    }
}

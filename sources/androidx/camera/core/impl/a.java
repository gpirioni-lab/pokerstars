package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class a {
    a() {
    }

    @NonNull
    public static a a(@NonNull t2 t2Var, int i10, @NonNull Size size, @Nullable Range<Integer> range) {
        return new b(t2Var, i10, size, range);
    }

    public abstract int b();

    @NonNull
    public abstract Size c();

    @NonNull
    public abstract t2 d();

    @Nullable
    public abstract Range<Integer> e();
}

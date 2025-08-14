package androidx.camera.core;

import android.graphics.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.k;
import androidx.camera.core.impl.v2;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class c2 implements s1 {
    @NonNull
    public static s1 e(@NonNull v2 v2Var, long j10, int i10, @NonNull Matrix matrix) {
        return new h(v2Var, j10, i10, matrix);
    }

    public void a(@NonNull k.b bVar) {
        bVar.m(c());
    }

    @NonNull
    public abstract v2 b();

    public abstract int c();

    @NonNull
    public abstract Matrix d();

    public abstract long getTimestamp();
}

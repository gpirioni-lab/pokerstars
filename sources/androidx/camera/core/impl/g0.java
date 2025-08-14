package androidx.camera.core.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.d2;
import androidx.camera.core.v;
import androidx.camera.core.x;
import java.util.Set;

@RequiresApi
public interface g0 {

    public interface a {
        @NonNull
        g0 a(@NonNull Context context, @NonNull n0 n0Var, @Nullable v vVar) throws d2;
    }

    @NonNull
    j0 a(@NonNull String str) throws x;

    @NonNull
    Set<String> b();

    @Nullable
    Object c();
}

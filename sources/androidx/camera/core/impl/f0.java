package androidx.camera.core.impl;

import android.content.Context;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.d2;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RequiresApi
public interface f0 {

    public interface a {
        @NonNull
        f0 a(@NonNull Context context, @Nullable Object obj, @NonNull Set<String> set) throws d2;
    }

    @Nullable
    t2 a(@NonNull String str, int i10, @NonNull Size size);

    @NonNull
    Map<c3<?>, Size> b(@NonNull String str, @NonNull List<a> list, @NonNull List<c3<?>> list2);
}

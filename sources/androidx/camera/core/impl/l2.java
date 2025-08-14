package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.u0;
import java.util.Set;

@RequiresApi
public interface l2 extends u0 {
    @Nullable
    <ValueT> ValueT a(@NonNull u0.a<ValueT> aVar);

    boolean b(@NonNull u0.a<?> aVar);

    @NonNull
    Set<u0.a<?>> c();

    @Nullable
    <ValueT> ValueT d(@NonNull u0.a<ValueT> aVar, @Nullable ValueT valuet);

    @NonNull
    u0.c e(@NonNull u0.a<?> aVar);

    @NonNull
    u0 getConfig();
}

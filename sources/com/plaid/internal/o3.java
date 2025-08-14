package com.plaid.internal;

import com.plaid.internal.core.crashreporting.internal.models.Crash;
import java.util.List;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

public interface o3 {
    Object a(@NotNull Crash crash, @NotNull d<? super Boolean> dVar);

    Object a(@NotNull List<Crash> list, @NotNull d<? super Boolean> dVar);

    void a(@NotNull String str);
}

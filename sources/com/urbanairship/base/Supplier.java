package com.urbanairship.base;

import androidx.annotation.Nullable;

public interface Supplier<V> {
    @Nullable
    V get();
}

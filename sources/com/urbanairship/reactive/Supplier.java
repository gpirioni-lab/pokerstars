package com.urbanairship.reactive;

import androidx.annotation.NonNull;

public interface Supplier<T> {
    @NonNull
    T apply();
}

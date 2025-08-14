package com.urbanairship.reactive;

import androidx.annotation.NonNull;

public interface BiFunction<T, U, R> {
    @NonNull
    R apply(@NonNull T t10, @NonNull U u10);
}

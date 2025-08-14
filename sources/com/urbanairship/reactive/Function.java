package com.urbanairship.reactive;

import androidx.annotation.NonNull;

public interface Function<T, R> {
    @NonNull
    R apply(@NonNull T t10);
}

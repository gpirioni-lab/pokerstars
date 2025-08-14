package com.urbanairship.base;

import androidx.annotation.NonNull;

@FunctionalInterface
public interface Extender<T> {
    @NonNull
    T extend(@NonNull T t10);
}

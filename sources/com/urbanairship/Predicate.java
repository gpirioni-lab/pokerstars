package com.urbanairship;

import android.annotation.SuppressLint;

public interface Predicate<T> {
    @SuppressLint({"UnknownNullness"})
    boolean apply(T t10);
}

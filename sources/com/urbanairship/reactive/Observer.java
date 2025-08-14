package com.urbanairship.reactive;

import androidx.annotation.NonNull;

public interface Observer<T> {
    void onCompleted();

    void onError(@NonNull Exception exc);

    void onNext(@NonNull T t10);
}

package com.urbanairship.reactive;

import androidx.annotation.NonNull;

public class Subscriber<T> implements Observer<T> {
    public void onCompleted() {
    }

    public void onError(@NonNull Exception exc) {
    }

    public void onNext(@NonNull T t10) {
    }
}

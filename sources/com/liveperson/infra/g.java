package com.liveperson.infra;

import java.lang.Throwable;

public interface g<T, E extends Throwable> {
    void onError(E e10);

    void onSuccess(T t10);
}

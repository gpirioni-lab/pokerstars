package com.urbanairship;

public interface Cancelable {
    boolean cancel();

    boolean cancel(boolean z10);

    boolean isCancelled();

    boolean isDone();
}

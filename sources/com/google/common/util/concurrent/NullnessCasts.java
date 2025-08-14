package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
@ElementTypesAreNonnullByDefault
final class NullnessCasts {
    private NullnessCasts() {
    }

    @ParametricNullness
    static <T> T uncheckedCastNullableTToT(T t10) {
        return t10;
    }

    @ParametricNullness
    static <T> T uncheckedNull() {
        return null;
    }
}

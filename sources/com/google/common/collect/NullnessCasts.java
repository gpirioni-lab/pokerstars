package com.google.common.collect;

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
    static <T> T unsafeNull() {
        return null;
    }
}

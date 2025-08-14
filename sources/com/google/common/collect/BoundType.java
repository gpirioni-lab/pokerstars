package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
@ElementTypesAreNonnullByDefault
public enum BoundType {
    OPEN(false),
    CLOSED(true);
    
    final boolean inclusive;

    private BoundType(boolean z10) {
        this.inclusive = z10;
    }

    static BoundType forBoolean(boolean z10) {
        return z10 ? CLOSED : OPEN;
    }
}

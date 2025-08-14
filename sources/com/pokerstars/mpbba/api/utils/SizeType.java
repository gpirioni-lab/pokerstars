package com.pokerstars.mpbba.api.utils;

import androidx.annotation.Nullable;

public enum SizeType {
    PX("px", 0),
    DP("dp", 1),
    SP("sp", 2),
    PT("pt", 3),
    IN("in", 4),
    MM("mm", 5),
    PERCENT((String) null, -1);
    
    public final String suffix;
    public final int typedValue;

    private SizeType(String str, int i10) {
        this.suffix = str;
        this.typedValue = i10;
    }

    public static SizeType getSizeType(@Nullable String str) {
        if (str != null) {
            for (SizeType sizeType : values()) {
                String str2 = sizeType.suffix;
                if (str2 != null && str.endsWith(str2)) {
                    return sizeType;
                }
            }
        }
        return PERCENT;
    }
}

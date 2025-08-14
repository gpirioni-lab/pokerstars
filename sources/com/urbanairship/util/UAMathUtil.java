package com.urbanairship.util;

public abstract class UAMathUtil {
    public static int constrain(int i10, int i11, int i12) {
        return i10 > i12 ? i12 : Math.max(i10, i11);
    }
}

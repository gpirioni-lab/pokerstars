package com.fasterxml.jackson.core.sym;

public final class NameN extends a {

    /* renamed from: c  reason: collision with root package name */
    private final int f9324c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f9325d;

    private final boolean _equals2(int[] iArr) {
        int i10 = this.f9324c - 4;
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11 + 4] != this.f9325d[i11]) {
                return false;
            }
        }
        return true;
    }
}

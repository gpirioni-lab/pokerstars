package com.geocomply.internal;

import com.google.common.primitives.UnsignedBytes;

public final class GeoComplyClientDeviceConfigListener$1750$CancelReason extends GeoComplyClientDeviceConfigListener$1750$values {
    private static final int[] CancelReason = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    private static final int[] values = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    private int BuildConfig;
    private final int[] ClientDeviceConfigListenerNotFoundException;
    private int put;

    public GeoComplyClientDeviceConfigListener$1750$CancelReason(int i10, byte[] bArr) {
        int[] iArr;
        this.valueOf = bArr;
        if ((i10 & 8) == 0) {
            iArr = values;
        } else {
            iArr = CancelReason;
        }
        this.ClientDeviceConfigListenerNotFoundException = iArr;
        this.BuildConfig = 0;
        this.put = 0;
    }

    public final boolean values(byte[] bArr, int i10, int i11) {
        int i12 = this.BuildConfig;
        if (i12 == 6) {
            return false;
        }
        int i13 = i11 + i10;
        int i14 = this.put;
        byte[] bArr2 = this.valueOf;
        int[] iArr = this.ClientDeviceConfigListenerNotFoundException;
        int i15 = i14;
        int i16 = 0;
        int i17 = i12;
        int i18 = i10;
        while (i18 < i13) {
            if (i17 == 0) {
                while (true) {
                    int i19 = i18 + 4;
                    if (i19 > i13) {
                        break;
                    }
                    i15 = iArr[bArr[i18 + 3] & UnsignedBytes.MAX_VALUE] | (iArr[bArr[i18 + 1] & UnsignedBytes.MAX_VALUE] << 12) | (iArr[bArr[i18] & UnsignedBytes.MAX_VALUE] << 18) | (iArr[bArr[i18 + 2] & UnsignedBytes.MAX_VALUE] << 6);
                    if (i15 < 0) {
                        break;
                    }
                    bArr2[i16 + 2] = (byte) i15;
                    bArr2[i16 + 1] = (byte) (i15 >> 8);
                    bArr2[i16] = (byte) (i15 >> 16);
                    i16 += 3;
                    i18 = i19;
                }
                if (i18 >= i13) {
                    break;
                }
            }
            int i20 = i18 + 1;
            int i21 = iArr[bArr[i18] & UnsignedBytes.MAX_VALUE];
            if (i17 != 0) {
                if (i17 != 1) {
                    if (i17 != 2) {
                        if (i17 != 3) {
                            if (i17 == 4) {
                                if (i21 != -2) {
                                    if (i21 != -1) {
                                        this.BuildConfig = 6;
                                        return false;
                                    }
                                }
                                i17++;
                            } else if (i17 == 5 && i21 != -1) {
                                this.BuildConfig = 6;
                                return false;
                            }
                        } else if (i21 >= 0) {
                            i15 = (i15 << 6) | i21;
                            bArr2[i16 + 2] = (byte) i15;
                            bArr2[i16 + 1] = (byte) (i15 >> 8);
                            bArr2[i16] = (byte) (i15 >> 16);
                            i16 += 3;
                            i18 = i20;
                            i17 = 0;
                        } else if (i21 == -2) {
                            bArr2[i16 + 1] = (byte) (i15 >> 2);
                            bArr2[i16] = (byte) (i15 >> 10);
                            i16 += 2;
                            i18 = i20;
                            i17 = 5;
                        } else if (i21 != -1) {
                            this.BuildConfig = 6;
                            return false;
                        }
                    } else if (i21 < 0) {
                        if (i21 == -2) {
                            bArr2[i16] = (byte) (i15 >> 4);
                            i16++;
                            i18 = i20;
                            i17 = 4;
                        } else if (i21 != -1) {
                            this.BuildConfig = 6;
                            return false;
                        }
                    }
                } else if (i21 < 0) {
                    if (i21 != -1) {
                        this.BuildConfig = 6;
                        return false;
                    }
                }
                i15 = (i15 << 6) | i21;
                i17++;
            } else if (i21 >= 0) {
                i17++;
                i15 = i21;
            } else if (i21 != -1) {
                this.BuildConfig = 6;
                return false;
            }
            i18 = i20;
        }
        if (i17 != 1) {
            if (i17 == 2) {
                bArr2[i16] = (byte) (i15 >> 4);
                i16++;
            } else if (i17 == 3) {
                int i22 = i16 + 1;
                bArr2[i16] = (byte) (i15 >> 10);
                i16 = i22 + 1;
                bArr2[i22] = (byte) (i15 >> 2);
            } else if (i17 == 4) {
                this.BuildConfig = 6;
                return false;
            }
            this.BuildConfig = i17;
            this.getCode = i16;
            return true;
        }
        this.BuildConfig = 6;
        return false;
    }
}

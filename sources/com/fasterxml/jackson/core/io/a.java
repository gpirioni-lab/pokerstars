package com.fasterxml.jackson.core.io;

import com.plaid.internal.f;
import java.util.Arrays;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f9153a;

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f9154b;

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f9155c;

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f9156d;

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f9157e;

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f9158f;

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f9159g;

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f9160h;

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f9161i;

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f9162j;

    static {
        int i10;
        char[] charArray = "0123456789ABCDEF".toCharArray();
        f9153a = charArray;
        int length = charArray.length;
        f9154b = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            f9154b[i11] = (byte) f9153a[i11];
        }
        int[] iArr = new int[256];
        for (int i12 = 0; i12 < 32; i12++) {
            iArr[i12] = -1;
        }
        iArr[34] = 1;
        iArr[92] = 1;
        f9155c = iArr;
        int length2 = iArr.length;
        int[] iArr2 = new int[length2];
        System.arraycopy(iArr, 0, iArr2, 0, length2);
        for (int i13 = 128; i13 < 256; i13++) {
            if ((i13 & 224) == 192) {
                i10 = 2;
            } else if ((i13 & 240) == 224) {
                i10 = 3;
            } else if ((i13 & f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_INSTITUTION_TRANSFER_VALUE) == 240) {
                i10 = 4;
            } else {
                i10 = -1;
            }
            iArr2[i13] = i10;
        }
        f9156d = iArr2;
        int[] iArr3 = new int[256];
        Arrays.fill(iArr3, -1);
        for (int i14 = 33; i14 < 256; i14++) {
            if (Character.isJavaIdentifierPart((char) i14)) {
                iArr3[i14] = 0;
            }
        }
        iArr3[64] = 0;
        iArr3[35] = 0;
        iArr3[42] = 0;
        iArr3[45] = 0;
        iArr3[43] = 0;
        f9157e = iArr3;
        int[] iArr4 = new int[256];
        System.arraycopy(iArr3, 0, iArr4, 0, 256);
        Arrays.fill(iArr4, 128, 128, 0);
        f9158f = iArr4;
        int[] iArr5 = new int[256];
        int[] iArr6 = f9156d;
        System.arraycopy(iArr6, 128, iArr5, 128, 128);
        Arrays.fill(iArr5, 0, 32, -1);
        iArr5[9] = 0;
        iArr5[10] = 10;
        iArr5[13] = 13;
        iArr5[42] = 42;
        f9159g = iArr5;
        int[] iArr7 = new int[256];
        System.arraycopy(iArr6, 128, iArr7, 128, 128);
        Arrays.fill(iArr7, 0, 32, -1);
        iArr7[32] = 1;
        iArr7[9] = 1;
        iArr7[10] = 10;
        iArr7[13] = 13;
        iArr7[47] = 47;
        iArr7[35] = 35;
        f9160h = iArr7;
        int[] iArr8 = new int[128];
        for (int i15 = 0; i15 < 32; i15++) {
            iArr8[i15] = -1;
        }
        iArr8[34] = 34;
        iArr8[92] = 92;
        iArr8[8] = 98;
        iArr8[9] = 116;
        iArr8[12] = 102;
        iArr8[10] = 110;
        iArr8[13] = 114;
        f9161i = iArr8;
        int[] iArr9 = new int[128];
        f9162j = iArr9;
        Arrays.fill(iArr9, -1);
        for (int i16 = 0; i16 < 10; i16++) {
            f9162j[i16 + 48] = i16;
        }
        for (int i17 = 0; i17 < 6; i17++) {
            int[] iArr10 = f9162j;
            int i18 = i17 + 10;
            iArr10[i17 + 97] = i18;
            iArr10[i17 + 65] = i18;
        }
    }

    public static void a(StringBuilder sb2, String str) {
        int[] iArr = f9161i;
        int length = iArr.length;
        int length2 = str.length();
        for (int i10 = 0; i10 < length2; i10++) {
            char charAt = str.charAt(i10);
            if (charAt >= length || iArr[charAt] == 0) {
                sb2.append(charAt);
            } else {
                sb2.append('\\');
                int i11 = iArr[charAt];
                if (i11 < 0) {
                    sb2.append('u');
                    sb2.append('0');
                    sb2.append('0');
                    char[] cArr = f9153a;
                    sb2.append(cArr[charAt >> 4]);
                    sb2.append(cArr[charAt & 15]);
                } else {
                    sb2.append((char) i11);
                }
            }
        }
    }

    public static int b(int i10) {
        if (i10 > 127) {
            return -1;
        }
        return f9162j[i10];
    }

    public static byte[] c() {
        return (byte[]) f9154b.clone();
    }

    public static char[] d() {
        return (char[]) f9153a.clone();
    }

    public static int[] e() {
        return f9161i;
    }

    public static int[] f() {
        return f9159g;
    }

    public static int[] g() {
        return f9155c;
    }

    public static int[] h() {
        return f9157e;
    }

    public static int[] i() {
        return f9156d;
    }

    public static int[] j() {
        return f9158f;
    }
}

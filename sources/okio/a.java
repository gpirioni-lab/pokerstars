package okio;

import com.google.common.primitives.UnsignedBytes;
import java.util.Arrays;
import okio.h;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f44212a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f44213b;

    static {
        h.a aVar = h.f44232d;
        f44212a = aVar.d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").m();
        f44213b = aVar.d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").m();
    }

    public static final byte[] a(@NotNull String str) {
        boolean z10;
        int i10;
        boolean z11;
        String str2 = str;
        int length = str.length();
        while (length > 0 && ((r6 = str2.charAt(length - 1)) == '=' || r6 == 10 || r6 == 13 || r6 == ' ' || r6 == 9)) {
            length--;
        }
        int i11 = (int) ((((long) length) * 6) / 8);
        byte[] bArr = new byte[i11];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            boolean z12 = true;
            if (i12 < length) {
                char charAt = str2.charAt(i12);
                if ('A' > charAt || charAt >= '[') {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    i10 = charAt - 'A';
                } else {
                    if ('a' > charAt || charAt >= '{') {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        i10 = charAt - 'G';
                    } else {
                        if ('0' > charAt || charAt >= ':') {
                            z12 = false;
                        }
                        if (z12) {
                            i10 = charAt + 4;
                        } else if (charAt == '+' || charAt == '-') {
                            i10 = 62;
                        } else if (charAt == '/' || charAt == '_') {
                            i10 = 63;
                        } else {
                            if (!(charAt == 10 || charAt == 13 || charAt == ' ' || charAt == 9)) {
                                return null;
                            }
                            i12++;
                        }
                    }
                }
                i14 = (i14 << 6) | i10;
                i13++;
                if (i13 % 4 == 0) {
                    int i16 = i15 + 1;
                    bArr[i15] = (byte) (i14 >> 16);
                    int i17 = i16 + 1;
                    bArr[i16] = (byte) (i14 >> 8);
                    bArr[i17] = (byte) i14;
                    i15 = i17 + 1;
                }
                i12++;
            } else {
                int i18 = i13 % 4;
                if (i18 == 1) {
                    return null;
                }
                if (i18 == 2) {
                    bArr[i15] = (byte) ((i14 << 12) >> 16);
                    i15++;
                } else if (i18 == 3) {
                    int i19 = i14 << 6;
                    int i20 = i15 + 1;
                    bArr[i15] = (byte) (i19 >> 16);
                    i15 = i20 + 1;
                    bArr[i20] = (byte) (i19 >> 8);
                }
                if (i15 == i11) {
                    return bArr;
                }
                return Arrays.copyOf(bArr, i15);
            }
        }
    }

    @NotNull
    public static final String b(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
        byte[] bArr3 = new byte[(((bArr.length + 2) / 3) * 4)];
        int length = bArr.length - (bArr.length % 3);
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            int i13 = i12 + 1;
            byte b11 = bArr[i12];
            int i14 = i13 + 1;
            byte b12 = bArr[i13];
            int i15 = i11 + 1;
            bArr3[i11] = bArr2[(b10 & UnsignedBytes.MAX_VALUE) >> 2];
            int i16 = i15 + 1;
            bArr3[i15] = bArr2[((b10 & 3) << 4) | ((b11 & UnsignedBytes.MAX_VALUE) >> 4)];
            int i17 = i16 + 1;
            bArr3[i16] = bArr2[((b11 & 15) << 2) | ((b12 & UnsignedBytes.MAX_VALUE) >> 6)];
            i11 = i17 + 1;
            bArr3[i17] = bArr2[b12 & 63];
            i10 = i14;
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b13 = bArr[i10];
            int i18 = i11 + 1;
            bArr3[i11] = bArr2[(b13 & UnsignedBytes.MAX_VALUE) >> 2];
            int i19 = i18 + 1;
            bArr3[i18] = bArr2[(b13 & 3) << 4];
            bArr3[i19] = 61;
            bArr3[i19 + 1] = 61;
        } else if (length2 == 2) {
            int i20 = i10 + 1;
            byte b14 = bArr[i10];
            byte b15 = bArr[i20];
            int i21 = i11 + 1;
            bArr3[i11] = bArr2[(b14 & UnsignedBytes.MAX_VALUE) >> 2];
            int i22 = i21 + 1;
            bArr3[i21] = bArr2[((b14 & 3) << 4) | ((b15 & UnsignedBytes.MAX_VALUE) >> 4)];
            bArr3[i22] = bArr2[(b15 & 15) << 2];
            bArr3[i22 + 1] = 61;
        }
        return f0.b(bArr3);
    }

    public static /* synthetic */ String c(byte[] bArr, byte[] bArr2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bArr2 = f44212a;
        }
        return b(bArr, bArr2);
    }
}

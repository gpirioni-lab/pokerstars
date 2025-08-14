package com.fasterxml.jackson.core.io;

import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import net.sf.scuba.smartcards.ISO7816;

public final class NumberOutput {

    /* renamed from: a  reason: collision with root package name */
    private static int f9143a = 1000000;

    /* renamed from: b  reason: collision with root package name */
    private static int f9144b = 1000000000;

    /* renamed from: c  reason: collision with root package name */
    private static long f9145c = 1000000000;

    /* renamed from: d  reason: collision with root package name */
    private static long f9146d = -2147483648L;

    /* renamed from: e  reason: collision with root package name */
    private static long f9147e = 2147483647L;

    /* renamed from: f  reason: collision with root package name */
    static final String f9148f = String.valueOf(Integer.MIN_VALUE);

    /* renamed from: g  reason: collision with root package name */
    static final String f9149g = String.valueOf(Long.MIN_VALUE);

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f9150h = new int[1000];

    /* renamed from: i  reason: collision with root package name */
    private static final String[] f9151i = {SessionDescription.SUPPORTED_SDP_VERSION, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "2", "3", "4", "5", "6", "7", "8", "9", "10"};

    /* renamed from: j  reason: collision with root package name */
    private static final String[] f9152j = {"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 10; i11++) {
            for (int i12 = 0; i12 < 10; i12++) {
                int i13 = 0;
                while (i13 < 10) {
                    f9150h[i10] = ((i11 + 48) << 16) | ((i12 + 48) << 8) | (i13 + 48);
                    i13++;
                    i10++;
                }
            }
        }
    }

    private static int _full3(int i10, char[] cArr, int i11) {
        int i12 = f9150h[i10];
        int i13 = i11 + 1;
        cArr[i11] = (char) (i12 >> 16);
        int i14 = i13 + 1;
        cArr[i13] = (char) ((i12 >> 8) & 127);
        int i15 = i14 + 1;
        cArr[i14] = (char) (i12 & 127);
        return i15;
    }

    private static int _leading3(int i10, char[] cArr, int i11) {
        int i12 = f9150h[i10];
        if (i10 > 9) {
            if (i10 > 99) {
                cArr[i11] = (char) (i12 >> 16);
                i11++;
            }
            cArr[i11] = (char) ((i12 >> 8) & 127);
            i11++;
        }
        int i13 = i11 + 1;
        cArr[i11] = (char) (i12 & 127);
        return i13;
    }

    private static int _outputFullBillion(int i10, char[] cArr, int i11) {
        int i12 = i10 / 1000;
        int i13 = i10 - (i12 * 1000);
        int i14 = i12 / 1000;
        int[] iArr = f9150h;
        int i15 = iArr[i14];
        int i16 = i11 + 1;
        cArr[i11] = (char) (i15 >> 16);
        int i17 = i16 + 1;
        cArr[i16] = (char) ((i15 >> 8) & 127);
        int i18 = i17 + 1;
        cArr[i17] = (char) (i15 & 127);
        int i19 = iArr[i12 - (i14 * 1000)];
        int i20 = i18 + 1;
        cArr[i18] = (char) (i19 >> 16);
        int i21 = i20 + 1;
        cArr[i20] = (char) ((i19 >> 8) & 127);
        int i22 = i21 + 1;
        cArr[i21] = (char) (i19 & 127);
        int i23 = iArr[i13];
        int i24 = i22 + 1;
        cArr[i22] = (char) (i23 >> 16);
        int i25 = i24 + 1;
        cArr[i24] = (char) ((i23 >> 8) & 127);
        int i26 = i25 + 1;
        cArr[i25] = (char) (i23 & 127);
        return i26;
    }

    private static int _outputSmallestI(char[] cArr, int i10) {
        String str = f9148f;
        int length = str.length();
        str.getChars(0, length, cArr, i10);
        return i10 + length;
    }

    private static int _outputSmallestL(char[] cArr, int i10) {
        String str = f9149g;
        int length = str.length();
        str.getChars(0, length, cArr, i10);
        return i10 + length;
    }

    private static int _outputUptoBillion(int i10, char[] cArr, int i11) {
        if (i10 >= f9143a) {
            int i12 = i10 / 1000;
            int i13 = i10 - (i12 * 1000);
            int i14 = i12 / 1000;
            int _leading3 = _leading3(i14, cArr, i11);
            int[] iArr = f9150h;
            int i15 = iArr[i12 - (i14 * 1000)];
            int i16 = _leading3 + 1;
            cArr[_leading3] = (char) (i15 >> 16);
            int i17 = i16 + 1;
            cArr[i16] = (char) ((i15 >> 8) & 127);
            int i18 = i17 + 1;
            cArr[i17] = (char) (i15 & 127);
            int i19 = iArr[i13];
            int i20 = i18 + 1;
            cArr[i18] = (char) (i19 >> 16);
            int i21 = i20 + 1;
            cArr[i20] = (char) ((i19 >> 8) & 127);
            int i22 = i21 + 1;
            cArr[i21] = (char) (i19 & 127);
            return i22;
        } else if (i10 < 1000) {
            return _leading3(i10, cArr, i11);
        } else {
            int i23 = i10 / 1000;
            return _outputUptoMillion(cArr, i11, i23, i10 - (i23 * 1000));
        }
    }

    private static int _outputUptoMillion(char[] cArr, int i10, int i11, int i12) {
        int[] iArr = f9150h;
        int i13 = iArr[i11];
        if (i11 > 9) {
            if (i11 > 99) {
                cArr[i10] = (char) (i13 >> 16);
                i10++;
            }
            cArr[i10] = (char) ((i13 >> 8) & 127);
            i10++;
        }
        int i14 = i10 + 1;
        cArr[i10] = (char) (i13 & 127);
        int i15 = iArr[i12];
        int i16 = i14 + 1;
        cArr[i14] = (char) (i15 >> 16);
        int i17 = i16 + 1;
        cArr[i16] = (char) ((i15 >> 8) & 127);
        int i18 = i17 + 1;
        cArr[i17] = (char) (i15 & 127);
        return i18;
    }

    public static int a(int i10, byte[] bArr, int i11) {
        int i12;
        if (i10 < 0) {
            if (i10 == Integer.MIN_VALUE) {
                return _outputSmallestI(bArr, i11);
            }
            bArr[i11] = 45;
            i10 = -i10;
            i11++;
        }
        if (i10 >= f9143a) {
            int i13 = f9144b;
            if (i10 >= i13) {
                int i14 = i10 - i13;
                if (i14 >= i13) {
                    i14 -= i13;
                    i12 = i11 + 1;
                    bArr[i11] = ISO7816.INS_INCREASE;
                } else {
                    i12 = i11 + 1;
                    bArr[i11] = 49;
                }
                return _outputFullBillion(i14, bArr, i12);
            }
            int i15 = i10 / 1000;
            int i16 = i15 / 1000;
            return _full3(i10 - (i15 * 1000), bArr, _full3(i15 - (i16 * 1000), bArr, _leading3(i16, bArr, i11)));
        } else if (i10 >= 1000) {
            int i17 = i10 / 1000;
            return _full3(i10 - (i17 * 1000), bArr, _leading3(i17, bArr, i11));
        } else if (i10 >= 10) {
            return _leading3(i10, bArr, i11);
        } else {
            int i18 = i11 + 1;
            bArr[i11] = (byte) (i10 + 48);
            return i18;
        }
    }

    public static int b(int i10, char[] cArr, int i11) {
        int i12;
        if (i10 < 0) {
            if (i10 == Integer.MIN_VALUE) {
                return _outputSmallestI(cArr, i11);
            }
            cArr[i11] = '-';
            i10 = -i10;
            i11++;
        }
        if (i10 >= f9143a) {
            int i13 = f9144b;
            if (i10 >= i13) {
                int i14 = i10 - i13;
                if (i14 >= i13) {
                    i14 -= i13;
                    i12 = i11 + 1;
                    cArr[i11] = '2';
                } else {
                    i12 = i11 + 1;
                    cArr[i11] = '1';
                }
                return _outputFullBillion(i14, cArr, i12);
            }
            int i15 = i10 / 1000;
            int i16 = i15 / 1000;
            return _full3(i10 - (i15 * 1000), cArr, _full3(i15 - (i16 * 1000), cArr, _leading3(i16, cArr, i11)));
        } else if (i10 >= 1000) {
            int i17 = i10 / 1000;
            return _full3(i10 - (i17 * 1000), cArr, _leading3(i17, cArr, i11));
        } else if (i10 >= 10) {
            return _leading3(i10, cArr, i11);
        } else {
            cArr[i11] = (char) (i10 + 48);
            return i11 + 1;
        }
    }

    public static int c(long j10, byte[] bArr, int i10) {
        int i11;
        if (j10 < 0) {
            if (j10 > f9146d) {
                return a((int) j10, bArr, i10);
            }
            if (j10 == Long.MIN_VALUE) {
                return _outputSmallestL(bArr, i10);
            }
            bArr[i10] = 45;
            j10 = -j10;
            i10++;
        } else if (j10 <= f9147e) {
            return a((int) j10, bArr, i10);
        }
        long j11 = f9145c;
        long j12 = j10 / j11;
        long j13 = j10 - (j12 * j11);
        if (j12 < j11) {
            i11 = _outputUptoBillion((int) j12, bArr, i10);
        } else {
            long j14 = j12 / j11;
            int _leading3 = _leading3((int) j14, bArr, i10);
            i11 = _outputFullBillion((int) (j12 - (j11 * j14)), bArr, _leading3);
        }
        return _outputFullBillion((int) j13, bArr, i11);
    }

    public static int d(long j10, char[] cArr, int i10) {
        int i11;
        if (j10 < 0) {
            if (j10 > f9146d) {
                return b((int) j10, cArr, i10);
            }
            if (j10 == Long.MIN_VALUE) {
                return _outputSmallestL(cArr, i10);
            }
            cArr[i10] = '-';
            j10 = -j10;
            i10++;
        } else if (j10 <= f9147e) {
            return b((int) j10, cArr, i10);
        }
        long j11 = f9145c;
        long j12 = j10 / j11;
        long j13 = j10 - (j12 * j11);
        if (j12 < j11) {
            i11 = _outputUptoBillion((int) j12, cArr, i10);
        } else {
            long j14 = j12 / j11;
            int _leading3 = _leading3((int) j14, cArr, i10);
            i11 = _outputFullBillion((int) (j12 - (j11 * j14)), cArr, _leading3);
        }
        return _outputFullBillion((int) j13, cArr, i11);
    }

    public static String e(double d10) {
        return Double.toString(d10);
    }

    public static String f(float f10) {
        return Float.toString(f10);
    }

    public static String g(int i10) {
        String[] strArr = f9151i;
        if (i10 < strArr.length) {
            if (i10 >= 0) {
                return strArr[i10];
            }
            int i11 = (-i10) - 1;
            String[] strArr2 = f9152j;
            if (i11 < strArr2.length) {
                return strArr2[i11];
            }
        }
        return Integer.toString(i10);
    }

    public static String h(long j10) {
        if (j10 > 2147483647L || j10 < -2147483648L) {
            return Long.toString(j10);
        }
        return g((int) j10);
    }

    private static int _outputSmallestI(byte[] bArr, int i10) {
        int length = f9148f.length();
        int i11 = 0;
        while (i11 < length) {
            bArr[i10] = (byte) f9148f.charAt(i11);
            i11++;
            i10++;
        }
        return i10;
    }

    private static int _outputSmallestL(byte[] bArr, int i10) {
        int length = f9149g.length();
        int i11 = 0;
        while (i11 < length) {
            bArr[i10] = (byte) f9149g.charAt(i11);
            i11++;
            i10++;
        }
        return i10;
    }

    private static int _full3(int i10, byte[] bArr, int i11) {
        int i12 = f9150h[i10];
        int i13 = i11 + 1;
        bArr[i11] = (byte) (i12 >> 16);
        int i14 = i13 + 1;
        bArr[i13] = (byte) (i12 >> 8);
        int i15 = i14 + 1;
        bArr[i14] = (byte) i12;
        return i15;
    }

    private static int _leading3(int i10, byte[] bArr, int i11) {
        int i12 = f9150h[i10];
        if (i10 > 9) {
            if (i10 > 99) {
                bArr[i11] = (byte) (i12 >> 16);
                i11++;
            }
            bArr[i11] = (byte) (i12 >> 8);
            i11++;
        }
        int i13 = i11 + 1;
        bArr[i11] = (byte) i12;
        return i13;
    }

    private static int _outputUptoMillion(byte[] bArr, int i10, int i11, int i12) {
        int[] iArr = f9150h;
        int i13 = iArr[i11];
        if (i11 > 9) {
            if (i11 > 99) {
                bArr[i10] = (byte) (i13 >> 16);
                i10++;
            }
            bArr[i10] = (byte) (i13 >> 8);
            i10++;
        }
        int i14 = i10 + 1;
        bArr[i10] = (byte) i13;
        int i15 = iArr[i12];
        int i16 = i14 + 1;
        bArr[i14] = (byte) (i15 >> 16);
        int i17 = i16 + 1;
        bArr[i16] = (byte) (i15 >> 8);
        int i18 = i17 + 1;
        bArr[i17] = (byte) i15;
        return i18;
    }

    private static int _outputFullBillion(int i10, byte[] bArr, int i11) {
        int i12 = i10 / 1000;
        int i13 = i10 - (i12 * 1000);
        int i14 = i12 / 1000;
        int i15 = i12 - (i14 * 1000);
        int[] iArr = f9150h;
        int i16 = iArr[i14];
        int i17 = i11 + 1;
        bArr[i11] = (byte) (i16 >> 16);
        int i18 = i17 + 1;
        bArr[i17] = (byte) (i16 >> 8);
        int i19 = i18 + 1;
        bArr[i18] = (byte) i16;
        int i20 = iArr[i15];
        int i21 = i19 + 1;
        bArr[i19] = (byte) (i20 >> 16);
        int i22 = i21 + 1;
        bArr[i21] = (byte) (i20 >> 8);
        int i23 = i22 + 1;
        bArr[i22] = (byte) i20;
        int i24 = iArr[i13];
        int i25 = i23 + 1;
        bArr[i23] = (byte) (i24 >> 16);
        int i26 = i25 + 1;
        bArr[i25] = (byte) (i24 >> 8);
        int i27 = i26 + 1;
        bArr[i26] = (byte) i24;
        return i27;
    }

    private static int _outputUptoBillion(int i10, byte[] bArr, int i11) {
        if (i10 >= f9143a) {
            int i12 = i10 / 1000;
            int i13 = i10 - (i12 * 1000);
            int i14 = i12 / 1000;
            int _leading3 = _leading3(i14, bArr, i11);
            int[] iArr = f9150h;
            int i15 = iArr[i12 - (i14 * 1000)];
            int i16 = _leading3 + 1;
            bArr[_leading3] = (byte) (i15 >> 16);
            int i17 = i16 + 1;
            bArr[i16] = (byte) (i15 >> 8);
            int i18 = i17 + 1;
            bArr[i17] = (byte) i15;
            int i19 = iArr[i13];
            int i20 = i18 + 1;
            bArr[i18] = (byte) (i19 >> 16);
            int i21 = i20 + 1;
            bArr[i20] = (byte) (i19 >> 8);
            int i22 = i21 + 1;
            bArr[i21] = (byte) i19;
            return i22;
        } else if (i10 < 1000) {
            return _leading3(i10, bArr, i11);
        } else {
            int i23 = i10 / 1000;
            return _outputUptoMillion(bArr, i11, i23, i10 - (i23 * 1000));
        }
    }
}

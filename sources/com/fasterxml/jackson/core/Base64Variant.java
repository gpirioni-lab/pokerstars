package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.google.common.primitives.UnsignedBytes;
import java.io.Serializable;
import java.util.Arrays;

public final class Base64Variant implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    private final transient int[] f9011a;

    /* renamed from: b  reason: collision with root package name */
    private final transient char[] f9012b;

    /* renamed from: c  reason: collision with root package name */
    private final transient byte[] f9013c;

    /* renamed from: d  reason: collision with root package name */
    final String f9014d;

    /* renamed from: e  reason: collision with root package name */
    private final transient boolean f9015e;

    /* renamed from: f  reason: collision with root package name */
    private final transient char f9016f;

    /* renamed from: g  reason: collision with root package name */
    private final transient int f9017g;

    public Base64Variant(String str, String str2, boolean z10, char c10, int i10) {
        int[] iArr = new int[128];
        this.f9011a = iArr;
        char[] cArr = new char[64];
        this.f9012b = cArr;
        this.f9013c = new byte[64];
        this.f9014d = str;
        this.f9015e = z10;
        this.f9016f = c10;
        this.f9017g = i10;
        int length = str2.length();
        if (length == 64) {
            str2.getChars(0, length, cArr, 0);
            Arrays.fill(iArr, -1);
            for (int i11 = 0; i11 < length; i11++) {
                char c11 = this.f9012b[i11];
                this.f9013c[i11] = (byte) c11;
                this.f9011a[c11] = i11;
            }
            if (z10) {
                this.f9011a[c10] = -2;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + length + ")");
    }

    /* access modifiers changed from: protected */
    public void _reportBase64EOF() throws IllegalArgumentException {
        throw new IllegalArgumentException(p());
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidBase64(char c10, int i10, String str) throws IllegalArgumentException {
        String str2;
        if (c10 <= ' ') {
            str2 = "Illegal white space character (code 0x" + Integer.toHexString(c10) + ") as character #" + (i10 + 1) + " of 4-char base64 unit: can only used between units";
        } else if (r(c10)) {
            str2 = "Unexpected padding character ('" + o() + "') as character #" + (i10 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(c10) || Character.isISOControl(c10)) {
            str2 = "Illegal character (code 0x" + Integer.toHexString(c10) + ") in base64 content";
        } else {
            str2 = "Illegal character '" + c10 + "' (code 0x" + Integer.toHexString(c10) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        throw new IllegalArgumentException(str2);
    }

    public void a(String str, ByteArrayBuilder byteArrayBuilder) throws IllegalArgumentException {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            char charAt = str.charAt(i10);
            if (charAt > ' ') {
                int c10 = c(charAt);
                if (c10 < 0) {
                    _reportInvalidBase64(charAt, 0, (String) null);
                }
                if (i11 >= length) {
                    _reportBase64EOF();
                }
                int i12 = i11 + 1;
                char charAt2 = str.charAt(i11);
                int c11 = c(charAt2);
                if (c11 < 0) {
                    _reportInvalidBase64(charAt2, 1, (String) null);
                }
                int i13 = (c10 << 6) | c11;
                if (i12 >= length) {
                    if (!q()) {
                        byteArrayBuilder.a(i13 >> 4);
                        return;
                    }
                    _reportBase64EOF();
                }
                int i14 = i12 + 1;
                char charAt3 = str.charAt(i12);
                int c12 = c(charAt3);
                if (c12 < 0) {
                    if (c12 != -2) {
                        _reportInvalidBase64(charAt3, 2, (String) null);
                    }
                    if (i14 >= length) {
                        _reportBase64EOF();
                    }
                    i10 = i14 + 1;
                    char charAt4 = str.charAt(i14);
                    if (!r(charAt4)) {
                        _reportInvalidBase64(charAt4, 3, "expected padding character '" + o() + "'");
                    }
                    byteArrayBuilder.a(i13 >> 4);
                } else {
                    int i15 = (i13 << 6) | c12;
                    if (i14 >= length) {
                        if (!q()) {
                            byteArrayBuilder.d(i15 >> 2);
                            return;
                        }
                        _reportBase64EOF();
                    }
                    i11 = i14 + 1;
                    char charAt5 = str.charAt(i14);
                    int c13 = c(charAt5);
                    if (c13 < 0) {
                        if (c13 != -2) {
                            _reportInvalidBase64(charAt5, 3, (String) null);
                        }
                        byteArrayBuilder.d(i15 >> 2);
                    } else {
                        byteArrayBuilder.b((i15 << 6) | c13);
                    }
                }
            }
            i10 = i11;
        }
    }

    public byte[] b(String str) throws IllegalArgumentException {
        ByteArrayBuilder byteArrayBuilder = new ByteArrayBuilder();
        a(str, byteArrayBuilder);
        return byteArrayBuilder.L();
    }

    public int c(char c10) {
        if (c10 <= 127) {
            return this.f9011a[c10];
        }
        return -1;
    }

    public int d(int i10) {
        if (i10 <= 127) {
            return this.f9011a[i10];
        }
        return -1;
    }

    public String e(byte[] bArr) {
        return f(bArr, false);
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public String f(byte[] bArr, boolean z10) {
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder((length >> 2) + length + (length >> 3));
        if (z10) {
            sb2.append('\"');
        }
        int m10 = m() >> 2;
        int i10 = 0;
        int i11 = length - 3;
        while (i10 <= i11) {
            int i12 = i10 + 1;
            int i13 = i12 + 1;
            int i14 = i13 + 1;
            i(sb2, (((bArr[i10] << 8) | (bArr[i12] & UnsignedBytes.MAX_VALUE)) << 8) | (bArr[i13] & UnsignedBytes.MAX_VALUE));
            m10--;
            if (m10 <= 0) {
                sb2.append('\\');
                sb2.append('n');
                m10 = m() >> 2;
            }
            i10 = i14;
        }
        int i15 = length - i10;
        if (i15 > 0) {
            int i16 = i10 + 1;
            int i17 = bArr[i10] << 16;
            if (i15 == 2) {
                i17 |= (bArr[i16] & UnsignedBytes.MAX_VALUE) << 8;
            }
            l(sb2, i17, i15);
        }
        if (z10) {
            sb2.append('\"');
        }
        return sb2.toString();
    }

    public int g(int i10, byte[] bArr, int i11) {
        int i12 = i11 + 1;
        byte[] bArr2 = this.f9013c;
        bArr[i11] = bArr2[(i10 >> 18) & 63];
        int i13 = i12 + 1;
        bArr[i12] = bArr2[(i10 >> 12) & 63];
        int i14 = i13 + 1;
        bArr[i13] = bArr2[(i10 >> 6) & 63];
        int i15 = i14 + 1;
        bArr[i14] = bArr2[i10 & 63];
        return i15;
    }

    public int h(int i10, char[] cArr, int i11) {
        int i12 = i11 + 1;
        char[] cArr2 = this.f9012b;
        cArr[i11] = cArr2[(i10 >> 18) & 63];
        int i13 = i12 + 1;
        cArr[i12] = cArr2[(i10 >> 12) & 63];
        int i14 = i13 + 1;
        cArr[i13] = cArr2[(i10 >> 6) & 63];
        int i15 = i14 + 1;
        cArr[i14] = cArr2[i10 & 63];
        return i15;
    }

    public int hashCode() {
        return this.f9014d.hashCode();
    }

    public void i(StringBuilder sb2, int i10) {
        sb2.append(this.f9012b[(i10 >> 18) & 63]);
        sb2.append(this.f9012b[(i10 >> 12) & 63]);
        sb2.append(this.f9012b[(i10 >> 6) & 63]);
        sb2.append(this.f9012b[i10 & 63]);
    }

    public int j(int i10, int i11, byte[] bArr, int i12) {
        byte b10;
        int i13 = i12 + 1;
        byte[] bArr2 = this.f9013c;
        bArr[i12] = bArr2[(i10 >> 18) & 63];
        int i14 = i13 + 1;
        bArr[i13] = bArr2[(i10 >> 12) & 63];
        if (this.f9015e) {
            byte b11 = (byte) this.f9016f;
            int i15 = i14 + 1;
            if (i11 == 2) {
                b10 = bArr2[(i10 >> 6) & 63];
            } else {
                b10 = b11;
            }
            bArr[i14] = b10;
            int i16 = i15 + 1;
            bArr[i15] = b11;
            return i16;
        } else if (i11 != 2) {
            return i14;
        } else {
            bArr[i14] = bArr2[(i10 >> 6) & 63];
            return i14 + 1;
        }
    }

    public int k(int i10, int i11, char[] cArr, int i12) {
        char c10;
        int i13 = i12 + 1;
        char[] cArr2 = this.f9012b;
        cArr[i12] = cArr2[(i10 >> 18) & 63];
        int i14 = i13 + 1;
        cArr[i13] = cArr2[(i10 >> 12) & 63];
        if (this.f9015e) {
            int i15 = i14 + 1;
            if (i11 == 2) {
                c10 = cArr2[(i10 >> 6) & 63];
            } else {
                c10 = this.f9016f;
            }
            cArr[i14] = c10;
            int i16 = i15 + 1;
            cArr[i15] = this.f9016f;
            return i16;
        } else if (i11 != 2) {
            return i14;
        } else {
            cArr[i14] = cArr2[(i10 >> 6) & 63];
            return i14 + 1;
        }
    }

    public void l(StringBuilder sb2, int i10, int i11) {
        char c10;
        sb2.append(this.f9012b[(i10 >> 18) & 63]);
        sb2.append(this.f9012b[(i10 >> 12) & 63]);
        if (this.f9015e) {
            if (i11 == 2) {
                c10 = this.f9012b[(i10 >> 6) & 63];
            } else {
                c10 = this.f9016f;
            }
            sb2.append(c10);
            sb2.append(this.f9016f);
        } else if (i11 == 2) {
            sb2.append(this.f9012b[(i10 >> 6) & 63]);
        }
    }

    public int m() {
        return this.f9017g;
    }

    public String n() {
        return this.f9014d;
    }

    public char o() {
        return this.f9016f;
    }

    public String p() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end", new Object[]{n(), Character.valueOf(o())});
    }

    public boolean q() {
        return this.f9015e;
    }

    public boolean r(char c10) {
        return c10 == this.f9016f;
    }

    /* access modifiers changed from: protected */
    public Object readResolve() {
        return a.b(this.f9014d);
    }

    public boolean s(int i10) {
        return i10 == this.f9016f;
    }

    public String toString() {
        return this.f9014d;
    }

    public Base64Variant(Base64Variant base64Variant, String str, int i10) {
        this(base64Variant, str, base64Variant.f9015e, base64Variant.f9016f, i10);
    }

    public Base64Variant(Base64Variant base64Variant, String str, boolean z10, char c10, int i10) {
        int[] iArr = new int[128];
        this.f9011a = iArr;
        char[] cArr = new char[64];
        this.f9012b = cArr;
        byte[] bArr = new byte[64];
        this.f9013c = bArr;
        this.f9014d = str;
        byte[] bArr2 = base64Variant.f9013c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = base64Variant.f9012b;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = base64Variant.f9011a;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.f9015e = z10;
        this.f9016f = c10;
        this.f9017g = i10;
    }
}

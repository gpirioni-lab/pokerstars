package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.c;
import com.fasterxml.jackson.core.format.b;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.MergedStream;
import com.fasterxml.jackson.core.io.f;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer;
import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.DataInput;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final IOContext f9246a;

    /* renamed from: b  reason: collision with root package name */
    private final InputStream f9247b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f9248c;

    /* renamed from: d  reason: collision with root package name */
    private int f9249d;

    /* renamed from: e  reason: collision with root package name */
    private int f9250e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f9251f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f9252g = true;

    /* renamed from: h  reason: collision with root package name */
    private int f9253h;

    public a(IOContext iOContext, InputStream inputStream) {
        this.f9246a = iOContext;
        this.f9247b = inputStream;
        this.f9248c = iOContext.d();
        this.f9249d = 0;
        this.f9250e = 0;
        this.f9251f = true;
    }

    private boolean a(int i10) {
        if ((65280 & i10) == 0) {
            this.f9252g = true;
        } else if ((i10 & 255) != 0) {
            return false;
        } else {
            this.f9252g = false;
        }
        this.f9253h = 2;
        return true;
    }

    private boolean b(int i10) throws IOException {
        if ((i10 >> 8) == 0) {
            this.f9252g = true;
        } else if ((16777215 & i10) == 0) {
            this.f9252g = false;
        } else if ((-16711681 & i10) == 0) {
            i("3412");
        } else if ((i10 & -65281) != 0) {
            return false;
        } else {
            i("2143");
        }
        this.f9253h = 4;
        return true;
    }

    private boolean g(int i10) throws IOException {
        if (i10 == -16842752) {
            i("3412");
        } else if (i10 == -131072) {
            this.f9249d += 4;
            this.f9253h = 4;
            this.f9252g = false;
            return true;
        } else if (i10 == 65279) {
            this.f9252g = true;
            this.f9249d += 4;
            this.f9253h = 4;
            return true;
        } else if (i10 == 65534) {
            i("2143");
        }
        int i11 = i10 >>> 16;
        if (i11 == 65279) {
            this.f9249d += 2;
            this.f9253h = 2;
            this.f9252g = true;
            return true;
        } else if (i11 == 65534) {
            this.f9249d += 2;
            this.f9253h = 2;
            this.f9252g = false;
            return true;
        } else if ((i10 >>> 8) != 15711167) {
            return false;
        } else {
            this.f9249d += 3;
            this.f9253h = 1;
            this.f9252g = true;
            return true;
        }
    }

    public static p6.a h(b bVar) throws IOException {
        if (!bVar.a()) {
            return p6.a.INCONCLUSIVE;
        }
        byte nextByte = bVar.nextByte();
        if (nextByte == -17) {
            if (!bVar.a()) {
                return p6.a.INCONCLUSIVE;
            }
            if (bVar.nextByte() != -69) {
                return p6.a.NO_MATCH;
            }
            if (!bVar.a()) {
                return p6.a.INCONCLUSIVE;
            }
            if (bVar.nextByte() != -65) {
                return p6.a.NO_MATCH;
            }
            if (!bVar.a()) {
                return p6.a.INCONCLUSIVE;
            }
            nextByte = bVar.nextByte();
        }
        int k10 = k(bVar, nextByte);
        if (k10 < 0) {
            return p6.a.INCONCLUSIVE;
        }
        if (k10 == 123) {
            int j10 = j(bVar);
            if (j10 < 0) {
                return p6.a.INCONCLUSIVE;
            }
            if (j10 == 34 || j10 == 125) {
                return p6.a.SOLID_MATCH;
            }
            return p6.a.NO_MATCH;
        } else if (k10 == 91) {
            int j11 = j(bVar);
            if (j11 < 0) {
                return p6.a.INCONCLUSIVE;
            }
            if (j11 == 93 || j11 == 91) {
                return p6.a.SOLID_MATCH;
            }
            return p6.a.SOLID_MATCH;
        } else {
            p6.a aVar = p6.a.WEAK_MATCH;
            if (k10 == 34) {
                return aVar;
            }
            if (k10 <= 57 && k10 >= 48) {
                return aVar;
            }
            if (k10 == 45) {
                int j12 = j(bVar);
                if (j12 < 0) {
                    return p6.a.INCONCLUSIVE;
                }
                if (j12 > 57 || j12 < 48) {
                    return p6.a.NO_MATCH;
                }
                return aVar;
            } else if (k10 == 110) {
                return m(bVar, "ull", aVar);
            } else {
                if (k10 == 116) {
                    return m(bVar, "rue", aVar);
                }
                if (k10 == 102) {
                    return m(bVar, "alse", aVar);
                }
                return p6.a.NO_MATCH;
            }
        }
    }

    private void i(String str) throws IOException {
        throw new CharConversionException("Unsupported UCS-4 endianness (" + str + ") detected");
    }

    private static int j(b bVar) throws IOException {
        if (!bVar.a()) {
            return -1;
        }
        return k(bVar, bVar.nextByte());
    }

    private static int k(b bVar, byte b10) throws IOException {
        while (true) {
            byte b11 = b10 & UnsignedBytes.MAX_VALUE;
            if (b11 != 32 && b11 != 13 && b11 != 10 && b11 != 9) {
                return b11;
            }
            if (!bVar.a()) {
                return -1;
            }
            b10 = bVar.nextByte();
        }
    }

    public static int l(DataInput dataInput) throws IOException {
        int readUnsignedByte = dataInput.readUnsignedByte();
        if (readUnsignedByte != 239) {
            return readUnsignedByte;
        }
        int readUnsignedByte2 = dataInput.readUnsignedByte();
        if (readUnsignedByte2 == 187) {
            int readUnsignedByte3 = dataInput.readUnsignedByte();
            if (readUnsignedByte3 == 191) {
                return dataInput.readUnsignedByte();
            }
            throw new IOException("Unexpected byte 0x" + Integer.toHexString(readUnsignedByte3) + " following 0xEF 0xBB; should get 0xBF as part of UTF-8 BOM");
        }
        throw new IOException("Unexpected byte 0x" + Integer.toHexString(readUnsignedByte2) + " following 0xEF; should get 0xBB as part of UTF-8 BOM");
    }

    private static p6.a m(b bVar, String str, p6.a aVar) throws IOException {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!bVar.a()) {
                return p6.a.INCONCLUSIVE;
            }
            if (bVar.nextByte() != str.charAt(i10)) {
                return p6.a.NO_MATCH;
            }
        }
        return aVar;
    }

    public JsonParser c(int i10, i iVar, ByteQuadsCanonicalizer byteQuadsCanonicalizer, CharsToNameCanonicalizer charsToNameCanonicalizer, int i11) throws IOException {
        int i12 = i11;
        if (e() != c.UTF8 || !JsonFactory.a.CANONICALIZE_FIELD_NAMES.enabledIn(i12)) {
            return new ReaderBasedJsonParser(this.f9246a, i10, d(), iVar, charsToNameCanonicalizer.l(i11));
        }
        return new UTF8StreamJsonParser(this.f9246a, i10, this.f9247b, iVar, byteQuadsCanonicalizer.s(i12), this.f9248c, this.f9249d, this.f9250e, this.f9251f);
    }

    public Reader d() throws IOException {
        c i10 = this.f9246a.i();
        int bits = i10.bits();
        if (bits == 8 || bits == 16) {
            InputStream inputStream = this.f9247b;
            if (inputStream == null) {
                inputStream = new ByteArrayInputStream(this.f9248c, this.f9249d, this.f9250e);
            } else if (this.f9249d < this.f9250e) {
                inputStream = new MergedStream(this.f9246a, inputStream, this.f9248c, this.f9249d, this.f9250e);
            }
            return new InputStreamReader(inputStream, i10.getJavaName());
        } else if (bits == 32) {
            IOContext iOContext = this.f9246a;
            return new f(iOContext, this.f9247b, this.f9248c, this.f9249d, this.f9250e, iOContext.i().isBigEndian());
        } else {
            throw new RuntimeException("Internal error");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x005c, code lost:
        if (a((r1[r5 + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((r1[r5] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8)) != false) goto L_0x005e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x003f, code lost:
        if (a(r1 >>> 16) != false) goto L_0x005e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0064  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.c e() throws java.io.IOException {
        /*
            r8 = this;
            r0 = 4
            boolean r1 = r8.f(r0)
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0042
            byte[] r1 = r8.f9248c
            int r5 = r8.f9249d
            byte r6 = r1[r5]
            int r6 = r6 << 24
            int r7 = r5 + 1
            byte r7 = r1[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 << 16
            r6 = r6 | r7
            int r7 = r5 + 2
            byte r7 = r1[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r7 = r7 << 8
            r6 = r6 | r7
            int r5 = r5 + 3
            byte r1 = r1[r5]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r1 | r6
            boolean r5 = r8.g(r1)
            if (r5 == 0) goto L_0x0032
            goto L_0x005e
        L_0x0032:
            boolean r5 = r8.b(r1)
            if (r5 == 0) goto L_0x0039
            goto L_0x005e
        L_0x0039:
            int r1 = r1 >>> 16
            boolean r1 = r8.a(r1)
            if (r1 == 0) goto L_0x005f
            goto L_0x005e
        L_0x0042:
            boolean r1 = r8.f(r2)
            if (r1 == 0) goto L_0x005f
            byte[] r1 = r8.f9248c
            int r5 = r8.f9249d
            byte r6 = r1[r5]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 8
            int r5 = r5 + r3
            byte r1 = r1[r5]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r1 | r6
            boolean r1 = r8.a(r1)
            if (r1 == 0) goto L_0x005f
        L_0x005e:
            r4 = 1
        L_0x005f:
            if (r4 != 0) goto L_0x0064
            com.fasterxml.jackson.core.c r0 = com.fasterxml.jackson.core.c.UTF8
            goto L_0x008a
        L_0x0064:
            int r1 = r8.f9253h
            if (r1 == r3) goto L_0x0088
            if (r1 == r2) goto L_0x007e
            if (r1 != r0) goto L_0x0076
            boolean r0 = r8.f9252g
            if (r0 == 0) goto L_0x0073
            com.fasterxml.jackson.core.c r0 = com.fasterxml.jackson.core.c.UTF32_BE
            goto L_0x008a
        L_0x0073:
            com.fasterxml.jackson.core.c r0 = com.fasterxml.jackson.core.c.UTF32_LE
            goto L_0x008a
        L_0x0076:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Internal error"
            r0.<init>(r1)
            throw r0
        L_0x007e:
            boolean r0 = r8.f9252g
            if (r0 == 0) goto L_0x0085
            com.fasterxml.jackson.core.c r0 = com.fasterxml.jackson.core.c.UTF16_BE
            goto L_0x008a
        L_0x0085:
            com.fasterxml.jackson.core.c r0 = com.fasterxml.jackson.core.c.UTF16_LE
            goto L_0x008a
        L_0x0088:
            com.fasterxml.jackson.core.c r0 = com.fasterxml.jackson.core.c.UTF8
        L_0x008a:
            com.fasterxml.jackson.core.io.IOContext r1 = r8.f9246a
            r1.r(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.a.e():com.fasterxml.jackson.core.c");
    }

    /* access modifiers changed from: protected */
    public boolean f(int i10) throws IOException {
        int i11;
        int i12 = this.f9250e - this.f9249d;
        while (i12 < i10) {
            InputStream inputStream = this.f9247b;
            if (inputStream == null) {
                i11 = -1;
            } else {
                byte[] bArr = this.f9248c;
                int i13 = this.f9250e;
                i11 = inputStream.read(bArr, i13, bArr.length - i13);
            }
            if (i11 < 1) {
                return false;
            }
            this.f9250e += i11;
            i12 += i11;
        }
        return true;
    }

    public a(IOContext iOContext, byte[] bArr, int i10, int i11) {
        this.f9246a = iOContext;
        this.f9247b = null;
        this.f9248c = bArr;
        this.f9249d = i10;
        this.f9250e = i10 + i11;
        this.f9251f = false;
    }
}

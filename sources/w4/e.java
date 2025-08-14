package w4;

import androidx.annotation.Nullable;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.EOFException;
import java.io.IOException;
import net.sf.scuba.smartcards.ISO7816;
import okio.g;
import okio.h;
import w4.c;

final class e extends c {

    /* renamed from: n  reason: collision with root package name */
    private static final h f15960n = h.g("'\\");

    /* renamed from: o  reason: collision with root package name */
    private static final h f15961o = h.g("\"\\");

    /* renamed from: p  reason: collision with root package name */
    private static final h f15962p = h.g("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: q  reason: collision with root package name */
    private static final h f15963q = h.g("\n\r");

    /* renamed from: r  reason: collision with root package name */
    private static final h f15964r = h.g("*/");

    /* renamed from: h  reason: collision with root package name */
    private final g f15965h;

    /* renamed from: i  reason: collision with root package name */
    private final okio.e f15966i;

    /* renamed from: j  reason: collision with root package name */
    private int f15967j = 0;

    /* renamed from: k  reason: collision with root package name */
    private long f15968k;

    /* renamed from: l  reason: collision with root package name */
    private int f15969l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f15970m;

    e(g gVar) {
        if (gVar != null) {
            this.f15965h = gVar;
            this.f15966i = gVar.o();
            A(6);
            return;
        }
        throw new NullPointerException("source == null");
    }

    private boolean J0() throws IOException {
        boolean z10;
        long j10;
        g gVar = this.f15965h;
        h hVar = f15964r;
        long y10 = gVar.y(hVar);
        if (y10 != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        okio.e eVar = this.f15966i;
        if (z10) {
            j10 = y10 + ((long) hVar.size());
        } else {
            j10 = eVar.size();
        }
        eVar.skip(j10);
        return z10;
    }

    private void T0() throws IOException {
        long j10;
        long B = this.f15965h.B(f15963q);
        okio.e eVar = this.f15966i;
        if (B != -1) {
            j10 = B + 1;
        } else {
            j10 = eVar.size();
        }
        eVar.skip(j10);
    }

    private void W() throws IOException {
        if (!this.f15956e) {
            throw V("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int X() throws IOException {
        int[] iArr = this.f15953b;
        int i10 = this.f15952a;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int b02 = b0(true);
            this.f15966i.readByte();
            if (b02 != 44) {
                if (b02 == 59) {
                    W();
                } else if (b02 == 93) {
                    this.f15967j = 4;
                    return 4;
                } else {
                    throw V("Unterminated array");
                }
            }
        } else if (i11 == 3 || i11 == 5) {
            iArr[i10 - 1] = 4;
            if (i11 == 5) {
                int b03 = b0(true);
                this.f15966i.readByte();
                if (b03 != 44) {
                    if (b03 == 59) {
                        W();
                    } else if (b03 == 125) {
                        this.f15967j = 2;
                        return 2;
                    } else {
                        throw V("Unterminated object");
                    }
                }
            }
            int b04 = b0(true);
            if (b04 == 34) {
                this.f15966i.readByte();
                this.f15967j = 13;
                return 13;
            } else if (b04 == 39) {
                this.f15966i.readByte();
                W();
                this.f15967j = 12;
                return 12;
            } else if (b04 != 125) {
                W();
                if (a0((char) b04)) {
                    this.f15967j = 14;
                    return 14;
                }
                throw V("Expected name");
            } else if (i11 != 5) {
                this.f15966i.readByte();
                this.f15967j = 2;
                return 2;
            } else {
                throw V("Expected name");
            }
        } else if (i11 == 4) {
            iArr[i10 - 1] = 5;
            int b05 = b0(true);
            this.f15966i.readByte();
            if (b05 != 58) {
                if (b05 == 61) {
                    W();
                    if (this.f15965h.request(1) && this.f15966i.E(0) == 62) {
                        this.f15966i.readByte();
                    }
                } else {
                    throw V("Expected ':'");
                }
            }
        } else if (i11 == 6) {
            iArr[i10 - 1] = 7;
        } else if (i11 == 7) {
            if (b0(false) == -1) {
                this.f15967j = 18;
                return 18;
            }
            W();
        } else if (i11 == 8) {
            throw new IllegalStateException("JsonReader is closed");
        }
        int b06 = b0(true);
        if (b06 == 34) {
            this.f15966i.readByte();
            this.f15967j = 9;
            return 9;
        } else if (b06 != 39) {
            if (!(b06 == 44 || b06 == 59)) {
                if (b06 == 91) {
                    this.f15966i.readByte();
                    this.f15967j = 3;
                    return 3;
                } else if (b06 != 93) {
                    if (b06 != 123) {
                        int g02 = g0();
                        if (g02 != 0) {
                            return g02;
                        }
                        int h02 = h0();
                        if (h02 != 0) {
                            return h02;
                        }
                        if (a0(this.f15966i.E(0))) {
                            W();
                            this.f15967j = 10;
                            return 10;
                        }
                        throw V("Expected value");
                    }
                    this.f15966i.readByte();
                    this.f15967j = 1;
                    return 1;
                } else if (i11 == 1) {
                    this.f15966i.readByte();
                    this.f15967j = 4;
                    return 4;
                }
            }
            if (i11 == 1 || i11 == 2) {
                W();
                this.f15967j = 7;
                return 7;
            }
            throw V("Unexpected value");
        } else {
            W();
            this.f15966i.readByte();
            this.f15967j = 8;
            return 8;
        }
    }

    private void X0() throws IOException {
        long B = this.f15965h.B(f15962p);
        okio.e eVar = this.f15966i;
        if (B == -1) {
            B = eVar.size();
        }
        eVar.skip(B);
    }

    private int Y(String str, c.a aVar) {
        int length = aVar.f15958a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f15958a[i10])) {
                this.f15967j = 0;
                this.f15954c[this.f15952a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    private boolean a0(int i10) throws IOException {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (!(i10 == 47 || i10 == 61)) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        W();
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0025, code lost:
        r6.f15966i.skip((long) (r3 - 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        if (r1 != 47) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
        if (r6.f15965h.request(2) != false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003b, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003c, code lost:
        W();
        r3 = r6.f15966i.E(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0049, code lost:
        if (r3 == 42) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004b, code lost:
        if (r3 == 47) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004d, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004e, code lost:
        r6.f15966i.readByte();
        r6.f15966i.readByte();
        T0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005c, code lost:
        r6.f15966i.readByte();
        r6.f15966i.readByte();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006a, code lost:
        if (J0() == false) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0073, code lost:
        throw V("Unterminated comment");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0076, code lost:
        if (r1 != 35) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0078, code lost:
        W();
        T0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x007f, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int b0(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
        L_0x0001:
            r1 = 0
        L_0x0002:
            okio.g r2 = r6.f15965h
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L_0x0082
            okio.e r2 = r6.f15966i
            long r4 = (long) r1
            byte r1 = r2.E(r4)
            r2 = 10
            if (r1 == r2) goto L_0x0080
            r2 = 32
            if (r1 == r2) goto L_0x0080
            r2 = 13
            if (r1 == r2) goto L_0x0080
            r2 = 9
            if (r1 != r2) goto L_0x0025
            goto L_0x0080
        L_0x0025:
            okio.e r2 = r6.f15966i
            int r3 = r3 + -1
            long r3 = (long) r3
            r2.skip(r3)
            r2 = 47
            if (r1 != r2) goto L_0x0074
            okio.g r3 = r6.f15965h
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L_0x003c
            return r1
        L_0x003c:
            r6.W()
            okio.e r3 = r6.f15966i
            r4 = 1
            byte r3 = r3.E(r4)
            r4 = 42
            if (r3 == r4) goto L_0x005c
            if (r3 == r2) goto L_0x004e
            return r1
        L_0x004e:
            okio.e r1 = r6.f15966i
            r1.readByte()
            okio.e r1 = r6.f15966i
            r1.readByte()
            r6.T0()
            goto L_0x0001
        L_0x005c:
            okio.e r1 = r6.f15966i
            r1.readByte()
            okio.e r1 = r6.f15966i
            r1.readByte()
            boolean r1 = r6.J0()
            if (r1 == 0) goto L_0x006d
            goto L_0x0001
        L_0x006d:
            java.lang.String r7 = "Unterminated comment"
            w4.b r7 = r6.V(r7)
            throw r7
        L_0x0074:
            r2 = 35
            if (r1 != r2) goto L_0x007f
            r6.W()
            r6.T0()
            goto L_0x0001
        L_0x007f:
            return r1
        L_0x0080:
            r1 = r3
            goto L_0x0002
        L_0x0082:
            if (r7 != 0) goto L_0x0086
            r7 = -1
            return r7
        L_0x0086:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: w4.e.b0(boolean):int");
    }

    private String c0(h hVar) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long B = this.f15965h.B(hVar);
            if (B == -1) {
                throw V("Unterminated string");
            } else if (this.f15966i.E(B) == 92) {
                if (sb2 == null) {
                    sb2 = new StringBuilder();
                }
                sb2.append(this.f15966i.q0(B));
                this.f15966i.readByte();
                sb2.append(q0());
            } else if (sb2 == null) {
                String q02 = this.f15966i.q0(B);
                this.f15966i.readByte();
                return q02;
            } else {
                sb2.append(this.f15966i.q0(B));
                this.f15966i.readByte();
                return sb2.toString();
            }
        }
    }

    private String f0() throws IOException {
        long B = this.f15965h.B(f15962p);
        if (B != -1) {
            return this.f15966i.q0(B);
        }
        return this.f15966i.h0();
    }

    private int g0() throws IOException {
        String str;
        String str2;
        int i10;
        byte E = this.f15966i.E(0);
        if (E == 116 || E == 84) {
            i10 = 5;
            str2 = mpsrvConstants.PYRC2LTrue;
            str = "TRUE";
        } else if (E == 102 || E == 70) {
            i10 = 6;
            str2 = mpsrvConstants.PYRC2LFalse;
            str = "FALSE";
        } else if (E != 110 && E != 78) {
            return 0;
        } else {
            i10 = 7;
            str2 = "null";
            str = "NULL";
        }
        int length = str2.length();
        int i11 = 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (!this.f15965h.request((long) i12)) {
                return 0;
            }
            byte E2 = this.f15966i.E((long) i11);
            if (E2 != str2.charAt(i11) && E2 != str.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.f15965h.request((long) (length + 1)) && a0(this.f15966i.E((long) length))) {
            return 0;
        }
        this.f15966i.skip((long) length);
        this.f15967j = i10;
        return i10;
    }

    private int h0() throws IOException {
        byte E;
        boolean z10;
        boolean z11 = true;
        int i10 = 0;
        long j10 = 0;
        int i11 = 0;
        char c10 = 0;
        boolean z12 = true;
        boolean z13 = false;
        while (true) {
            int i12 = i11 + 1;
            if (!this.f15965h.request((long) i12)) {
                break;
            }
            E = this.f15966i.E((long) i11);
            if (E != 43) {
                if (E != 69 && E != 101) {
                    if (E != 45) {
                        if (E != 46) {
                            if (E >= 48 && E <= 57) {
                                if (c10 == z11 || c10 == 0) {
                                    j10 = (long) (-(E + ISO7816.INS_WRITE_BINARY));
                                    i10 = 0;
                                    c10 = 2;
                                } else {
                                    if (c10 == 2) {
                                        if (j10 == 0) {
                                            return i10;
                                        }
                                        long j11 = (10 * j10) - ((long) (E + ISO7816.INS_WRITE_BINARY));
                                        int i13 = (j10 > -922337203685477580L ? 1 : (j10 == -922337203685477580L ? 0 : -1));
                                        if (i13 > 0 || (i13 == 0 && j11 < j10)) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        z12 &= z10;
                                        j10 = j11;
                                    } else if (c10 == 3) {
                                        i10 = 0;
                                        c10 = 4;
                                    } else if (c10 == 5 || c10 == 6) {
                                        i10 = 0;
                                        c10 = 7;
                                    }
                                    i10 = 0;
                                }
                            }
                        } else if (c10 != 2) {
                            return i10;
                        } else {
                            c10 = 3;
                        }
                    } else if (c10 == 0) {
                        c10 = 1;
                        z13 = true;
                    } else if (c10 != 5) {
                        return i10;
                    }
                    i11 = i12;
                    z11 = true;
                } else if (c10 != 2 && c10 != 4) {
                    return i10;
                } else {
                    c10 = 5;
                    i11 = i12;
                    z11 = true;
                }
            } else if (c10 != 5) {
                return i10;
            }
            c10 = 6;
            i11 = i12;
            z11 = true;
        }
        if (a0(E)) {
            return 0;
        }
        if (c10 == 2 && z12 && ((j10 != Long.MIN_VALUE || z13) && (j10 != 0 || !z13))) {
            if (!z13) {
                j10 = -j10;
            }
            this.f15968k = j10;
            this.f15966i.skip((long) i11);
            this.f15967j = 16;
            return 16;
        } else if (c10 != 2 && c10 != 4 && c10 != 7) {
            return 0;
        } else {
            this.f15969l = i11;
            this.f15967j = 17;
            return 17;
        }
    }

    private char q0() throws IOException {
        int i10;
        int i11;
        if (this.f15965h.request(1)) {
            byte readByte = this.f15966i.readByte();
            if (readByte == 10 || readByte == 34 || readByte == 39 || readByte == 47 || readByte == 92) {
                return (char) readByte;
            }
            if (readByte == 98) {
                return 8;
            }
            if (readByte == 102) {
                return 12;
            }
            if (readByte == 110) {
                return 10;
            }
            if (readByte == 114) {
                return 13;
            }
            if (readByte == 116) {
                return 9;
            }
            if (readByte != 117) {
                if (this.f15956e) {
                    return (char) readByte;
                }
                throw V("Invalid escape sequence: \\" + ((char) readByte));
            } else if (this.f15965h.request(4)) {
                char c10 = 0;
                for (int i12 = 0; i12 < 4; i12++) {
                    byte E = this.f15966i.E((long) i12);
                    char c11 = (char) (c10 << 4);
                    if (E < 48 || E > 57) {
                        if (E >= 97 && E <= 102) {
                            i10 = E - 97;
                        } else if (E < 65 || E > 70) {
                            throw V("\\u" + this.f15966i.q0(4));
                        } else {
                            i10 = E - 65;
                        }
                        i11 = i10 + 10;
                    } else {
                        i11 = E + ISO7816.INS_WRITE_BINARY;
                    }
                    c10 = (char) (c11 + i11);
                }
                this.f15966i.skip(4);
                return c10;
            } else {
                throw new EOFException("Unterminated escape sequence at path " + getPath());
            }
        } else {
            throw V("Unterminated escape sequence");
        }
    }

    private void z0(h hVar) throws IOException {
        while (true) {
            long B = this.f15965h.B(hVar);
            if (B == -1) {
                throw V("Unterminated string");
            } else if (this.f15966i.E(B) == 92) {
                this.f15966i.skip(B + 1);
                q0();
            } else {
                this.f15966i.skip(B + 1);
                return;
            }
        }
    }

    public int D(c.a aVar) throws IOException {
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 < 12 || i10 > 15) {
            return -1;
        }
        if (i10 == 15) {
            return Y(this.f15970m, aVar);
        }
        int W0 = this.f15965h.W0(aVar.f15959b);
        if (W0 != -1) {
            this.f15967j = 0;
            this.f15954c[this.f15952a - 1] = aVar.f15958a[W0];
            return W0;
        }
        String str = this.f15954c[this.f15952a - 1];
        String nextName = nextName();
        int Y = Y(nextName, aVar);
        if (Y == -1) {
            this.f15967j = 15;
            this.f15970m = nextName;
            this.f15954c[this.f15952a - 1] = str;
        }
        return Y;
    }

    public void E() throws IOException {
        if (!this.f15957f) {
            int i10 = this.f15967j;
            if (i10 == 0) {
                i10 = X();
            }
            if (i10 == 14) {
                X0();
            } else if (i10 == 13) {
                z0(f15961o);
            } else if (i10 == 12) {
                z0(f15960n);
            } else if (i10 != 15) {
                throw new a("Expected a name but was " + u() + " at path " + getPath());
            }
            this.f15967j = 0;
            this.f15954c[this.f15952a - 1] = "null";
            return;
        }
        throw new a("Cannot skip unexpected " + u() + " at " + getPath());
    }

    public void b() throws IOException {
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 == 3) {
            A(1);
            this.f15955d[this.f15952a - 1] = 0;
            this.f15967j = 0;
            return;
        }
        throw new a("Expected BEGIN_ARRAY but was " + u() + " at path " + getPath());
    }

    public void close() throws IOException {
        this.f15967j = 0;
        this.f15953b[0] = 8;
        this.f15952a = 1;
        this.f15966i.a();
        this.f15965h.close();
    }

    public void d() throws IOException {
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 == 1) {
            A(3);
            this.f15967j = 0;
            return;
        }
        throw new a("Expected BEGIN_OBJECT but was " + u() + " at path " + getPath());
    }

    public void g() throws IOException {
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 == 4) {
            int i11 = this.f15952a - 1;
            this.f15952a = i11;
            int[] iArr = this.f15955d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f15967j = 0;
            return;
        }
        throw new a("Expected END_ARRAY but was " + u() + " at path " + getPath());
    }

    public boolean hasNext() throws IOException {
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 == 2 || i10 == 4 || i10 == 18) {
            return false;
        }
        return true;
    }

    public void m() throws IOException {
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 == 2) {
            int i11 = this.f15952a - 1;
            this.f15952a = i11;
            this.f15954c[i11] = null;
            int[] iArr = this.f15955d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f15967j = 0;
            return;
        }
        throw new a("Expected END_OBJECT but was " + u() + " at path " + getPath());
    }

    public boolean nextBoolean() throws IOException {
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 == 5) {
            this.f15967j = 0;
            int[] iArr = this.f15955d;
            int i11 = this.f15952a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        } else if (i10 == 6) {
            this.f15967j = 0;
            int[] iArr2 = this.f15955d;
            int i12 = this.f15952a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        } else {
            throw new a("Expected a boolean but was " + u() + " at path " + getPath());
        }
    }

    public double nextDouble() throws IOException {
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 == 16) {
            this.f15967j = 0;
            int[] iArr = this.f15955d;
            int i11 = this.f15952a - 1;
            iArr[i11] = iArr[i11] + 1;
            return (double) this.f15968k;
        }
        if (i10 == 17) {
            this.f15970m = this.f15966i.q0((long) this.f15969l);
        } else if (i10 == 9) {
            this.f15970m = c0(f15961o);
        } else if (i10 == 8) {
            this.f15970m = c0(f15960n);
        } else if (i10 == 10) {
            this.f15970m = f0();
        } else if (i10 != 11) {
            throw new a("Expected a double but was " + u() + " at path " + getPath());
        }
        this.f15967j = 11;
        try {
            double parseDouble = Double.parseDouble(this.f15970m);
            if (this.f15956e || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
                this.f15970m = null;
                this.f15967j = 0;
                int[] iArr2 = this.f15955d;
                int i12 = this.f15952a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseDouble;
            }
            throw new b("JSON forbids NaN and infinities: " + parseDouble + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.f15970m + " at path " + getPath());
        }
    }

    public int nextInt() throws IOException {
        String str;
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 == 16) {
            long j10 = this.f15968k;
            int i11 = (int) j10;
            if (j10 == ((long) i11)) {
                this.f15967j = 0;
                int[] iArr = this.f15955d;
                int i12 = this.f15952a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new a("Expected an int but was " + this.f15968k + " at path " + getPath());
        }
        if (i10 == 17) {
            this.f15970m = this.f15966i.q0((long) this.f15969l);
        } else if (i10 == 9 || i10 == 8) {
            if (i10 == 9) {
                str = c0(f15961o);
            } else {
                str = c0(f15960n);
            }
            this.f15970m = str;
            try {
                int parseInt = Integer.parseInt(str);
                this.f15967j = 0;
                int[] iArr2 = this.f15955d;
                int i13 = this.f15952a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i10 != 11) {
            throw new a("Expected an int but was " + u() + " at path " + getPath());
        }
        this.f15967j = 11;
        try {
            double parseDouble = Double.parseDouble(this.f15970m);
            int i14 = (int) parseDouble;
            if (((double) i14) == parseDouble) {
                this.f15970m = null;
                this.f15967j = 0;
                int[] iArr3 = this.f15955d;
                int i15 = this.f15952a - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new a("Expected an int but was " + this.f15970m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.f15970m + " at path " + getPath());
        }
    }

    public String nextName() throws IOException {
        String str;
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 == 14) {
            str = f0();
        } else if (i10 == 13) {
            str = c0(f15961o);
        } else if (i10 == 12) {
            str = c0(f15960n);
        } else if (i10 == 15) {
            str = this.f15970m;
        } else {
            throw new a("Expected a name but was " + u() + " at path " + getPath());
        }
        this.f15967j = 0;
        this.f15954c[this.f15952a - 1] = str;
        return str;
    }

    public String nextString() throws IOException {
        String str;
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        if (i10 == 10) {
            str = f0();
        } else if (i10 == 9) {
            str = c0(f15961o);
        } else if (i10 == 8) {
            str = c0(f15960n);
        } else if (i10 == 11) {
            str = this.f15970m;
            this.f15970m = null;
        } else if (i10 == 16) {
            str = Long.toString(this.f15968k);
        } else if (i10 == 17) {
            str = this.f15966i.q0((long) this.f15969l);
        } else {
            throw new a("Expected a string but was " + u() + " at path " + getPath());
        }
        this.f15967j = 0;
        int[] iArr = this.f15955d;
        int i11 = this.f15952a - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    public void skipValue() throws IOException {
        if (!this.f15957f) {
            int i10 = 0;
            do {
                int i11 = this.f15967j;
                if (i11 == 0) {
                    i11 = X();
                }
                if (i11 == 3) {
                    A(1);
                } else if (i11 == 1) {
                    A(3);
                } else {
                    if (i11 == 4) {
                        i10--;
                        if (i10 >= 0) {
                            this.f15952a--;
                        } else {
                            throw new a("Expected a value but was " + u() + " at path " + getPath());
                        }
                    } else if (i11 == 2) {
                        i10--;
                        if (i10 >= 0) {
                            this.f15952a--;
                        } else {
                            throw new a("Expected a value but was " + u() + " at path " + getPath());
                        }
                    } else if (i11 == 14 || i11 == 10) {
                        X0();
                    } else if (i11 == 9 || i11 == 13) {
                        z0(f15961o);
                    } else if (i11 == 8 || i11 == 12) {
                        z0(f15960n);
                    } else if (i11 == 17) {
                        this.f15966i.skip((long) this.f15969l);
                    } else if (i11 == 18) {
                        throw new a("Expected a value but was " + u() + " at path " + getPath());
                    }
                    this.f15967j = 0;
                }
                i10++;
                this.f15967j = 0;
            } while (i10 != 0);
            int[] iArr = this.f15955d;
            int i12 = this.f15952a;
            int i13 = i12 - 1;
            iArr[i13] = iArr[i13] + 1;
            this.f15954c[i12 - 1] = "null";
            return;
        }
        throw new a("Cannot skip unexpected " + u() + " at " + getPath());
    }

    public String toString() {
        return "JsonReader(" + this.f15965h + ")";
    }

    public c.b u() throws IOException {
        int i10 = this.f15967j;
        if (i10 == 0) {
            i10 = X();
        }
        switch (i10) {
            case 1:
                return c.b.BEGIN_OBJECT;
            case 2:
                return c.b.END_OBJECT;
            case 3:
                return c.b.BEGIN_ARRAY;
            case 4:
                return c.b.END_ARRAY;
            case 5:
            case 6:
                return c.b.BOOLEAN;
            case 7:
                return c.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return c.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return c.b.NAME;
            case 16:
            case 17:
                return c.b.NUMBER;
            case 18:
                return c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }
}

package f5;

import com.pokerstars.mpsrv.mpsrvConstants;
import f5.f;
import g5.b;
import h5.f;
import java.io.EOFException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.e;
import okio.g;
import okio.h;
import org.jetbrains.annotations.NotNull;
import sk.i;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\n\u0018\u0000 \r2\u00020\u0001:\u0001\u0003B\u000f\u0012\u0006\u00106\u001a\u000204¢\u0006\u0004\bN\u0010OJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\u0016\u001a\u00020\fH\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0002J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\fH\u0002J\b\u0010\u001b\u001a\u00020\u0001H\u0016J\b\u0010\u001c\u001a\u00020\u0001H\u0016J\b\u0010\u001d\u001a\u00020\u0001H\u0016J\b\u0010\u001e\u001a\u00020\u0001H\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020 H\u0016J\b\u0010\"\u001a\u00020\fH\u0016J\n\u0010#\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010$\u001a\u00020\bH\u0016J\n\u0010%\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010'\u001a\u00020&H\u0016J\b\u0010)\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020*H\u0016J\b\u0010,\u001a\u00020\u0002H\u0016J\b\u0010-\u001a\u00020\u000fH\u0016J\b\u0010.\u001a\u00020\u000fH\u0016J\u0016\u00101\u001a\u00020\u00022\f\u00100\u001a\b\u0012\u0004\u0012\u00020\f0/H\u0016J\u000e\u00103\u001a\b\u0012\u0004\u0012\u0002020/H\u0016R\u0014\u00106\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0014\u00109\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u00108R\u0016\u0010;\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010:R\u0016\u0010=\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010<R\u0016\u0010?\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010:R\u0018\u0010A\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010@R\u0014\u0010D\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010CR\u0016\u0010E\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010:R\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0F8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010GR\u0014\u0010I\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010CR\u0014\u0010K\u001a\u00020B8\u0002X\u0004¢\u0006\u0006\n\u0004\bJ\u0010CR\u0016\u0010M\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010:¨\u0006P"}, d2 = {"Lf5/d;", "Lf5/f;", "", "a", "u", "A", "", "c", "", "d", "Lokio/h;", "runTerminator", "", "m", "p", "", "L", "V", "newTop", "D", "throwOnEof", "g", "b", "E", "message", "", "W", "i", "h", "f", "j", "hasNext", "Lf5/f$a;", "peek", "nextName", "nextString", "nextBoolean", "C0", "", "nextDouble", "", "nextLong", "Lf5/e;", "M0", "nextInt", "close", "skipValue", "", "names", "N0", "", "getPath", "Lokio/g;", "Lokio/g;", "source", "Lokio/e;", "Lokio/e;", "buffer", "I", "peeked", "J", "peekedLong", "e", "peekedNumberLength", "Ljava/lang/String;", "peekedString", "", "[I", "stack", "stackSize", "", "[Ljava/lang/String;", "pathNames", "pathIndices", "k", "indexStack", "l", "indexStackSize", "<init>", "(Lokio/g;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class d implements f {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f11269m = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private static final h f11270n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private static final h f11271o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final h f11272p;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f11273a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e f11274b;

    /* renamed from: c  reason: collision with root package name */
    private int f11275c;

    /* renamed from: d  reason: collision with root package name */
    private long f11276d;

    /* renamed from: e  reason: collision with root package name */
    private int f11277e;

    /* renamed from: f  reason: collision with root package name */
    private String f11278f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final int[] f11279g;

    /* renamed from: h  reason: collision with root package name */
    private int f11280h = 1;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String[] f11281i = new String[256];
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final int[] f11282j = new int[256];
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final int[] f11283k;

    /* renamed from: l  reason: collision with root package name */
    private int f11284l;

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b!\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0011\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0013\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0007R\u0014\u0010\u0015\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0007R\u0014\u0010\u0017\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0007R\u0014\u0010\u0019\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0007R\u0014\u0010\u001b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0007R\u0014\u0010\u001d\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u0014\u0010\u001e\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0007R\u0014\u0010\u001f\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u0014\u0010 \u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b \u0010\u0007R\u0014\u0010!\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u0014\u0010\"\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\"\u0010\u0007R\u0014\u0010#\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u0014\u0010$\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b$\u0010\u0007R\u0014\u0010%\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0004R\u0014\u0010&\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0004¨\u0006)"}, d2 = {"Lf5/d$a;", "", "Lokio/h;", "DOUBLE_QUOTE_OR_SLASH", "Lokio/h;", "", "MAX_STACK_SIZE", "I", "", "MIN_INCOMPLETE_INTEGER", "J", "NUMBER_CHAR_DECIMAL", "NUMBER_CHAR_DIGIT", "NUMBER_CHAR_EXP_DIGIT", "NUMBER_CHAR_EXP_E", "NUMBER_CHAR_EXP_SIGN", "NUMBER_CHAR_FRACTION_DIGIT", "NUMBER_CHAR_NONE", "NUMBER_CHAR_SIGN", "PEEKED_BEGIN_ARRAY", "PEEKED_BEGIN_OBJECT", "PEEKED_BUFFERED", "PEEKED_DOUBLE_QUOTED", "PEEKED_DOUBLE_QUOTED_NAME", "PEEKED_END_ARRAY", "PEEKED_END_OBJECT", "PEEKED_EOF", "PEEKED_FALSE", "PEEKED_LONG", "PEEKED_NONE", "PEEKED_NULL", "PEEKED_NUMBER", "PEEKED_SINGLE_QUOTED", "PEEKED_SINGLE_QUOTED_NAME", "PEEKED_TRUE", "PEEKED_UNQUOTED", "PEEKED_UNQUOTED_NAME", "SINGLE_QUOTE_OR_SLASH", "UNQUOTED_STRING_TERMINALS", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        h.a aVar = h.f44232d;
        f11270n = aVar.d("'\\");
        f11271o = aVar.d("\"\\");
        f11272p = aVar.d("{}[]:, \n\t\r/\\;#=");
    }

    public d(@NotNull g gVar) {
        this.f11273a = gVar;
        this.f11274b = gVar.c();
        int[] iArr = new int[256];
        iArr[0] = 6;
        this.f11279g = iArr;
        int[] iArr2 = new int[256];
        iArr2[0] = 0;
        this.f11283k = iArr2;
        this.f11284l = 1;
    }

    private final int A() {
        long j10;
        char c10;
        boolean z10;
        boolean z11;
        int i10 = 0;
        char c11 = 0;
        long j11 = 0;
        boolean z12 = false;
        boolean z13 = true;
        while (true) {
            j10 = (long) i10;
            if (!this.f11273a.request(1 + j10)) {
                break;
            }
            byte E = this.f11274b.E(j10);
            c10 = (char) E;
            if (c10 == '-') {
                if (c11 == 0) {
                    c11 = 1;
                    z12 = true;
                    i10++;
                } else if (c11 != 5) {
                    return 0;
                }
            } else if (c10 != '+') {
                if (c10 == 'e' || c10 == 'E') {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (c11 != 2 && c11 != 4) {
                        return 0;
                    }
                    c11 = 5;
                } else if (c10 != '.') {
                    byte b10 = (byte) 48;
                    if (E >= b10 && E <= ((byte) 57)) {
                        if (c11 == 0 || c11 == 1) {
                            j11 = -((long) (E - b10));
                            c11 = 2;
                            i10++;
                        } else if (c11 != 2) {
                            if (c11 == 3) {
                                c11 = 4;
                            } else if (c11 == 5 || c11 == 6) {
                                c11 = 7;
                            }
                            i10++;
                        } else if (j11 == 0) {
                            return 0;
                        } else {
                            long j12 = (((long) 10) * j11) - ((long) (E - b10));
                            int i11 = (j11 > -922337203685477580L ? 1 : (j11 == -922337203685477580L ? 0 : -1));
                            if (i11 > 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if ((z11 && z13) || (i11 == 0 && j12 < j11)) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            j11 = j12;
                            i10++;
                        }
                    }
                } else if (c11 != 2) {
                    return 0;
                } else {
                    c11 = 3;
                }
                i10++;
            } else if (c11 != 5) {
                return 0;
            }
            c11 = 6;
            i10++;
        }
        if (d(c10)) {
            return 0;
        }
        if (c11 == 2 && z13 && (j11 != Long.MIN_VALUE || z12)) {
            if (!z12) {
                j11 = -j11;
            }
            this.f11276d = j11;
            this.f11274b.skip(j10);
            this.f11275c = 15;
            return 15;
        } else if (c11 != 2 && c11 != 4 && c11 != 7) {
            return 0;
        } else {
            this.f11277e = i10;
            this.f11275c = 16;
            return 16;
        }
    }

    private final void D(int i10) {
        int i11 = this.f11280h;
        int[] iArr = this.f11279g;
        if (i11 != iArr.length) {
            this.f11280h = i11 + 1;
            iArr[i11] = i10;
            return;
        }
        throw new f("Nesting too deep at " + getPath());
    }

    private final char E() {
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        if (this.f11273a.request(1)) {
            char readByte = (char) this.f11274b.readByte();
            int i11 = 0;
            if (readByte == 'u') {
                if (this.f11273a.request(4)) {
                    char c10 = (char) 0;
                    while (i11 < 4) {
                        byte E = this.f11274b.E((long) i11);
                        char c11 = (char) (c10 << 4);
                        byte b10 = (byte) 48;
                        if (E < b10 || E > ((byte) 57)) {
                            byte b11 = (byte) 97;
                            if ((E < b11 || E > ((byte) 102)) && (E < (b11 = (byte) 65) || E > ((byte) 70))) {
                                W("\\u" + this.f11274b.q0(4));
                                throw new i();
                            }
                            i10 = (E - b11) + 10;
                        } else {
                            i10 = E - b10;
                        }
                        c10 = (char) (c11 + i10);
                        i11++;
                    }
                    this.f11274b.skip(4);
                    return c10;
                }
                throw new EOFException("Unterminated escape sequence at path " + getPath());
            } else if (readByte == 't') {
                return 9;
            } else {
                if (readByte == 'b') {
                    return 8;
                }
                if (readByte == 'n') {
                    return 10;
                }
                if (readByte == 'r') {
                    return 13;
                }
                if (readByte == 'f') {
                    return 12;
                }
                if (readByte == 10 || readByte == '\'') {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 && readByte != '\"') {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11 && readByte != '\\') {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z12 || readByte == '/') {
                    i11 = 1;
                }
                if (i11 != 0) {
                    return readByte;
                }
                W("Invalid escape sequence: \\" + readByte);
                throw new i();
            }
        } else {
            W("Unterminated escape sequence");
            throw new i();
        }
    }

    private final void L(h hVar) {
        while (true) {
            long B = this.f11273a.B(hVar);
            if (B == -1) {
                W("Unterminated string");
                throw new i();
            } else if (this.f11274b.E(B) == ((byte) 92)) {
                this.f11274b.skip(B + 1);
                E();
            } else {
                this.f11274b.skip(B + 1);
                return;
            }
        }
    }

    private final void V() {
        long B = this.f11273a.B(f11272p);
        e eVar = this.f11274b;
        if (B == -1) {
            B = eVar.size();
        }
        eVar.skip(B);
    }

    private final Void W(String str) {
        throw new h5.g(str + " at path " + getPath());
    }

    private final int a() {
        boolean z10;
        boolean z11;
        int[] iArr = this.f11279g;
        int i10 = this.f11280h;
        int i11 = iArr[i10 - 1];
        boolean z12 = false;
        switch (i11) {
            case 1:
                iArr[i10 - 1] = 2;
                break;
            case 2:
                int g10 = g(true);
                this.f11274b.readByte();
                char c10 = (char) g10;
                if (c10 == ']') {
                    this.f11275c = 4;
                    return 4;
                } else if (c10 != ',') {
                    W("Unterminated array");
                    throw new i();
                }
                break;
            case 3:
            case 5:
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    int g11 = g(true);
                    this.f11274b.readByte();
                    char c11 = (char) g11;
                    if (c11 == '}') {
                        this.f11275c = 2;
                        return 2;
                    } else if (c11 != ',') {
                        W("Unterminated object");
                        throw new i();
                    }
                }
                char g12 = (char) g(true);
                if (g12 == '\"') {
                    this.f11274b.readByte();
                    this.f11275c = 13;
                    return 13;
                } else if (g12 != '}') {
                    W("Unexpected character: " + g12);
                    throw new i();
                } else if (i11 != 5) {
                    this.f11274b.readByte();
                    this.f11275c = 2;
                    return 2;
                } else {
                    W("Expected name");
                    throw new i();
                }
            case 4:
                iArr[i10 - 1] = 5;
                int g13 = g(true);
                this.f11274b.readByte();
                if (((char) g13) != ':') {
                    W("Expected ':'");
                    throw new i();
                }
                break;
            case 6:
                iArr[i10 - 1] = 7;
                break;
            case 7:
                if (g(false) == -1) {
                    this.f11275c = 17;
                    return 17;
                }
                W("Malformed JSON");
                throw new i();
            default:
                if (i11 != 8) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    throw new IllegalStateException("JsonReader is closed".toString());
                }
                break;
        }
        char g14 = (char) g(true);
        if (g14 != ']') {
            if (g14 == ';' || g14 == ',') {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || g14 == '\'') {
                z12 = true;
            }
            if (z12) {
                W("Unexpected value");
                throw new i();
            } else if (g14 == '\"') {
                this.f11274b.readByte();
                this.f11275c = 9;
                return 9;
            } else if (g14 == '[') {
                this.f11274b.readByte();
                this.f11275c = 3;
                return 3;
            } else if (g14 == '{') {
                this.f11274b.readByte();
                this.f11275c = 1;
                return 1;
            } else {
                int u10 = u();
                if (u10 != 0) {
                    return u10;
                }
                int A = A();
                if (A != 0) {
                    return A;
                }
                if (!d((char) this.f11274b.E(0))) {
                    W("Expected value");
                    throw new i();
                }
                W("Malformed JSON");
                throw new i();
            }
        } else if (i11 == 1) {
            this.f11274b.readByte();
            this.f11275c = 4;
            return 4;
        } else {
            W("Unexpected value");
            throw new i();
        }
    }

    private final String b() {
        return z.r0(getPath(), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final boolean d(char c10) {
        boolean z10 = false;
        if (!((((c10 == '/' || c10 == '\\') || c10 == ';') || c10 == '#') || c10 == '=')) {
            if (((((((((c10 == '{' || c10 == '}') || c10 == '[') || c10 == ']') || c10 == ':') || c10 == ',') || c10 == ' ') || c10 == 9) || c10 == 13) || c10 == 10) {
                z10 = true;
            }
            return !z10;
        }
        W("Unexpected character: " + c10);
        throw new i();
    }

    private final int g(boolean z10) {
        int i10 = 0;
        while (true) {
            long j10 = (long) i10;
            if (this.f11273a.request(j10 + 1)) {
                i10++;
                byte E = this.f11274b.E(j10);
                if (E != 10 && E != 32 && E != 13 && E != 9) {
                    this.f11274b.skip(((long) i10) - 1);
                    if (E == 47) {
                        if (!this.f11273a.request(2)) {
                            return E;
                        }
                        W("Malformed JSON");
                        throw new i();
                    } else if (E != 35) {
                        return E;
                    } else {
                        W("Malformed JSON");
                        throw new i();
                    }
                }
            } else if (!z10) {
                return -1;
            } else {
                throw new EOFException("End of input");
            }
        }
    }

    private final String m(h hVar) {
        StringBuilder sb2 = null;
        while (true) {
            long B = this.f11273a.B(hVar);
            if (B == -1) {
                W("Unterminated string");
                throw new i();
            } else if (this.f11274b.E(B) == ((byte) 92)) {
                if (sb2 == null) {
                    sb2 = new StringBuilder();
                }
                sb2.append(this.f11274b.q0(B));
                this.f11274b.readByte();
                sb2.append(E());
            } else if (sb2 == null) {
                String q02 = this.f11274b.q0(B);
                this.f11274b.readByte();
                return q02;
            } else {
                sb2.append(this.f11274b.q0(B));
                this.f11274b.readByte();
                return sb2.toString();
            }
        }
    }

    private final String p() {
        long B = this.f11273a.B(f11272p);
        if (B != -1) {
            return this.f11274b.q0(B);
        }
        return this.f11274b.h0();
    }

    private final int u() {
        boolean z10;
        String str;
        String str2;
        int i10;
        boolean z11;
        boolean z12;
        byte E = this.f11274b.E(0);
        if (E == ((byte) 116) || E == ((byte) 84)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = 5;
            str2 = mpsrvConstants.PYRC2LTrue;
            str = "TRUE";
        } else {
            if (E == ((byte) 102) || E == ((byte) 70)) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                i10 = 6;
                str2 = mpsrvConstants.PYRC2LFalse;
                str = "FALSE";
            } else {
                if (E == ((byte) 110) || E == ((byte) 78)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    return 0;
                }
                i10 = 7;
                str2 = "null";
                str = "NULL";
            }
        }
        int length = str2.length();
        for (int i11 = 1; i11 < length; i11++) {
            long j10 = (long) i11;
            if (!this.f11273a.request(1 + j10)) {
                return 0;
            }
            byte E2 = this.f11274b.E(j10);
            if (E2 != ((byte) str2.charAt(i11)) && E2 != ((byte) str.charAt(i11))) {
                return 0;
            }
        }
        long j11 = (long) length;
        if (this.f11273a.request(1 + j11) && d((char) this.f11274b.E(j11))) {
            return 0;
        }
        this.f11274b.skip(j11);
        this.f11275c = i10;
        return i10;
    }

    public Void C0() {
        boolean z10;
        int i10;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        if (i10 == 7) {
            this.f11275c = 0;
            int[] iArr = this.f11282j;
            int i11 = this.f11280h - 1;
            iArr[i11] = iArr[i11] + 1;
            return null;
        }
        throw new f("Expected null but was " + peek() + " at path " + b());
    }

    @NotNull
    public e M0() {
        return new e(nextString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004e, code lost:
        skipValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int N0(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r7) {
        /*
            r6 = this;
            boolean r0 = r7.isEmpty()
            r1 = -1
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0079
            java.lang.String r0 = r6.nextName()
            int[] r2 = r6.f11283k
            int r3 = r6.f11284l
            int r3 = r3 + -1
            r2 = r2[r3]
            java.lang.Object r3 = r7.get(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r0)
            r4 = 0
            if (r3 == 0) goto L_0x0042
            int[] r0 = r6.f11283k
            int r1 = r6.f11284l
            int r3 = r1 + -1
            int r5 = r2 + 1
            r0[r3] = r5
            int r1 = r1 + -1
            r0 = r0[r1]
            int r7 = r7.size()
            if (r0 != r7) goto L_0x0041
            int[] r7 = r6.f11283k
            int r0 = r6.f11284l
            int r0 = r0 + -1
            r7[r0] = r4
        L_0x0041:
            return r2
        L_0x0042:
            r3 = r2
        L_0x0043:
            int r3 = r3 + 1
            int r5 = r7.size()
            if (r3 != r5) goto L_0x004c
            r3 = 0
        L_0x004c:
            if (r3 != r2) goto L_0x0052
            r6.skipValue()
            goto L_0x0008
        L_0x0052:
            java.lang.Object r5 = r7.get(r3)
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r0)
            if (r5 == 0) goto L_0x0043
            int[] r0 = r6.f11283k
            int r1 = r6.f11284l
            int r2 = r1 + -1
            int r5 = r3 + 1
            r0[r2] = r5
            int r1 = r1 + -1
            r0 = r0[r1]
            int r7 = r7.size()
            if (r0 != r7) goto L_0x0078
            int[] r7 = r6.f11283k
            int r0 = r6.f11284l
            int r0 = r0 + -1
            r7[r0] = r4
        L_0x0078:
            return r3
        L_0x0079:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.d.N0(java.util.List):int");
    }

    public void close() {
        this.f11275c = 0;
        this.f11279g[0] = 8;
        this.f11280h = 1;
        this.f11274b.a();
        this.f11273a.close();
    }

    @NotNull
    public f f() {
        boolean z10;
        int i10;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        if (i10 == 1) {
            D(3);
            this.f11275c = 0;
            int i11 = this.f11284l + 1;
            this.f11284l = i11;
            this.f11283k[i11 - 1] = 0;
            return this;
        }
        throw new f("Expected BEGIN_OBJECT but was " + peek() + " at path " + b());
    }

    @NotNull
    public List<Object> getPath() {
        return b.f11522a.a(this.f11280h, this.f11279g, this.f11281i, this.f11282j);
    }

    @NotNull
    public f h() {
        boolean z10;
        int i10;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        if (i10 == 4) {
            int i11 = this.f11280h - 1;
            this.f11280h = i11;
            int[] iArr = this.f11282j;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f11275c = 0;
            return this;
        }
        throw new f("Expected END_ARRAY but was " + peek() + " at path " + b());
    }

    public boolean hasNext() {
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : a();
        return (intValue == 2 || intValue == 4) ? false : true;
    }

    @NotNull
    public f i() {
        boolean z10;
        int i10;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        if (i10 == 3) {
            D(1);
            this.f11282j[this.f11280h - 1] = 0;
            this.f11275c = 0;
            return this;
        }
        throw new f("Expected BEGIN_ARRAY but was " + peek() + " at path " + b());
    }

    @NotNull
    public f j() {
        boolean z10;
        int i10;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        if (i10 == 2) {
            int i11 = this.f11280h - 1;
            this.f11280h = i11;
            this.f11281i[i11] = null;
            int[] iArr = this.f11282j;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f11275c = 0;
            this.f11284l--;
            return this;
        }
        throw new f("Expected END_OBJECT but was " + peek() + " at path " + b());
    }

    public boolean nextBoolean() {
        boolean z10;
        int i10;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        if (i10 == 5) {
            this.f11275c = 0;
            int[] iArr = this.f11282j;
            int i11 = this.f11280h - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        } else if (i10 == 6) {
            this.f11275c = 0;
            int[] iArr2 = this.f11282j;
            int i12 = this.f11280h - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        } else {
            throw new f("Expected a boolean but was " + peek() + " at path " + b());
        }
    }

    public double nextDouble() {
        boolean z10;
        int i10;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        if (i10 == 15) {
            this.f11275c = 0;
            int[] iArr = this.f11282j;
            int i11 = this.f11280h - 1;
            iArr[i11] = iArr[i11] + 1;
            return (double) this.f11276d;
        }
        if (i10 == 16) {
            this.f11278f = this.f11274b.q0((long) this.f11277e);
        } else if (i10 == 9) {
            this.f11278f = m(f11271o);
        } else if (i10 == 8) {
            this.f11278f = m(f11270n);
        } else if (i10 == 10) {
            this.f11278f = p();
        } else if (i10 != 11) {
            throw new f("Expected a double but was " + peek() + " at path " + b());
        }
        this.f11275c = 11;
        try {
            double parseDouble = Double.parseDouble(this.f11278f);
            if (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble)) {
                throw new h5.g("JSON forbids NaN and infinities: " + parseDouble + " at path " + b());
            }
            this.f11278f = null;
            this.f11275c = 0;
            int[] iArr2 = this.f11282j;
            int i12 = this.f11280h - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return parseDouble;
        } catch (NumberFormatException unused) {
            throw new f("Expected a double but was " + this.f11278f + " at path " + b());
        }
    }

    public int nextInt() {
        boolean z10;
        int i10;
        boolean z11;
        h hVar;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        if (i10 == 15) {
            long j10 = this.f11276d;
            int i11 = (int) j10;
            if (j10 == ((long) i11)) {
                this.f11275c = 0;
                int[] iArr = this.f11282j;
                int i12 = this.f11280h - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new f("Expected an int but was " + this.f11276d + " at path " + getPath());
        }
        if (i10 == 16) {
            this.f11278f = this.f11274b.q0((long) this.f11277e);
        } else if (i10 == 9 || i10 == 8) {
            if (i10 == 9) {
                hVar = f11271o;
            } else {
                hVar = f11270n;
            }
            String m10 = m(hVar);
            this.f11278f = m10;
            try {
                int parseInt = Integer.parseInt(m10);
                this.f11275c = 0;
                int[] iArr2 = this.f11282j;
                int i13 = this.f11280h - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i10 != 11) {
            throw new f("Expected an int but was " + peek() + " at path " + b());
        }
        this.f11275c = 11;
        try {
            double parseDouble = Double.parseDouble(this.f11278f);
            int i14 = (int) parseDouble;
            if (((double) i14) == parseDouble) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                this.f11278f = null;
                this.f11275c = 0;
                int[] iArr3 = this.f11282j;
                int i15 = this.f11280h - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new f("Expected an int but was " + this.f11278f + " at path " + b());
        } catch (NumberFormatException unused2) {
            throw new f("Expected an int but was " + this.f11278f + " at path " + b());
        }
    }

    public long nextLong() {
        boolean z10;
        int i10;
        boolean z11;
        h hVar;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        if (i10 == 15) {
            this.f11275c = 0;
            int[] iArr = this.f11282j;
            int i11 = this.f11280h - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f11276d;
        }
        if (i10 == 16) {
            this.f11278f = this.f11274b.q0((long) this.f11277e);
        } else if (i10 == 9 || i10 == 8) {
            if (i10 == 9) {
                hVar = f11271o;
            } else {
                hVar = f11270n;
            }
            String m10 = m(hVar);
            this.f11278f = m10;
            try {
                long parseLong = Long.parseLong(m10);
                this.f11275c = 0;
                int[] iArr2 = this.f11282j;
                int i12 = this.f11280h - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else if (i10 != 11) {
            throw new f("Expected a long but was " + peek() + " at path " + b());
        }
        this.f11275c = 11;
        try {
            double parseDouble = Double.parseDouble(this.f11278f);
            long j10 = (long) parseDouble;
            if (((double) j10) == parseDouble) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                this.f11278f = null;
                this.f11275c = 0;
                int[] iArr3 = this.f11282j;
                int i13 = this.f11280h - 1;
                iArr3[i13] = iArr3[i13] + 1;
                return j10;
            }
            throw new f("Expected a long but was " + this.f11278f + " at path " + b());
        } catch (NumberFormatException unused2) {
            throw new f("Expected a long but was " + this.f11278f + " at path " + b());
        }
    }

    @NotNull
    public String nextName() {
        boolean z10;
        int i10;
        String str;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        switch (i10) {
            case 12:
                str = m(f11270n);
                break;
            case 13:
                str = m(f11271o);
                break;
            case 14:
                str = p();
                break;
            default:
                throw new f("Expected a name but was " + peek() + " at path " + b());
        }
        this.f11275c = 0;
        this.f11281i[this.f11280h - 1] = str;
        return str;
    }

    public String nextString() {
        boolean z10;
        int i10;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str = null;
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        if (i10 == 15) {
            str = String.valueOf(this.f11276d);
        } else if (i10 != 16) {
            switch (i10) {
                case 8:
                    str = m(f11270n);
                    break;
                case 9:
                    str = m(f11271o);
                    break;
                case 10:
                    str = p();
                    break;
                case 11:
                    String str2 = this.f11278f;
                    if (str2 != null) {
                        this.f11278f = null;
                        str = str2;
                        break;
                    }
                    break;
                default:
                    throw new f("Expected a string but was " + peek() + " at path " + b());
            }
        } else {
            str = this.f11274b.q0((long) this.f11277e);
        }
        this.f11275c = 0;
        int[] iArr = this.f11282j;
        int i11 = this.f11280h - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    @NotNull
    public f.a peek() {
        boolean z10;
        int i10;
        Integer valueOf = Integer.valueOf(this.f11275c);
        if (valueOf.intValue() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            i10 = valueOf.intValue();
        } else {
            i10 = a();
        }
        switch (i10) {
            case 1:
                return f.a.BEGIN_OBJECT;
            case 2:
                return f.a.END_OBJECT;
            case 3:
                return f.a.BEGIN_ARRAY;
            case 4:
                return f.a.END_ARRAY;
            case 5:
            case 6:
                return f.a.BOOLEAN;
            case 7:
                return f.a.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return f.a.STRING;
            case 12:
            case 13:
            case 14:
                return f.a.NAME;
            case 15:
                return f.a.LONG;
            case 16:
                return f.a.NUMBER;
            case 17:
                return f.a.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004f, code lost:
        r1 = r1 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0056, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0058, code lost:
        r7.f11275c = 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void skipValue() {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            int r2 = r7.f11275c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r2.intValue()
            r4 = 1
            if (r3 != 0) goto L_0x0011
            r3 = 1
            goto L_0x0012
        L_0x0011:
            r3 = 0
        L_0x0012:
            if (r3 != 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r2 = 0
        L_0x0016:
            if (r2 == 0) goto L_0x001d
            int r2 = r2.intValue()
            goto L_0x0021
        L_0x001d:
            int r2 = r7.a()
        L_0x0021:
            switch(r2) {
                case 1: goto L_0x0052;
                case 2: goto L_0x0049;
                case 3: goto L_0x0045;
                case 4: goto L_0x003e;
                case 5: goto L_0x0024;
                case 6: goto L_0x0024;
                case 7: goto L_0x0024;
                case 8: goto L_0x0038;
                case 9: goto L_0x0032;
                case 10: goto L_0x002e;
                case 11: goto L_0x0024;
                case 12: goto L_0x0038;
                case 13: goto L_0x0032;
                case 14: goto L_0x002e;
                case 15: goto L_0x0024;
                case 16: goto L_0x0025;
                default: goto L_0x0024;
            }
        L_0x0024:
            goto L_0x0058
        L_0x0025:
            okio.e r2 = r7.f11274b
            int r3 = r7.f11277e
            long r5 = (long) r3
            r2.skip(r5)
            goto L_0x0058
        L_0x002e:
            r7.V()
            goto L_0x0058
        L_0x0032:
            okio.h r2 = f11271o
            r7.L(r2)
            goto L_0x0058
        L_0x0038:
            okio.h r2 = f11270n
            r7.L(r2)
            goto L_0x0058
        L_0x003e:
            int r2 = r7.f11280h
            int r2 = r2 + -1
            r7.f11280h = r2
            goto L_0x004f
        L_0x0045:
            r7.D(r4)
            goto L_0x0056
        L_0x0049:
            int r2 = r7.f11280h
            int r2 = r2 + -1
            r7.f11280h = r2
        L_0x004f:
            int r1 = r1 + -1
            goto L_0x0058
        L_0x0052:
            r2 = 3
            r7.D(r2)
        L_0x0056:
            int r1 = r1 + 1
        L_0x0058:
            r7.f11275c = r0
            if (r1 != 0) goto L_0x0002
            int[] r0 = r7.f11282j
            int r1 = r7.f11280h
            int r2 = r1 + -1
            r3 = r0[r2]
            int r3 = r3 + r4
            r0[r2] = r3
            java.lang.String[] r0 = r7.f11281i
            int r1 = r1 - r4
            java.lang.String r2 = "null"
            r0[r1] = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.d.skipValue():void");
    }
}

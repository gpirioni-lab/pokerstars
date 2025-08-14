package ao;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.i;

@Metadata(bv = {}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bW\u0010XJ\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0002H\u0003J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H&J\b\u0010\u001b\u001a\u00020\nH&J\b\u0010\u001c\u001a\u00020\nH&J\b\u0010\u001e\u001a\u00020\u001dH&J\u0010\u0010 \u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u001fH\u0004J\u0006\u0010!\u001a\u00020\u0016J\u000e\u0010#\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001dJ\u0010\u0010$\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u001fH\u0016J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u001fH\u0004J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u001dH\u0000¢\u0006\u0004\b(\u0010)J\u0006\u0010*\u001a\u00020\u001dJ\u0006\u0010+\u001a\u00020\nJ\b\u0010,\u001a\u00020\u0002H\u0016J\u001a\u0010/\u001a\u0004\u0018\u00010\u00072\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\nH&J\u0010\u00100\u001a\u0004\u0018\u00010\u00072\u0006\u0010.\u001a\u00020\nJ\u0018\u00102\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0002H\u0016J\b\u00103\u001a\u00020\u0007H&J\u0006\u00104\u001a\u00020\u0007J \u00105\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0005J\u0006\u00106\u001a\u00020\u0007J\u0006\u00107\u001a\u00020\u0007J\u0018\u0010:\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u0002H\u0014J\u000e\u0010<\u001a\u00020\u00162\u0006\u0010;\u001a\u00020\nJ\b\u0010=\u001a\u00020\u0007H\u0016J\u000e\u0010?\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u0007J\"\u0010B\u001a\u00020'2\u0006\u0010@\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010A\u001a\u00020\u0007J\u0006\u0010D\u001a\u00020CJ\u0006\u0010E\u001a\u00020\nJ\u0006\u0010F\u001a\u00020\nR\u0016\u0010\u0006\u001a\u00020\u00028\u0004@\u0004X\u000e¢\u0006\u0006\n\u0004\bG\u0010,R\u0014\u0010J\u001a\u00020H8\u0006X\u0004¢\u0006\u0006\n\u0004\b\r\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010KR&\u0010T\u001a\u00060Mj\u0002`N8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0014\u0010\u000f\u001a\u00020\u000e8$X¤\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lao/a;", "", "", "lastPosition", "current", "c", "currentPosition", "", "u", "K", "", "O", "startPosition", "b", "", "source", "startPos", "d", "B", "start", "h", "literalSuffix", "", "j", "v", "position", "G", "L", "f", "", "m", "", "D", "w", "expected", "n", "o", "N", "expectedToken", "", "z", "(B)Ljava/lang/Void;", "E", "M", "I", "keyToMatch", "isLenient", "l", "F", "endPos", "J", "k", "q", "r", "t", "s", "fromIndex", "toIndex", "e", "allowLenientStrings", "H", "toString", "key", "A", "message", "hint", "x", "", "p", "g", "i", "a", "Lao/d0;", "Lao/d0;", "path", "Ljava/lang/String;", "peekedString", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "getEscapedString", "()Ljava/lang/StringBuilder;", "setEscapedString", "(Ljava/lang/StringBuilder;)V", "escapedString", "C", "()Ljava/lang/CharSequence;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public abstract class a {
    /* access modifiers changed from: protected */

    /* renamed from: a  reason: collision with root package name */
    public int f41169a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final d0 f41170b = new d0();

    /* renamed from: c  reason: collision with root package name */
    private String f41171c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private StringBuilder f41172d = new StringBuilder();

    private final int B(CharSequence charSequence, int i10) {
        boolean z10;
        boolean z11;
        char charAt = charSequence.charAt(i10);
        boolean z12 = true;
        if ('0' > charAt || charAt >= ':') {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return charAt - '0';
        }
        char c10 = 'a';
        if ('a' > charAt || charAt >= 'g') {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            c10 = 'A';
            if ('A' > charAt || charAt >= 'G') {
                z12 = false;
            }
            if (!z12) {
                y(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, (String) null, 6, (Object) null);
                throw new i();
            }
        }
        return (charAt - c10) + 10;
    }

    private final String K() {
        String str = this.f41171c;
        this.f41171c = null;
        return str;
    }

    private final boolean O() {
        return C().charAt(this.f41169a - 1) != '\"';
    }

    private final int b(int i10) {
        int G = G(i10);
        if (G != -1) {
            int i11 = G + 1;
            char charAt = C().charAt(G);
            if (charAt == 'u') {
                return d(C(), i11);
            }
            char b10 = b.b(charAt);
            if (b10 != 0) {
                this.f41172d.append(b10);
                return i11;
            }
            y(this, "Invalid escaped char '" + charAt + '\'', 0, (String) null, 6, (Object) null);
            throw new i();
        }
        y(this, "Expected escape sequence to continue, got EOF", 0, (String) null, 6, (Object) null);
        throw new i();
    }

    private final int c(int i10, int i11) {
        e(i10, i11);
        return b(i11 + 1);
    }

    private final int d(CharSequence charSequence, int i10) {
        int i11 = i10 + 4;
        if (i11 >= charSequence.length()) {
            this.f41169a = i10;
            v();
            if (this.f41169a + 4 < charSequence.length()) {
                return d(charSequence, this.f41169a);
            }
            y(this, "Unexpected EOF during unicode escape", 0, (String) null, 6, (Object) null);
            throw new i();
        }
        this.f41172d.append((char) ((B(charSequence, i10) << 12) + (B(charSequence, i10 + 1) << 8) + (B(charSequence, i10 + 2) << 4) + B(charSequence, i10 + 3)));
        return i11;
    }

    private final boolean h(int i10) {
        int G = G(i10);
        if (G >= C().length() || G == -1) {
            y(this, "EOF", 0, (String) null, 6, (Object) null);
            throw new i();
        }
        int i11 = G + 1;
        char charAt = C().charAt(G) | ' ';
        if (charAt == 'f') {
            j("alse", i11);
            return false;
        } else if (charAt == 't') {
            j("rue", i11);
            return true;
        } else {
            y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, (String) null, 6, (Object) null);
            throw new i();
        }
    }

    private final void j(String str, int i10) {
        if (C().length() - i10 >= str.length()) {
            int i11 = 0;
            int length = str.length();
            while (i11 < length) {
                if (str.charAt(i11) == (C().charAt(i10 + i11) | ' ')) {
                    i11++;
                } else {
                    y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, (String) null, 6, (Object) null);
                    throw new i();
                }
            }
            this.f41169a = i10 + str.length();
            return;
        }
        y(this, "Unexpected end of boolean literal", 0, (String) null, 6, (Object) null);
        throw new i();
    }

    private final String u(int i10, int i11) {
        e(i10, i11);
        String sb2 = this.f41172d.toString();
        this.f41172d.setLength(0);
        return sb2;
    }

    public static /* synthetic */ Void y(a aVar, String str, int i10, String str2, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                i10 = aVar.f41169a;
            }
            if ((i11 & 4) != 0) {
                str2 = "";
            }
            return aVar.x(str, i10, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
    }

    public final void A(@NotNull String str) {
        int q02 = s.q0(J(0, this.f41169a), str, 0, false, 6, (Object) null);
        x("Encountered an unknown key '" + str + '\'', q02, "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new i();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract CharSequence C();

    /* access modifiers changed from: protected */
    public final boolean D(char c10) {
        boolean z10 = false;
        if (((c10 == '}' || c10 == ']') || c10 == ':') || c10 == ',') {
            z10 = true;
        }
        return !z10;
    }

    public final byte E() {
        CharSequence C = C();
        int i10 = this.f41169a;
        while (true) {
            int G = G(i10);
            if (G != -1) {
                char charAt = C.charAt(G);
                if (charAt == ' ' || charAt == 10 || charAt == 13 || charAt == 9) {
                    i10 = G + 1;
                } else {
                    this.f41169a = G;
                    return b.a(charAt);
                }
            } else {
                this.f41169a = G;
                return 10;
            }
        }
    }

    public final String F(boolean z10) {
        String str;
        byte E = E();
        if (z10) {
            if (E != 1 && E != 0) {
                return null;
            }
            str = s();
        } else if (E != 1) {
            return null;
        } else {
            str = q();
        }
        this.f41171c = str;
        return str;
    }

    public abstract int G(int i10);

    public final void H(boolean z10) {
        ArrayList arrayList = new ArrayList();
        byte E = E();
        if (E == 8 || E == 6) {
            while (true) {
                byte E2 = E();
                boolean z11 = true;
                if (E2 != 1) {
                    if (!(E2 == 8 || E2 == 6)) {
                        z11 = false;
                    }
                    if (z11) {
                        arrayList.add(Byte.valueOf(E2));
                    } else if (E2 == 9) {
                        if (((Number) z.t0(arrayList)).byteValue() == 8) {
                            Object unused = w.G(arrayList);
                        } else {
                            int i10 = this.f41169a;
                            throw b0.f(i10, "found ] instead of } at path: " + this.f41170b, C());
                        }
                    } else if (E2 == 7) {
                        if (((Number) z.t0(arrayList)).byteValue() == 6) {
                            Object unused2 = w.G(arrayList);
                        } else {
                            int i11 = this.f41169a;
                            throw b0.f(i11, "found } instead of ] at path: " + this.f41170b, C());
                        }
                    } else if (E2 == 10) {
                        y(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, (String) null, 6, (Object) null);
                        throw new i();
                    }
                    m();
                    if (arrayList.size() == 0) {
                        return;
                    }
                } else if (z10) {
                    s();
                } else {
                    k();
                }
            }
        } else {
            s();
        }
    }

    public abstract int I();

    @NotNull
    public String J(int i10, int i11) {
        return C().subSequence(i10, i11).toString();
    }

    public abstract boolean L();

    public final boolean M() {
        int G = G(I());
        int length = C().length() - G;
        if (length < 4 || G == -1) {
            return true;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if ("null".charAt(i10) != C().charAt(G + i10)) {
                return true;
            }
        }
        if (length > 4 && b.a(C().charAt(G + 4)) == 0) {
            return true;
        }
        this.f41169a = G + 4;
        return false;
    }

    /* access modifiers changed from: protected */
    public final void N(char c10) {
        int i10 = this.f41169a - 1;
        this.f41169a = i10;
        if (i10 < 0 || c10 != '\"' || !Intrinsics.a(s(), "null")) {
            z(b.a(c10));
            throw new i();
        } else {
            x("Expected string literal but 'null' literal was found", this.f41169a - 4, "Use 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.");
            throw new i();
        }
    }

    /* access modifiers changed from: protected */
    public void e(int i10, int i11) {
        this.f41172d.append(C(), i10, i11);
    }

    public abstract boolean f();

    public final boolean g() {
        return h(I());
    }

    public final boolean i() {
        boolean z10;
        int I = I();
        if (I != C().length()) {
            if (C().charAt(I) == '\"') {
                I++;
                z10 = true;
            } else {
                z10 = false;
            }
            boolean h10 = h(I);
            if (z10) {
                if (this.f41169a == C().length()) {
                    y(this, "EOF", 0, (String) null, 6, (Object) null);
                    throw new i();
                } else if (C().charAt(this.f41169a) == '\"') {
                    this.f41169a++;
                } else {
                    y(this, "Expected closing quotation mark", 0, (String) null, 6, (Object) null);
                    throw new i();
                }
            }
            return h10;
        }
        y(this, "EOF", 0, (String) null, 6, (Object) null);
        throw new i();
    }

    @NotNull
    public abstract String k();

    public abstract String l(@NotNull String str, boolean z10);

    public abstract byte m();

    public final byte n(byte b10) {
        byte m10 = m();
        if (m10 == b10) {
            return m10;
        }
        z(b10);
        throw new i();
    }

    public abstract void o(char c10);

    public final long p() {
        boolean z10;
        boolean z11;
        int G = G(I());
        if (G >= C().length() || G == -1) {
            y(this, "EOF", 0, (String) null, 6, (Object) null);
            throw new i();
        }
        if (C().charAt(G) == '\"') {
            G++;
            if (G != C().length()) {
                z10 = true;
            } else {
                y(this, "EOF", 0, (String) null, 6, (Object) null);
                throw new i();
            }
        } else {
            z10 = false;
        }
        int i10 = G;
        long j10 = 0;
        boolean z12 = true;
        boolean z13 = false;
        while (z12) {
            char charAt = C().charAt(i10);
            if (charAt != '-') {
                if (b.a(charAt) != 0) {
                    break;
                }
                i10++;
                if (i10 != C().length()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                int i11 = charAt - '0';
                if (i11 < 0 || i11 >= 10) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    j10 = (j10 * ((long) 10)) - ((long) i11);
                    if (j10 > 0) {
                        y(this, "Numeric value overflow", 0, (String) null, 6, (Object) null);
                        throw new i();
                    }
                } else {
                    y(this, "Unexpected symbol '" + charAt + "' in numeric literal", 0, (String) null, 6, (Object) null);
                    throw new i();
                }
            } else if (i10 == G) {
                i10++;
                z13 = true;
            } else {
                y(this, "Unexpected symbol '-' in numeric literal", 0, (String) null, 6, (Object) null);
                throw new i();
            }
        }
        if (G == i10 || (z13 && G == i10 - 1)) {
            y(this, "Expected numeric literal", 0, (String) null, 6, (Object) null);
            throw new i();
        }
        if (z10) {
            if (!z12) {
                y(this, "EOF", 0, (String) null, 6, (Object) null);
                throw new i();
            } else if (C().charAt(i10) == '\"') {
                i10++;
            } else {
                y(this, "Expected closing quotation mark", 0, (String) null, 6, (Object) null);
                throw new i();
            }
        }
        this.f41169a = i10;
        if (z13) {
            return j10;
        }
        if (j10 != Long.MIN_VALUE) {
            return -j10;
        }
        y(this, "Numeric value overflow", 0, (String) null, 6, (Object) null);
        throw new i();
    }

    @NotNull
    public final String q() {
        if (this.f41171c != null) {
            return K();
        }
        return k();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String r(@NotNull CharSequence charSequence, int i10, int i11) {
        String str;
        int G;
        char charAt = charSequence.charAt(i11);
        boolean z10 = false;
        while (charAt != '\"') {
            if (charAt == '\\') {
                G = G(c(i10, i11));
                if (G == -1) {
                    y(this, "EOF", G, (String) null, 4, (Object) null);
                    throw new i();
                }
            } else {
                i11++;
                if (i11 >= charSequence.length()) {
                    e(i10, i11);
                    G = G(i11);
                    if (G == -1) {
                        y(this, "EOF", G, (String) null, 4, (Object) null);
                        throw new i();
                    }
                } else {
                    continue;
                    charAt = charSequence.charAt(i11);
                }
            }
            i10 = G;
            i11 = i10;
            z10 = true;
            charAt = charSequence.charAt(i11);
        }
        if (!z10) {
            str = J(i10, i11);
        } else {
            str = u(i10, i11);
        }
        this.f41169a = i11 + 1;
        return str;
    }

    @NotNull
    public final String s() {
        String str;
        if (this.f41171c != null) {
            return K();
        }
        int I = I();
        if (I >= C().length() || I == -1) {
            y(this, "EOF", I, (String) null, 4, (Object) null);
            throw new i();
        }
        byte a10 = b.a(C().charAt(I));
        if (a10 == 1) {
            return q();
        }
        if (a10 == 0) {
            boolean z10 = false;
            while (b.a(C().charAt(I)) == 0) {
                I++;
                if (I >= C().length()) {
                    e(this.f41169a, I);
                    int G = G(I);
                    if (G == -1) {
                        this.f41169a = I;
                        return u(0, 0);
                    }
                    I = G;
                    z10 = true;
                }
            }
            if (!z10) {
                str = J(this.f41169a, I);
            } else {
                str = u(this.f41169a, I);
            }
            this.f41169a = I;
            return str;
        }
        y(this, "Expected beginning of the string, but got " + C().charAt(I), 0, (String) null, 6, (Object) null);
        throw new i();
    }

    @NotNull
    public final String t() {
        String s10 = s();
        if (!Intrinsics.a(s10, "null") || !O()) {
            return s10;
        }
        y(this, "Unexpected 'null' value instead of string literal", 0, (String) null, 6, (Object) null);
        throw new i();
    }

    @NotNull
    public String toString() {
        return "JsonReader(source='" + C() + "', currentPosition=" + this.f41169a + ')';
    }

    public void v() {
    }

    public final void w() {
        if (m() != 10) {
            y(this, "Expected EOF after parsing, but had " + C().charAt(this.f41169a - 1) + " instead", 0, (String) null, 6, (Object) null);
            throw new i();
        }
    }

    @NotNull
    public final Void x(@NotNull String str, int i10, @NotNull String str2) {
        boolean z10;
        String str3;
        if (str2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str3 = "";
        } else {
            str3 = 10 + str2;
        }
        throw b0.f(i10, str + " at path: " + this.f41170b.a() + str3, C());
    }

    @NotNull
    public final Void z(byte b10) {
        String str;
        String str2;
        if (b10 == 1) {
            str = "quotation mark '\"'";
        } else if (b10 == 4) {
            str = "comma ','";
        } else if (b10 == 5) {
            str = "colon ':'";
        } else if (b10 == 6) {
            str = "start of the object '{'";
        } else if (b10 == 7) {
            str = "end of the object '}'";
        } else if (b10 == 8) {
            str = "start of the array '['";
        } else if (b10 == 9) {
            str = "end of the array ']'";
        } else {
            str = "valid token";
        }
        if (this.f41169a == C().length() || this.f41169a <= 0) {
            str2 = "EOF";
        } else {
            str2 = String.valueOf(C().charAt(this.f41169a - 1));
        }
        y(this, "Expected " + str + ", but had '" + str2 + "' instead", this.f41169a - 1, (String) null, 4, (Object) null);
        throw new i();
    }
}

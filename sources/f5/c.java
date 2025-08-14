package f5;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import g5.b;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\r\u0018\u0000 \u00152\u00020\u0001:\u0001)B\u001d\b\u0007\u0012\u0006\u0010+\u001a\u00020(\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b?\u0010@J\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\t\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\nH\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002J\b\u0010\u0014\u001a\u00020\u0001H\u0016J\b\u0010\u0015\u001a\u00020\u0001H\u0016J\b\u0010\u0016\u001a\u00020\u0001H\u0016J\b\u0010\u0017\u001a\u00020\u0001H\u0016J\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\u0010\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0001H\u0016J\u0010\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001fH\u0016J\u0010\u0010!\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0002H\u0016J\u0010\u0010#\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\"H\u0016J\u0010\u0010%\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020$H\u0016J\u000e\u0010&\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0004J\b\u0010'\u001a\u00020\nH\u0016R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u0004\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u00102R\u001c\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u00102R\u0018\u00109\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010,R\u0014\u0010<\u001a\u00020\u00048BX\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020\u00048VX\u0004¢\u0006\u0006\u001a\u0004\b=\u0010;¨\u0006A"}, d2 = {"Lf5/c;", "Lf5/g;", "", "empty", "", "openBracket", "A", "nonempty", "closeBracket", "g", "", "V", "u", "b", "d", "D", "newTop", "E", "topOfStack", "L", "i", "h", "f", "j", "name", "i0", "value", "s0", "R0", "", "M", "", "w", "s", "", "r", "Lf5/e;", "I0", "p", "close", "Lokio/f;", "a", "Lokio/f;", "sink", "Ljava/lang/String;", "indent", "c", "I", "stackSize", "", "[I", "scopes", "", "e", "[Ljava/lang/String;", "pathNames", "pathIndices", "deferredName", "m", "()Ljava/lang/String;", "separator", "getPath", "path", "<init>", "(Lokio/f;Ljava/lang/String;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class c implements g {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f11260h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String[] f11261i;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f f11262a;

    /* renamed from: b  reason: collision with root package name */
    private final String f11263b;

    /* renamed from: c  reason: collision with root package name */
    private int f11264c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final int[] f11265d = new int[256];
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String[] f11266e = new String[256];
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final int[] f11267f = new int[256];

    /* renamed from: g  reason: collision with root package name */
    private String f11268g;

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003R\u0014\u0010\n\u001a\u00020\u00038\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lf5/c$a;", "", "", "", "b", "Lokio/f;", "sink", "value", "", "c", "HEX_ARRAY", "Ljava/lang/String;", "", "REPLACEMENT_CHARS", "[Ljava/lang/String;", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final String b(byte b10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("0123456789abcdef".charAt(b10 >>> 4));
            sb2.append("0123456789abcdef".charAt(b10 & 15));
            return sb2.toString();
        }

        public final void c(@NotNull f fVar, @NotNull String str) {
            String str2;
            String[] a10 = c.f11261i;
            fVar.writeByte(34);
            int length = str.length();
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                char charAt = str.charAt(i11);
                if (charAt < 128) {
                    str2 = a10[charAt];
                    if (str2 == null) {
                    }
                } else if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    fVar.S(str, i10, i11);
                }
                fVar.O(str2);
                i10 = i11 + 1;
            }
            if (i10 < length) {
                fVar.S(str, i10, length);
            }
            fVar.writeByte(34);
        }
    }

    static {
        String[] strArr = new String[128];
        for (int i10 = 0; i10 < 32; i10++) {
            strArr[i10] = "\\u00" + f11260h.b((byte) i10);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        f11261i = strArr;
    }

    public c(@NotNull f fVar, String str) {
        this.f11262a = fVar;
        this.f11263b = str;
        E(6);
    }

    private final g A(int i10, String str) {
        d();
        E(i10);
        this.f11267f[this.f11264c - 1] = 0;
        this.f11262a.O(str);
        return this;
    }

    private final int D() {
        boolean z10;
        int i10 = this.f11264c;
        if (i10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return this.f11265d[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.".toString());
    }

    private final void E(int i10) {
        int i11 = this.f11264c;
        int[] iArr = this.f11265d;
        if (i11 != iArr.length) {
            this.f11264c = i11 + 1;
            iArr[i11] = i10;
            return;
        }
        throw new h5.f("Nesting too deep at " + getPath() + ": circular reference?");
    }

    private final void L(int i10) {
        this.f11265d[this.f11264c - 1] = i10;
    }

    private final void V() {
        if (this.f11268g != null) {
            b();
            f11260h.c(this.f11262a, this.f11268g);
            this.f11268g = null;
        }
    }

    private final void b() {
        boolean z10;
        int D = D();
        if (D == 5) {
            this.f11262a.writeByte(44);
        } else {
            if (D == 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalStateException("Nesting problem.".toString());
            }
        }
        u();
        L(4);
    }

    private final void d() {
        int D = D();
        if (D == 1) {
            L(2);
            u();
        } else if (D == 2) {
            this.f11262a.writeByte(44);
            u();
        } else if (D == 4) {
            this.f11262a.O(m());
            L(5);
        } else if (D == 6) {
            L(7);
        } else if (D != 7) {
            throw new IllegalStateException("Nesting problem.");
        } else {
            throw new IllegalStateException("JSON must have only one top-level value.");
        }
    }

    private final g g(int i10, int i11, String str) {
        boolean z10;
        int D = D();
        boolean z11 = false;
        if (D == i11 || D == i10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.f11268g == null) {
                z11 = true;
            }
            if (z11) {
                int i12 = this.f11264c - 1;
                this.f11264c = i12;
                this.f11266e[i12] = null;
                int[] iArr = this.f11267f;
                int i13 = i12 - 1;
                iArr[i13] = iArr[i13] + 1;
                if (D == i11) {
                    u();
                }
                this.f11262a.O(str);
                return this;
            }
            throw new IllegalStateException(("Dangling name: " + this.f11268g).toString());
        }
        throw new IllegalStateException("Nesting problem.".toString());
    }

    private final String m() {
        String str = this.f11263b;
        return str == null || str.length() == 0 ? ":" : ": ";
    }

    private final void u() {
        if (this.f11263b != null) {
            this.f11262a.writeByte(10);
            int i10 = this.f11264c;
            for (int i11 = 1; i11 < i10; i11++) {
                this.f11262a.O(this.f11263b);
            }
        }
    }

    @NotNull
    public g I0(@NotNull e eVar) {
        return p(eVar.a());
    }

    @NotNull
    public g M(boolean z10) {
        return p(z10 ? mpsrvConstants.PYRC2LTrue : mpsrvConstants.PYRC2LFalse);
    }

    @NotNull
    public g R0() {
        return p("null");
    }

    public void close() {
        this.f11262a.close();
        int i10 = this.f11264c;
        if (i10 > 1 || (i10 == 1 && this.f11265d[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f11264c = 0;
    }

    @NotNull
    public g f() {
        V();
        return A(3, StyleConstants.SpecialSymbols.PLACEHOLDER_START);
    }

    @NotNull
    public String getPath() {
        return z.r0(b.f11522a.a(this.f11264c, this.f11265d, this.f11266e, this.f11267f), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public g h() {
        return g(1, 2, "]");
    }

    @NotNull
    public g i() {
        V();
        return A(1, "[");
    }

    @NotNull
    public g i0(@NotNull String str) {
        boolean z10;
        int i10 = this.f11264c;
        boolean z11 = false;
        if (i10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.f11268g == null) {
                z11 = true;
            }
            if (z11) {
                this.f11268g = str;
                this.f11266e[i10 - 1] = str;
                return this;
            }
            throw new IllegalStateException("Nesting problem.".toString());
        }
        throw new IllegalStateException("JsonWriter is closed.".toString());
    }

    @NotNull
    public g j() {
        return g(3, 5, StyleConstants.SpecialSymbols.PLACEHOLDER_END);
    }

    @NotNull
    public final g p(@NotNull String str) {
        V();
        d();
        this.f11262a.O(str);
        int[] iArr = this.f11267f;
        int i10 = this.f11264c - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @NotNull
    public g r(long j10) {
        return p(String.valueOf(j10));
    }

    @NotNull
    public g s(int i10) {
        return p(String.valueOf(i10));
    }

    @NotNull
    public g s0(@NotNull String str) {
        V();
        d();
        f11260h.c(this.f11262a, str);
        int[] iArr = this.f11267f;
        int i10 = this.f11264c - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @NotNull
    public g w(double d10) {
        boolean z10;
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return p(String.valueOf(d10));
        }
        throw new IllegalArgumentException(("Numeric values must be finite, but was " + d10).toString());
    }
}

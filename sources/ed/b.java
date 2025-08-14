package ed;

import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

public class b implements Closeable, Flushable {

    /* renamed from: j  reason: collision with root package name */
    private static final Pattern f25206j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: k  reason: collision with root package name */
    private static final String[] f25207k = new String[128];

    /* renamed from: l  reason: collision with root package name */
    private static final String[] f25208l;

    /* renamed from: a  reason: collision with root package name */
    private final Writer f25209a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f25210b = new int[32];

    /* renamed from: c  reason: collision with root package name */
    private int f25211c = 0;

    /* renamed from: d  reason: collision with root package name */
    private String f25212d;

    /* renamed from: e  reason: collision with root package name */
    private String f25213e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f25214f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f25215g;

    /* renamed from: h  reason: collision with root package name */
    private String f25216h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f25217i;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f25207k[i10] = String.format("\\u%04x", new Object[]{Integer.valueOf(i10)});
        }
        String[] strArr = f25207k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f25208l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public b(Writer writer) {
        b0(6);
        this.f25213e = ":";
        this.f25217i = true;
        Objects.requireNonNull(writer, "out == null");
        Writer writer2 = writer;
        this.f25209a = writer;
    }

    private static boolean L(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    private void W() throws IOException {
        if (this.f25212d != null) {
            this.f25209a.write(10);
            int i10 = this.f25211c;
            for (int i11 = 1; i11 < i10; i11++) {
                this.f25209a.write(this.f25212d);
            }
        }
    }

    private b Y(int i10, char c10) throws IOException {
        b();
        b0(i10);
        this.f25209a.write(c10);
        return this;
    }

    private void a() throws IOException {
        int a02 = a0();
        if (a02 == 5) {
            this.f25209a.write(44);
        } else if (a02 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        W();
        c0(4);
    }

    private int a0() {
        int i10 = this.f25211c;
        if (i10 != 0) {
            return this.f25210b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void a1() throws IOException {
        if (this.f25216h != null) {
            a();
            q0(this.f25216h);
            this.f25216h = null;
        }
    }

    private void b() throws IOException {
        int a02 = a0();
        if (a02 == 1) {
            c0(2);
            W();
        } else if (a02 == 2) {
            this.f25209a.append(',');
            W();
        } else if (a02 != 4) {
            if (a02 != 6) {
                if (a02 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                } else if (!this.f25214f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            c0(7);
        } else {
            this.f25209a.append(this.f25213e);
            c0(5);
        }
    }

    private void b0(int i10) {
        int i11 = this.f25211c;
        int[] iArr = this.f25210b;
        if (i11 == iArr.length) {
            this.f25210b = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f25210b;
        int i12 = this.f25211c;
        this.f25211c = i12 + 1;
        iArr2[i12] = i10;
    }

    private void c0(int i10) {
        this.f25210b[this.f25211c - 1] = i10;
    }

    private b m(int i10, int i11, char c10) throws IOException {
        int a02 = a0();
        if (a02 != i11 && a02 != i10) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.f25216h == null) {
            this.f25211c--;
            if (a02 == i11) {
                W();
            }
            this.f25209a.write(c10);
            return this;
        } else {
            throw new IllegalStateException("Dangling name: " + this.f25216h);
        }
    }

    private void q0(String str) throws IOException {
        String[] strArr;
        String str2;
        if (this.f25215g) {
            strArr = f25208l;
        } else {
            strArr = f25207k;
        }
        this.f25209a.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
            } else if (charAt == 8232) {
                str2 = "\\u2028";
            } else if (charAt == 8233) {
                str2 = "\\u2029";
            }
            if (i10 < i11) {
                this.f25209a.write(str, i10, i11 - i10);
            }
            this.f25209a.write(str2);
            i10 = i11 + 1;
        }
        if (i10 < length) {
            this.f25209a.write(str, i10, length - i10);
        }
        this.f25209a.write(34);
    }

    public final boolean A() {
        return this.f25217i;
    }

    public final boolean D() {
        return this.f25215g;
    }

    public boolean E() {
        return this.f25214f;
    }

    public b J0(long j10) throws IOException {
        a1();
        b();
        this.f25209a.write(Long.toString(j10));
        return this;
    }

    public b T0(Boolean bool) throws IOException {
        String str;
        if (bool == null) {
            return X();
        }
        a1();
        b();
        Writer writer = this.f25209a;
        if (bool.booleanValue()) {
            str = mpsrvConstants.PYRC2LTrue;
        } else {
            str = mpsrvConstants.PYRC2LFalse;
        }
        writer.write(str);
        return this;
    }

    public b V(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.f25216h != null) {
            throw new IllegalStateException();
        } else if (this.f25211c != 0) {
            this.f25216h = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    public b X() throws IOException {
        if (this.f25216h != null) {
            if (this.f25217i) {
                a1();
            } else {
                this.f25216h = null;
                return this;
            }
        }
        b();
        this.f25209a.write("null");
        return this;
    }

    public b X0(Number number) throws IOException {
        if (number == null) {
            return X();
        }
        a1();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!L(cls) && !f25206j.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f25214f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + obj);
        }
        b();
        this.f25209a.append(obj);
        return this;
    }

    public b Y0(String str) throws IOException {
        if (str == null) {
            return X();
        }
        a1();
        b();
        q0(str);
        return this;
    }

    public b Z0(boolean z10) throws IOException {
        String str;
        a1();
        b();
        Writer writer = this.f25209a;
        if (z10) {
            str = mpsrvConstants.PYRC2LTrue;
        } else {
            str = mpsrvConstants.PYRC2LFalse;
        }
        writer.write(str);
        return this;
    }

    public void close() throws IOException {
        this.f25209a.close();
        int i10 = this.f25211c;
        if (i10 > 1 || (i10 == 1 && this.f25210b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f25211c = 0;
    }

    public b d() throws IOException {
        a1();
        return Y(1, '[');
    }

    public final void f0(boolean z10) {
        this.f25215g = z10;
    }

    public void flush() throws IOException {
        if (this.f25211c != 0) {
            this.f25209a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public b g() throws IOException {
        a1();
        return Y(3, '{');
    }

    public final void g0(boolean z10) {
        this.f25214f = z10;
    }

    public final void h0(boolean z10) {
        this.f25217i = z10;
    }

    public b p() throws IOException {
        return m(1, 2, ']');
    }

    public b u() throws IOException {
        return m(3, 5, '}');
    }

    public b z0(double d10) throws IOException {
        a1();
        if (this.f25214f || (!Double.isNaN(d10) && !Double.isInfinite(d10))) {
            b();
            this.f25209a.append(Double.toString(d10));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
    }
}

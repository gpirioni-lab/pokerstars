package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.util.VersionUtil;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import q6.b;

public abstract class JsonGenerator implements Closeable, Flushable {

    /* renamed from: a  reason: collision with root package name */
    protected j f9029a;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9030a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                q6.b$a[] r0 = q6.b.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f9030a = r0
                q6.b$a r1 = q6.b.a.PARENT_PROPERTY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f9030a     // Catch:{ NoSuchFieldError -> 0x001d }
                q6.b$a r1 = q6.b.a.PAYLOAD_PROPERTY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f9030a     // Catch:{ NoSuchFieldError -> 0x0028 }
                q6.b$a r1 = q6.b.a.METADATA_PROPERTY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f9030a     // Catch:{ NoSuchFieldError -> 0x0033 }
                q6.b$a r1 = q6.b.a.WRAPPER_OBJECT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f9030a     // Catch:{ NoSuchFieldError -> 0x003e }
                q6.b$a r1 = q6.b.a.WRAPPER_ARRAY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.JsonGenerator.a.<clinit>():void");
        }
    }

    public enum b {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        ESCAPE_NON_ASCII(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNKNOWN(false);
        
        private final boolean _defaultState;
        private final int _mask;

        private b(boolean z10) {
            this._defaultState = z10;
            this._mask = 1 << ordinal();
        }

        public static int collectDefaults() {
            int i10 = 0;
            for (b bVar : values()) {
                if (bVar.enabledByDefault()) {
                    i10 |= bVar.getMask();
                }
            }
            return i10;
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int i10) {
            return (i10 & this._mask) != 0;
        }

        public int getMask() {
            return this._mask;
        }
    }

    protected JsonGenerator() {
    }

    public abstract g A();

    public abstract void A1(k kVar) throws IOException;

    public abstract void B1(String str) throws IOException;

    public abstract void C1(char[] cArr, int i10, int i11) throws IOException;

    public j D() {
        return this.f9029a;
    }

    public void D1(String str, String str2) throws IOException {
        d1(str);
        B1(str2);
    }

    public JsonGenerator E(int i10, int i11) {
        throw new IllegalArgumentException("No FormatFeatures defined for generator of type " + getClass().getName());
    }

    public void E1(Object obj) throws IOException {
        throw new d("No native support for writing Type Ids", this);
    }

    public q6.b F1(q6.b bVar) throws IOException {
        String str;
        Object obj = bVar.f13970c;
        h hVar = bVar.f13973f;
        if (g()) {
            bVar.f13974g = false;
            E1(obj);
        } else {
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = String.valueOf(obj);
            }
            bVar.f13974g = true;
            b.a aVar = bVar.f13972e;
            if (hVar != h.START_OBJECT && aVar.requiresObjectContext()) {
                aVar = b.a.WRAPPER_ARRAY;
                bVar.f13972e = aVar;
            }
            int i10 = a.f9030a[aVar.ordinal()];
            if (!(i10 == 1 || i10 == 2)) {
                if (i10 == 3) {
                    z1(bVar.f13968a);
                    D1(bVar.f13971d, str);
                    return bVar;
                } else if (i10 != 4) {
                    w1();
                    B1(str);
                } else {
                    y1();
                    d1(str);
                }
            }
        }
        if (hVar == h.START_OBJECT) {
            z1(bVar.f13968a);
        } else if (hVar == h.START_ARRAY) {
            w1();
        }
        return bVar;
    }

    public q6.b G1(q6.b bVar) throws IOException {
        String str;
        h hVar = bVar.f13973f;
        if (hVar == h.START_OBJECT) {
            a1();
        } else if (hVar == h.START_ARRAY) {
            Z0();
        }
        if (bVar.f13974g) {
            int i10 = a.f9030a[bVar.f13972e.ordinal()];
            if (i10 == 1) {
                Object obj = bVar.f13970c;
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = String.valueOf(obj);
                }
                D1(bVar.f13971d, str);
            } else if (!(i10 == 2 || i10 == 3)) {
                if (i10 != 5) {
                    a1();
                } else {
                    Z0();
                }
            }
        }
        return bVar;
    }

    public void J0(byte[] bArr) throws IOException {
        z0(a.a(), bArr, 0, bArr.length);
    }

    public JsonGenerator L(int i10, int i11) {
        return W((i10 & i11) | (u() & (~i11)));
    }

    public void T0(byte[] bArr, int i10, int i11) throws IOException {
        z0(a.a(), bArr, i10, i11);
    }

    public void V(Object obj) {
        g A = A();
        if (A != null) {
            A.i(obj);
        }
    }

    @Deprecated
    public abstract JsonGenerator W(int i10);

    public JsonGenerator X(int i10) {
        return this;
    }

    public abstract void X0(boolean z10) throws IOException;

    public JsonGenerator Y(j jVar) {
        this.f9029a = jVar;
        return this;
    }

    public void Y0(Object obj) throws IOException {
        if (obj == null) {
            e1();
        } else if (obj instanceof byte[]) {
            J0((byte[]) obj);
        } else {
            throw new d("No native support for writing embedded objects of type " + obj.getClass().getName(), this);
        }
    }

    public abstract void Z0() throws IOException;

    /* access modifiers changed from: protected */
    public void _reportError(String str) throws d {
        throw new d(str, this);
    }

    /* access modifiers changed from: protected */
    public void _reportUnsupportedOperation() {
        throw new UnsupportedOperationException("Operation not supported by generator of type " + getClass().getName());
    }

    /* access modifiers changed from: protected */
    public final void _throwInternal() {
        VersionUtil.c();
    }

    /* access modifiers changed from: protected */
    public final void _verifyOffsets(int i10, int i11, int i12) {
        if (i11 < 0 || i11 + i12 > i10) {
            throw new IllegalArgumentException(String.format("invalid argument(s) (offset=%d, length=%d) for input array of %d element", new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i10)}));
        }
    }

    /* access modifiers changed from: protected */
    public void _writeSimpleObject(Object obj) throws IOException {
        if (obj == null) {
            e1();
        } else if (obj instanceof String) {
            B1((String) obj);
        } else {
            if (obj instanceof Number) {
                Number number = (Number) obj;
                if (number instanceof Integer) {
                    h1(number.intValue());
                    return;
                } else if (number instanceof Long) {
                    i1(number.longValue());
                    return;
                } else if (number instanceof Double) {
                    f1(number.doubleValue());
                    return;
                } else if (number instanceof Float) {
                    g1(number.floatValue());
                    return;
                } else if (number instanceof Short) {
                    m1(number.shortValue());
                    return;
                } else if (number instanceof Byte) {
                    m1((short) number.byteValue());
                    return;
                } else if (number instanceof BigInteger) {
                    l1((BigInteger) number);
                    return;
                } else if (number instanceof BigDecimal) {
                    k1((BigDecimal) number);
                    return;
                } else if (number instanceof AtomicInteger) {
                    h1(((AtomicInteger) number).get());
                    return;
                } else if (number instanceof AtomicLong) {
                    i1(((AtomicLong) number).get());
                    return;
                }
            } else if (obj instanceof byte[]) {
                J0((byte[]) obj);
                return;
            } else if (obj instanceof Boolean) {
                X0(((Boolean) obj).booleanValue());
                return;
            } else if (obj instanceof AtomicBoolean) {
                X0(((AtomicBoolean) obj).get());
                return;
            }
            throw new IllegalStateException("No ObjectCodec defined for the generator, can only serialize simple wrapper types (type passed " + obj.getClass().getName() + ")");
        }
    }

    public boolean a() {
        return true;
    }

    public JsonGenerator a0(k kVar) {
        throw new UnsupportedOperationException();
    }

    public abstract void a1() throws IOException;

    public boolean b() {
        return false;
    }

    public void b0(b bVar) {
        throw new UnsupportedOperationException("Generator of type " + getClass().getName() + " does not support schema of type '" + bVar.a() + "'");
    }

    public void b1(long j10) throws IOException {
        d1(Long.toString(j10));
    }

    public void c0(double[] dArr, int i10, int i11) throws IOException {
        if (dArr != null) {
            _verifyOffsets(dArr.length, i10, i11);
            w1();
            int i12 = i11 + i10;
            while (i10 < i12) {
                f1(dArr[i10]);
                i10++;
            }
            Z0();
            return;
        }
        throw new IllegalArgumentException("null array");
    }

    public abstract void c1(k kVar) throws IOException;

    public abstract void close() throws IOException;

    public boolean d() {
        return false;
    }

    public abstract void d1(String str) throws IOException;

    public abstract void e1() throws IOException;

    public void f0(int[] iArr, int i10, int i11) throws IOException {
        if (iArr != null) {
            _verifyOffsets(iArr.length, i10, i11);
            w1();
            int i12 = i11 + i10;
            while (i10 < i12) {
                h1(iArr[i10]);
                i10++;
            }
            Z0();
            return;
        }
        throw new IllegalArgumentException("null array");
    }

    public abstract void f1(double d10) throws IOException;

    public abstract void flush() throws IOException;

    public boolean g() {
        return false;
    }

    public void g0(long[] jArr, int i10, int i11) throws IOException {
        if (jArr != null) {
            _verifyOffsets(jArr.length, i10, i11);
            w1();
            int i12 = i11 + i10;
            while (i10 < i12) {
                i1(jArr[i10]);
                i10++;
            }
            Z0();
            return;
        }
        throw new IllegalArgumentException("null array");
    }

    public abstract void g1(float f10) throws IOException;

    public abstract int h0(Base64Variant base64Variant, InputStream inputStream, int i10) throws IOException;

    public abstract void h1(int i10) throws IOException;

    public abstract void i1(long j10) throws IOException;

    public abstract void j1(String str) throws IOException;

    public abstract void k1(BigDecimal bigDecimal) throws IOException;

    public abstract void l1(BigInteger bigInteger) throws IOException;

    public abstract JsonGenerator m(b bVar);

    public void m1(short s10) throws IOException {
        h1(s10);
    }

    public void n1(Object obj) throws IOException {
        throw new d("No native support for writing Object Ids", this);
    }

    public void o1(Object obj) throws IOException {
        throw new d("No native support for writing Object Ids", this);
    }

    public abstract i p();

    public void p1(String str) throws IOException {
    }

    public int q0(InputStream inputStream, int i10) throws IOException {
        return h0(a.a(), inputStream, i10);
    }

    public abstract void q1(char c10) throws IOException;

    public void r1(k kVar) throws IOException {
        s1(kVar.getValue());
    }

    public abstract void s1(String str) throws IOException;

    public abstract void t1(char[] cArr, int i10, int i11) throws IOException;

    public abstract int u();

    public void u1(k kVar) throws IOException {
        v1(kVar.getValue());
    }

    public abstract void v1(String str) throws IOException;

    public abstract void w1() throws IOException;

    public abstract void writeObject(Object obj) throws IOException;

    public void x1(int i10) throws IOException {
        w1();
    }

    public abstract void y1() throws IOException;

    public abstract void z0(Base64Variant base64Variant, byte[] bArr, int i10, int i11) throws IOException;

    public void z1(Object obj) throws IOException {
        y1();
        V(obj);
    }
}

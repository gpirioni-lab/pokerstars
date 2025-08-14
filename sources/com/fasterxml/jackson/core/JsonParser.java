package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.util.j;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

public abstract class JsonParser implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    protected int f9037a;

    public enum a {
        AUTO_CLOSE_SOURCE(true),
        ALLOW_COMMENTS(false),
        ALLOW_YAML_COMMENTS(false),
        ALLOW_UNQUOTED_FIELD_NAMES(false),
        ALLOW_SINGLE_QUOTES(false),
        ALLOW_UNQUOTED_CONTROL_CHARS(false),
        ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
        ALLOW_NUMERIC_LEADING_ZEROS(false),
        ALLOW_NON_NUMERIC_NUMBERS(false),
        ALLOW_MISSING_VALUES(false),
        ALLOW_TRAILING_COMMA(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNDEFINED(false),
        INCLUDE_SOURCE_IN_LOCATION(true);
        
        private final boolean _defaultState;
        private final int _mask;

        private a(boolean z10) {
            this._mask = 1 << ordinal();
            this._defaultState = z10;
        }

        public static int collectDefaults() {
            int i10 = 0;
            for (a aVar : values()) {
                if (aVar.enabledByDefault()) {
                    i10 |= aVar.getMask();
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

    public enum b {
        INT,
        LONG,
        BIG_INTEGER,
        FLOAT,
        DOUBLE,
        BIG_DECIMAL
    }

    protected JsonParser() {
    }

    protected JsonParser(int i10) {
        this.f9037a = i10;
    }

    public abstract byte[] A(Base64Variant base64Variant) throws IOException;

    @Deprecated
    public JsonParser A1(int i10) {
        this.f9037a = i10;
        return this;
    }

    public void B1(b bVar) {
        throw new UnsupportedOperationException("Parser of type " + getClass().getName() + " does not support schema of type '" + bVar.a() + "'");
    }

    public abstract JsonParser C1() throws IOException;

    public byte D() throws IOException {
        int f02 = f0();
        if (f02 >= -128 && f02 <= 255) {
            return (byte) f02;
        }
        throw _constructError("Numeric value (" + X0() + ") out of range of Java byte");
    }

    public abstract i E();

    public abstract g J0();

    public abstract JsonLocation L();

    public short T0() throws IOException {
        int f02 = f0();
        if (f02 >= -32768 && f02 <= 32767) {
            return (short) f02;
        }
        throw _constructError("Numeric value (" + X0() + ") out of range of Java short");
    }

    public abstract String V() throws IOException;

    public abstract h W();

    public abstract int X();

    public abstract String X0() throws IOException;

    public abstract BigDecimal Y() throws IOException;

    public abstract char[] Y0() throws IOException;

    public abstract int Z0() throws IOException;

    /* access modifiers changed from: protected */
    public i _codec() {
        i E = E();
        if (E != null) {
            return E;
        }
        throw new IllegalStateException("No ObjectCodec defined for parser, needed for deserialization");
    }

    /* access modifiers changed from: protected */
    public e _constructError(String str) {
        return new e(this, str).f((j) null);
    }

    /* access modifiers changed from: protected */
    public void _reportUnsupportedOperation() {
        throw new UnsupportedOperationException("Operation not supported by parser of type " + getClass().getName());
    }

    public boolean a() {
        return false;
    }

    public abstract double a0() throws IOException;

    public abstract int a1() throws IOException;

    public boolean b() {
        return false;
    }

    public Object b0() throws IOException {
        return null;
    }

    public abstract JsonLocation b1();

    public abstract float c0() throws IOException;

    public Object c1() throws IOException {
        return null;
    }

    public abstract void close() throws IOException;

    public abstract void d();

    public int d1() throws IOException {
        return e1(0);
    }

    public int e1(int i10) throws IOException {
        return i10;
    }

    public abstract int f0() throws IOException;

    public long f1() throws IOException {
        return g1(0);
    }

    public h g() {
        return W();
    }

    public abstract long g0() throws IOException;

    public long g1(long j10) throws IOException {
        return j10;
    }

    public abstract b h0() throws IOException;

    public String h1() throws IOException {
        return i1((String) null);
    }

    public abstract String i1(String str) throws IOException;

    public abstract boolean j1();

    public abstract boolean k1();

    public abstract boolean l1(h hVar);

    public JsonParser m(a aVar) {
        this.f9037a = aVar.getMask() | this.f9037a;
        return this;
    }

    public abstract boolean m1(int i10);

    public boolean n1(a aVar) {
        return aVar.enabledIn(this.f9037a);
    }

    public boolean o1() {
        return g() == h.START_ARRAY;
    }

    public abstract BigInteger p() throws IOException;

    public boolean p1() {
        return g() == h.START_OBJECT;
    }

    public abstract Number q0() throws IOException;

    public boolean q1() throws IOException {
        return false;
    }

    public String r1() throws IOException {
        if (t1() == h.FIELD_NAME) {
            return V();
        }
        return null;
    }

    public String s1() throws IOException {
        if (t1() == h.VALUE_STRING) {
            return X0();
        }
        return null;
    }

    public abstract h t1() throws IOException;

    public byte[] u() throws IOException {
        return A(a.a());
    }

    public abstract h u1() throws IOException;

    public JsonParser v1(int i10, int i11) {
        throw new IllegalArgumentException("No FormatFeatures defined for parser of type " + getClass().getName());
    }

    public JsonParser w1(int i10, int i11) {
        return A1((i10 & i11) | (this.f9037a & (~i11)));
    }

    public int x1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        _reportUnsupportedOperation();
        return 0;
    }

    public boolean y1() {
        return false;
    }

    public Object z0() throws IOException {
        return null;
    }

    public void z1(Object obj) {
        g J0 = J0();
        if (J0 != null) {
            J0.i(obj);
        }
    }
}

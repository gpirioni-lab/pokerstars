package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.d;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.json.JsonWriteContext;
import com.fasterxml.jackson.core.json.b;
import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.databind.DeserializationContext;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;

public class TokenBuffer extends JsonGenerator {

    /* renamed from: q  reason: collision with root package name */
    protected static final int f10586q = JsonGenerator.b.collectDefaults();

    /* renamed from: b  reason: collision with root package name */
    protected i f10587b;

    /* renamed from: c  reason: collision with root package name */
    protected g f10588c;

    /* renamed from: d  reason: collision with root package name */
    protected int f10589d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f10590e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f10591f;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f10592g;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f10593h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f10594i;

    /* renamed from: j  reason: collision with root package name */
    protected Segment f10595j;

    /* renamed from: k  reason: collision with root package name */
    protected Segment f10596k;

    /* renamed from: l  reason: collision with root package name */
    protected int f10597l;

    /* renamed from: m  reason: collision with root package name */
    protected Object f10598m;

    /* renamed from: n  reason: collision with root package name */
    protected Object f10599n;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f10600o;

    /* renamed from: p  reason: collision with root package name */
    protected JsonWriteContext f10601p;

    protected static final class Parser extends ParserMinimalBase {

        /* renamed from: n  reason: collision with root package name */
        protected i f10602n;

        /* renamed from: o  reason: collision with root package name */
        protected final boolean f10603o;

        /* renamed from: p  reason: collision with root package name */
        protected final boolean f10604p;

        /* renamed from: q  reason: collision with root package name */
        protected final boolean f10605q;

        /* renamed from: r  reason: collision with root package name */
        protected Segment f10606r;

        /* renamed from: s  reason: collision with root package name */
        protected int f10607s;

        /* renamed from: t  reason: collision with root package name */
        protected q f10608t;

        /* renamed from: u  reason: collision with root package name */
        protected boolean f10609u;

        /* renamed from: v  reason: collision with root package name */
        protected transient ByteArrayBuilder f10610v;

        /* renamed from: w  reason: collision with root package name */
        protected JsonLocation f10611w = null;

        public Parser(Segment segment, i iVar, boolean z10, boolean z11, g gVar) {
            super(0);
            this.f10606r = segment;
            this.f10607s = -1;
            this.f10602n = iVar;
            this.f10608t = q.m(gVar);
            this.f10603o = z10;
            this.f10604p = z11;
            this.f10605q = z10 | z11;
        }

        private final boolean _smallerThanInt(Number number) {
            return (number instanceof Short) || (number instanceof Byte);
        }

        private final boolean _smallerThanLong(Number number) {
            return (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }

        public byte[] A(Base64Variant base64Variant) throws IOException, e {
            if (this.f9076b == h.VALUE_EMBEDDED_OBJECT) {
                Object _currentObject = _currentObject();
                if (_currentObject instanceof byte[]) {
                    return (byte[]) _currentObject;
                }
            }
            if (this.f9076b == h.VALUE_STRING) {
                String X0 = X0();
                if (X0 == null) {
                    return null;
                }
                ByteArrayBuilder byteArrayBuilder = this.f10610v;
                if (byteArrayBuilder == null) {
                    byteArrayBuilder = new ByteArrayBuilder(100);
                    this.f10610v = byteArrayBuilder;
                } else {
                    byteArrayBuilder.A();
                }
                _decodeBase64(X0, byteArrayBuilder, base64Variant);
                return byteArrayBuilder.L();
            }
            throw _constructError("Current token (" + this.f9076b + ") not VALUE_STRING (or VALUE_EMBEDDED_OBJECT with byte[]), cannot access as binary");
        }

        public i E() {
            return this.f10602n;
        }

        public void H1(JsonLocation jsonLocation) {
            this.f10611w = jsonLocation;
        }

        public g J0() {
            return this.f10608t;
        }

        public JsonLocation L() {
            JsonLocation jsonLocation = this.f10611w;
            return jsonLocation == null ? JsonLocation.f9031f : jsonLocation;
        }

        public String V() {
            h hVar = this.f9076b;
            if (hVar == h.START_OBJECT || hVar == h.START_ARRAY) {
                return this.f10608t.e().b();
            }
            return this.f10608t.b();
        }

        public String X0() {
            h hVar = this.f9076b;
            if (hVar == h.VALUE_STRING || hVar == h.FIELD_NAME) {
                Object _currentObject = _currentObject();
                if (_currentObject instanceof String) {
                    return (String) _currentObject;
                }
                return ClassUtil.T(_currentObject);
            } else if (hVar == null) {
                return null;
            } else {
                int i10 = a.f10617a[hVar.ordinal()];
                if (i10 == 7 || i10 == 8) {
                    return ClassUtil.T(_currentObject());
                }
                return this.f9076b.asString();
            }
        }

        public BigDecimal Y() throws IOException {
            Number q02 = q0();
            if (q02 instanceof BigDecimal) {
                return (BigDecimal) q02;
            }
            int i10 = a.f10618b[h0().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return new BigDecimal((BigInteger) q02);
                }
                if (i10 != 5) {
                    return BigDecimal.valueOf(q02.doubleValue());
                }
            }
            return BigDecimal.valueOf(q02.longValue());
        }

        public char[] Y0() {
            String X0 = X0();
            if (X0 == null) {
                return null;
            }
            return X0.toCharArray();
        }

        public int Z0() {
            String X0 = X0();
            if (X0 == null) {
                return 0;
            }
            return X0.length();
        }

        /* access modifiers changed from: protected */
        public final void _checkIsNumber() throws e {
            h hVar = this.f9076b;
            if (hVar == null || !hVar.isNumeric()) {
                throw _constructError("Current token (" + this.f9076b + ") not numeric, cannot use numeric value accessors");
            }
        }

        /* access modifiers changed from: protected */
        public int _convertNumberToInt(Number number) throws IOException {
            if (number instanceof Long) {
                long longValue = number.longValue();
                int i10 = (int) longValue;
                if (((long) i10) != longValue) {
                    E1();
                }
                return i10;
            }
            if (number instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) number;
                if (ParserMinimalBase.f9068f.compareTo(bigInteger) > 0 || ParserMinimalBase.f9069g.compareTo(bigInteger) < 0) {
                    E1();
                }
            } else if ((number instanceof Double) || (number instanceof Float)) {
                double doubleValue = number.doubleValue();
                if (doubleValue < -2.147483648E9d || doubleValue > 2.147483647E9d) {
                    E1();
                }
                return (int) doubleValue;
            } else if (number instanceof BigDecimal) {
                BigDecimal bigDecimal = (BigDecimal) number;
                if (ParserMinimalBase.f9074l.compareTo(bigDecimal) > 0 || ParserMinimalBase.f9075m.compareTo(bigDecimal) < 0) {
                    E1();
                }
            } else {
                _throwInternal();
            }
            return number.intValue();
        }

        /* access modifiers changed from: protected */
        public long _convertNumberToLong(Number number) throws IOException {
            if (number instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) number;
                if (ParserMinimalBase.f9070h.compareTo(bigInteger) > 0 || ParserMinimalBase.f9071i.compareTo(bigInteger) < 0) {
                    F1();
                }
            } else if ((number instanceof Double) || (number instanceof Float)) {
                double doubleValue = number.doubleValue();
                if (doubleValue < -9.223372036854776E18d || doubleValue > 9.223372036854776E18d) {
                    F1();
                }
                return (long) doubleValue;
            } else if (number instanceof BigDecimal) {
                BigDecimal bigDecimal = (BigDecimal) number;
                if (ParserMinimalBase.f9072j.compareTo(bigDecimal) > 0 || ParserMinimalBase.f9073k.compareTo(bigDecimal) < 0) {
                    F1();
                }
            } else {
                _throwInternal();
            }
            return number.longValue();
        }

        /* access modifiers changed from: protected */
        public final Object _currentObject() {
            return this.f10606r.j(this.f10607s);
        }

        /* access modifiers changed from: protected */
        public void _handleEOF() throws e {
            _throwInternal();
        }

        public boolean a() {
            return this.f10604p;
        }

        public double a0() throws IOException {
            return q0().doubleValue();
        }

        public int a1() {
            return 0;
        }

        public boolean b() {
            return this.f10603o;
        }

        public Object b0() {
            if (this.f9076b == h.VALUE_EMBEDDED_OBJECT) {
                return _currentObject();
            }
            return null;
        }

        public JsonLocation b1() {
            return L();
        }

        public float c0() throws IOException {
            return q0().floatValue();
        }

        public Object c1() {
            return this.f10606r.i(this.f10607s);
        }

        public void close() throws IOException {
            if (!this.f10609u) {
                this.f10609u = true;
            }
        }

        public int f0() throws IOException {
            Number number;
            if (this.f9076b == h.VALUE_NUMBER_INT) {
                number = (Number) _currentObject();
            } else {
                number = q0();
            }
            if ((number instanceof Integer) || _smallerThanInt(number)) {
                return number.intValue();
            }
            return _convertNumberToInt(number);
        }

        public long g0() throws IOException {
            Number number;
            if (this.f9076b == h.VALUE_NUMBER_INT) {
                number = (Number) _currentObject();
            } else {
                number = q0();
            }
            if ((number instanceof Long) || _smallerThanLong(number)) {
                return number.longValue();
            }
            return _convertNumberToLong(number);
        }

        public JsonParser.b h0() throws IOException {
            Number q02 = q0();
            if (q02 instanceof Integer) {
                return JsonParser.b.INT;
            }
            if (q02 instanceof Long) {
                return JsonParser.b.LONG;
            }
            if (q02 instanceof Double) {
                return JsonParser.b.DOUBLE;
            }
            if (q02 instanceof BigDecimal) {
                return JsonParser.b.BIG_DECIMAL;
            }
            if (q02 instanceof BigInteger) {
                return JsonParser.b.BIG_INTEGER;
            }
            if (q02 instanceof Float) {
                return JsonParser.b.FLOAT;
            }
            if (q02 instanceof Short) {
                return JsonParser.b.INT;
            }
            return null;
        }

        public boolean k1() {
            return false;
        }

        public BigInteger p() throws IOException {
            Number q02 = q0();
            if (q02 instanceof BigInteger) {
                return (BigInteger) q02;
            }
            if (h0() == JsonParser.b.BIG_DECIMAL) {
                return ((BigDecimal) q02).toBigInteger();
            }
            return BigInteger.valueOf(q02.longValue());
        }

        public final Number q0() throws IOException {
            _checkIsNumber();
            Object _currentObject = _currentObject();
            if (_currentObject instanceof Number) {
                return (Number) _currentObject;
            }
            if (_currentObject instanceof String) {
                String str = (String) _currentObject;
                if (str.indexOf(46) >= 0) {
                    return Double.valueOf(Double.parseDouble(str));
                }
                return Long.valueOf(Long.parseLong(str));
            } else if (_currentObject == null) {
                return null;
            } else {
                throw new IllegalStateException("Internal error: entry should be a Number, but is of type " + _currentObject.getClass().getName());
            }
        }

        public boolean q1() {
            if (this.f9076b != h.VALUE_NUMBER_FLOAT) {
                return false;
            }
            Object _currentObject = _currentObject();
            if (_currentObject instanceof Double) {
                Double d10 = (Double) _currentObject;
                if (d10.isNaN() || d10.isInfinite()) {
                    return true;
                }
                return false;
            } else if (!(_currentObject instanceof Float)) {
                return false;
            } else {
                Float f10 = (Float) _currentObject;
                if (f10.isNaN() || f10.isInfinite()) {
                    return true;
                }
                return false;
            }
        }

        public String r1() throws IOException {
            Segment segment;
            h hVar;
            String str;
            if (this.f10609u || (segment = this.f10606r) == null) {
                return null;
            }
            int i10 = this.f10607s + 1;
            if (i10 < 16 && segment.q(i10) == (hVar = h.FIELD_NAME)) {
                this.f10607s = i10;
                this.f9076b = hVar;
                Object j10 = this.f10606r.j(i10);
                if (j10 instanceof String) {
                    str = (String) j10;
                } else {
                    str = j10.toString();
                }
                this.f10608t.o(str);
                return str;
            } else if (t1() == h.FIELD_NAME) {
                return V();
            } else {
                return null;
            }
        }

        public h t1() throws IOException {
            Segment segment;
            String str;
            if (this.f10609u || (segment = this.f10606r) == null) {
                return null;
            }
            int i10 = this.f10607s + 1;
            this.f10607s = i10;
            if (i10 >= 16) {
                this.f10607s = 0;
                Segment l10 = segment.l();
                this.f10606r = l10;
                if (l10 == null) {
                    return null;
                }
            }
            h q10 = this.f10606r.q(this.f10607s);
            this.f9076b = q10;
            if (q10 == h.FIELD_NAME) {
                Object _currentObject = _currentObject();
                if (_currentObject instanceof String) {
                    str = (String) _currentObject;
                } else {
                    str = _currentObject.toString();
                }
                this.f10608t.o(str);
            } else if (q10 == h.START_OBJECT) {
                this.f10608t = this.f10608t.l();
            } else if (q10 == h.START_ARRAY) {
                this.f10608t = this.f10608t.k();
            } else if (q10 == h.END_OBJECT || q10 == h.END_ARRAY) {
                this.f10608t = this.f10608t.n();
            }
            return this.f9076b;
        }

        public int x1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
            byte[] A = A(base64Variant);
            if (A == null) {
                return 0;
            }
            outputStream.write(A, 0, A.length);
            return A.length;
        }

        public Object z0() {
            return this.f10606r.h(this.f10607s);
        }
    }

    protected static final class Segment {

        /* renamed from: e  reason: collision with root package name */
        private static final h[] f10612e;

        /* renamed from: a  reason: collision with root package name */
        protected Segment f10613a;

        /* renamed from: b  reason: collision with root package name */
        protected long f10614b;

        /* renamed from: c  reason: collision with root package name */
        protected final Object[] f10615c = new Object[16];

        /* renamed from: d  reason: collision with root package name */
        protected TreeMap<Integer, Object> f10616d;

        static {
            h[] hVarArr = new h[16];
            f10612e = hVarArr;
            h[] values = h.values();
            System.arraycopy(values, 1, hVarArr, 1, Math.min(15, values.length - 1));
        }

        private final int _objectIdIndex(int i10) {
            return i10 + i10 + 1;
        }

        private final int _typeIdIndex(int i10) {
            return i10 + i10;
        }

        private final void g(int i10, Object obj, Object obj2) {
            if (this.f10616d == null) {
                this.f10616d = new TreeMap<>();
            }
            if (obj != null) {
                this.f10616d.put(Integer.valueOf(_objectIdIndex(i10)), obj);
            }
            if (obj2 != null) {
                this.f10616d.put(Integer.valueOf(_typeIdIndex(i10)), obj2);
            }
        }

        /* access modifiers changed from: private */
        public Object h(int i10) {
            TreeMap<Integer, Object> treeMap = this.f10616d;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(_objectIdIndex(i10)));
        }

        /* access modifiers changed from: private */
        public Object i(int i10) {
            TreeMap<Integer, Object> treeMap = this.f10616d;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(_typeIdIndex(i10)));
        }

        private void m(int i10, h hVar) {
            long ordinal = (long) hVar.ordinal();
            if (i10 > 0) {
                ordinal <<= i10 << 2;
            }
            this.f10614b |= ordinal;
        }

        private void n(int i10, h hVar, Object obj) {
            this.f10615c[i10] = obj;
            long ordinal = (long) hVar.ordinal();
            if (i10 > 0) {
                ordinal <<= i10 << 2;
            }
            this.f10614b |= ordinal;
        }

        private void o(int i10, h hVar, Object obj, Object obj2) {
            long ordinal = (long) hVar.ordinal();
            if (i10 > 0) {
                ordinal <<= i10 << 2;
            }
            this.f10614b = ordinal | this.f10614b;
            g(i10, obj, obj2);
        }

        private void p(int i10, h hVar, Object obj, Object obj2, Object obj3) {
            this.f10615c[i10] = obj;
            long ordinal = (long) hVar.ordinal();
            if (i10 > 0) {
                ordinal <<= i10 << 2;
            }
            this.f10614b = ordinal | this.f10614b;
            g(i10, obj2, obj3);
        }

        public Segment c(int i10, h hVar) {
            if (i10 < 16) {
                m(i10, hVar);
                return null;
            }
            Segment segment = new Segment();
            this.f10613a = segment;
            segment.m(0, hVar);
            return this.f10613a;
        }

        public Segment d(int i10, h hVar, Object obj) {
            if (i10 < 16) {
                n(i10, hVar, obj);
                return null;
            }
            Segment segment = new Segment();
            this.f10613a = segment;
            segment.n(0, hVar, obj);
            return this.f10613a;
        }

        public Segment e(int i10, h hVar, Object obj, Object obj2) {
            if (i10 < 16) {
                o(i10, hVar, obj, obj2);
                return null;
            }
            Segment segment = new Segment();
            this.f10613a = segment;
            segment.o(0, hVar, obj, obj2);
            return this.f10613a;
        }

        public Segment f(int i10, h hVar, Object obj, Object obj2, Object obj3) {
            if (i10 < 16) {
                p(i10, hVar, obj, obj2, obj3);
                return null;
            }
            Segment segment = new Segment();
            this.f10613a = segment;
            segment.p(0, hVar, obj, obj2, obj3);
            return this.f10613a;
        }

        public Object j(int i10) {
            return this.f10615c[i10];
        }

        public boolean k() {
            return this.f10616d != null;
        }

        public Segment l() {
            return this.f10613a;
        }

        public h q(int i10) {
            long j10 = this.f10614b;
            if (i10 > 0) {
                j10 >>= i10 << 2;
            }
            return f10612e[((int) j10) & 15];
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10617a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10618b;

        /* JADX WARNING: Can't wrap try/catch for region: R(37:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|46) */
        /* JADX WARNING: Can't wrap try/catch for region: R(39:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|46) */
        /* JADX WARNING: Can't wrap try/catch for region: R(41:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|46) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x004f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0059 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0063 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0077 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0082 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x008d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0099 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00a5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00b1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00bd */
        static {
            /*
                com.fasterxml.jackson.core.JsonParser$b[] r0 = com.fasterxml.jackson.core.JsonParser.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10618b = r0
                r1 = 1
                com.fasterxml.jackson.core.JsonParser$b r2 = com.fasterxml.jackson.core.JsonParser.b.INT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f10618b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.core.JsonParser$b r3 = com.fasterxml.jackson.core.JsonParser.b.BIG_INTEGER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f10618b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.core.JsonParser$b r4 = com.fasterxml.jackson.core.JsonParser.b.BIG_DECIMAL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f10618b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.core.JsonParser$b r5 = com.fasterxml.jackson.core.JsonParser.b.FLOAT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f10618b     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.core.JsonParser$b r6 = com.fasterxml.jackson.core.JsonParser.b.LONG     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                com.fasterxml.jackson.core.h[] r5 = com.fasterxml.jackson.core.h.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f10617a = r5
                com.fasterxml.jackson.core.h r6 = com.fasterxml.jackson.core.h.START_OBJECT     // Catch:{ NoSuchFieldError -> 0x004f }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x004f }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x004f }
            L_0x004f:
                int[] r1 = f10617a     // Catch:{ NoSuchFieldError -> 0x0059 }
                com.fasterxml.jackson.core.h r5 = com.fasterxml.jackson.core.h.END_OBJECT     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r1[r5] = r0     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r0 = f10617a     // Catch:{ NoSuchFieldError -> 0x0063 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.START_ARRAY     // Catch:{ NoSuchFieldError -> 0x0063 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0063 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0063 }
            L_0x0063:
                int[] r0 = f10617a     // Catch:{ NoSuchFieldError -> 0x006d }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.END_ARRAY     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f10617a     // Catch:{ NoSuchFieldError -> 0x0077 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.FIELD_NAME     // Catch:{ NoSuchFieldError -> 0x0077 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0077 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0077 }
            L_0x0077:
                int[] r0 = f10617a     // Catch:{ NoSuchFieldError -> 0x0082 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_STRING     // Catch:{ NoSuchFieldError -> 0x0082 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
            L_0x0082:
                int[] r0 = f10617a     // Catch:{ NoSuchFieldError -> 0x008d }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NUMBER_INT     // Catch:{ NoSuchFieldError -> 0x008d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008d }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008d }
            L_0x008d:
                int[] r0 = f10617a     // Catch:{ NoSuchFieldError -> 0x0099 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT     // Catch:{ NoSuchFieldError -> 0x0099 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0099 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0099 }
            L_0x0099:
                int[] r0 = f10617a     // Catch:{ NoSuchFieldError -> 0x00a5 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_TRUE     // Catch:{ NoSuchFieldError -> 0x00a5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a5 }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a5 }
            L_0x00a5:
                int[] r0 = f10617a     // Catch:{ NoSuchFieldError -> 0x00b1 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_FALSE     // Catch:{ NoSuchFieldError -> 0x00b1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b1 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b1 }
            L_0x00b1:
                int[] r0 = f10617a     // Catch:{ NoSuchFieldError -> 0x00bd }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NULL     // Catch:{ NoSuchFieldError -> 0x00bd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00bd }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00bd }
            L_0x00bd:
                int[] r0 = f10617a     // Catch:{ NoSuchFieldError -> 0x00c9 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_EMBEDDED_OBJECT     // Catch:{ NoSuchFieldError -> 0x00c9 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c9 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c9 }
            L_0x00c9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.util.TokenBuffer.a.<clinit>():void");
        }
    }

    public TokenBuffer(i iVar, boolean z10) {
        this.f10600o = false;
        this.f10587b = iVar;
        this.f10589d = f10586q;
        this.f10601p = JsonWriteContext.n((b) null);
        Segment segment = new Segment();
        this.f10596k = segment;
        this.f10595j = segment;
        this.f10597l = 0;
        this.f10591f = z10;
        this.f10592g = z10;
        this.f10593h = z10 | z10;
    }

    public static TokenBuffer I1(JsonParser jsonParser) throws IOException {
        TokenBuffer tokenBuffer = new TokenBuffer(jsonParser);
        tokenBuffer.O1(jsonParser);
        return tokenBuffer;
    }

    private final void _appendNativeIds(StringBuilder sb2) {
        Object a10 = this.f10596k.h(this.f10597l - 1);
        if (a10 != null) {
            sb2.append("[objectId=");
            sb2.append(String.valueOf(a10));
            sb2.append(']');
        }
        Object b10 = this.f10596k.i(this.f10597l - 1);
        if (b10 != null) {
            sb2.append("[typeId=");
            sb2.append(String.valueOf(b10));
            sb2.append(']');
        }
    }

    private final void _checkNativeIds(JsonParser jsonParser) throws IOException {
        Object c12 = jsonParser.c1();
        this.f10598m = c12;
        if (c12 != null) {
            this.f10600o = true;
        }
        Object z02 = jsonParser.z0();
        this.f10599n = z02;
        if (z02 != null) {
            this.f10600o = true;
        }
    }

    public void A1(k kVar) throws IOException {
        if (kVar == null) {
            e1();
        } else {
            _appendValue(h.VALUE_STRING, kVar);
        }
    }

    public void B1(String str) throws IOException {
        if (str == null) {
            e1();
        } else {
            _appendValue(h.VALUE_STRING, str);
        }
    }

    public void C1(char[] cArr, int i10, int i11) throws IOException {
        B1(new String(cArr, i10, i11));
    }

    public void E1(Object obj) {
        this.f10598m = obj;
        this.f10600o = true;
    }

    public TokenBuffer H1(TokenBuffer tokenBuffer) throws IOException {
        if (!this.f10591f) {
            this.f10591f = tokenBuffer.g();
        }
        if (!this.f10592g) {
            this.f10592g = tokenBuffer.d();
        }
        this.f10593h = this.f10591f | this.f10592g;
        JsonParser J1 = tokenBuffer.J1();
        while (J1.t1() != null) {
            O1(J1);
        }
        return this;
    }

    public JsonParser J1() {
        return L1(this.f10587b);
    }

    public JsonParser K1(JsonParser jsonParser) {
        Parser parser = new Parser(this.f10595j, jsonParser.E(), this.f10591f, this.f10592g, this.f10588c);
        parser.H1(jsonParser.b1());
        return parser;
    }

    public JsonGenerator L(int i10, int i11) {
        this.f10589d = (i10 & i11) | (u() & (~i11));
        return this;
    }

    public JsonParser L1(i iVar) {
        return new Parser(this.f10595j, iVar, this.f10591f, this.f10592g, this.f10588c);
    }

    public JsonParser M1() throws IOException {
        JsonParser L1 = L1(this.f10587b);
        L1.t1();
        return L1;
    }

    public void N1(JsonParser jsonParser) throws IOException {
        if (this.f10593h) {
            _checkNativeIds(jsonParser);
        }
        switch (a.f10617a[jsonParser.W().ordinal()]) {
            case 1:
                y1();
                return;
            case 2:
                a1();
                return;
            case 3:
                w1();
                return;
            case 4:
                Z0();
                return;
            case 5:
                d1(jsonParser.V());
                return;
            case 6:
                if (jsonParser.k1()) {
                    C1(jsonParser.Y0(), jsonParser.a1(), jsonParser.Z0());
                    return;
                } else {
                    B1(jsonParser.X0());
                    return;
                }
            case 7:
                int i10 = a.f10618b[jsonParser.h0().ordinal()];
                if (i10 == 1) {
                    h1(jsonParser.f0());
                    return;
                } else if (i10 != 2) {
                    i1(jsonParser.g0());
                    return;
                } else {
                    l1(jsonParser.p());
                    return;
                }
            case 8:
                if (this.f10594i) {
                    k1(jsonParser.Y());
                    return;
                }
                int i11 = a.f10618b[jsonParser.h0().ordinal()];
                if (i11 == 3) {
                    k1(jsonParser.Y());
                    return;
                } else if (i11 != 4) {
                    f1(jsonParser.a0());
                    return;
                } else {
                    g1(jsonParser.c0());
                    return;
                }
            case 9:
                X0(true);
                return;
            case 10:
                X0(false);
                return;
            case 11:
                e1();
                return;
            case 12:
                writeObject(jsonParser.b0());
                return;
            default:
                throw new RuntimeException("Internal error: should never end up through this code path");
        }
    }

    public void O1(JsonParser jsonParser) throws IOException {
        h W = jsonParser.W();
        if (W == h.FIELD_NAME) {
            if (this.f10593h) {
                _checkNativeIds(jsonParser);
            }
            d1(jsonParser.V());
            W = jsonParser.t1();
        }
        if (this.f10593h) {
            _checkNativeIds(jsonParser);
        }
        int i10 = a.f10617a[W.ordinal()];
        if (i10 == 1) {
            y1();
            while (jsonParser.t1() != h.END_OBJECT) {
                O1(jsonParser);
            }
            a1();
        } else if (i10 != 3) {
            N1(jsonParser);
        } else {
            w1();
            while (jsonParser.t1() != h.END_ARRAY) {
                O1(jsonParser);
            }
            Z0();
        }
    }

    public TokenBuffer P1(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        h t12;
        if (jsonParser.X() != h.FIELD_NAME.id()) {
            O1(jsonParser);
            return this;
        }
        y1();
        do {
            O1(jsonParser);
            t12 = jsonParser.t1();
        } while (t12 == h.FIELD_NAME);
        h hVar = h.END_OBJECT;
        if (t12 != hVar) {
            deserializationContext.q0(TokenBuffer.class, hVar, "Expected END_OBJECT after copying contents of a JsonParser into TokenBuffer, got " + t12, new Object[0]);
        }
        a1();
        return this;
    }

    public h Q1() {
        return this.f10595j.q(0);
    }

    public TokenBuffer R1(boolean z10) {
        this.f10594i = z10;
        return this;
    }

    /* renamed from: S1 */
    public final JsonWriteContext A() {
        return this.f10601p;
    }

    public void T1(JsonGenerator jsonGenerator) throws IOException {
        boolean z10;
        boolean z11;
        Segment segment = this.f10595j;
        boolean z12 = this.f10593h;
        if (!z12 || !segment.k()) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i10 = -1;
        while (true) {
            i10++;
            if (i10 >= 16) {
                segment = segment.l();
                if (segment != null) {
                    if (!z12 || !segment.k()) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    i10 = 0;
                } else {
                    return;
                }
            }
            h q10 = segment.q(i10);
            if (q10 != null) {
                if (z10) {
                    Object a10 = segment.h(i10);
                    if (a10 != null) {
                        jsonGenerator.n1(a10);
                    }
                    Object b10 = segment.i(i10);
                    if (b10 != null) {
                        jsonGenerator.E1(b10);
                    }
                }
                switch (a.f10617a[q10.ordinal()]) {
                    case 1:
                        jsonGenerator.y1();
                        break;
                    case 2:
                        jsonGenerator.a1();
                        break;
                    case 3:
                        jsonGenerator.w1();
                        break;
                    case 4:
                        jsonGenerator.Z0();
                        break;
                    case 5:
                        Object j10 = segment.j(i10);
                        if (!(j10 instanceof k)) {
                            jsonGenerator.d1((String) j10);
                            break;
                        } else {
                            jsonGenerator.c1((k) j10);
                            break;
                        }
                    case 6:
                        Object j11 = segment.j(i10);
                        if (!(j11 instanceof k)) {
                            jsonGenerator.B1((String) j11);
                            break;
                        } else {
                            jsonGenerator.A1((k) j11);
                            break;
                        }
                    case 7:
                        Object j12 = segment.j(i10);
                        if (!(j12 instanceof Integer)) {
                            if (!(j12 instanceof BigInteger)) {
                                if (!(j12 instanceof Long)) {
                                    if (!(j12 instanceof Short)) {
                                        jsonGenerator.h1(((Number) j12).intValue());
                                        break;
                                    } else {
                                        jsonGenerator.m1(((Short) j12).shortValue());
                                        break;
                                    }
                                } else {
                                    jsonGenerator.i1(((Long) j12).longValue());
                                    break;
                                }
                            } else {
                                jsonGenerator.l1((BigInteger) j12);
                                break;
                            }
                        } else {
                            jsonGenerator.h1(((Integer) j12).intValue());
                            break;
                        }
                    case 8:
                        Object j13 = segment.j(i10);
                        if (j13 instanceof Double) {
                            jsonGenerator.f1(((Double) j13).doubleValue());
                            break;
                        } else if (j13 instanceof BigDecimal) {
                            jsonGenerator.k1((BigDecimal) j13);
                            break;
                        } else if (j13 instanceof Float) {
                            jsonGenerator.g1(((Float) j13).floatValue());
                            break;
                        } else if (j13 == null) {
                            jsonGenerator.e1();
                            break;
                        } else if (j13 instanceof String) {
                            jsonGenerator.j1((String) j13);
                            break;
                        } else {
                            throw new d(String.format("Unrecognized value type for VALUE_NUMBER_FLOAT: %s, cannot serialize", new Object[]{j13.getClass().getName()}), jsonGenerator);
                        }
                    case 9:
                        jsonGenerator.X0(true);
                        break;
                    case 10:
                        jsonGenerator.X0(false);
                        break;
                    case 11:
                        jsonGenerator.e1();
                        break;
                    case 12:
                        Object j14 = segment.j(i10);
                        if (!(j14 instanceof RawValue)) {
                            if (!(j14 instanceof com.fasterxml.jackson.databind.g)) {
                                jsonGenerator.Y0(j14);
                                break;
                            } else {
                                jsonGenerator.writeObject(j14);
                                break;
                            }
                        } else {
                            ((RawValue) j14).a(jsonGenerator);
                            break;
                        }
                    default:
                        throw new RuntimeException("Internal error: should never end up through this code path");
                }
            } else {
                return;
            }
        }
    }

    @Deprecated
    public JsonGenerator W(int i10) {
        this.f10589d = i10;
        return this;
    }

    public void X0(boolean z10) throws IOException {
        _appendValue(z10 ? h.VALUE_TRUE : h.VALUE_FALSE);
    }

    public void Y0(Object obj) throws IOException {
        _appendValue(h.VALUE_EMBEDDED_OBJECT, obj);
    }

    public final void Z0() throws IOException {
        _append(h.END_ARRAY);
        JsonWriteContext p10 = this.f10601p.e();
        if (p10 != null) {
            this.f10601p = p10;
        }
    }

    /* access modifiers changed from: protected */
    public final void _append(h hVar) {
        Segment segment;
        if (this.f10600o) {
            segment = this.f10596k.e(this.f10597l, hVar, this.f10599n, this.f10598m);
        } else {
            segment = this.f10596k.c(this.f10597l, hVar);
        }
        if (segment == null) {
            this.f10597l++;
            return;
        }
        this.f10596k = segment;
        this.f10597l = 1;
    }

    /* access modifiers changed from: protected */
    public final void _appendValue(h hVar) {
        Segment segment;
        this.f10601p.t();
        if (this.f10600o) {
            segment = this.f10596k.e(this.f10597l, hVar, this.f10599n, this.f10598m);
        } else {
            segment = this.f10596k.c(this.f10597l, hVar);
        }
        if (segment == null) {
            this.f10597l++;
            return;
        }
        this.f10596k = segment;
        this.f10597l = 1;
    }

    /* access modifiers changed from: protected */
    public void _reportUnsupportedOperation() {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    public final void a1() throws IOException {
        _append(h.END_OBJECT);
        JsonWriteContext p10 = this.f10601p.e();
        if (p10 != null) {
            this.f10601p = p10;
        }
    }

    public boolean b() {
        return true;
    }

    public void c1(k kVar) throws IOException {
        this.f10601p.s(kVar.getValue());
        _append(h.FIELD_NAME, kVar);
    }

    public void close() throws IOException {
        this.f10590e = true;
    }

    public boolean d() {
        return this.f10592g;
    }

    public final void d1(String str) throws IOException {
        this.f10601p.s(str);
        _append(h.FIELD_NAME, str);
    }

    public void e1() throws IOException {
        _appendValue(h.VALUE_NULL);
    }

    public void f1(double d10) throws IOException {
        _appendValue(h.VALUE_NUMBER_FLOAT, Double.valueOf(d10));
    }

    public void flush() throws IOException {
    }

    public boolean g() {
        return this.f10591f;
    }

    public void g1(float f10) throws IOException {
        _appendValue(h.VALUE_NUMBER_FLOAT, Float.valueOf(f10));
    }

    public int h0(Base64Variant base64Variant, InputStream inputStream, int i10) {
        throw new UnsupportedOperationException();
    }

    public void h1(int i10) throws IOException {
        _appendValue(h.VALUE_NUMBER_INT, Integer.valueOf(i10));
    }

    public void i1(long j10) throws IOException {
        _appendValue(h.VALUE_NUMBER_INT, Long.valueOf(j10));
    }

    public void j1(String str) throws IOException {
        _appendValue(h.VALUE_NUMBER_FLOAT, str);
    }

    public void k1(BigDecimal bigDecimal) throws IOException {
        if (bigDecimal == null) {
            e1();
        } else {
            _appendValue(h.VALUE_NUMBER_FLOAT, bigDecimal);
        }
    }

    public void l1(BigInteger bigInteger) throws IOException {
        if (bigInteger == null) {
            e1();
        } else {
            _appendValue(h.VALUE_NUMBER_INT, bigInteger);
        }
    }

    public JsonGenerator m(JsonGenerator.b bVar) {
        this.f10589d = (~bVar.getMask()) & this.f10589d;
        return this;
    }

    public void m1(short s10) throws IOException {
        _appendValue(h.VALUE_NUMBER_INT, Short.valueOf(s10));
    }

    public void n1(Object obj) {
        this.f10599n = obj;
        this.f10600o = true;
    }

    public i p() {
        return this.f10587b;
    }

    public void q1(char c10) throws IOException {
        _reportUnsupportedOperation();
    }

    public void r1(k kVar) throws IOException {
        _reportUnsupportedOperation();
    }

    public void s1(String str) throws IOException {
        _reportUnsupportedOperation();
    }

    public void t1(char[] cArr, int i10, int i11) throws IOException {
        _reportUnsupportedOperation();
    }

    public String toString() {
        boolean z10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[TokenBuffer: ");
        JsonParser J1 = J1();
        int i10 = 0;
        if (this.f10591f || this.f10592g) {
            z10 = true;
        } else {
            z10 = false;
        }
        while (true) {
            try {
                h t12 = J1.t1();
                if (t12 == null) {
                    break;
                }
                if (z10) {
                    _appendNativeIds(sb2);
                }
                if (i10 < 100) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(t12.toString());
                    if (t12 == h.FIELD_NAME) {
                        sb2.append('(');
                        sb2.append(J1.V());
                        sb2.append(')');
                    }
                }
                i10++;
            } catch (IOException e10) {
                throw new IllegalStateException(e10);
            }
        }
        if (i10 >= 100) {
            sb2.append(" ... (truncated ");
            sb2.append(i10 - 100);
            sb2.append(" entries)");
        }
        sb2.append(']');
        return sb2.toString();
    }

    public int u() {
        return this.f10589d;
    }

    public void v1(String str) throws IOException {
        _appendValue(h.VALUE_EMBEDDED_OBJECT, new RawValue(str));
    }

    public final void w1() throws IOException {
        this.f10601p.t();
        _append(h.START_ARRAY);
        this.f10601p = this.f10601p.l();
    }

    public void writeObject(Object obj) throws IOException {
        if (obj == null) {
            e1();
        } else if (obj.getClass() == byte[].class || (obj instanceof RawValue)) {
            _appendValue(h.VALUE_EMBEDDED_OBJECT, obj);
        } else {
            i iVar = this.f10587b;
            if (iVar == null) {
                _appendValue(h.VALUE_EMBEDDED_OBJECT, obj);
            } else {
                iVar.a(this, obj);
            }
        }
    }

    public final void y1() throws IOException {
        this.f10601p.t();
        _append(h.START_OBJECT);
        this.f10601p = this.f10601p.m();
    }

    public void z0(Base64Variant base64Variant, byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        writeObject(bArr2);
    }

    public void z1(Object obj) throws IOException {
        this.f10601p.t();
        _append(h.START_OBJECT);
        JsonWriteContext m10 = this.f10601p.m();
        this.f10601p = m10;
        if (obj != null) {
            m10.i(obj);
        }
    }

    /* access modifiers changed from: protected */
    public final void _append(h hVar, Object obj) {
        Segment segment;
        if (this.f10600o) {
            segment = this.f10596k.f(this.f10597l, hVar, obj, this.f10599n, this.f10598m);
        } else {
            segment = this.f10596k.d(this.f10597l, hVar, obj);
        }
        if (segment == null) {
            this.f10597l++;
            return;
        }
        this.f10596k = segment;
        this.f10597l = 1;
    }

    /* access modifiers changed from: protected */
    public final void _appendValue(h hVar, Object obj) {
        Segment segment;
        this.f10601p.t();
        if (this.f10600o) {
            segment = this.f10596k.f(this.f10597l, hVar, obj, this.f10599n, this.f10598m);
        } else {
            segment = this.f10596k.d(this.f10597l, hVar, obj);
        }
        if (segment == null) {
            this.f10597l++;
            return;
        }
        this.f10596k = segment;
        this.f10597l = 1;
    }

    public TokenBuffer(JsonParser jsonParser) {
        this(jsonParser, (DeserializationContext) null);
    }

    public TokenBuffer(JsonParser jsonParser, DeserializationContext deserializationContext) {
        boolean z10 = false;
        this.f10600o = false;
        this.f10587b = jsonParser.E();
        this.f10588c = jsonParser.J0();
        this.f10589d = f10586q;
        this.f10601p = JsonWriteContext.n((b) null);
        Segment segment = new Segment();
        this.f10596k = segment;
        this.f10595j = segment;
        this.f10597l = 0;
        this.f10591f = jsonParser.b();
        boolean a10 = jsonParser.a();
        this.f10592g = a10;
        this.f10593h = a10 | this.f10591f;
        this.f10594i = deserializationContext != null ? deserializationContext.Z(com.fasterxml.jackson.databind.d.USE_BIG_DECIMAL_FOR_FLOATS) : z10;
    }
}

package ad;

import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

public final class n {
    public static final com.nimbusds.jose.shaded.gson.u<BigInteger> A = new h();
    public static final com.nimbusds.jose.shaded.gson.u<zc.f> B = new i();
    public static final com.nimbusds.jose.shaded.gson.v C;
    public static final com.nimbusds.jose.shaded.gson.u<StringBuilder> D;
    public static final com.nimbusds.jose.shaded.gson.v E;
    public static final com.nimbusds.jose.shaded.gson.u<StringBuffer> F;
    public static final com.nimbusds.jose.shaded.gson.v G;
    public static final com.nimbusds.jose.shaded.gson.u<URL> H;
    public static final com.nimbusds.jose.shaded.gson.v I;
    public static final com.nimbusds.jose.shaded.gson.u<URI> J;
    public static final com.nimbusds.jose.shaded.gson.v K;
    public static final com.nimbusds.jose.shaded.gson.u<InetAddress> L;
    public static final com.nimbusds.jose.shaded.gson.v M;
    public static final com.nimbusds.jose.shaded.gson.u<UUID> N;
    public static final com.nimbusds.jose.shaded.gson.v O;
    public static final com.nimbusds.jose.shaded.gson.u<Currency> P;
    public static final com.nimbusds.jose.shaded.gson.v Q;
    public static final com.nimbusds.jose.shaded.gson.u<Calendar> R;
    public static final com.nimbusds.jose.shaded.gson.v S;
    public static final com.nimbusds.jose.shaded.gson.u<Locale> T;
    public static final com.nimbusds.jose.shaded.gson.v U;
    public static final com.nimbusds.jose.shaded.gson.u<com.nimbusds.jose.shaded.gson.i> V;
    public static final com.nimbusds.jose.shaded.gson.v W;
    public static final com.nimbusds.jose.shaded.gson.v X = new u();

    /* renamed from: a  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<Class> f19119a;

    /* renamed from: b  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.v f19120b;

    /* renamed from: c  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<BitSet> f19121c;

    /* renamed from: d  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.v f19122d;

    /* renamed from: e  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<Boolean> f19123e;

    /* renamed from: f  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<Boolean> f19124f = new b0();

    /* renamed from: g  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.v f19125g;

    /* renamed from: h  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<Number> f19126h;

    /* renamed from: i  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.v f19127i;

    /* renamed from: j  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<Number> f19128j;

    /* renamed from: k  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.v f19129k;

    /* renamed from: l  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<Number> f19130l;

    /* renamed from: m  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.v f19131m;

    /* renamed from: n  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<AtomicInteger> f19132n;

    /* renamed from: o  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.v f19133o;

    /* renamed from: p  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<AtomicBoolean> f19134p;

    /* renamed from: q  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.v f19135q;

    /* renamed from: r  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<AtomicIntegerArray> f19136r;

    /* renamed from: s  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.v f19137s;

    /* renamed from: t  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<Number> f19138t = new b();

    /* renamed from: u  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<Number> f19139u = new c();

    /* renamed from: v  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<Number> f19140v = new d();

    /* renamed from: w  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<Character> f19141w;

    /* renamed from: x  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.v f19142x;

    /* renamed from: y  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<String> f19143y;

    /* renamed from: z  reason: collision with root package name */
    public static final com.nimbusds.jose.shaded.gson.u<BigDecimal> f19144z = new g();

    class a extends com.nimbusds.jose.shaded.gson.u<AtomicIntegerArray> {
        a() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            bVar.d();
            int length = atomicIntegerArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                bVar.J0((long) atomicIntegerArray.get(i10));
            }
            bVar.p();
        }
    }

    class a0 extends com.nimbusds.jose.shaded.gson.u<Boolean> {
        a0() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Boolean bool) throws IOException {
            bVar.T0(bool);
        }
    }

    class b extends com.nimbusds.jose.shaded.gson.u<Number> {
        b() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.X();
            } else {
                bVar.J0(number.longValue());
            }
        }
    }

    class b0 extends com.nimbusds.jose.shaded.gson.u<Boolean> {
        b0() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Boolean bool) throws IOException {
            bVar.Y0(bool == null ? "null" : bool.toString());
        }
    }

    class c extends com.nimbusds.jose.shaded.gson.u<Number> {
        c() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.X();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            bVar.X0(number);
        }
    }

    class c0 extends com.nimbusds.jose.shaded.gson.u<Number> {
        c0() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.X();
            } else {
                bVar.J0((long) number.byteValue());
            }
        }
    }

    class d extends com.nimbusds.jose.shaded.gson.u<Number> {
        d() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.X();
            } else {
                bVar.z0(number.doubleValue());
            }
        }
    }

    class d0 extends com.nimbusds.jose.shaded.gson.u<Number> {
        d0() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.X();
            } else {
                bVar.J0((long) number.shortValue());
            }
        }
    }

    class e extends com.nimbusds.jose.shaded.gson.u<Character> {
        e() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Character ch2) throws IOException {
            bVar.Y0(ch2 == null ? null : String.valueOf(ch2));
        }
    }

    class e0 extends com.nimbusds.jose.shaded.gson.u<Number> {
        e0() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.X();
            } else {
                bVar.J0((long) number.intValue());
            }
        }
    }

    class f extends com.nimbusds.jose.shaded.gson.u<String> {
        f() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, String str) throws IOException {
            bVar.Y0(str);
        }
    }

    class f0 extends com.nimbusds.jose.shaded.gson.u<AtomicInteger> {
        f0() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, AtomicInteger atomicInteger) throws IOException {
            bVar.J0((long) atomicInteger.get());
        }
    }

    class g extends com.nimbusds.jose.shaded.gson.u<BigDecimal> {
        g() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, BigDecimal bigDecimal) throws IOException {
            bVar.X0(bigDecimal);
        }
    }

    class g0 extends com.nimbusds.jose.shaded.gson.u<AtomicBoolean> {
        g0() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, AtomicBoolean atomicBoolean) throws IOException {
            bVar.Z0(atomicBoolean.get());
        }
    }

    class h extends com.nimbusds.jose.shaded.gson.u<BigInteger> {
        h() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, BigInteger bigInteger) throws IOException {
            bVar.X0(bigInteger);
        }
    }

    private static final class h0<T extends Enum<T>> extends com.nimbusds.jose.shaded.gson.u<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, T> f19145a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, T> f19146b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        private final Map<T, String> f19147c = new HashMap();

        class a implements PrivilegedAction<Field[]> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Class f19148a;

            a(Class cls) {
                this.f19148a = cls;
            }

            /* renamed from: a */
            public Field[] run() {
                Field[] declaredFields = this.f19148a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public h0(Class<T> cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum enumR = (Enum) field.get((Object) null);
                    String name = enumR.name();
                    String str = enumR.toString();
                    yc.c cVar = (yc.c) field.getAnnotation(yc.c.class);
                    if (cVar != null) {
                        name = cVar.value();
                        for (String put : cVar.alternate()) {
                            this.f19145a.put(put, enumR);
                        }
                    }
                    this.f19145a.put(name, enumR);
                    this.f19146b.put(str, enumR);
                    this.f19147c.put(enumR, name);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        /* renamed from: d */
        public void c(ed.b bVar, T t10) throws IOException {
            bVar.Y0(t10 == null ? null : this.f19147c.get(t10));
        }
    }

    class i extends com.nimbusds.jose.shaded.gson.u<zc.f> {
        i() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, zc.f fVar) throws IOException {
            bVar.X0(fVar);
        }
    }

    class j extends com.nimbusds.jose.shaded.gson.u<StringBuilder> {
        j() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, StringBuilder sb2) throws IOException {
            bVar.Y0(sb2 == null ? null : sb2.toString());
        }
    }

    class k extends com.nimbusds.jose.shaded.gson.u<Class> {
        k() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    class l extends com.nimbusds.jose.shaded.gson.u<StringBuffer> {
        l() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, StringBuffer stringBuffer) throws IOException {
            bVar.Y0(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    class m extends com.nimbusds.jose.shaded.gson.u<URL> {
        m() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, URL url) throws IOException {
            bVar.Y0(url == null ? null : url.toExternalForm());
        }
    }

    /* renamed from: ad.n$n  reason: collision with other inner class name */
    class C0274n extends com.nimbusds.jose.shaded.gson.u<URI> {
        C0274n() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, URI uri) throws IOException {
            bVar.Y0(uri == null ? null : uri.toASCIIString());
        }
    }

    class o extends com.nimbusds.jose.shaded.gson.u<InetAddress> {
        o() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, InetAddress inetAddress) throws IOException {
            bVar.Y0(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    class p extends com.nimbusds.jose.shaded.gson.u<UUID> {
        p() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, UUID uuid) throws IOException {
            bVar.Y0(uuid == null ? null : uuid.toString());
        }
    }

    class q extends com.nimbusds.jose.shaded.gson.u<Currency> {
        q() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Currency currency) throws IOException {
            bVar.Y0(currency.getCurrencyCode());
        }
    }

    class r extends com.nimbusds.jose.shaded.gson.u<Calendar> {
        r() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                bVar.X();
                return;
            }
            bVar.g();
            bVar.V("year");
            bVar.J0((long) calendar.get(1));
            bVar.V("month");
            bVar.J0((long) calendar.get(2));
            bVar.V("dayOfMonth");
            bVar.J0((long) calendar.get(5));
            bVar.V("hourOfDay");
            bVar.J0((long) calendar.get(11));
            bVar.V("minute");
            bVar.J0((long) calendar.get(12));
            bVar.V("second");
            bVar.J0((long) calendar.get(13));
            bVar.u();
        }
    }

    class s extends com.nimbusds.jose.shaded.gson.u<Locale> {
        s() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Locale locale) throws IOException {
            bVar.Y0(locale == null ? null : locale.toString());
        }
    }

    class t extends com.nimbusds.jose.shaded.gson.u<com.nimbusds.jose.shaded.gson.i> {
        t() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, com.nimbusds.jose.shaded.gson.i iVar) throws IOException {
            if (iVar == null || iVar.f()) {
                bVar.X();
            } else if (iVar.h()) {
                com.nimbusds.jose.shaded.gson.n d10 = iVar.d();
                if (d10.o()) {
                    bVar.X0(d10.j());
                } else if (d10.l()) {
                    bVar.Z0(d10.i());
                } else {
                    bVar.Y0(d10.k());
                }
            } else if (iVar.e()) {
                bVar.d();
                Iterator<com.nimbusds.jose.shaded.gson.i> it = iVar.b().iterator();
                while (it.hasNext()) {
                    c(bVar, it.next());
                }
                bVar.p();
            } else if (iVar.g()) {
                bVar.g();
                for (Map.Entry next : iVar.c().entrySet()) {
                    bVar.V((String) next.getKey());
                    c(bVar, (com.nimbusds.jose.shaded.gson.i) next.getValue());
                }
                bVar.u();
            } else {
                throw new IllegalArgumentException("Couldn't write " + iVar.getClass());
            }
        }
    }

    class u implements com.nimbusds.jose.shaded.gson.v {
        u() {
        }

        /* JADX WARNING: type inference failed for: r3v0, types: [dd.a, dd.a<T>] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public <T> com.nimbusds.jose.shaded.gson.u<T> a(com.nimbusds.jose.shaded.gson.e r2, dd.a<T> r3) {
            /*
                r1 = this;
                java.lang.Class<java.lang.Enum> r2 = java.lang.Enum.class
                java.lang.Class r3 = r3.c()
                boolean r0 = r2.isAssignableFrom(r3)
                if (r0 == 0) goto L_0x001f
                if (r3 != r2) goto L_0x000f
                goto L_0x001f
            L_0x000f:
                boolean r2 = r3.isEnum()
                if (r2 != 0) goto L_0x0019
                java.lang.Class r3 = r3.getSuperclass()
            L_0x0019:
                ad.n$h0 r2 = new ad.n$h0
                r2.<init>(r3)
                return r2
            L_0x001f:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: ad.n.u.a(com.nimbusds.jose.shaded.gson.e, dd.a):com.nimbusds.jose.shaded.gson.u");
        }
    }

    class v extends com.nimbusds.jose.shaded.gson.u<BitSet> {
        v() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, BitSet bitSet) throws IOException {
            bVar.d();
            int length = bitSet.length();
            for (int i10 = 0; i10 < length; i10++) {
                bVar.J0(bitSet.get(i10) ? 1 : 0);
            }
            bVar.p();
        }
    }

    class w implements com.nimbusds.jose.shaded.gson.v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f19150a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.nimbusds.jose.shaded.gson.u f19151b;

        w(Class cls, com.nimbusds.jose.shaded.gson.u uVar) {
            this.f19150a = cls;
            this.f19151b = uVar;
        }

        public <T> com.nimbusds.jose.shaded.gson.u<T> a(com.nimbusds.jose.shaded.gson.e eVar, dd.a<T> aVar) {
            if (aVar.c() == this.f19150a) {
                return this.f19151b;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f19150a.getName() + ",adapter=" + this.f19151b + "]";
        }
    }

    class x implements com.nimbusds.jose.shaded.gson.v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f19152a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Class f19153b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.nimbusds.jose.shaded.gson.u f19154c;

        x(Class cls, Class cls2, com.nimbusds.jose.shaded.gson.u uVar) {
            this.f19152a = cls;
            this.f19153b = cls2;
            this.f19154c = uVar;
        }

        public <T> com.nimbusds.jose.shaded.gson.u<T> a(com.nimbusds.jose.shaded.gson.e eVar, dd.a<T> aVar) {
            Class<? super T> c10 = aVar.c();
            if (c10 == this.f19152a || c10 == this.f19153b) {
                return this.f19154c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f19153b.getName() + "+" + this.f19152a.getName() + ",adapter=" + this.f19154c + "]";
        }
    }

    class y implements com.nimbusds.jose.shaded.gson.v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f19155a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Class f19156b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.nimbusds.jose.shaded.gson.u f19157c;

        y(Class cls, Class cls2, com.nimbusds.jose.shaded.gson.u uVar) {
            this.f19155a = cls;
            this.f19156b = cls2;
            this.f19157c = uVar;
        }

        public <T> com.nimbusds.jose.shaded.gson.u<T> a(com.nimbusds.jose.shaded.gson.e eVar, dd.a<T> aVar) {
            Class<? super T> c10 = aVar.c();
            if (c10 == this.f19155a || c10 == this.f19156b) {
                return this.f19157c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f19155a.getName() + "+" + this.f19156b.getName() + ",adapter=" + this.f19157c + "]";
        }
    }

    class z implements com.nimbusds.jose.shaded.gson.v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f19158a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.nimbusds.jose.shaded.gson.u f19159b;

        class a extends com.nimbusds.jose.shaded.gson.u<T1> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Class f19160a;

            a(Class cls) {
                this.f19160a = cls;
            }

            public void c(ed.b bVar, T1 t12) throws IOException {
                z.this.f19159b.c(bVar, t12);
            }
        }

        z(Class cls, com.nimbusds.jose.shaded.gson.u uVar) {
            this.f19158a = cls;
            this.f19159b = uVar;
        }

        public <T2> com.nimbusds.jose.shaded.gson.u<T2> a(com.nimbusds.jose.shaded.gson.e eVar, dd.a<T2> aVar) {
            Class<? super T2> c10 = aVar.c();
            if (!this.f19158a.isAssignableFrom(c10)) {
                return null;
            }
            return new a(c10);
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f19158a.getName() + ",adapter=" + this.f19159b + "]";
        }
    }

    static {
        com.nimbusds.jose.shaded.gson.u<Class> a10 = new k().a();
        f19119a = a10;
        f19120b = a(Class.class, a10);
        com.nimbusds.jose.shaded.gson.u<BitSet> a11 = new v().a();
        f19121c = a11;
        f19122d = a(BitSet.class, a11);
        a0 a0Var = new a0();
        f19123e = a0Var;
        f19125g = b(Boolean.TYPE, Boolean.class, a0Var);
        c0 c0Var = new c0();
        f19126h = c0Var;
        f19127i = b(Byte.TYPE, Byte.class, c0Var);
        d0 d0Var = new d0();
        f19128j = d0Var;
        f19129k = b(Short.TYPE, Short.class, d0Var);
        e0 e0Var = new e0();
        f19130l = e0Var;
        f19131m = b(Integer.TYPE, Integer.class, e0Var);
        com.nimbusds.jose.shaded.gson.u<AtomicInteger> a12 = new f0().a();
        f19132n = a12;
        f19133o = a(AtomicInteger.class, a12);
        com.nimbusds.jose.shaded.gson.u<AtomicBoolean> a13 = new g0().a();
        f19134p = a13;
        f19135q = a(AtomicBoolean.class, a13);
        com.nimbusds.jose.shaded.gson.u<AtomicIntegerArray> a14 = new a().a();
        f19136r = a14;
        f19137s = a(AtomicIntegerArray.class, a14);
        e eVar = new e();
        f19141w = eVar;
        f19142x = b(Character.TYPE, Character.class, eVar);
        f fVar = new f();
        f19143y = fVar;
        C = a(String.class, fVar);
        j jVar = new j();
        D = jVar;
        E = a(StringBuilder.class, jVar);
        l lVar = new l();
        F = lVar;
        G = a(StringBuffer.class, lVar);
        m mVar = new m();
        H = mVar;
        I = a(URL.class, mVar);
        C0274n nVar = new C0274n();
        J = nVar;
        K = a(URI.class, nVar);
        o oVar = new o();
        L = oVar;
        M = d(InetAddress.class, oVar);
        p pVar = new p();
        N = pVar;
        O = a(UUID.class, pVar);
        com.nimbusds.jose.shaded.gson.u<Currency> a15 = new q().a();
        P = a15;
        Q = a(Currency.class, a15);
        r rVar = new r();
        R = rVar;
        S = c(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        T = sVar;
        U = a(Locale.class, sVar);
        t tVar = new t();
        V = tVar;
        W = d(com.nimbusds.jose.shaded.gson.i.class, tVar);
    }

    public static <TT> com.nimbusds.jose.shaded.gson.v a(Class<TT> cls, com.nimbusds.jose.shaded.gson.u<TT> uVar) {
        return new w(cls, uVar);
    }

    public static <TT> com.nimbusds.jose.shaded.gson.v b(Class<TT> cls, Class<TT> cls2, com.nimbusds.jose.shaded.gson.u<? super TT> uVar) {
        return new x(cls, cls2, uVar);
    }

    public static <TT> com.nimbusds.jose.shaded.gson.v c(Class<TT> cls, Class<? extends TT> cls2, com.nimbusds.jose.shaded.gson.u<? super TT> uVar) {
        return new y(cls, cls2, uVar);
    }

    public static <T1> com.nimbusds.jose.shaded.gson.v d(Class<T1> cls, com.nimbusds.jose.shaded.gson.u<T1> uVar) {
        return new z(cls, uVar);
    }
}

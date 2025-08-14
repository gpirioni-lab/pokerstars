package kotlin.reflect.jvm.internal;

import an.f;
import gm.u;
import im.i;
import im.n;
import im.s;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import km.h;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.t;
import pl.x0;
import rm.j;
import rm.q;
import sk.r;
import sk.y;
import tl.b;
import tl.k;
import tl.l;
import ul.d;
import ul.e;
import ul.p;
import ym.c0;
import ym.m;
import ym.v;

public final class g0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final c f42620a = new c("kotlin.jvm.JvmStatic");

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f42621a;

        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|19) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                ml.i[] r0 = ml.i.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ml.i r1 = ml.i.BOOLEAN     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                ml.i r1 = ml.i.CHAR     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                ml.i r1 = ml.i.BYTE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                ml.i r1 = ml.i.SHORT     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                ml.i r1 = ml.i.INT     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                ml.i r1 = ml.i.FLOAT     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                ml.i r1 = ml.i.LONG     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                ml.i r1 = ml.i.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                f42621a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.g0.a.<clinit>():void");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [boolean[], char[], byte[], short[]], vars: [r7v9 ?, r7v1 ?, r7v10 ?, r7v11 ?, r7v12 ?, r7v13 ?, r7v14 ?, r7v15 ?, r7v16 ?, r7v17 ?, r7v18 ?, r7v19 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:51)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    private static final java.lang.Object a(rm.b r6, java.lang.ClassLoader r7) {
        /*
            boolean r0 = r6 instanceof rm.w
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r0 = r6
            rm.w r0 = (rm.w) r0
            goto L_0x000a
        L_0x0009:
            r0 = r1
        L_0x000a:
            if (r0 == 0) goto L_0x0205
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = r0.c()
            if (r0 != 0) goto L_0x0014
            goto L_0x0205
        L_0x0014:
            java.lang.Object r2 = r6.b()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.s.u(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L_0x0029:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x003d
            java.lang.Object r4 = r2.next()
            rm.g r4 = (rm.g) r4
            java.lang.Object r4 = r(r4, r7)
            r3.add(r4)
            goto L_0x0029
        L_0x003d:
            ml.i r2 = ml.h.N(r0)
            if (r2 != 0) goto L_0x0045
            r2 = -1
            goto L_0x004d
        L_0x0045:
            int[] r4 = kotlin.reflect.jvm.internal.g0.a.f42621a
            int r2 = r2.ordinal()
            r2 = r4[r2]
        L_0x004d:
            r4 = 0
            switch(r2) {
                case -1: goto L_0x013f;
                case 0: goto L_0x0051;
                case 1: goto L_0x0122;
                case 2: goto L_0x0105;
                case 3: goto L_0x00e8;
                case 4: goto L_0x00cb;
                case 5: goto L_0x00ae;
                case 6: goto L_0x0091;
                case 7: goto L_0x0074;
                case 8: goto L_0x0057;
                default: goto L_0x0051;
            }
        L_0x0051:
            sk.r r6 = new sk.r
            r6.<init>()
            throw r6
        L_0x0057:
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            double[] r7 = new double[r6]
        L_0x0063:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x0063
        L_0x0074:
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            long[] r7 = new long[r6]
        L_0x0080:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x0080
        L_0x0091:
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            float[] r7 = new float[r6]
        L_0x009d:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x009d
        L_0x00ae:
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            int[] r7 = new int[r6]
        L_0x00ba:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x00ba
        L_0x00cb:
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            short[] r7 = new short[r6]
        L_0x00d7:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            java.lang.Short r0 = (java.lang.Short) r0
            short r0 = r0.shortValue()
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x00d7
        L_0x00e8:
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            byte[] r7 = new byte[r6]
        L_0x00f4:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            java.lang.Byte r0 = (java.lang.Byte) r0
            byte r0 = r0.byteValue()
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x00f4
        L_0x0105:
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            char[] r7 = new char[r6]
        L_0x0111:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            java.lang.Character r0 = (java.lang.Character) r0
            char r0 = r0.charValue()
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x0111
        L_0x0122:
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            boolean[] r7 = new boolean[r6]
        L_0x012e:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x012e
        L_0x013f:
            boolean r2 = ml.h.c0(r0)
            if (r2 == 0) goto L_0x01ea
            java.util.List r0 = r0.I0()
            java.lang.Object r0 = kotlin.collections.z.H0(r0)
            kotlin.reflect.jvm.internal.impl.types.j1 r0 = (kotlin.reflect.jvm.internal.impl.types.j1) r0
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = r0.getType()
            kotlin.reflect.jvm.internal.impl.types.f1 r2 = r0.K0()
            pl.h r2 = r2.n()
            boolean r5 = r2 instanceof pl.e
            if (r5 == 0) goto L_0x0162
            pl.e r2 = (pl.e) r2
            goto L_0x0163
        L_0x0162:
            r2 = r1
        L_0x0163:
            if (r2 == 0) goto L_0x01cf
            boolean r0 = ml.h.v0(r0)
            if (r0 == 0) goto L_0x0182
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            java.lang.String[] r7 = new java.lang.String[r6]
        L_0x0177:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x0177
        L_0x0182:
            boolean r0 = ml.h.l0(r2)
            if (r0 == 0) goto L_0x019f
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            java.lang.Class[] r7 = new java.lang.Class[r6]
        L_0x0194:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x0194
        L_0x019f:
            nm.b r0 = tm.c.k(r2)
            if (r0 == 0) goto L_0x01ce
            r2 = 4
            java.lang.Class r7 = n(r7, r0, r4, r2, r1)
            if (r7 != 0) goto L_0x01ad
            goto L_0x01ce
        L_0x01ad:
            java.lang.Object r6 = r6.b()
            java.util.List r6 = (java.util.List) r6
            int r6 = r6.size()
            java.lang.Object r6 = java.lang.reflect.Array.newInstance(r7, r6)
            r7 = r6
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            int r6 = r3.size()
        L_0x01c2:
            if (r4 >= r6) goto L_0x01cd
            java.lang.Object r0 = r3.get(r4)
            r7[r4] = r0
            int r4 = r4 + 1
            goto L_0x01c2
        L_0x01cd:
            return r7
        L_0x01ce:
            return r1
        L_0x01cf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r1 = "Not a class type: "
            r7.append(r1)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L_0x01ea:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Not an array type: "
            r6.append(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L_0x0205:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.g0.a(rm.b, java.lang.ClassLoader):java.lang.Object");
    }

    public static final KCallableImpl<?> b(Object obj) {
        KCallableImpl<?> kCallableImpl = obj instanceof KCallableImpl ? (KCallableImpl) obj : null;
        if (kCallableImpl != null) {
            return kCallableImpl;
        }
        p c10 = c(obj);
        return c10 != null ? c10 : d(obj);
    }

    public static final p c(Object obj) {
        p pVar = obj instanceof p ? (p) obj : null;
        if (pVar != null) {
            return pVar;
        }
        o oVar = obj instanceof o ? (o) obj : null;
        Object compute = oVar != null ? oVar.compute() : null;
        if (compute instanceof p) {
            return (p) compute;
        }
        return null;
    }

    public static final KPropertyImpl<?> d(Object obj) {
        KPropertyImpl<?> kPropertyImpl = obj instanceof KPropertyImpl ? (KPropertyImpl) obj : null;
        if (kPropertyImpl != null) {
            return kPropertyImpl;
        }
        h0 h0Var = obj instanceof h0 ? (h0) obj : null;
        Object compute = h0Var != null ? h0Var.compute() : null;
        if (compute instanceof KPropertyImpl) {
            return (KPropertyImpl) compute;
        }
        return null;
    }

    @NotNull
    public static final List<Annotation> e(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.a aVar) {
        e eVar;
        g<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> annotations = aVar.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (kotlin.reflect.jvm.internal.impl.descriptors.annotations.c cVar : annotations) {
            a1 source = cVar.getSource();
            Annotation annotation = null;
            if (source instanceof b) {
                annotation = ((b) source).d();
            } else if (source instanceof l.a) {
                p d10 = ((l.a) source).c();
                if (d10 instanceof e) {
                    eVar = (e) d10;
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    annotation = eVar.O();
                }
            } else {
                annotation = o(cVar);
            }
            if (annotation != null) {
                arrayList.add(annotation);
            }
        }
        return s(arrayList);
    }

    @NotNull
    public static final Class<?> f(@NotNull Class<?> cls) {
        return Array.newInstance(cls, 0).getClass();
    }

    public static final Object g(@NotNull Type type) {
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            return null;
        }
        if (Intrinsics.a(type, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (Intrinsics.a(type, Character.TYPE)) {
            return 0;
        }
        if (Intrinsics.a(type, Byte.TYPE)) {
            return (byte) 0;
        }
        if (Intrinsics.a(type, Short.TYPE)) {
            return (short) 0;
        }
        if (Intrinsics.a(type, Integer.TYPE)) {
            return 0;
        }
        if (Intrinsics.a(type, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (Intrinsics.a(type, Long.TYPE)) {
            return 0L;
        }
        if (Intrinsics.a(type, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (Intrinsics.a(type, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    @NotNull
    public static final <M extends q, D extends pl.a> D h(@NotNull Class<?> cls, @NotNull M m10, @NotNull km.c cVar, @NotNull km.g gVar, @NotNull km.a aVar, @NotNull Function2<? super v, ? super M, ? extends D> function2) {
        List<s> h02;
        M m11 = m10;
        k a10 = y.a(cls);
        if (m11 instanceof i) {
            h02 = ((i) m11).g0();
        } else if (m11 instanceof n) {
            h02 = ((n) m11).h0();
        } else {
            throw new IllegalStateException(("Unsupported message: " + m10).toString());
        }
        List<s> list = h02;
        return (pl.a) function2.invoke(new v(new m(a10.a(), cVar, a10.b(), gVar, h.f42518b.b(), aVar, (f) null, (c0) null, list)), m10);
    }

    public static final x0 i(@NotNull pl.a aVar) {
        if (aVar.I() != null) {
            return ((pl.e) aVar.b()).G0();
        }
        return null;
    }

    @NotNull
    public static final c j() {
        return f42620a;
    }

    public static final boolean k(@NotNull kotlin.reflect.p pVar) {
        kotlin.reflect.jvm.internal.impl.types.g0 m10;
        u uVar = pVar instanceof u ? (u) pVar : null;
        return (uVar == null || (m10 = uVar.m()) == null || !pm.g.c(m10)) ? false : true;
    }

    private static final Class<?> l(ClassLoader classLoader, String str, String str2, int i10) {
        if (Intrinsics.a(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        if (i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (str.length() > 0) {
            z10 = true;
        }
        if (z10) {
            sb2.append(str + '.');
        }
        sb2.append(r.K(str2, '.', '$', false, 4, (Object) null));
        if (i10 > 0) {
            sb2.append(";");
        }
        return tl.e.a(classLoader, sb2.toString());
    }

    private static final Class<?> m(ClassLoader classLoader, nm.b bVar, int i10) {
        nm.b n10 = ol.c.f44290a.n(bVar.b().j());
        if (n10 != null) {
            bVar = n10;
        }
        return l(classLoader, bVar.h().b(), bVar.i().b(), i10);
    }

    static /* synthetic */ Class n(ClassLoader classLoader, nm.b bVar, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m(classLoader, bVar, i10);
    }

    private static final Annotation o(kotlin.reflect.jvm.internal.impl.descriptors.annotations.c cVar) {
        Class<?> cls;
        Pair pair;
        pl.e i10 = tm.c.i(cVar);
        if (i10 != null) {
            cls = p(i10);
        } else {
            cls = null;
        }
        if (!(cls instanceof Class)) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        Set<Map.Entry<nm.f, rm.g<?>>> entrySet = cVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : entrySet) {
            nm.f fVar = (nm.f) entry.getKey();
            Object r10 = r((rm.g) entry.getValue(), cls.getClassLoader());
            if (r10 != null) {
                pair = y.a(fVar.c(), r10);
            } else {
                pair = null;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return (Annotation) kl.c.e(cls, n0.t(arrayList), (List) null, 4, (Object) null);
    }

    public static final Class<?> p(@NotNull pl.e eVar) {
        a1 source = eVar.getSource();
        if (source instanceof u) {
            return ((tl.f) ((u) source).d()).d();
        }
        if (source instanceof l.a) {
            return ((ul.l) ((l.a) source).c()).getElement();
        }
        nm.b k10 = tm.c.k(eVar);
        if (k10 == null) {
            return null;
        }
        return m(d.e(eVar.getClass()), k10, 0);
    }

    public static final kotlin.reflect.s q(@NotNull pl.u uVar) {
        boolean z10;
        if (Intrinsics.a(uVar, t.f45538e)) {
            return kotlin.reflect.s.PUBLIC;
        }
        if (Intrinsics.a(uVar, t.f45536c)) {
            return kotlin.reflect.s.PROTECTED;
        }
        if (Intrinsics.a(uVar, t.f45537d)) {
            return kotlin.reflect.s.INTERNAL;
        }
        if (Intrinsics.a(uVar, t.f45534a)) {
            z10 = true;
        } else {
            z10 = Intrinsics.a(uVar, t.f45535b);
        }
        if (z10) {
            return kotlin.reflect.s.PRIVATE;
        }
        return null;
    }

    private static final Object r(rm.g<?> gVar, ClassLoader classLoader) {
        boolean z10;
        pl.e eVar;
        if (gVar instanceof rm.a) {
            return o((kotlin.reflect.jvm.internal.impl.descriptors.annotations.c) ((rm.a) gVar).b());
        }
        if (gVar instanceof rm.b) {
            return a((rm.b) gVar, classLoader);
        }
        if (gVar instanceof j) {
            Pair pair = (Pair) ((j) gVar).b();
            nm.f fVar = (nm.f) pair.b();
            Class n10 = n(classLoader, (nm.b) pair.a(), 0, 4, (Object) null);
            if (n10 != null) {
                return f0.a(n10, fVar.c());
            }
            return null;
        } else if (gVar instanceof rm.q) {
            q.b bVar = (q.b) ((rm.q) gVar).b();
            if (bVar instanceof q.b.C0859b) {
                q.b.C0859b bVar2 = (q.b.C0859b) bVar;
                return m(classLoader, bVar2.b(), bVar2.a());
            } else if (bVar instanceof q.b.a) {
                pl.h n11 = ((q.b.a) bVar).a().K0().n();
                if (n11 instanceof pl.e) {
                    eVar = (pl.e) n11;
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    return p(eVar);
                }
                return null;
            } else {
                throw new r();
            }
        } else {
            if (gVar instanceof rm.k) {
                z10 = true;
            } else {
                z10 = gVar instanceof rm.s;
            }
            if (z10) {
                return null;
            }
            return gVar.b();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final java.util.List<java.lang.annotation.Annotation> s(java.util.List<? extends java.lang.annotation.Annotation> r7) {
        /*
            boolean r0 = r7 instanceof java.util.Collection
            java.lang.String r1 = "Container"
            r2 = 0
            if (r0 == 0) goto L_0x000f
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L_0x000f
        L_0x000d:
            r0 = 0
            goto L_0x0032
        L_0x000f:
            java.util.Iterator r0 = r7.iterator()
        L_0x0013:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x000d
            java.lang.Object r3 = r0.next()
            java.lang.annotation.Annotation r3 = (java.lang.annotation.Annotation) r3
            kotlin.reflect.d r3 = bl.a.a(r3)
            java.lang.Class r3 = bl.a.b(r3)
            java.lang.String r3 = r3.getSimpleName()
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r1)
            if (r3 == 0) goto L_0x0013
            r0 = 1
        L_0x0032:
            if (r0 == 0) goto L_0x0081
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x003d:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L_0x0080
            java.lang.Object r3 = r7.next()
            java.lang.annotation.Annotation r3 = (java.lang.annotation.Annotation) r3
            kotlin.reflect.d r4 = bl.a.a(r3)
            java.lang.Class r4 = bl.a.b(r4)
            java.lang.String r5 = r4.getSimpleName()
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r1)
            if (r5 == 0) goto L_0x0078
            java.lang.Class<kotlin.jvm.internal.p0> r5 = kotlin.jvm.internal.p0.class
            java.lang.annotation.Annotation r5 = r4.getAnnotation(r5)
            if (r5 == 0) goto L_0x0078
            java.lang.Class[] r5 = new java.lang.Class[r2]
            java.lang.String r6 = "value"
            java.lang.reflect.Method r4 = r4.getDeclaredMethod(r6, r5)
            java.lang.Object[] r5 = new java.lang.Object[r2]
            java.lang.Object r3 = r4.invoke(r3, r5)
            java.lang.annotation.Annotation[] r3 = (java.lang.annotation.Annotation[]) r3
            java.util.List r3 = kotlin.collections.l.d(r3)
            goto L_0x007c
        L_0x0078:
            java.util.List r3 = kotlin.collections.q.e(r3)
        L_0x007c:
            boolean unused = kotlin.collections.w.z(r0, r3)
            goto L_0x003d
        L_0x0080:
            r7 = r0
        L_0x0081:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.g0.s(java.util.List):java.util.List");
    }
}

package ad;

import com.nimbusds.jose.shaded.gson.r;
import com.nimbusds.jose.shaded.gson.u;
import com.nimbusds.jose.shaded.gson.v;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zc.h;
import zc.k;

public final class j implements v {

    /* renamed from: a  reason: collision with root package name */
    private final zc.c f19082a;

    /* renamed from: b  reason: collision with root package name */
    private final com.nimbusds.jose.shaded.gson.d f19083b;

    /* renamed from: c  reason: collision with root package name */
    private final zc.d f19084c;

    /* renamed from: d  reason: collision with root package name */
    private final e f19085d;

    /* renamed from: e  reason: collision with root package name */
    private final List<r> f19086e;

    class a extends c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f19087e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Method f19088f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Field f19089g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ boolean f19090h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ u f19091i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ com.nimbusds.jose.shaded.gson.e f19092j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ dd.a f19093k;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f19094l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f19095m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, String str2, boolean z10, boolean z11, boolean z12, Method method, Field field, boolean z13, u uVar, com.nimbusds.jose.shaded.gson.e eVar, dd.a aVar, boolean z14, boolean z15) {
            super(str, str2, z10, z11);
            this.f19087e = z12;
            this.f19088f = method;
            this.f19089g = field;
            this.f19090h = z13;
            this.f19091i = uVar;
            this.f19092j = eVar;
            this.f19093k = aVar;
            this.f19094l = z14;
            this.f19095m = z15;
        }

        /* access modifiers changed from: package-private */
        public void a(ed.b bVar, Object obj) throws IOException, IllegalAccessException {
            Object obj2;
            u uVar;
            if (this.f19100c) {
                if (this.f19087e) {
                    Method method = this.f19088f;
                    if (method == null) {
                        j.c(obj, this.f19089g);
                    } else {
                        j.c(obj, method);
                    }
                }
                Method method2 = this.f19088f;
                if (method2 != null) {
                    try {
                        obj2 = method2.invoke(obj, new Object[0]);
                    } catch (InvocationTargetException e10) {
                        String f10 = bd.a.f(this.f19088f, false);
                        throw new com.nimbusds.jose.shaded.gson.j("Accessor " + f10 + " threw exception", e10.getCause());
                    }
                } else {
                    obj2 = this.f19089g.get(obj);
                }
                if (obj2 != obj) {
                    bVar.V(this.f19098a);
                    if (this.f19090h) {
                        uVar = this.f19091i;
                    } else {
                        uVar = new m(this.f19092j, this.f19091i, this.f19093k.d());
                    }
                    uVar.c(bVar, obj2);
                }
            }
        }
    }

    public static abstract class b<T, A> extends u<T> {

        /* renamed from: a  reason: collision with root package name */
        final Map<String, c> f19097a;

        b(Map<String, c> map) {
            this.f19097a = map;
        }

        public void c(ed.b bVar, T t10) throws IOException {
            if (t10 == null) {
                bVar.X();
                return;
            }
            bVar.g();
            try {
                for (c a10 : this.f19097a.values()) {
                    a10.a(bVar, t10);
                }
                bVar.u();
            } catch (IllegalAccessException e10) {
                throw bd.a.e(e10);
            }
        }
    }

    static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final String f19098a;

        /* renamed from: b  reason: collision with root package name */
        final String f19099b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f19100c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f19101d;

        protected c(String str, String str2, boolean z10, boolean z11) {
            this.f19098a = str;
            this.f19099b = str2;
            this.f19100c = z10;
            this.f19101d = z11;
        }

        /* access modifiers changed from: package-private */
        public abstract void a(ed.b bVar, Object obj) throws IOException, IllegalAccessException;
    }

    private static final class d<T> extends b<T, T> {

        /* renamed from: b  reason: collision with root package name */
        private final h<T> f19102b;

        d(h<T> hVar, Map<String, c> map) {
            super(map);
            this.f19102b = hVar;
        }
    }

    private static final class e<T> extends b<T, Object[]> {

        /* renamed from: e  reason: collision with root package name */
        static final Map<Class<?>, Object> f19103e = d();

        /* renamed from: b  reason: collision with root package name */
        private final Constructor<T> f19104b;

        /* renamed from: c  reason: collision with root package name */
        private final Object[] f19105c;

        /* renamed from: d  reason: collision with root package name */
        private final Map<String, Integer> f19106d = new HashMap();

        e(Class<T> cls, Map<String, c> map, boolean z10) {
            super(map);
            Constructor<T> h10 = bd.a.h(cls);
            this.f19104b = h10;
            if (z10) {
                j.c((Object) null, h10);
            } else {
                bd.a.k(h10);
            }
            String[] i10 = bd.a.i(cls);
            for (int i11 = 0; i11 < i10.length; i11++) {
                this.f19106d.put(i10[i11], Integer.valueOf(i11));
            }
            Class[] parameterTypes = this.f19104b.getParameterTypes();
            this.f19105c = new Object[parameterTypes.length];
            for (int i12 = 0; i12 < parameterTypes.length; i12++) {
                this.f19105c[i12] = f19103e.get(parameterTypes[i12]);
            }
        }

        private static Map<Class<?>, Object> d() {
            HashMap hashMap = new HashMap();
            hashMap.put(Byte.TYPE, (byte) 0);
            hashMap.put(Short.TYPE, (short) 0);
            hashMap.put(Integer.TYPE, 0);
            hashMap.put(Long.TYPE, 0L);
            hashMap.put(Float.TYPE, Float.valueOf(0.0f));
            hashMap.put(Double.TYPE, Double.valueOf(0.0d));
            hashMap.put(Character.TYPE, 0);
            hashMap.put(Boolean.TYPE, Boolean.FALSE);
            return hashMap;
        }
    }

    public j(zc.c cVar, com.nimbusds.jose.shaded.gson.d dVar, zc.d dVar2, e eVar, List<r> list) {
        this.f19082a = cVar;
        this.f19083b = dVar;
        this.f19084c = dVar2;
        this.f19085d = eVar;
        this.f19086e = list;
    }

    /* access modifiers changed from: private */
    public static <M extends AccessibleObject & Member> void c(Object obj, M m10) {
        if (Modifier.isStatic(((Member) m10).getModifiers())) {
            obj = null;
        }
        if (!k.a(m10, obj)) {
            String f10 = bd.a.f(m10, true);
            throw new com.nimbusds.jose.shaded.gson.j(f10 + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
        }
    }

    private c d(com.nimbusds.jose.shaded.gson.e eVar, Field field, Method method, String str, dd.a<?> aVar, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        boolean z14;
        u<?> uVar;
        com.nimbusds.jose.shaded.gson.e eVar2 = eVar;
        dd.a<?> aVar2 = aVar;
        boolean a10 = zc.j.a(aVar.c());
        int modifiers = field.getModifiers();
        if (!Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) {
            z13 = false;
        } else {
            z13 = true;
        }
        yc.b bVar = (yc.b) field.getAnnotation(yc.b.class);
        u<?> uVar2 = null;
        if (bVar != null) {
            uVar2 = this.f19085d.b(this.f19082a, eVar2, aVar2, bVar);
        }
        if (uVar2 != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (uVar2 == null) {
            uVar = eVar2.f(aVar2);
        } else {
            uVar = uVar2;
        }
        return new a(str, field.getName(), z10, z11, z12, method, field, z14, uVar, eVar, aVar, a10, z13);
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0162 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0154 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Map<java.lang.String, ad.j.c> e(com.nimbusds.jose.shaded.gson.e r29, dd.a<?> r30, java.lang.Class<?> r31, boolean r32, boolean r33) {
        /*
            r28 = this;
            r9 = r28
            r10 = r31
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>()
            boolean r0 = r31.isInterface()
            if (r0 == 0) goto L_0x0010
            return r11
        L_0x0010:
            java.lang.reflect.Type r12 = r30.d()
            r13 = r30
            r0 = r32
            r14 = r10
        L_0x0019:
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r14 == r1) goto L_0x019a
            java.lang.reflect.Field[] r15 = r14.getDeclaredFields()
            r8 = 1
            r7 = 0
            if (r14 == r10) goto L_0x005e
            int r1 = r15.length
            if (r1 <= 0) goto L_0x005e
            java.util.List<com.nimbusds.jose.shaded.gson.r> r0 = r9.f19086e
            com.nimbusds.jose.shaded.gson.r$a r0 = zc.k.b(r0, r14)
            com.nimbusds.jose.shaded.gson.r$a r1 = com.nimbusds.jose.shaded.gson.r.a.BLOCK_ALL
            if (r0 == r1) goto L_0x003a
            com.nimbusds.jose.shaded.gson.r$a r1 = com.nimbusds.jose.shaded.gson.r.a.BLOCK_INACCESSIBLE
            if (r0 != r1) goto L_0x0038
            r0 = 1
            goto L_0x005e
        L_0x0038:
            r0 = 0
            goto L_0x005e
        L_0x003a:
            com.nimbusds.jose.shaded.gson.j r0 = new com.nimbusds.jose.shaded.gson.j
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "ReflectionAccessFilter does not permit using reflection for "
            r1.append(r2)
            r1.append(r14)
            java.lang.String r2 = " (supertype of "
            r1.append(r2)
            r1.append(r10)
            java.lang.String r2 = "). Register a TypeAdapter for this type or adjust the access filter."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x005e:
            r16 = r0
            int r6 = r15.length
            r5 = 0
        L_0x0062:
            if (r5 >= r6) goto L_0x017e
            r4 = r15[r5]
            boolean r0 = r9.g(r4, r8)
            boolean r1 = r9.g(r4, r7)
            if (r0 != 0) goto L_0x007e
            if (r1 != 0) goto L_0x007e
            r25 = r5
            r21 = r6
            r30 = r15
            r26 = 0
            r27 = 1
            goto L_0x0154
        L_0x007e:
            if (r33 == 0) goto L_0x00cc
            int r3 = r4.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isStatic(r3)
            if (r3 == 0) goto L_0x008d
            r17 = 0
            goto L_0x00ce
        L_0x008d:
            java.lang.reflect.Method r3 = bd.a.g(r14, r4)
            if (r16 != 0) goto L_0x0096
            bd.a.k(r3)
        L_0x0096:
            java.lang.Class<yc.c> r2 = yc.c.class
            java.lang.annotation.Annotation r2 = r3.getAnnotation(r2)
            if (r2 == 0) goto L_0x00c7
            java.lang.Class<yc.c> r2 = yc.c.class
            java.lang.annotation.Annotation r2 = r4.getAnnotation(r2)
            if (r2 == 0) goto L_0x00a7
            goto L_0x00c7
        L_0x00a7:
            java.lang.String r0 = bd.a.f(r3, r7)
            com.nimbusds.jose.shaded.gson.j r1 = new com.nimbusds.jose.shaded.gson.j
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "@SerializedName on "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = " is not supported"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>((java.lang.String) r0)
            throw r1
        L_0x00c7:
            r17 = r1
            r18 = r3
            goto L_0x00d0
        L_0x00cc:
            r17 = r1
        L_0x00ce:
            r18 = 0
        L_0x00d0:
            if (r16 != 0) goto L_0x00d7
            if (r18 != 0) goto L_0x00d7
            bd.a.k(r4)
        L_0x00d7:
            java.lang.reflect.Type r1 = r13.d()
            java.lang.reflect.Type r2 = r4.getGenericType()
            java.lang.reflect.Type r19 = zc.b.o(r1, r14, r2)
            java.util.List r3 = r9.f(r4)
            int r2 = r3.size()
            r1 = 0
            r9 = 0
        L_0x00ed:
            if (r9 >= r2) goto L_0x0147
            java.lang.Object r20 = r3.get(r9)
            r10 = r20
            java.lang.String r10 = (java.lang.String) r10
            if (r9 == 0) goto L_0x00fc
            r20 = 0
            goto L_0x00fe
        L_0x00fc:
            r20 = r0
        L_0x00fe:
            dd.a r21 = dd.a.b(r19)
            r0 = r28
            r30 = r15
            r15 = r1
            r1 = r29
            r22 = r2
            r2 = r4
            r23 = r3
            r3 = r18
            r24 = r4
            r4 = r10
            r25 = r5
            r5 = r21
            r21 = r6
            r6 = r20
            r26 = 0
            r7 = r17
            r27 = 1
            r8 = r16
            ad.j$c r0 = r0.d(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r0 = r11.put(r10, r0)
            ad.j$c r0 = (ad.j.c) r0
            if (r15 != 0) goto L_0x0131
            r1 = r0
            goto L_0x0132
        L_0x0131:
            r1 = r15
        L_0x0132:
            int r9 = r9 + 1
            r15 = r30
            r10 = r31
            r0 = r20
            r6 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r7 = 0
            r8 = 1
            goto L_0x00ed
        L_0x0147:
            r25 = r5
            r21 = r6
            r30 = r15
            r26 = 0
            r27 = 1
            r15 = r1
            if (r15 != 0) goto L_0x0162
        L_0x0154:
            int r5 = r25 + 1
            r7 = 0
            r8 = 1
            r9 = r28
            r15 = r30
            r10 = r31
            r6 = r21
            goto L_0x0062
        L_0x0162:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r12)
            java.lang.String r2 = " declares multiple JSON fields named "
            r1.append(r2)
            java.lang.String r2 = r15.f19098a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x017e:
            java.lang.reflect.Type r0 = r13.d()
            java.lang.reflect.Type r1 = r14.getGenericSuperclass()
            java.lang.reflect.Type r0 = zc.b.o(r0, r14, r1)
            dd.a r13 = dd.a.b(r0)
            java.lang.Class r14 = r13.c()
            r9 = r28
            r10 = r31
            r0 = r16
            goto L_0x0019
        L_0x019a:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ad.j.e(com.nimbusds.jose.shaded.gson.e, dd.a, java.lang.Class, boolean, boolean):java.util.Map");
    }

    private List<String> f(Field field) {
        yc.c cVar = (yc.c) field.getAnnotation(yc.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f19083b.translateName(field));
        }
        String value = cVar.value();
        String[] alternate = cVar.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        Collections.addAll(arrayList, alternate);
        return arrayList;
    }

    private boolean g(Field field, boolean z10) {
        return !this.f19084c.c(field.getType(), z10) && !this.f19084c.h(field, z10);
    }

    public <T> u<T> a(com.nimbusds.jose.shaded.gson.e eVar, dd.a<T> aVar) {
        boolean z10;
        Class<? super T> c10 = aVar.c();
        if (!Object.class.isAssignableFrom(c10)) {
            return null;
        }
        r.a b10 = k.b(this.f19086e, c10);
        if (b10 != r.a.BLOCK_ALL) {
            if (b10 == r.a.BLOCK_INACCESSIBLE) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (bd.a.j(c10)) {
                return new e(c10, e(eVar, aVar, c10, z10, true), z10);
            }
            return new d(this.f19082a.b(aVar), e(eVar, aVar, c10, z10, false));
        }
        throw new com.nimbusds.jose.shaded.gson.j("ReflectionAccessFilter does not permit using reflection for " + c10 + ". Register a TypeAdapter for this type or adjust the access filter.");
    }
}

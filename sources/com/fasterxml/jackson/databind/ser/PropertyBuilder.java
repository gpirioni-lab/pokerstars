package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.util.ClassUtil;
import r6.f;

public class PropertyBuilder {

    /* renamed from: g  reason: collision with root package name */
    private static final Object f10275g = Boolean.FALSE;

    /* renamed from: a  reason: collision with root package name */
    protected final SerializationConfig f10276a;

    /* renamed from: b  reason: collision with root package name */
    protected final b f10277b;

    /* renamed from: c  reason: collision with root package name */
    protected final AnnotationIntrospector f10278c;

    /* renamed from: d  reason: collision with root package name */
    protected Object f10279d;

    /* renamed from: e  reason: collision with root package name */
    protected final n.b f10280e;

    /* renamed from: f  reason: collision with root package name */
    protected final boolean f10281f;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10282a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.fasterxml.jackson.annotation.n$a[] r0 = com.fasterxml.jackson.annotation.n.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10282a = r0
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_DEFAULT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10282a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_ABSENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10282a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_EMPTY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10282a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.CUSTOM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10282a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.NON_NULL     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10282a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.fasterxml.jackson.annotation.n$a r1 = com.fasterxml.jackson.annotation.n.a.ALWAYS     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.PropertyBuilder.a.<clinit>():void");
        }
    }

    public PropertyBuilder(SerializationConfig serializationConfig, b bVar) {
        boolean z10;
        this.f10276a = serializationConfig;
        this.f10277b = bVar;
        n.b i10 = n.b.i(bVar.p(n.b.c()), serializationConfig.q(bVar.s(), n.b.c()));
        this.f10280e = n.b.i(serializationConfig.N(), i10);
        if (i10.h() == n.a.NON_DEFAULT) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f10281f = z10;
        this.f10278c = serializationConfig.g();
    }

    /* access modifiers changed from: protected */
    public Object _throwWrapped(Exception exc, String str, Object obj) {
        while (true) {
            Throwable cause = r3.getCause();
            Throwable th2 = exc;
            if (cause != null) {
                th2 = th2.getCause();
            } else {
                ClassUtil.a0(th2);
                ClassUtil.c0(th2);
                throw new IllegalArgumentException("Failed to get property '" + str + "' of default " + obj.getClass().getName() + " instance");
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.ser.BeanPropertyWriter a(com.fasterxml.jackson.databind.SerializerProvider r16, com.fasterxml.jackson.databind.introspect.j r17, com.fasterxml.jackson.databind.JavaType r18, com.fasterxml.jackson.databind.h<?> r19, com.fasterxml.jackson.databind.jsontype.TypeSerializer r20, com.fasterxml.jackson.databind.jsontype.TypeSerializer r21, com.fasterxml.jackson.databind.introspect.d r22, boolean r23) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r15 = this;
            r1 = r15
            r2 = r16
            r4 = r17
            r7 = r18
            r0 = r21
            r14 = r22
            r3 = 0
            r5 = r23
            com.fasterxml.jackson.databind.JavaType r5 = r15.b(r14, r5, r7)     // Catch:{ JsonMappingException -> 0x0153 }
            if (r0 == 0) goto L_0x0043
            if (r5 != 0) goto L_0x0017
            r5 = r7
        L_0x0017:
            com.fasterxml.jackson.databind.JavaType r6 = r5.k()
            if (r6 != 0) goto L_0x003a
            com.fasterxml.jackson.databind.b r6 = r1.f10277b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "serialization type "
            r8.append(r9)
            r8.append(r5)
            java.lang.String r9 = " has no content"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.Object[] r9 = new java.lang.Object[r3]
            r2.Y(r6, r4, r8, r9)
        L_0x003a:
            com.fasterxml.jackson.databind.JavaType r0 = r5.P(r0)
            r0.k()
            r10 = r0
            goto L_0x0044
        L_0x0043:
            r10 = r5
        L_0x0044:
            r5 = 0
            if (r10 != 0) goto L_0x0049
            r0 = r7
            goto L_0x004a
        L_0x0049:
            r0 = r10
        L_0x004a:
            com.fasterxml.jackson.databind.introspect.d r6 = r17.s()
            if (r6 != 0) goto L_0x005d
            com.fasterxml.jackson.databind.b r0 = r1.f10277b
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r5 = "could not determine property type"
            java.lang.Object r0 = r2.Y(r0, r4, r5, r3)
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter r0 = (com.fasterxml.jackson.databind.ser.BeanPropertyWriter) r0
            return r0
        L_0x005d:
            java.lang.Class r6 = r6.e()
            com.fasterxml.jackson.databind.SerializationConfig r8 = r1.f10276a
            java.lang.Class r9 = r0.p()
            com.fasterxml.jackson.annotation.n$b r11 = r1.f10280e
            com.fasterxml.jackson.annotation.n$b r6 = r8.m(r9, r6, r11)
            com.fasterxml.jackson.annotation.n$b r8 = r17.n()
            com.fasterxml.jackson.annotation.n$b r6 = r6.m(r8)
            com.fasterxml.jackson.annotation.n$a r8 = r6.h()
            com.fasterxml.jackson.annotation.n$a r9 = com.fasterxml.jackson.annotation.n.a.USE_DEFAULTS
            if (r8 != r9) goto L_0x007f
            com.fasterxml.jackson.annotation.n$a r8 = com.fasterxml.jackson.annotation.n.a.ALWAYS
        L_0x007f:
            int[] r9 = com.fasterxml.jackson.databind.ser.PropertyBuilder.a.f10282a
            int r8 = r8.ordinal()
            r8 = r9[r8]
            r9 = 1
            if (r8 == r9) goto L_0x00d1
            r11 = 2
            if (r8 == r11) goto L_0x00c5
            r11 = 3
            if (r8 == r11) goto L_0x00c1
            r11 = 4
            if (r8 == r11) goto L_0x00af
            r6 = 5
            if (r8 == r6) goto L_0x0097
            goto L_0x0098
        L_0x0097:
            r3 = 1
        L_0x0098:
            boolean r0 = r0.C()
            if (r0 == 0) goto L_0x00ab
            com.fasterxml.jackson.databind.SerializationConfig r0 = r1.f10276a
            com.fasterxml.jackson.databind.q r6 = com.fasterxml.jackson.databind.q.WRITE_EMPTY_JSON_ARRAYS
            boolean r0 = r0.Y(r6)
            if (r0 != 0) goto L_0x00ab
            java.lang.Object r0 = com.fasterxml.jackson.databind.ser.BeanPropertyWriter.f10253u
            goto L_0x00be
        L_0x00ab:
            r11 = r3
            r12 = r5
            goto L_0x0114
        L_0x00af:
            java.lang.Class r0 = r6.g()
            java.lang.Object r0 = r2.R(r4, r0)
            if (r0 != 0) goto L_0x00ba
            goto L_0x00c3
        L_0x00ba:
            boolean r3 = r2.S(r0)
        L_0x00be:
            r12 = r0
            r11 = r3
            goto L_0x0114
        L_0x00c1:
            java.lang.Object r0 = com.fasterxml.jackson.databind.ser.BeanPropertyWriter.f10253u
        L_0x00c3:
            r12 = r0
            goto L_0x00cf
        L_0x00c5:
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x00ce
            java.lang.Object r0 = com.fasterxml.jackson.databind.ser.BeanPropertyWriter.f10253u
            goto L_0x00c3
        L_0x00ce:
            r12 = r5
        L_0x00cf:
            r11 = 1
            goto L_0x0114
        L_0x00d1:
            boolean r6 = r1.f10281f
            if (r6 == 0) goto L_0x00fd
            java.lang.Object r6 = r15.c()
            if (r6 == 0) goto L_0x00fd
            com.fasterxml.jackson.databind.j r0 = com.fasterxml.jackson.databind.j.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r0 = r2.T(r0)
            if (r0 == 0) goto L_0x00ee
            com.fasterxml.jackson.databind.SerializationConfig r0 = r1.f10276a
            com.fasterxml.jackson.databind.j r8 = com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r0 = r0.C(r8)
            r14.i(r0)
        L_0x00ee:
            java.lang.Object r5 = r14.n(r6)     // Catch:{ Exception -> 0x00f3 }
            goto L_0x0102
        L_0x00f3:
            r0 = move-exception
            r8 = r0
            java.lang.String r0 = r17.getName()
            r15._throwWrapped(r8, r0, r6)
            goto L_0x0102
        L_0x00fd:
            java.lang.Object r5 = com.fasterxml.jackson.databind.util.d.a(r0)
            r3 = 1
        L_0x0102:
            if (r5 != 0) goto L_0x0105
            goto L_0x00ce
        L_0x0105:
            java.lang.Class r0 = r5.getClass()
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L_0x00ab
            java.lang.Object r0 = com.fasterxml.jackson.databind.util.ArrayBuilders.a(r5)
            goto L_0x00be
        L_0x0114:
            java.lang.Class[] r0 = r17.r()
            if (r0 != 0) goto L_0x0120
            com.fasterxml.jackson.databind.b r0 = r1.f10277b
            java.lang.Class[] r0 = r0.e()
        L_0x0120:
            r13 = r0
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter r0 = new com.fasterxml.jackson.databind.ser.BeanPropertyWriter
            com.fasterxml.jackson.databind.b r3 = r1.f10277b
            com.fasterxml.jackson.databind.util.b r6 = r3.t()
            r3 = r0
            r4 = r17
            r5 = r22
            r7 = r18
            r8 = r19
            r9 = r20
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.fasterxml.jackson.databind.AnnotationIntrospector r3 = r1.f10278c
            java.lang.Object r3 = r3.w(r14)
            if (r3 == 0) goto L_0x0146
            com.fasterxml.jackson.databind.h r2 = r2.c0(r14, r3)
            r0.f(r2)
        L_0x0146:
            com.fasterxml.jackson.databind.AnnotationIntrospector r2 = r1.f10278c
            com.fasterxml.jackson.databind.util.m r2 = r2.W(r14)
            if (r2 == 0) goto L_0x0152
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter r0 = r0.w(r2)
        L_0x0152:
            return r0
        L_0x0153:
            r0 = move-exception
            r5 = r0
            if (r4 != 0) goto L_0x0162
            java.lang.String r0 = com.fasterxml.jackson.databind.util.ClassUtil.k(r5)
            java.lang.Object r0 = r2.i(r7, r0)
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter r0 = (com.fasterxml.jackson.databind.ser.BeanPropertyWriter) r0
            return r0
        L_0x0162:
            com.fasterxml.jackson.databind.b r0 = r1.f10277b
            java.lang.String r5 = com.fasterxml.jackson.databind.util.ClassUtil.k(r5)
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Object r0 = r2.Y(r0, r4, r5, r3)
            com.fasterxml.jackson.databind.ser.BeanPropertyWriter r0 = (com.fasterxml.jackson.databind.ser.BeanPropertyWriter) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.PropertyBuilder.a(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.introspect.j, com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.h, com.fasterxml.jackson.databind.jsontype.TypeSerializer, com.fasterxml.jackson.databind.jsontype.TypeSerializer, com.fasterxml.jackson.databind.introspect.d, boolean):com.fasterxml.jackson.databind.ser.BeanPropertyWriter");
    }

    /* access modifiers changed from: protected */
    public JavaType b(com.fasterxml.jackson.databind.introspect.a aVar, boolean z10, JavaType javaType) throws JsonMappingException {
        JavaType n02 = this.f10278c.n0(this.f10276a, aVar, javaType);
        boolean z11 = true;
        if (n02 != javaType) {
            Class<?> p10 = n02.p();
            Class<?> p11 = javaType.p();
            if (!p10.isAssignableFrom(p11) && !p11.isAssignableFrom(p10)) {
                throw new IllegalArgumentException("Illegal concrete-type annotation for method '" + aVar.d() + "': class " + p10.getName() + " not a super-type of (declared) class " + p11.getName());
            }
            javaType = n02;
            z10 = true;
        }
        f.b Q = this.f10278c.Q(aVar);
        if (!(Q == null || Q == f.b.DEFAULT_TYPING)) {
            if (Q != f.b.STATIC) {
                z11 = false;
            }
            z10 = z11;
        }
        if (z10) {
            return javaType.S();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public Object c() {
        Object obj = this.f10279d;
        if (obj == null) {
            obj = this.f10277b.B(this.f10276a.b());
            if (obj == null) {
                obj = f10275g;
            }
            this.f10279d = obj;
        }
        if (obj == f10275g) {
            return null;
        }
        return this.f10279d;
    }
}

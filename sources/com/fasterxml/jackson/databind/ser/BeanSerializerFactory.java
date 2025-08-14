package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.g0;
import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.cfg.g;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.o;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.impl.e;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class BeanSerializerFactory extends BasicSerializerFactory {

    /* renamed from: d  reason: collision with root package name */
    public static final BeanSerializerFactory f10271d = new BeanSerializerFactory((g) null);
    private static final long serialVersionUID = 1;

    protected BeanSerializerFactory(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public h<Object> C(SerializerProvider serializerProvider, b bVar) throws JsonMappingException {
        List<BeanPropertyWriter> list;
        Class<Object> cls = Object.class;
        if (bVar.s() == cls) {
            return serializerProvider.O(cls);
        }
        SerializationConfig H = serializerProvider.d();
        d D = D(bVar);
        D.j(H);
        List<BeanPropertyWriter> I = I(serializerProvider, bVar, D);
        if (I == null) {
            list = new ArrayList<>();
        } else {
            list = P(serializerProvider, bVar, D, I);
        }
        serializerProvider.F().a(H, bVar.u(), list);
        if (this.f10250a.b()) {
            for (e a10 : this.f10250a.d()) {
                list = a10.a(H, bVar, list);
            }
        }
        List<BeanPropertyWriter> H2 = H(H, bVar, list);
        if (this.f10250a.b()) {
            for (e j10 : this.f10250a.d()) {
                H2 = j10.j(H, bVar, H2);
            }
        }
        D.m(F(serializerProvider, bVar, H2));
        D.n(H2);
        D.k(s(H, bVar));
        d a11 = bVar.a();
        if (a11 != null) {
            JavaType f10 = a11.f();
            boolean C = H.C(j.USE_STATIC_TYPING);
            JavaType k10 = f10.k();
            TypeSerializer c10 = c(H, k10);
            h z10 = z(serializerProvider, a11);
            if (z10 == null) {
                z10 = MapSerializer.w((Set<String>) null, f10, C, c10, (h<Object>) null, (h<Object>) null, (Object) null);
            }
            D.i(new a(new c.b(n.a(a11.d()), k10, (n) null, a11, m.f10172i), a11, z10));
        }
        N(H, D);
        if (this.f10250a.b()) {
            for (e k11 : this.f10250a.d()) {
                D = k11.k(H, bVar, D);
            }
        }
        h<?> hVar = null;
        try {
            hVar = D.a();
        } catch (RuntimeException e10) {
            serializerProvider.Z(bVar, "Failed to construct BeanSerializer for %s: (%s) %s", bVar.z(), e10.getClass().getName(), e10.getMessage());
        }
        if (hVar != null || !bVar.A()) {
            return hVar;
        }
        return D.b();
    }

    /* access modifiers changed from: protected */
    public d D(b bVar) {
        return new d(bVar);
    }

    /* access modifiers changed from: protected */
    public BeanPropertyWriter E(BeanPropertyWriter beanPropertyWriter, Class<?>[] clsArr) {
        return FilteredBeanPropertyWriter.a(beanPropertyWriter, clsArr);
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.ser.impl.d F(SerializerProvider serializerProvider, b bVar, List<BeanPropertyWriter> list) throws JsonMappingException {
        o y10 = bVar.y();
        if (y10 == null) {
            return null;
        }
        Class<? extends d0<?>> c10 = y10.c();
        if (c10 == g0.class) {
            String c11 = y10.d().c();
            int size = list.size();
            for (int i10 = 0; i10 != size; i10++) {
                BeanPropertyWriter beanPropertyWriter = list.get(i10);
                if (c11.equals(beanPropertyWriter.getName())) {
                    if (i10 > 0) {
                        list.remove(i10);
                        list.add(0, beanPropertyWriter);
                    }
                    return com.fasterxml.jackson.databind.ser.impl.d.a(beanPropertyWriter.getType(), (n) null, new e(y10, beanPropertyWriter), y10.b());
                }
            }
            throw new IllegalArgumentException("Invalid Object Id definition for " + bVar.s().getName() + ": cannot find property with name '" + c11 + "'");
        }
        return com.fasterxml.jackson.databind.ser.impl.d.a(serializerProvider.e().n(serializerProvider.b(c10), d0.class)[0], y10.d(), serializerProvider.g(bVar.u(), y10), y10.b());
    }

    /* access modifiers changed from: protected */
    public PropertyBuilder G(SerializationConfig serializationConfig, b bVar) {
        return new PropertyBuilder(serializationConfig, bVar);
    }

    /* access modifiers changed from: protected */
    public List<BeanPropertyWriter> H(SerializationConfig serializationConfig, b bVar, List<BeanPropertyWriter> list) {
        JsonIgnoreProperties.Value M = serializationConfig.M(bVar.s(), bVar.u());
        if (M != null) {
            Set<String> d10 = M.d();
            if (!d10.isEmpty()) {
                Iterator<BeanPropertyWriter> it = list.iterator();
                while (it.hasNext()) {
                    if (d10.contains(it.next().getName())) {
                        it.remove();
                    }
                }
            }
        }
        return list;
    }

    /* access modifiers changed from: protected */
    public List<BeanPropertyWriter> I(SerializerProvider serializerProvider, b bVar, d dVar) throws JsonMappingException {
        List<com.fasterxml.jackson.databind.introspect.j> o10 = bVar.o();
        SerializationConfig H = serializerProvider.d();
        O(H, bVar, o10);
        if (H.C(j.REQUIRE_SETTERS_FOR_GETTERS)) {
            Q(H, bVar, o10);
        }
        if (o10.isEmpty()) {
            return null;
        }
        boolean B = B(H, bVar, (TypeSerializer) null);
        PropertyBuilder G = G(H, bVar);
        ArrayList arrayList = new ArrayList(o10.size());
        for (com.fasterxml.jackson.databind.introspect.j next : o10) {
            d s10 = next.s();
            if (!next.K()) {
                AnnotationIntrospector.a q10 = next.q();
                if (q10 == null || !q10.c()) {
                    if (s10 instanceof com.fasterxml.jackson.databind.introspect.e) {
                        arrayList.add(_constructWriter(serializerProvider, next, G, B, (com.fasterxml.jackson.databind.introspect.e) s10));
                    } else {
                        arrayList.add(_constructWriter(serializerProvider, next, G, B, (com.fasterxml.jackson.databind.introspect.c) s10));
                    }
                }
            } else if (s10 != null) {
                dVar.o(s10);
            }
        }
        return arrayList;
    }

    public h<Object> J(SerializerProvider serializerProvider, JavaType javaType, b bVar) throws JsonMappingException {
        if (M(javaType.p()) || javaType.D()) {
            return C(serializerProvider, bVar);
        }
        return null;
    }

    public TypeSerializer K(JavaType javaType, SerializationConfig serializationConfig, d dVar) throws JsonMappingException {
        JavaType k10 = javaType.k();
        com.fasterxml.jackson.databind.jsontype.e<?> D = serializationConfig.g().D(serializationConfig, dVar, javaType);
        if (D == null) {
            return c(serializationConfig, k10);
        }
        return D.f(serializationConfig, k10, serializationConfig.Q().b(serializationConfig, dVar, k10));
    }

    public TypeSerializer L(JavaType javaType, SerializationConfig serializationConfig, d dVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.jsontype.e<?> J = serializationConfig.g().J(serializationConfig, dVar, javaType);
        if (J == null) {
            return c(serializationConfig, javaType);
        }
        return J.f(serializationConfig, javaType, serializationConfig.Q().b(serializationConfig, dVar, javaType));
    }

    /* access modifiers changed from: protected */
    public boolean M(Class<?> cls) {
        return ClassUtil.b(cls) == null && !ClassUtil.O(cls);
    }

    /* access modifiers changed from: protected */
    public void N(SerializationConfig serializationConfig, d dVar) {
        List<BeanPropertyWriter> g10 = dVar.g();
        boolean C = serializationConfig.C(j.DEFAULT_VIEW_INCLUSION);
        int size = g10.size();
        BeanPropertyWriter[] beanPropertyWriterArr = new BeanPropertyWriter[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            BeanPropertyWriter beanPropertyWriter = g10.get(i11);
            Class[] n10 = beanPropertyWriter.n();
            if (n10 != null) {
                i10++;
                beanPropertyWriterArr[i11] = E(beanPropertyWriter, n10);
            } else if (C) {
                beanPropertyWriterArr[i11] = beanPropertyWriter;
            }
        }
        if (!C || i10 != 0) {
            dVar.l(beanPropertyWriterArr);
        }
    }

    /* access modifiers changed from: protected */
    public void O(SerializationConfig serializationConfig, b bVar, List<com.fasterxml.jackson.databind.introspect.j> list) {
        AnnotationIntrospector g10 = serializationConfig.g();
        HashMap hashMap = new HashMap();
        Iterator<com.fasterxml.jackson.databind.introspect.j> it = list.iterator();
        while (it.hasNext()) {
            com.fasterxml.jackson.databind.introspect.j next = it.next();
            if (next.s() == null) {
                it.remove();
            } else {
                Class<?> B = next.B();
                Boolean bool = (Boolean) hashMap.get(B);
                if (bool == null) {
                    bool = serializationConfig.j(B).f();
                    if (bool == null && (bool = g10.j0(serializationConfig.A(B).u())) == null) {
                        bool = Boolean.FALSE;
                    }
                    hashMap.put(B, bool);
                }
                if (bool.booleanValue()) {
                    it.remove();
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public List<BeanPropertyWriter> P(SerializerProvider serializerProvider, b bVar, d dVar, List<BeanPropertyWriter> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            BeanPropertyWriter beanPropertyWriter = list.get(i10);
            TypeSerializer m10 = beanPropertyWriter.m();
            if (m10 != null && m10.c() == x.a.EXTERNAL_PROPERTY) {
                n a10 = n.a(m10.b());
                Iterator<BeanPropertyWriter> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        BeanPropertyWriter next = it.next();
                        if (next != beanPropertyWriter && next.y(a10)) {
                            beanPropertyWriter.i((TypeSerializer) null);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        return list;
    }

    /* access modifiers changed from: protected */
    public void Q(SerializationConfig serializationConfig, b bVar, List<com.fasterxml.jackson.databind.introspect.j> list) {
        Iterator<com.fasterxml.jackson.databind.introspect.j> it = list.iterator();
        while (it.hasNext()) {
            com.fasterxml.jackson.databind.introspect.j next = it.next();
            if (!next.l() && !next.I()) {
                it.remove();
            }
        }
    }

    /* access modifiers changed from: protected */
    public BeanPropertyWriter _constructWriter(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.introspect.j jVar, PropertyBuilder propertyBuilder, boolean z10, d dVar) throws JsonMappingException {
        SerializerProvider serializerProvider2 = serializerProvider;
        d dVar2 = dVar;
        n d10 = jVar.d();
        JavaType f10 = dVar.f();
        c.b bVar = new c.b(d10, f10, jVar.D(), dVar, jVar.getMetadata());
        h<Object> z11 = z(serializerProvider, dVar2);
        if (z11 instanceof j) {
            ((j) z11).a(serializerProvider);
        }
        h<?> P = serializerProvider.P(z11, bVar);
        TypeSerializer typeSerializer = null;
        if (f10.C() || f10.b()) {
            typeSerializer = K(f10, serializerProvider.d(), dVar2);
        }
        TypeSerializer typeSerializer2 = typeSerializer;
        return propertyBuilder.a(serializerProvider, jVar, f10, P, L(f10, serializerProvider.d(), dVar2), typeSerializer2, dVar, z10);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002e A[LOOP:0: B:11:0x002e->B:14:0x003e, LOOP_START, PHI: r2 
      PHI: (r2v1 com.fasterxml.jackson.databind.h) = (r2v0 com.fasterxml.jackson.databind.h), (r2v5 com.fasterxml.jackson.databind.h) binds: [B:10:0x0026, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> _createSerializer2(com.fasterxml.jackson.databind.SerializerProvider r5, com.fasterxml.jackson.databind.JavaType r6, com.fasterxml.jackson.databind.b r7, boolean r8) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r4 = this;
            com.fasterxml.jackson.databind.SerializationConfig r0 = r5.d()
            boolean r1 = r6.C()
            r2 = 0
            if (r1 == 0) goto L_0x0018
            if (r8 != 0) goto L_0x0011
            boolean r8 = r4.B(r0, r7, r2)
        L_0x0011:
            com.fasterxml.jackson.databind.h r1 = r4.h(r5, r6, r7, r8)
            if (r1 == 0) goto L_0x0047
            return r1
        L_0x0018:
            boolean r1 = r6.b()
            if (r1 == 0) goto L_0x0026
            r1 = r6
            com.fasterxml.jackson.databind.type.ReferenceType r1 = (com.fasterxml.jackson.databind.type.ReferenceType) r1
            com.fasterxml.jackson.databind.h r1 = r4.u(r5, r1, r7, r8)
            goto L_0x0041
        L_0x0026:
            java.lang.Iterable r1 = r4.p()
            java.util.Iterator r1 = r1.iterator()
        L_0x002e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0040
            java.lang.Object r2 = r1.next()
            com.fasterxml.jackson.databind.ser.l r2 = (com.fasterxml.jackson.databind.ser.l) r2
            com.fasterxml.jackson.databind.h r2 = r2.c(r0, r6, r7)
            if (r2 == 0) goto L_0x002e
        L_0x0040:
            r1 = r2
        L_0x0041:
            if (r1 != 0) goto L_0x0047
            com.fasterxml.jackson.databind.h r1 = r4.w(r5, r6, r7)
        L_0x0047:
            if (r1 != 0) goto L_0x0069
            com.fasterxml.jackson.databind.h r1 = r4.x(r6, r0, r7, r8)
            if (r1 != 0) goto L_0x0069
            com.fasterxml.jackson.databind.h r1 = r4.y(r5, r6, r7, r8)
            if (r1 != 0) goto L_0x0069
            com.fasterxml.jackson.databind.h r1 = r4.J(r5, r6, r7)
            if (r1 != 0) goto L_0x0069
            com.fasterxml.jackson.databind.h r1 = r4.v(r0, r6, r7, r8)
            if (r1 != 0) goto L_0x0069
            java.lang.Class r6 = r7.s()
            com.fasterxml.jackson.databind.h r1 = r5.O(r6)
        L_0x0069:
            if (r1 == 0) goto L_0x008e
            com.fasterxml.jackson.databind.cfg.g r5 = r4.f10250a
            boolean r5 = r5.b()
            if (r5 == 0) goto L_0x008e
            com.fasterxml.jackson.databind.cfg.g r5 = r4.f10250a
            java.lang.Iterable r5 = r5.d()
            java.util.Iterator r5 = r5.iterator()
        L_0x007d:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x008e
            java.lang.Object r6 = r5.next()
            com.fasterxml.jackson.databind.ser.e r6 = (com.fasterxml.jackson.databind.ser.e) r6
            com.fasterxml.jackson.databind.h r1 = r6.i(r0, r7, r1)
            goto L_0x007d
        L_0x008e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.BeanSerializerFactory._createSerializer2(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.b, boolean):com.fasterxml.jackson.databind.h");
    }

    public h<Object> b(SerializerProvider serializerProvider, JavaType javaType) throws JsonMappingException {
        JavaType javaType2;
        SerializationConfig H = serializerProvider.d();
        b X = H.X(javaType);
        h z10 = z(serializerProvider, X.u());
        if (z10 != null) {
            return z10;
        }
        AnnotationIntrospector g10 = H.g();
        boolean z11 = false;
        if (g10 == null) {
            javaType2 = javaType;
        } else {
            try {
                javaType2 = g10.n0(H, X.u(), javaType);
            } catch (JsonMappingException e10) {
                return (h) serializerProvider.Z(X, e10.getMessage(), new Object[0]);
            }
        }
        if (javaType2 != javaType) {
            if (!javaType2.x(javaType.p())) {
                X = H.X(javaType2);
            }
            z11 = true;
        }
        com.fasterxml.jackson.databind.util.h<Object, Object> q10 = X.q();
        if (q10 == null) {
            return _createSerializer2(serializerProvider, javaType2, X, z11);
        }
        JavaType b10 = q10.b(serializerProvider.e());
        if (!b10.x(javaType2.p())) {
            X = H.X(b10);
            z10 = z(serializerProvider, X.u());
        }
        if (z10 == null && !b10.G()) {
            z10 = _createSerializer2(serializerProvider, b10, X, true);
        }
        return new StdDelegatingSerializer(q10, b10, z10);
    }

    /* access modifiers changed from: protected */
    public Iterable<l> p() {
        return this.f10250a.e();
    }
}

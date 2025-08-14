package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.g0;
import com.fasterxml.jackson.annotation.h0;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.a;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.cfg.c;
import com.fasterxml.jackson.databind.deser.impl.l;
import com.fasterxml.jackson.databind.deser.impl.p;
import com.fasterxml.jackson.databind.deser.impl.s;
import com.fasterxml.jackson.databind.deser.std.q;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.introspect.o;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import r6.e;

public class BeanDeserializerFactory extends BasicDeserializerFactory {

    /* renamed from: k  reason: collision with root package name */
    private static final Class<?>[] f9622k = {Throwable.class};

    /* renamed from: l  reason: collision with root package name */
    public static final BeanDeserializerFactory f9623l = new BeanDeserializerFactory(new c());
    private static final long serialVersionUID = 1;

    public BeanDeserializerFactory(c cVar) {
        super(cVar);
    }

    private boolean _isSetterlessType(Class<?> cls) {
        if (Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls)) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void A(DeserializationContext deserializationContext, b bVar, BeanDeserializerBuilder beanDeserializerBuilder) throws JsonMappingException {
        Map<Object, d> i10 = bVar.i();
        if (i10 != null) {
            for (Map.Entry next : i10.entrySet()) {
                d dVar = (d) next.getValue();
                beanDeserializerBuilder.d(n.a(dVar.d()), dVar.f(), bVar.t(), dVar, next.getKey());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void B(DeserializationContext deserializationContext, b bVar, BeanDeserializerBuilder beanDeserializerBuilder) throws JsonMappingException {
        p pVar;
        JavaType javaType;
        SettableBeanProperty settableBeanProperty;
        o y10 = bVar.y();
        if (y10 != null) {
            Class<? extends d0<?>> c10 = y10.c();
            h0 h10 = deserializationContext.h(bVar.u(), y10);
            if (c10 == g0.class) {
                n d10 = y10.d();
                settableBeanProperty = beanDeserializerBuilder.j(d10);
                if (settableBeanProperty != null) {
                    JavaType type = settableBeanProperty.getType();
                    javaType = type;
                    pVar = new p(y10.f());
                } else {
                    throw new IllegalArgumentException("Invalid Object Id definition for " + bVar.s().getName() + ": cannot find property with name '" + d10 + "'");
                }
            } else {
                JavaType javaType2 = deserializationContext.e().n(deserializationContext.o(c10), d0.class)[0];
                settableBeanProperty = null;
                pVar = deserializationContext.g(bVar.u(), y10);
                javaType = javaType2;
            }
            f<Object> x10 = deserializationContext.x(javaType);
            beanDeserializerBuilder.s(l.a(javaType, y10.d(), pVar, x10, settableBeanProperty, h10));
        }
    }

    public f<Object> C(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException {
        f<?> fVar;
        try {
            ValueInstantiator w10 = w(deserializationContext, bVar);
            BeanDeserializerBuilder G = G(deserializationContext, bVar);
            G.u(w10);
            z(deserializationContext, bVar, G);
            B(deserializationContext, bVar, G);
            y(deserializationContext, bVar, G);
            A(deserializationContext, bVar, G);
            DeserializationConfig C = deserializationContext.d();
            if (this.f9581b.e()) {
                for (a j10 : this.f9581b.b()) {
                    G = j10.j(C, bVar, G);
                }
            }
            if (!javaType.y() || w10.j()) {
                fVar = G.g();
            } else {
                fVar = G.h();
            }
            if (this.f9581b.e()) {
                for (a d10 : this.f9581b.b()) {
                    fVar = d10.d(C, bVar, fVar);
                }
            }
            return fVar;
        } catch (NoClassDefFoundError e10) {
            return new com.fasterxml.jackson.databind.deser.impl.b(e10);
        } catch (IllegalArgumentException e11) {
            throw s6.b.s(deserializationContext.I(), ClassUtil.k(e11), bVar, (j) null);
        }
    }

    /* access modifiers changed from: protected */
    public f<Object> D(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException {
        String str;
        try {
            ValueInstantiator w10 = w(deserializationContext, bVar);
            DeserializationConfig C = deserializationContext.d();
            BeanDeserializerBuilder G = G(deserializationContext, bVar);
            G.u(w10);
            z(deserializationContext, bVar, G);
            B(deserializationContext, bVar, G);
            y(deserializationContext, bVar, G);
            A(deserializationContext, bVar, G);
            e.a n10 = bVar.n();
            if (n10 == null) {
                str = "build";
            } else {
                str = n10.f14277a;
            }
            com.fasterxml.jackson.databind.introspect.e l10 = bVar.l(str, (Class<?>[]) null);
            if (l10 != null && C.b()) {
                ClassUtil.c(l10.m(), C.C(com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            G.t(l10, n10);
            if (this.f9581b.e()) {
                for (a j10 : this.f9581b.b()) {
                    G = j10.j(C, bVar, G);
                }
            }
            f<?> i10 = G.i(javaType, str);
            if (this.f9581b.e()) {
                for (a d10 : this.f9581b.b()) {
                    i10 = d10.d(C, bVar, i10);
                }
            }
            return i10;
        } catch (NoClassDefFoundError e10) {
            return new com.fasterxml.jackson.databind.deser.impl.b(e10);
        } catch (IllegalArgumentException e11) {
            throw s6.b.s(deserializationContext.I(), ClassUtil.k(e11), bVar, (j) null);
        }
    }

    public f<Object> E(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException {
        SettableBeanProperty H;
        DeserializationConfig C = deserializationContext.d();
        BeanDeserializerBuilder G = G(deserializationContext, bVar);
        G.u(w(deserializationContext, bVar));
        z(deserializationContext, bVar, G);
        com.fasterxml.jackson.databind.introspect.e l10 = bVar.l("initCause", f9622k);
        if (!(l10 == null || (H = H(deserializationContext, bVar, com.fasterxml.jackson.databind.util.p.L(deserializationContext.d(), l10, new n("cause")), l10.w(0))) == null)) {
            G.e(H, true);
        }
        G.c("localizedMessage");
        G.c("suppressed");
        if (this.f9581b.e()) {
            for (a j10 : this.f9581b.b()) {
                G = j10.j(C, bVar, G);
            }
        }
        f<?> g10 = G.g();
        if (g10 instanceof BeanDeserializer) {
            g10 = new q((BeanDeserializer) g10);
        }
        if (this.f9581b.e()) {
            for (a d10 : this.f9581b.b()) {
                g10 = d10.d(C, bVar, g10);
            }
        }
        return g10;
    }

    /* access modifiers changed from: protected */
    public SettableAnyProperty F(DeserializationContext deserializationContext, b bVar, d dVar) throws JsonMappingException {
        JavaType javaType;
        JavaType javaType2;
        c.b bVar2;
        f<?> fVar;
        if (dVar instanceof com.fasterxml.jackson.databind.introspect.e) {
            com.fasterxml.jackson.databind.introspect.e eVar = (com.fasterxml.jackson.databind.introspect.e) dVar;
            javaType = eVar.w(0);
            javaType2 = x(deserializationContext, dVar, eVar.w(1));
            bVar2 = new c.b(n.a(dVar.d()), javaType2, (n) null, dVar, m.f10172i);
        } else if (dVar instanceof com.fasterxml.jackson.databind.introspect.c) {
            JavaType x10 = x(deserializationContext, dVar, ((com.fasterxml.jackson.databind.introspect.c) dVar).f());
            javaType = x10.o();
            JavaType k10 = x10.k();
            bVar2 = new c.b(n.a(dVar.d()), x10, (n) null, dVar, m.f10172i);
            javaType2 = k10;
        } else {
            return (SettableAnyProperty) deserializationContext.i(bVar.z(), String.format("Unrecognized mutator type for any setter: %s", new Object[]{dVar.getClass()}));
        }
        i s10 = s(deserializationContext, dVar);
        if (s10 == null) {
            s10 = (i) javaType.t();
        }
        if (s10 == null) {
            s10 = deserializationContext.u(javaType, bVar2);
        } else if (s10 instanceof c) {
            s10 = ((c) s10).a(deserializationContext, bVar2);
        }
        i iVar = s10;
        f<Object> p10 = p(deserializationContext, dVar);
        if (p10 == null) {
            p10 = (f) javaType2.t();
        }
        if (p10 != null) {
            fVar = deserializationContext.N(p10, bVar2, javaType2);
        } else {
            fVar = p10;
        }
        return new SettableAnyProperty(bVar2, dVar, javaType2, iVar, fVar, (com.fasterxml.jackson.databind.jsontype.c) javaType2.s());
    }

    /* access modifiers changed from: protected */
    public BeanDeserializerBuilder G(DeserializationContext deserializationContext, b bVar) {
        return new BeanDeserializerBuilder(bVar, deserializationContext);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: com.fasterxml.jackson.databind.deser.SettableBeanProperty} */
    /* JADX WARNING: type inference failed for: r1v2, types: [com.fasterxml.jackson.databind.c, com.fasterxml.jackson.databind.deser.SettableBeanProperty] */
    /* JADX WARNING: type inference failed for: r1v3, types: [com.fasterxml.jackson.databind.deser.SettableBeanProperty] */
    /* JADX WARNING: type inference failed for: r3v2, types: [com.fasterxml.jackson.databind.deser.impl.d] */
    /* JADX WARNING: type inference failed for: r3v3, types: [com.fasterxml.jackson.databind.deser.impl.h] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.deser.SettableBeanProperty H(com.fasterxml.jackson.databind.DeserializationContext r10, com.fasterxml.jackson.databind.b r11, com.fasterxml.jackson.databind.introspect.j r12, com.fasterxml.jackson.databind.JavaType r13) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r9 = this;
            com.fasterxml.jackson.databind.introspect.d r0 = r12.y()
            if (r0 != 0) goto L_0x000e
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "No non-constructor mutator available"
            r10.g0(r11, r12, r2, r1)
        L_0x000e:
            com.fasterxml.jackson.databind.JavaType r13 = r9.x(r10, r0, r13)
            java.lang.Object r1 = r13.s()
            r6 = r1
            com.fasterxml.jackson.databind.jsontype.c r6 = (com.fasterxml.jackson.databind.jsontype.c) r6
            boolean r1 = r0 instanceof com.fasterxml.jackson.databind.introspect.e
            if (r1 == 0) goto L_0x002d
            com.fasterxml.jackson.databind.deser.impl.h r1 = new com.fasterxml.jackson.databind.deser.impl.h
            com.fasterxml.jackson.databind.util.b r7 = r11.t()
            r8 = r0
            com.fasterxml.jackson.databind.introspect.e r8 = (com.fasterxml.jackson.databind.introspect.e) r8
            r3 = r1
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            goto L_0x003c
        L_0x002d:
            com.fasterxml.jackson.databind.deser.impl.d r1 = new com.fasterxml.jackson.databind.deser.impl.d
            com.fasterxml.jackson.databind.util.b r7 = r11.t()
            r8 = r0
            com.fasterxml.jackson.databind.introspect.c r8 = (com.fasterxml.jackson.databind.introspect.c) r8
            r3 = r1
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8)
        L_0x003c:
            com.fasterxml.jackson.databind.f r11 = r9.r(r10, r0)
            if (r11 != 0) goto L_0x0048
            java.lang.Object r11 = r13.t()
            com.fasterxml.jackson.databind.f r11 = (com.fasterxml.jackson.databind.f) r11
        L_0x0048:
            if (r11 == 0) goto L_0x0052
            com.fasterxml.jackson.databind.f r10 = r10.N(r11, r1, r13)
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r1 = r1.H(r10)
        L_0x0052:
            com.fasterxml.jackson.databind.AnnotationIntrospector$a r10 = r12.q()
            if (r10 == 0) goto L_0x0065
            boolean r11 = r10.d()
            if (r11 == 0) goto L_0x0065
            java.lang.String r10 = r10.b()
            r1.A(r10)
        L_0x0065:
            com.fasterxml.jackson.databind.introspect.o r10 = r12.o()
            if (r10 == 0) goto L_0x006e
            r1.B(r10)
        L_0x006e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BeanDeserializerFactory.H(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.b, com.fasterxml.jackson.databind.introspect.j, com.fasterxml.jackson.databind.JavaType):com.fasterxml.jackson.databind.deser.SettableBeanProperty");
    }

    /* access modifiers changed from: protected */
    public SettableBeanProperty I(DeserializationContext deserializationContext, b bVar, j jVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.introspect.e w10 = jVar.w();
        JavaType x10 = x(deserializationContext, w10, w10.f());
        s sVar = new s(jVar, x10, (com.fasterxml.jackson.databind.jsontype.c) x10.s(), bVar.t(), w10);
        f<Object> r10 = r(deserializationContext, w10);
        if (r10 == null) {
            r10 = (f) x10.t();
        }
        if (r10 != null) {
            return sVar.H(deserializationContext.N(r10, sVar, x10));
        }
        return sVar;
    }

    /* access modifiers changed from: protected */
    public List<j> J(DeserializationContext deserializationContext, b bVar, BeanDeserializerBuilder beanDeserializerBuilder, List<j> list, Set<String> set) throws JsonMappingException {
        Class<?> B;
        ArrayList arrayList = new ArrayList(Math.max(4, list.size()));
        HashMap hashMap = new HashMap();
        for (j next : list) {
            String name = next.getName();
            if (!set.contains(name)) {
                if (next.E() || (B = next.B()) == null || !L(deserializationContext.d(), next, B, hashMap)) {
                    arrayList.add(next);
                } else {
                    beanDeserializerBuilder.c(name);
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public f<?> K(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException {
        f<?> q10 = q(deserializationContext, javaType, bVar);
        if (q10 != null && this.f9581b.e()) {
            for (a d10 : this.f9581b.b()) {
                q10 = d10.d(deserializationContext.d(), bVar, q10);
            }
        }
        return q10;
    }

    /* access modifiers changed from: protected */
    public boolean L(DeserializationConfig deserializationConfig, j jVar, Class<?> cls, Map<Class<?>, Boolean> map) {
        Boolean bool;
        Boolean bool2 = map.get(cls);
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        if (cls == String.class || cls.isPrimitive()) {
            bool = Boolean.FALSE;
        } else {
            bool = deserializationConfig.j(cls).f();
            if (bool == null) {
                bool = deserializationConfig.g().j0(deserializationConfig.A(cls).u());
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
            }
        }
        map.put(cls, bool);
        return bool.booleanValue();
    }

    /* access modifiers changed from: protected */
    public boolean M(Class<?> cls) {
        String b10 = ClassUtil.b(cls);
        if (b10 != null) {
            throw new IllegalArgumentException("Cannot deserialize Class " + cls.getName() + " (of type " + b10 + ") as a Bean");
        } else if (!ClassUtil.O(cls)) {
            String L = ClassUtil.L(cls, true);
            if (L == null) {
                return true;
            }
            throw new IllegalArgumentException("Cannot deserialize Class " + cls.getName() + " (of type " + L + ") as a Bean");
        } else {
            throw new IllegalArgumentException("Cannot deserialize Proxy class " + cls.getName() + " as a Bean");
        }
    }

    /* access modifiers changed from: protected */
    public JavaType N(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException {
        for (a b10 : this.f9581b.a()) {
            JavaType b11 = b10.b(deserializationContext.d(), bVar);
            if (b11 != null) {
                return b11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void _validateSubType(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.jsontype.impl.e.a().b(deserializationContext, javaType, bVar);
    }

    public f<Object> b(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException {
        JavaType N;
        DeserializationConfig C = deserializationContext.d();
        f<Object> _findCustomBeanDeserializer = _findCustomBeanDeserializer(javaType, C, bVar);
        if (_findCustomBeanDeserializer != null) {
            return _findCustomBeanDeserializer;
        }
        if (javaType.J()) {
            return E(deserializationContext, javaType, bVar);
        }
        if (javaType.y() && !javaType.I() && !javaType.D() && (N = N(deserializationContext, javaType, bVar)) != null) {
            return C(deserializationContext, N, C.Z(N));
        }
        f<?> K = K(deserializationContext, javaType, bVar);
        if (K != null) {
            return K;
        }
        if (!M(javaType.p())) {
            return null;
        }
        _validateSubType(deserializationContext, javaType, bVar);
        return C(deserializationContext, javaType, bVar);
    }

    public f<Object> c(DeserializationContext deserializationContext, JavaType javaType, b bVar, Class<?> cls) throws JsonMappingException {
        return D(deserializationContext, javaType, deserializationContext.d().a0(deserializationContext.o(cls)));
    }

    /* access modifiers changed from: protected */
    public void y(DeserializationContext deserializationContext, b bVar, BeanDeserializerBuilder beanDeserializerBuilder) throws JsonMappingException {
        List<j> c10 = bVar.c();
        if (c10 != null) {
            for (j next : c10) {
                beanDeserializerBuilder.a(next.p(), H(deserializationContext, bVar, next, next.A()));
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v23, types: [com.fasterxml.jackson.databind.deser.SettableBeanProperty[]] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x018e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void z(com.fasterxml.jackson.databind.DeserializationContext r17, com.fasterxml.jackson.databind.b r18, com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder r19) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r16 = this;
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            com.fasterxml.jackson.databind.JavaType r0 = r18.z()
            boolean r0 = r0.y()
            r10 = 1
            r0 = r0 ^ r10
            if (r0 == 0) goto L_0x0022
            com.fasterxml.jackson.databind.deser.ValueInstantiator r0 = r19.o()
            com.fasterxml.jackson.databind.DeserializationConfig r1 = r17.d()
            com.fasterxml.jackson.databind.deser.SettableBeanProperty[] r0 = r0.z(r1)
            r12 = r0
            goto L_0x0023
        L_0x0022:
            r12 = 0
        L_0x0023:
            r13 = 0
            if (r12 == 0) goto L_0x0028
            r14 = 1
            goto L_0x0029
        L_0x0028:
            r14 = 0
        L_0x0029:
            com.fasterxml.jackson.databind.DeserializationConfig r0 = r17.d()
            java.lang.Class r1 = r18.s()
            com.fasterxml.jackson.databind.introspect.AnnotatedClass r2 = r18.u()
            com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value r0 = r0.M(r1, r2)
            if (r0 == 0) goto L_0x005a
            boolean r1 = r0.f()
            r9.r(r1)
            java.util.Set r0 = r0.c()
            java.util.Iterator r1 = r0.iterator()
        L_0x004a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x005e
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            r9.c(r2)
            goto L_0x004a
        L_0x005a:
            java.util.Set r0 = java.util.Collections.emptySet()
        L_0x005e:
            r5 = r0
            com.fasterxml.jackson.databind.introspect.d r0 = r18.b()
            if (r0 == 0) goto L_0x006d
            com.fasterxml.jackson.databind.deser.SettableAnyProperty r0 = r6.F(r7, r8, r0)
            r9.q(r0)
            goto L_0x0087
        L_0x006d:
            java.util.Set r0 = r18.x()
            if (r0 == 0) goto L_0x0087
            java.util.Iterator r0 = r0.iterator()
        L_0x0077:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0087
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r9.c(r1)
            goto L_0x0077
        L_0x0087:
            com.fasterxml.jackson.databind.j r0 = com.fasterxml.jackson.databind.j.USE_GETTERS_AS_SETTERS
            boolean r0 = r7.a0(r0)
            if (r0 == 0) goto L_0x0099
            com.fasterxml.jackson.databind.j r0 = com.fasterxml.jackson.databind.j.AUTO_DETECT_GETTERS
            boolean r0 = r7.a0(r0)
            if (r0 == 0) goto L_0x0099
            r15 = 1
            goto L_0x009a
        L_0x0099:
            r15 = 0
        L_0x009a:
            java.util.List r4 = r18.o()
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            java.util.List r0 = r0.J(r1, r2, r3, r4, r5)
            com.fasterxml.jackson.databind.cfg.c r1 = r6.f9581b
            boolean r1 = r1.e()
            if (r1 == 0) goto L_0x00d1
            com.fasterxml.jackson.databind.cfg.c r1 = r6.f9581b
            java.lang.Iterable r1 = r1.b()
            java.util.Iterator r1 = r1.iterator()
        L_0x00bc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00d1
            java.lang.Object r2 = r1.next()
            com.fasterxml.jackson.databind.deser.a r2 = (com.fasterxml.jackson.databind.deser.a) r2
            com.fasterxml.jackson.databind.DeserializationConfig r3 = r17.d()
            java.util.List r0 = r2.k(r3, r8, r0)
            goto L_0x00bc
        L_0x00d1:
            java.util.Iterator r0 = r0.iterator()
        L_0x00d5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01bb
            java.lang.Object r1 = r0.next()
            com.fasterxml.jackson.databind.introspect.j r1 = (com.fasterxml.jackson.databind.introspect.j) r1
            boolean r2 = r1.H()
            if (r2 == 0) goto L_0x00f4
            com.fasterxml.jackson.databind.introspect.e r2 = r1.C()
            com.fasterxml.jackson.databind.JavaType r2 = r2.w(r13)
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r2 = r6.H(r7, r8, r1, r2)
            goto L_0x013f
        L_0x00f4:
            boolean r2 = r1.F()
            if (r2 == 0) goto L_0x0107
            com.fasterxml.jackson.databind.introspect.c r2 = r1.v()
            com.fasterxml.jackson.databind.JavaType r2 = r2.f()
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r2 = r6.H(r7, r8, r1, r2)
            goto L_0x013f
        L_0x0107:
            com.fasterxml.jackson.databind.introspect.e r2 = r1.w()
            if (r2 == 0) goto L_0x013e
            if (r15 == 0) goto L_0x0129
            java.lang.Class r2 = r2.e()
            boolean r2 = r6._isSetterlessType(r2)
            if (r2 == 0) goto L_0x0129
            java.lang.String r2 = r1.getName()
            boolean r2 = r9.p(r2)
            if (r2 == 0) goto L_0x0124
            goto L_0x013e
        L_0x0124:
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r2 = r6.I(r7, r8, r1)
            goto L_0x013f
        L_0x0129:
            boolean r2 = r1.E()
            if (r2 != 0) goto L_0x013e
            com.fasterxml.jackson.databind.m r2 = r1.getMetadata()
            com.fasterxml.jackson.databind.m$a r2 = r2.c()
            if (r2 == 0) goto L_0x013e
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r2 = r6.I(r7, r8, r1)
            goto L_0x013f
        L_0x013e:
            r2 = 0
        L_0x013f:
            if (r14 == 0) goto L_0x01a5
            boolean r3 = r1.E()
            if (r3 == 0) goto L_0x01a5
            java.lang.String r3 = r1.getName()
            if (r12 == 0) goto L_0x0168
            int r4 = r12.length
            r5 = 0
        L_0x014f:
            if (r5 >= r4) goto L_0x0168
            r11 = r12[r5]
            java.lang.String r10 = r11.getName()
            boolean r10 = r3.equals(r10)
            if (r10 == 0) goto L_0x0164
            boolean r10 = r11 instanceof com.fasterxml.jackson.databind.deser.CreatorProperty
            if (r10 == 0) goto L_0x0164
            com.fasterxml.jackson.databind.deser.CreatorProperty r11 = (com.fasterxml.jackson.databind.deser.CreatorProperty) r11
            goto L_0x0169
        L_0x0164:
            int r5 = r5 + 1
            r10 = 1
            goto L_0x014f
        L_0x0168:
            r11 = 0
        L_0x0169:
            if (r11 != 0) goto L_0x018e
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r4 = r12.length
            r5 = 0
        L_0x0172:
            if (r5 >= r4) goto L_0x0180
            r10 = r12[r5]
            java.lang.String r10 = r10.getName()
            r2.add(r10)
            int r5 = r5 + 1
            goto L_0x0172
        L_0x0180:
            r4 = 2
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r13] = r3
            r3 = 1
            r4[r3] = r2
            java.lang.String r2 = "Could not find creator property with name '%s' (known Creator properties: %s)"
            r7.g0(r8, r1, r2, r4)
            goto L_0x01b8
        L_0x018e:
            r3 = 1
            if (r2 == 0) goto L_0x0194
            r11.I(r2)
        L_0x0194:
            java.lang.Class[] r1 = r1.r()
            if (r1 != 0) goto L_0x019e
            java.lang.Class[] r1 = r18.e()
        L_0x019e:
            r11.C(r1)
            r9.b(r11)
            goto L_0x01b8
        L_0x01a5:
            r3 = 1
            if (r2 == 0) goto L_0x01b8
            java.lang.Class[] r1 = r1.r()
            if (r1 != 0) goto L_0x01b2
            java.lang.Class[] r1 = r18.e()
        L_0x01b2:
            r2.C(r1)
            r9.f(r2)
        L_0x01b8:
            r10 = 1
            goto L_0x00d5
        L_0x01bb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BeanDeserializerFactory.z(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.b, com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder):void");
    }
}

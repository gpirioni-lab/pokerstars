package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.f;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.annotation.q;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.jsontype.a;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.m;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import r6.e;
import r6.f;

public class AnnotationIntrospectorPair extends AnnotationIntrospector {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final AnnotationIntrospector f10001a;

    /* renamed from: b  reason: collision with root package name */
    protected final AnnotationIntrospector f10002b;

    public e.a A(AnnotatedClass annotatedClass) {
        e.a A = this.f10001a.A(annotatedClass);
        if (A == null) {
            return this.f10002b.A(annotatedClass);
        }
        return A;
    }

    public q.a B(a aVar) {
        q.a B = this.f10001a.B(aVar);
        if (B != null && B != q.a.AUTO) {
            return B;
        }
        q.a B2 = this.f10002b.B(aVar);
        if (B2 != null) {
            return B2;
        }
        return q.a.AUTO;
    }

    public List<n> C(a aVar) {
        List<n> C = this.f10001a.C(aVar);
        if (C == null) {
            return this.f10002b.C(aVar);
        }
        return C;
    }

    public com.fasterxml.jackson.databind.jsontype.e<?> D(com.fasterxml.jackson.databind.cfg.e<?> eVar, d dVar, JavaType javaType) {
        com.fasterxml.jackson.databind.jsontype.e<?> D = this.f10001a.D(eVar, dVar, javaType);
        if (D == null) {
            return this.f10002b.D(eVar, dVar, javaType);
        }
        return D;
    }

    public String E(a aVar) {
        String E = this.f10001a.E(aVar);
        if (E == null || E.isEmpty()) {
            return this.f10002b.E(aVar);
        }
        return E;
    }

    public String F(a aVar) {
        String F = this.f10001a.F(aVar);
        if (F == null) {
            return this.f10002b.F(aVar);
        }
        return F;
    }

    public JsonIgnoreProperties.Value G(a aVar) {
        JsonIgnoreProperties.Value G = this.f10002b.G(aVar);
        JsonIgnoreProperties.Value G2 = this.f10001a.G(aVar);
        if (G == null) {
            return G2;
        }
        return G.h(G2);
    }

    public n.b H(a aVar) {
        n.b H = this.f10002b.H(aVar);
        n.b H2 = this.f10001a.H(aVar);
        if (H == null) {
            return H2;
        }
        return H.m(H2);
    }

    public Integer I(a aVar) {
        Integer I = this.f10001a.I(aVar);
        if (I == null) {
            return this.f10002b.I(aVar);
        }
        return I;
    }

    public com.fasterxml.jackson.databind.jsontype.e<?> J(com.fasterxml.jackson.databind.cfg.e<?> eVar, d dVar, JavaType javaType) {
        com.fasterxml.jackson.databind.jsontype.e<?> J = this.f10001a.J(eVar, dVar, javaType);
        if (J == null) {
            return this.f10002b.J(eVar, dVar, javaType);
        }
        return J;
    }

    public AnnotationIntrospector.a K(d dVar) {
        AnnotationIntrospector.a K = this.f10001a.K(dVar);
        if (K == null) {
            return this.f10002b.K(dVar);
        }
        return K;
    }

    public com.fasterxml.jackson.databind.n L(AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.n L;
        com.fasterxml.jackson.databind.n L2 = this.f10001a.L(annotatedClass);
        if (L2 == null) {
            return this.f10002b.L(annotatedClass);
        }
        if (!L2.e() && (L = this.f10002b.L(annotatedClass)) != null) {
            return L;
        }
        return L2;
    }

    public Object M(d dVar) {
        Object M = this.f10001a.M(dVar);
        if (M == null) {
            return this.f10002b.M(dVar);
        }
        return M;
    }

    public Object N(a aVar) {
        Object N = this.f10001a.N(aVar);
        if (N == null) {
            return this.f10002b.N(aVar);
        }
        return N;
    }

    public String[] O(AnnotatedClass annotatedClass) {
        String[] O = this.f10001a.O(annotatedClass);
        if (O == null) {
            return this.f10002b.O(annotatedClass);
        }
        return O;
    }

    public Boolean P(a aVar) {
        Boolean P = this.f10001a.P(aVar);
        if (P == null) {
            return this.f10002b.P(aVar);
        }
        return P;
    }

    public f.b Q(a aVar) {
        f.b Q = this.f10001a.Q(aVar);
        if (Q == null) {
            return this.f10002b.Q(aVar);
        }
        return Q;
    }

    public Object R(a aVar) {
        Class<h.a> cls = h.a.class;
        Object R = this.f10001a.R(aVar);
        if (_isExplicitClassOrOb(R, cls)) {
            return R;
        }
        return _explicitClassOrOb(this.f10002b.R(aVar), cls);
    }

    public JsonSetter.Value S(a aVar) {
        JsonSetter.Value S = this.f10002b.S(aVar);
        JsonSetter.Value S2 = this.f10001a.S(aVar);
        if (S == null) {
            return S2;
        }
        return S.f(S2);
    }

    public List<a> T(a aVar) {
        List<a> T = this.f10001a.T(aVar);
        List<a> T2 = this.f10002b.T(aVar);
        if (T == null || T.isEmpty()) {
            return T2;
        }
        if (T2 == null || T2.isEmpty()) {
            return T;
        }
        ArrayList arrayList = new ArrayList(T.size() + T2.size());
        arrayList.addAll(T);
        arrayList.addAll(T2);
        return arrayList;
    }

    public String U(AnnotatedClass annotatedClass) {
        String U = this.f10001a.U(annotatedClass);
        if (U == null || U.length() == 0) {
            return this.f10002b.U(annotatedClass);
        }
        return U;
    }

    public com.fasterxml.jackson.databind.jsontype.e<?> V(com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotatedClass annotatedClass, JavaType javaType) {
        com.fasterxml.jackson.databind.jsontype.e<?> V = this.f10001a.V(eVar, annotatedClass, javaType);
        if (V == null) {
            return this.f10002b.V(eVar, annotatedClass, javaType);
        }
        return V;
    }

    public m W(d dVar) {
        m W = this.f10001a.W(dVar);
        if (W == null) {
            return this.f10002b.W(dVar);
        }
        return W;
    }

    public Object X(AnnotatedClass annotatedClass) {
        Object X = this.f10001a.X(annotatedClass);
        if (X == null) {
            return this.f10002b.X(annotatedClass);
        }
        return X;
    }

    public Class<?>[] Y(a aVar) {
        Class<?>[] Y = this.f10001a.Y(aVar);
        if (Y == null) {
            return this.f10002b.Y(aVar);
        }
        return Y;
    }

    public com.fasterxml.jackson.databind.n Z(a aVar) {
        com.fasterxml.jackson.databind.n Z;
        com.fasterxml.jackson.databind.n Z2 = this.f10001a.Z(aVar);
        if (Z2 == null) {
            return this.f10002b.Z(aVar);
        }
        if (Z2 != com.fasterxml.jackson.databind.n.f10198d || (Z = this.f10002b.Z(aVar)) == null) {
            return Z2;
        }
        return Z;
    }

    /* access modifiers changed from: protected */
    public Object _explicitClassOrOb(Object obj, Class<?> cls) {
        if (obj == null || obj == cls) {
            return null;
        }
        if (!(obj instanceof Class) || !ClassUtil.H((Class) obj)) {
            return obj;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public boolean _isExplicitClassOrOb(Object obj, Class<?> cls) {
        if (obj == null || obj == cls) {
            return false;
        }
        if (obj instanceof Class) {
            return !ClassUtil.H((Class) obj);
        }
        return true;
    }

    public void a(com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotatedClass annotatedClass, List<BeanPropertyWriter> list) {
        this.f10001a.a(eVar, annotatedClass, list);
        this.f10002b.a(eVar, annotatedClass, list);
    }

    public Boolean a0(a aVar) {
        Boolean a02 = this.f10001a.a0(aVar);
        if (a02 == null) {
            return this.f10002b.a0(aVar);
        }
        return a02;
    }

    public VisibilityChecker<?> b(AnnotatedClass annotatedClass, VisibilityChecker<?> visibilityChecker) {
        return this.f10001a.b(annotatedClass, this.f10002b.b(annotatedClass, visibilityChecker));
    }

    @Deprecated
    public boolean b0(e eVar) {
        return this.f10001a.b0(eVar) || this.f10002b.b0(eVar);
    }

    public Object c(a aVar) {
        Class<f.a> cls = f.a.class;
        Object c10 = this.f10001a.c(aVar);
        if (_isExplicitClassOrOb(c10, cls)) {
            return c10;
        }
        return _explicitClassOrOb(this.f10002b.c(aVar), cls);
    }

    public Boolean c0(a aVar) {
        Boolean c02 = this.f10001a.c0(aVar);
        if (c02 == null) {
            return this.f10002b.c0(aVar);
        }
        return c02;
    }

    public Object d(a aVar) {
        Class<h.a> cls = h.a.class;
        Object d10 = this.f10001a.d(aVar);
        if (_isExplicitClassOrOb(d10, cls)) {
            return d10;
        }
        return _explicitClassOrOb(this.f10002b.d(aVar), cls);
    }

    public Boolean d0(a aVar) {
        Boolean d02 = this.f10001a.d0(aVar);
        if (d02 == null) {
            return this.f10002b.d0(aVar);
        }
        return d02;
    }

    public f.a e(com.fasterxml.jackson.databind.cfg.e<?> eVar, a aVar) {
        f.a e10 = this.f10001a.e(eVar, aVar);
        if (e10 == null) {
            return this.f10002b.e(eVar, aVar);
        }
        return e10;
    }

    @Deprecated
    public boolean e0(e eVar) {
        return this.f10001a.e0(eVar) || this.f10002b.e0(eVar);
    }

    @Deprecated
    public f.a f(a aVar) {
        f.a f10 = this.f10001a.f(aVar);
        if (f10 != null) {
            return f10;
        }
        return this.f10002b.f(aVar);
    }

    @Deprecated
    public boolean f0(a aVar) {
        return this.f10001a.f0(aVar) || this.f10002b.f0(aVar);
    }

    public Enum<?> g(Class<Enum<?>> cls) {
        Enum<?> g10 = this.f10001a.g(cls);
        if (g10 == null) {
            return this.f10002b.g(cls);
        }
        return g10;
    }

    public boolean g0(d dVar) {
        return this.f10001a.g0(dVar) || this.f10002b.g0(dVar);
    }

    public Object h(d dVar) {
        Object h10 = this.f10001a.h(dVar);
        if (h10 == null) {
            return this.f10002b.h(dVar);
        }
        return h10;
    }

    public Boolean h0(d dVar) {
        Boolean h02 = this.f10001a.h0(dVar);
        if (h02 == null) {
            return this.f10002b.h0(dVar);
        }
        return h02;
    }

    public Object i(a aVar) {
        Object i10 = this.f10001a.i(aVar);
        if (i10 == null) {
            return this.f10002b.i(aVar);
        }
        return i10;
    }

    public boolean i0(Annotation annotation) {
        return this.f10001a.i0(annotation) || this.f10002b.i0(annotation);
    }

    public Object j(a aVar) {
        Class<f.a> cls = f.a.class;
        Object j10 = this.f10001a.j(aVar);
        if (_isExplicitClassOrOb(j10, cls)) {
            return j10;
        }
        return _explicitClassOrOb(this.f10002b.j(aVar), cls);
    }

    public Boolean j0(AnnotatedClass annotatedClass) {
        Boolean j02 = this.f10001a.j0(annotatedClass);
        if (j02 == null) {
            return this.f10002b.j0(annotatedClass);
        }
        return j02;
    }

    public String[] k(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        return this.f10001a.k(cls, enumArr, this.f10002b.k(cls, enumArr, strArr));
    }

    public Boolean k0(d dVar) {
        Boolean k02 = this.f10001a.k0(dVar);
        if (k02 == null) {
            return this.f10002b.k0(dVar);
        }
        return k02;
    }

    public Object l(a aVar) {
        Object l10 = this.f10001a.l(aVar);
        if (l10 == null) {
            return this.f10002b.l(aVar);
        }
        return l10;
    }

    public JsonFormat.Value m(a aVar) {
        JsonFormat.Value m10 = this.f10001a.m(aVar);
        JsonFormat.Value m11 = this.f10002b.m(aVar);
        if (m11 == null) {
            return m10;
        }
        return m11.m(m10);
    }

    public JavaType m0(com.fasterxml.jackson.databind.cfg.e<?> eVar, a aVar, JavaType javaType) throws JsonMappingException {
        return this.f10001a.m0(eVar, aVar, this.f10002b.m0(eVar, aVar, javaType));
    }

    public String n(d dVar) {
        String n10 = this.f10001a.n(dVar);
        if (n10 == null) {
            return this.f10002b.n(dVar);
        }
        return n10;
    }

    public JavaType n0(com.fasterxml.jackson.databind.cfg.e<?> eVar, a aVar, JavaType javaType) throws JsonMappingException {
        return this.f10001a.n0(eVar, aVar, this.f10002b.n0(eVar, aVar, javaType));
    }

    public JacksonInject.Value o(d dVar) {
        JacksonInject.Value o10 = this.f10001a.o(dVar);
        if (o10 == null) {
            return this.f10002b.o(dVar);
        }
        return o10;
    }

    public e o0(com.fasterxml.jackson.databind.cfg.e<?> eVar, e eVar2, e eVar3) {
        e o02 = this.f10001a.o0(eVar, eVar2, eVar3);
        if (o02 == null) {
            return this.f10002b.o0(eVar, eVar2, eVar3);
        }
        return o02;
    }

    @Deprecated
    public Object p(d dVar) {
        Object p10 = this.f10001a.p(dVar);
        if (p10 == null) {
            return this.f10002b.p(dVar);
        }
        return p10;
    }

    public Object q(a aVar) {
        Class<i.a> cls = i.a.class;
        Object q10 = this.f10001a.q(aVar);
        if (_isExplicitClassOrOb(q10, cls)) {
            return q10;
        }
        return _explicitClassOrOb(this.f10002b.q(aVar), cls);
    }

    public Object r(a aVar) {
        Class<h.a> cls = h.a.class;
        Object r10 = this.f10001a.r(aVar);
        if (_isExplicitClassOrOb(r10, cls)) {
            return r10;
        }
        return _explicitClassOrOb(this.f10002b.r(aVar), cls);
    }

    public Boolean s(a aVar) {
        Boolean s10 = this.f10001a.s(aVar);
        if (s10 == null) {
            return this.f10002b.s(aVar);
        }
        return s10;
    }

    public com.fasterxml.jackson.databind.n t(a aVar) {
        com.fasterxml.jackson.databind.n t10;
        com.fasterxml.jackson.databind.n t11 = this.f10001a.t(aVar);
        if (t11 == null) {
            return this.f10002b.t(aVar);
        }
        if (t11 != com.fasterxml.jackson.databind.n.f10198d || (t10 = this.f10002b.t(aVar)) == null) {
            return t11;
        }
        return t10;
    }

    public com.fasterxml.jackson.databind.n u(a aVar) {
        com.fasterxml.jackson.databind.n u10;
        com.fasterxml.jackson.databind.n u11 = this.f10001a.u(aVar);
        if (u11 == null) {
            return this.f10002b.u(aVar);
        }
        if (u11 != com.fasterxml.jackson.databind.n.f10198d || (u10 = this.f10002b.u(aVar)) == null) {
            return u11;
        }
        return u10;
    }

    public Object v(AnnotatedClass annotatedClass) {
        Object v10 = this.f10001a.v(annotatedClass);
        if (v10 == null) {
            return this.f10002b.v(annotatedClass);
        }
        return v10;
    }

    public Object w(a aVar) {
        Class<h.a> cls = h.a.class;
        Object w10 = this.f10001a.w(aVar);
        if (_isExplicitClassOrOb(w10, cls)) {
            return w10;
        }
        return _explicitClassOrOb(this.f10002b.w(aVar), cls);
    }

    public o x(a aVar) {
        o x10 = this.f10001a.x(aVar);
        if (x10 == null) {
            return this.f10002b.x(aVar);
        }
        return x10;
    }

    public o y(a aVar, o oVar) {
        return this.f10001a.y(aVar, this.f10002b.y(aVar, oVar));
    }

    public Class<?> z(AnnotatedClass annotatedClass) {
        Class<?> z10 = this.f10001a.z(annotatedClass);
        if (z10 == null) {
            return this.f10002b.z(annotatedClass);
        }
        return z10;
    }
}

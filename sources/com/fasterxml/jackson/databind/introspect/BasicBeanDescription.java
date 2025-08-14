package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.f;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.h;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import r6.e;

public class BasicBeanDescription extends b {

    /* renamed from: j  reason: collision with root package name */
    private static final Class<?>[] f10004j = new Class[0];

    /* renamed from: b  reason: collision with root package name */
    protected final POJOPropertiesCollector f10005b;

    /* renamed from: c  reason: collision with root package name */
    protected final e<?> f10006c;

    /* renamed from: d  reason: collision with root package name */
    protected final AnnotationIntrospector f10007d;

    /* renamed from: e  reason: collision with root package name */
    protected final AnnotatedClass f10008e;

    /* renamed from: f  reason: collision with root package name */
    protected Class<?>[] f10009f;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f10010g;

    /* renamed from: h  reason: collision with root package name */
    protected List<j> f10011h;

    /* renamed from: i  reason: collision with root package name */
    protected o f10012i;

    protected BasicBeanDescription(POJOPropertiesCollector pOJOPropertiesCollector, JavaType javaType, AnnotatedClass annotatedClass) {
        super(javaType);
        this.f10005b = pOJOPropertiesCollector;
        e<?> f10 = pOJOPropertiesCollector.f();
        this.f10006c = f10;
        if (f10 == null) {
            this.f10007d = null;
        } else {
            this.f10007d = f10.g();
        }
        this.f10008e = annotatedClass;
    }

    public static BasicBeanDescription F(POJOPropertiesCollector pOJOPropertiesCollector) {
        return new BasicBeanDescription(pOJOPropertiesCollector);
    }

    public static BasicBeanDescription G(e<?> eVar, JavaType javaType, AnnotatedClass annotatedClass) {
        return new BasicBeanDescription(eVar, javaType, annotatedClass, Collections.emptyList());
    }

    public static BasicBeanDescription H(POJOPropertiesCollector pOJOPropertiesCollector) {
        return new BasicBeanDescription(pOJOPropertiesCollector);
    }

    public boolean A() {
        return this.f10008e.p();
    }

    public Object B(boolean z10) {
        b n10 = this.f10008e.n();
        if (n10 == null) {
            return null;
        }
        if (z10) {
            n10.i(this.f10006c.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        try {
            return n10.b().newInstance(new Object[0]);
        } catch (Exception e10) {
            e = e10;
            while (e.getCause() != null) {
                e = e.getCause();
            }
            ClassUtil.a0(e);
            ClassUtil.c0(e);
            throw new IllegalArgumentException("Failed to instantiate bean of type " + this.f10008e.k().getName() + ": (" + e.getClass().getName() + ") " + ClassUtil.k(e), e);
        }
    }

    public boolean D(j jVar) {
        if (I(jVar.d())) {
            return false;
        }
        _properties().add(jVar);
        return true;
    }

    public j E(n nVar) {
        for (j next : _properties()) {
            if (next.G(nVar)) {
                return next;
            }
        }
        return null;
    }

    public boolean I(n nVar) {
        return E(nVar) != null;
    }

    /* access modifiers changed from: protected */
    public boolean J(e eVar) {
        Class<?> x10;
        if (!s().isAssignableFrom(eVar.D())) {
            return false;
        }
        f.a e10 = this.f10007d.e(this.f10006c, eVar);
        if (e10 != null && e10 != f.a.DISABLED) {
            return true;
        }
        String d10 = eVar.d();
        if ("valueOf".equals(d10) && eVar.v() == 1) {
            return true;
        }
        if (!"fromString".equals(d10) || eVar.v() != 1 || ((x10 = eVar.x(0)) != String.class && !CharSequence.class.isAssignableFrom(x10))) {
            return false;
        }
        return true;
    }

    public boolean K(String str) {
        Iterator<j> it = _properties().iterator();
        while (it.hasNext()) {
            if (it.next().getName().equals(str)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public h<Object, Object> _createConverter(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj instanceof Class) {
            Class<h.a> cls = (Class) obj;
            if (cls == h.a.class || ClassUtil.H(cls)) {
                return null;
            }
            if (h.class.isAssignableFrom(cls)) {
                this.f10006c.u();
                return (h) ClassUtil.h(cls, this.f10006c.b());
            }
            throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
        }
        throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public n _findCreatorPropertyName(g gVar) {
        String n10;
        n t10 = this.f10007d.t(gVar);
        if ((t10 == null || t10.h()) && (n10 = this.f10007d.n(gVar)) != null && !n10.isEmpty()) {
            return n.a(n10);
        }
        return t10;
    }

    @Deprecated
    public LinkedHashMap<String, c> _findPropertyFields(Collection<String> collection, boolean z10) {
        LinkedHashMap<String, c> linkedHashMap = new LinkedHashMap<>();
        for (j next : _properties()) {
            c v10 = next.v();
            if (v10 != null) {
                String name = next.getName();
                if (collection == null || !collection.contains(name)) {
                    linkedHashMap.put(name, v10);
                }
            }
        }
        return linkedHashMap;
    }

    /* access modifiers changed from: protected */
    public List<j> _properties() {
        if (this.f10011h == null) {
            this.f10011h = this.f10005b.l();
        }
        return this.f10011h;
    }

    public d a() throws IllegalArgumentException {
        d dVar;
        POJOPropertiesCollector pOJOPropertiesCollector = this.f10005b;
        if (pOJOPropertiesCollector == null) {
            dVar = null;
        } else {
            dVar = pOJOPropertiesCollector.b();
        }
        if (dVar != null) {
            if (!Map.class.isAssignableFrom(dVar.e())) {
                throw new IllegalArgumentException("Invalid 'any-getter' annotation on method " + dVar.d() + "(): return type is not instance of java.util.Map");
            }
        }
        return dVar;
    }

    public d b() throws IllegalArgumentException {
        POJOPropertiesCollector pOJOPropertiesCollector = this.f10005b;
        if (pOJOPropertiesCollector == null) {
            return null;
        }
        e d10 = pOJOPropertiesCollector.d();
        if (d10 != null) {
            Class<?> x10 = d10.x(0);
            if (x10 == String.class || x10 == Object.class) {
                return d10;
            }
            throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on method '%s()': first argument not of type String or Object, but %s", new Object[]{d10.d(), x10.getName()}));
        }
        d c10 = this.f10005b.c();
        if (c10 == null) {
            return null;
        }
        if (Map.class.isAssignableFrom(c10.e())) {
            return c10;
        }
        throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on field '%s': type is not instance of java.util.Map", new Object[]{c10.d()}));
    }

    public List<j> c() {
        ArrayList arrayList = null;
        HashSet hashSet = null;
        for (j next : _properties()) {
            AnnotationIntrospector.a q10 = next.q();
            if (q10 != null && q10.c()) {
                String b10 = q10.b();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashSet = new HashSet();
                    hashSet.add(b10);
                } else if (!hashSet.add(b10)) {
                    throw new IllegalArgumentException("Multiple back-reference properties with name '" + b10 + "'");
                }
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public b d() {
        return this.f10008e.n();
    }

    public Class<?>[] e() {
        Class<?>[] clsArr;
        if (!this.f10010g) {
            this.f10010g = true;
            AnnotationIntrospector annotationIntrospector = this.f10007d;
            if (annotationIntrospector == null) {
                clsArr = null;
            } else {
                clsArr = annotationIntrospector.Y(this.f10008e);
            }
            if (clsArr == null && !this.f10006c.C(j.DEFAULT_VIEW_INCLUSION)) {
                clsArr = f10004j;
            }
            this.f10009f = clsArr;
        }
        return this.f10009f;
    }

    public h<Object, Object> f() {
        AnnotationIntrospector annotationIntrospector = this.f10007d;
        if (annotationIntrospector == null) {
            return null;
        }
        return _createConverter(annotationIntrospector.i(this.f10008e));
    }

    public JsonFormat.Value g(JsonFormat.Value value) {
        JsonFormat.Value m10;
        AnnotationIntrospector annotationIntrospector = this.f10007d;
        if (!(annotationIntrospector == null || (m10 = annotationIntrospector.m(this.f10008e)) == null)) {
            if (value == null) {
                value = m10;
            } else {
                value = value.m(m10);
            }
        }
        JsonFormat.Value o10 = this.f10006c.o(this.f10008e.e());
        if (o10 == null) {
            return value;
        }
        if (value == null) {
            return o10;
        }
        return value.m(o10);
    }

    public Method h(Class<?>... clsArr) {
        for (e next : this.f10008e.o()) {
            if (J(next) && next.v() == 1) {
                Class<?> x10 = next.x(0);
                for (Class<?> isAssignableFrom : clsArr) {
                    if (x10.isAssignableFrom(isAssignableFrom)) {
                        return next.b();
                    }
                }
                continue;
            }
        }
        return null;
    }

    public Map<Object, d> i() {
        POJOPropertiesCollector pOJOPropertiesCollector = this.f10005b;
        if (pOJOPropertiesCollector != null) {
            return pOJOPropertiesCollector.h();
        }
        return Collections.emptyMap();
    }

    public d j() {
        POJOPropertiesCollector pOJOPropertiesCollector = this.f10005b;
        if (pOJOPropertiesCollector == null) {
            return null;
        }
        return pOJOPropertiesCollector.i();
    }

    @Deprecated
    public e k() {
        POJOPropertiesCollector pOJOPropertiesCollector = this.f10005b;
        if (pOJOPropertiesCollector == null) {
            return null;
        }
        return pOJOPropertiesCollector.j();
    }

    public e l(String str, Class<?>[] clsArr) {
        return this.f10008e.j(str, clsArr);
    }

    public Class<?> m() {
        AnnotationIntrospector annotationIntrospector = this.f10007d;
        if (annotationIntrospector == null) {
            return null;
        }
        return annotationIntrospector.z(this.f10008e);
    }

    public e.a n() {
        AnnotationIntrospector annotationIntrospector = this.f10007d;
        if (annotationIntrospector == null) {
            return null;
        }
        return annotationIntrospector.A(this.f10008e);
    }

    public List<j> o() {
        return _properties();
    }

    public n.b p(n.b bVar) {
        n.b H;
        AnnotationIntrospector annotationIntrospector = this.f10007d;
        if (annotationIntrospector == null || (H = annotationIntrospector.H(this.f10008e)) == null) {
            return bVar;
        }
        if (bVar == null) {
            return H;
        }
        return bVar.m(H);
    }

    public h<Object, Object> q() {
        AnnotationIntrospector annotationIntrospector = this.f10007d;
        if (annotationIntrospector == null) {
            return null;
        }
        return _createConverter(annotationIntrospector.N(this.f10008e));
    }

    public Constructor<?> r(Class<?>... clsArr) {
        for (b next : this.f10008e.m()) {
            if (next.v() == 1) {
                Class<?> x10 = next.x(0);
                for (Class<?> cls : clsArr) {
                    if (cls == x10) {
                        return next.b();
                    }
                }
                continue;
            }
        }
        return null;
    }

    public com.fasterxml.jackson.databind.util.b t() {
        return this.f10008e.l();
    }

    public AnnotatedClass u() {
        return this.f10008e;
    }

    public List<b> v() {
        return this.f10008e.m();
    }

    public List<e> w() {
        List<e> o10 = this.f10008e.o();
        if (o10.isEmpty()) {
            return o10;
        }
        ArrayList arrayList = null;
        for (e next : o10) {
            if (J(next)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(next);
            }
        }
        if (arrayList == null) {
            return Collections.emptyList();
        }
        return arrayList;
    }

    public Set<String> x() {
        Set<String> set;
        POJOPropertiesCollector pOJOPropertiesCollector = this.f10005b;
        if (pOJOPropertiesCollector == null) {
            set = null;
        } else {
            set = pOJOPropertiesCollector.g();
        }
        if (set == null) {
            return Collections.emptySet();
        }
        return set;
    }

    public o y() {
        return this.f10012i;
    }

    protected BasicBeanDescription(com.fasterxml.jackson.databind.cfg.e<?> eVar, JavaType javaType, AnnotatedClass annotatedClass, List<j> list) {
        super(javaType);
        this.f10005b = null;
        this.f10006c = eVar;
        if (eVar == null) {
            this.f10007d = null;
        } else {
            this.f10007d = eVar.g();
        }
        this.f10008e = annotatedClass;
        this.f10011h = list;
    }

    protected BasicBeanDescription(POJOPropertiesCollector pOJOPropertiesCollector) {
        this(pOJOPropertiesCollector, pOJOPropertiesCollector.n(), pOJOPropertiesCollector.e());
        this.f10012i = pOJOPropertiesCollector.k();
    }
}

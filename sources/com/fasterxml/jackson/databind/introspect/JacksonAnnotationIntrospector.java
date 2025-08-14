package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.a0;
import com.fasterxml.jackson.annotation.b;
import com.fasterxml.jackson.annotation.b0;
import com.fasterxml.jackson.annotation.e;
import com.fasterxml.jackson.annotation.f;
import com.fasterxml.jackson.annotation.f0;
import com.fasterxml.jackson.annotation.g;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.annotation.o;
import com.fasterxml.jackson.annotation.p;
import com.fasterxml.jackson.annotation.q;
import com.fasterxml.jackson.annotation.r;
import com.fasterxml.jackson.annotation.s;
import com.fasterxml.jackson.annotation.t;
import com.fasterxml.jackson.annotation.u;
import com.fasterxml.jackson.annotation.v;
import com.fasterxml.jackson.annotation.w;
import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.annotation.y;
import com.fasterxml.jackson.annotation.z;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.jsontype.impl.d;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.std.l;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.h;
import com.fasterxml.jackson.databind.util.k;
import com.fasterxml.jackson.databind.util.m;
import java.io.Closeable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import r6.b;
import r6.c;
import r6.e;
import r6.f;
import r6.i;

public class JacksonAnnotationIntrospector extends AnnotationIntrospector {

    /* renamed from: c  reason: collision with root package name */
    private static final Class<? extends Annotation>[] f10021c = {f.class, b0.class, JsonFormat.class, x.class, t.class, z.class, e.class, o.class};

    /* renamed from: d  reason: collision with root package name */
    private static final Class<? extends Annotation>[] f10022d = {c.class, b0.class, JsonFormat.class, x.class, z.class, e.class, o.class, p.class};

    /* renamed from: e  reason: collision with root package name */
    private static final com.fasterxml.jackson.databind.ext.a f10023e;
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected transient k<Class<?>, Boolean> f10024a = new k<>(48, 48);

    /* renamed from: b  reason: collision with root package name */
    protected boolean f10025b = true;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10026a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                r6.f$a[] r0 = r6.f.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10026a = r0
                r6.f$a r1 = r6.f.a.ALWAYS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10026a     // Catch:{ NoSuchFieldError -> 0x001d }
                r6.f$a r1 = r6.f.a.NON_NULL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10026a     // Catch:{ NoSuchFieldError -> 0x0028 }
                r6.f$a r1 = r6.f.a.NON_DEFAULT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10026a     // Catch:{ NoSuchFieldError -> 0x0033 }
                r6.f$a r1 = r6.f.a.NON_EMPTY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10026a     // Catch:{ NoSuchFieldError -> 0x003e }
                r6.f$a r1 = r6.f.a.DEFAULT_INCLUSION     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector.a.<clinit>():void");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Class<? extends java.lang.annotation.Annotation>[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Class<? extends java.lang.annotation.Annotation>[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 8
            java.lang.Class[] r1 = new java.lang.Class[r0]
            java.lang.Class<r6.f> r2 = r6.f.class
            r3 = 0
            r1[r3] = r2
            java.lang.Class<com.fasterxml.jackson.annotation.b0> r2 = com.fasterxml.jackson.annotation.b0.class
            r4 = 1
            r1[r4] = r2
            java.lang.Class<com.fasterxml.jackson.annotation.JsonFormat> r2 = com.fasterxml.jackson.annotation.JsonFormat.class
            r5 = 2
            r1[r5] = r2
            java.lang.Class<com.fasterxml.jackson.annotation.x> r2 = com.fasterxml.jackson.annotation.x.class
            r6 = 3
            r1[r6] = r2
            java.lang.Class<com.fasterxml.jackson.annotation.t> r2 = com.fasterxml.jackson.annotation.t.class
            r7 = 4
            r1[r7] = r2
            java.lang.Class<com.fasterxml.jackson.annotation.z> r2 = com.fasterxml.jackson.annotation.z.class
            r8 = 5
            r1[r8] = r2
            java.lang.Class<com.fasterxml.jackson.annotation.e> r2 = com.fasterxml.jackson.annotation.e.class
            r9 = 6
            r1[r9] = r2
            java.lang.Class<com.fasterxml.jackson.annotation.o> r2 = com.fasterxml.jackson.annotation.o.class
            r10 = 7
            r1[r10] = r2
            f10021c = r1
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.Class<r6.c> r1 = r6.c.class
            r0[r3] = r1
            java.lang.Class<com.fasterxml.jackson.annotation.b0> r1 = com.fasterxml.jackson.annotation.b0.class
            r0[r4] = r1
            java.lang.Class<com.fasterxml.jackson.annotation.JsonFormat> r1 = com.fasterxml.jackson.annotation.JsonFormat.class
            r0[r5] = r1
            java.lang.Class<com.fasterxml.jackson.annotation.x> r1 = com.fasterxml.jackson.annotation.x.class
            r0[r6] = r1
            java.lang.Class<com.fasterxml.jackson.annotation.z> r1 = com.fasterxml.jackson.annotation.z.class
            r0[r7] = r1
            java.lang.Class<com.fasterxml.jackson.annotation.e> r1 = com.fasterxml.jackson.annotation.e.class
            r0[r8] = r1
            java.lang.Class<com.fasterxml.jackson.annotation.o> r1 = com.fasterxml.jackson.annotation.o.class
            r0[r9] = r1
            java.lang.Class<com.fasterxml.jackson.annotation.p> r1 = com.fasterxml.jackson.annotation.p.class
            r0[r10] = r1
            f10022d = r0
            com.fasterxml.jackson.databind.ext.a r0 = com.fasterxml.jackson.databind.ext.a.f()     // Catch:{ all -> 0x0057 }
            goto L_0x0058
        L_0x0057:
            r0 = 0
        L_0x0058:
            f10023e = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector.<clinit>():void");
    }

    private final Boolean _findSortAlpha(a aVar) {
        s sVar = (s) _findAnnotation(aVar, s.class);
        if (sVar == null || !sVar.alphabetic()) {
            return null;
        }
        return Boolean.TRUE;
    }

    private boolean _primitiveAndWrapper(Class<?> cls, Class<?> cls2) {
        if (cls.isPrimitive()) {
            if (cls == ClassUtil.U(cls2)) {
                return true;
            }
            return false;
        } else if (!cls2.isPrimitive() || cls2 != ClassUtil.U(cls)) {
            return false;
        } else {
            return true;
        }
    }

    private n.b _refinePropertyInclusion(a aVar, n.b bVar) {
        f fVar = (f) _findAnnotation(aVar, f.class);
        if (fVar != null) {
            int i10 = a.f10026a[fVar.include().ordinal()];
            if (i10 == 1) {
                return bVar.n(n.a.ALWAYS);
            }
            if (i10 == 2) {
                return bVar.n(n.a.NON_NULL);
            }
            if (i10 == 3) {
                return bVar.n(n.a.NON_DEFAULT);
            }
            if (i10 == 4) {
                return bVar.n(n.a.NON_EMPTY);
            }
        }
        return bVar;
    }

    public e.a A(AnnotatedClass annotatedClass) {
        r6.e eVar = (r6.e) _findAnnotation(annotatedClass, r6.e.class);
        if (eVar == null) {
            return null;
        }
        return new e.a(eVar);
    }

    public q.a B(a aVar) {
        q qVar = (q) _findAnnotation(aVar, q.class);
        if (qVar != null) {
            return qVar.access();
        }
        return null;
    }

    public List<com.fasterxml.jackson.databind.n> C(a aVar) {
        b bVar = (b) _findAnnotation(aVar, b.class);
        if (bVar == null) {
            return null;
        }
        if (r0 == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(r0);
        for (String a10 : bVar.value()) {
            arrayList.add(com.fasterxml.jackson.databind.n.a(a10));
        }
        return arrayList;
    }

    public com.fasterxml.jackson.databind.jsontype.e<?> D(com.fasterxml.jackson.databind.cfg.e<?> eVar, d dVar, JavaType javaType) {
        if (javaType.k() != null) {
            return _findTypeResolver(eVar, dVar, javaType);
        }
        throw new IllegalArgumentException("Must call method with a container or reference type (got " + javaType + ")");
    }

    public String E(a aVar) {
        q qVar = (q) _findAnnotation(aVar, q.class);
        if (qVar == null) {
            return null;
        }
        String defaultValue = qVar.defaultValue();
        if (defaultValue.isEmpty()) {
            return null;
        }
        return defaultValue;
    }

    public String F(a aVar) {
        r rVar = (r) _findAnnotation(aVar, r.class);
        if (rVar == null) {
            return null;
        }
        return rVar.value();
    }

    public JsonIgnoreProperties.Value G(a aVar) {
        JsonIgnoreProperties jsonIgnoreProperties = (JsonIgnoreProperties) _findAnnotation(aVar, JsonIgnoreProperties.class);
        if (jsonIgnoreProperties == null) {
            return JsonIgnoreProperties.Value.b();
        }
        return JsonIgnoreProperties.Value.e(jsonIgnoreProperties);
    }

    public n.b H(a aVar) {
        n.b bVar;
        n nVar = (n) _findAnnotation(aVar, n.class);
        if (nVar == null) {
            bVar = n.b.c();
        } else {
            bVar = n.b.d(nVar);
        }
        if (bVar.h() == n.a.USE_DEFAULTS) {
            return _refinePropertyInclusion(aVar, bVar);
        }
        return bVar;
    }

    public Integer I(a aVar) {
        int index;
        q qVar = (q) _findAnnotation(aVar, q.class);
        if (qVar == null || (index = qVar.index()) == -1) {
            return null;
        }
        return Integer.valueOf(index);
    }

    public com.fasterxml.jackson.databind.jsontype.e<?> J(com.fasterxml.jackson.databind.cfg.e<?> eVar, d dVar, JavaType javaType) {
        if (javaType.C() || javaType.b()) {
            return null;
        }
        return _findTypeResolver(eVar, dVar, javaType);
    }

    public AnnotationIntrospector.a K(d dVar) {
        o oVar = (o) _findAnnotation(dVar, o.class);
        if (oVar != null) {
            return AnnotationIntrospector.a.e(oVar.value());
        }
        com.fasterxml.jackson.annotation.e eVar = (com.fasterxml.jackson.annotation.e) _findAnnotation(dVar, com.fasterxml.jackson.annotation.e.class);
        if (eVar != null) {
            return AnnotationIntrospector.a.a(eVar.value());
        }
        return null;
    }

    public com.fasterxml.jackson.databind.n L(AnnotatedClass annotatedClass) {
        u uVar = (u) _findAnnotation(annotatedClass, u.class);
        String str = null;
        if (uVar == null) {
            return null;
        }
        String namespace = uVar.namespace();
        if (namespace == null || namespace.length() != 0) {
            str = namespace;
        }
        return com.fasterxml.jackson.databind.n.b(uVar.value(), str);
    }

    public Object M(d dVar) {
        f fVar = (f) _findAnnotation(dVar, f.class);
        if (fVar == null) {
            return null;
        }
        return _classIfExplicit(fVar.contentConverter(), h.a.class);
    }

    public Object N(a aVar) {
        f fVar = (f) _findAnnotation(aVar, f.class);
        if (fVar == null) {
            return null;
        }
        return _classIfExplicit(fVar.converter(), h.a.class);
    }

    public String[] O(AnnotatedClass annotatedClass) {
        s sVar = (s) _findAnnotation(annotatedClass, s.class);
        if (sVar == null) {
            return null;
        }
        return sVar.value();
    }

    public Boolean P(a aVar) {
        return _findSortAlpha(aVar);
    }

    public f.b Q(a aVar) {
        f fVar = (f) _findAnnotation(aVar, f.class);
        if (fVar == null) {
            return null;
        }
        return fVar.typing();
    }

    public Object R(a aVar) {
        Class<? extends com.fasterxml.jackson.databind.h> using;
        f fVar = (f) _findAnnotation(aVar, f.class);
        if (fVar != null && (using = fVar.using()) != h.a.class) {
            return using;
        }
        t tVar = (t) _findAnnotation(aVar, t.class);
        if (tVar == null || !tVar.value()) {
            return null;
        }
        return new l(aVar.e());
    }

    public JsonSetter.Value S(a aVar) {
        return JsonSetter.Value.c((JsonSetter) _findAnnotation(aVar, JsonSetter.class));
    }

    public List<com.fasterxml.jackson.databind.jsontype.a> T(a aVar) {
        v vVar = (v) _findAnnotation(aVar, v.class);
        if (vVar == null) {
            return null;
        }
        v.a[] value = vVar.value();
        ArrayList arrayList = new ArrayList(value.length);
        for (v.a aVar2 : value) {
            arrayList.add(new com.fasterxml.jackson.databind.jsontype.a(aVar2.value(), aVar2.name()));
        }
        return arrayList;
    }

    public String U(AnnotatedClass annotatedClass) {
        y yVar = (y) _findAnnotation(annotatedClass, y.class);
        if (yVar == null) {
            return null;
        }
        return yVar.value();
    }

    public com.fasterxml.jackson.databind.jsontype.e<?> V(com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotatedClass annotatedClass, JavaType javaType) {
        return _findTypeResolver(eVar, annotatedClass, javaType);
    }

    public m W(d dVar) {
        z zVar = (z) _findAnnotation(dVar, z.class);
        if (zVar == null || !zVar.enabled()) {
            return null;
        }
        return m.b(zVar.prefix(), zVar.suffix());
    }

    public Object X(AnnotatedClass annotatedClass) {
        i iVar = (i) _findAnnotation(annotatedClass, i.class);
        if (iVar == null) {
            return null;
        }
        return iVar.value();
    }

    public Class<?>[] Y(a aVar) {
        b0 b0Var = (b0) _findAnnotation(aVar, b0.class);
        if (b0Var == null) {
            return null;
        }
        return b0Var.value();
    }

    /* access modifiers changed from: protected */
    public Class<?> _classIfExplicit(Class<?> cls) {
        if (cls == null || ClassUtil.H(cls)) {
            return null;
        }
        return cls;
    }

    /* access modifiers changed from: protected */
    public d _constructNoTypeResolverBuilder() {
        return d.n();
    }

    /* access modifiers changed from: protected */
    public d _constructStdTypeResolverBuilder() {
        return new d();
    }

    /* access modifiers changed from: protected */
    public BeanPropertyWriter _constructVirtualProperty(b.a aVar, com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotatedClass annotatedClass, JavaType javaType) {
        com.fasterxml.jackson.databind.m mVar = aVar.required() ? com.fasterxml.jackson.databind.m.f10171h : com.fasterxml.jackson.databind.m.f10172i;
        String value = aVar.value();
        com.fasterxml.jackson.databind.n _propertyName = _propertyName(aVar.propName(), aVar.propNamespace());
        if (!_propertyName.e()) {
            _propertyName = com.fasterxml.jackson.databind.n.a(value);
        }
        return com.fasterxml.jackson.databind.ser.impl.a.B(value, com.fasterxml.jackson.databind.util.p.M(eVar, new r(annotatedClass, annotatedClass.e(), value, javaType), _propertyName, mVar, aVar.include()), annotatedClass.l(), javaType);
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.n _findConstructorName(a aVar) {
        com.fasterxml.jackson.databind.ext.a aVar2;
        com.fasterxml.jackson.databind.n a10;
        if (!(aVar instanceof g)) {
            return null;
        }
        g gVar = (g) aVar;
        if (gVar.r() == null || (aVar2 = f10023e) == null || (a10 = aVar2.a(gVar)) == null) {
            return null;
        }
        return a10;
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [com.fasterxml.jackson.databind.cfg.e<?>, com.fasterxml.jackson.databind.cfg.e] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.jsontype.e<?> _findTypeResolver(com.fasterxml.jackson.databind.cfg.e<?> r5, com.fasterxml.jackson.databind.introspect.a r6, com.fasterxml.jackson.databind.JavaType r7) {
        /*
            r4 = this;
            java.lang.Class<com.fasterxml.jackson.annotation.x> r0 = com.fasterxml.jackson.annotation.x.class
            java.lang.annotation.Annotation r0 = r4._findAnnotation(r6, r0)
            com.fasterxml.jackson.annotation.x r0 = (com.fasterxml.jackson.annotation.x) r0
            java.lang.Class<r6.h> r1 = r6.h.class
            java.lang.annotation.Annotation r1 = r4._findAnnotation(r6, r1)
            r6.h r1 = (r6.h) r1
            r2 = 0
            if (r1 == 0) goto L_0x001f
            if (r0 != 0) goto L_0x0016
            return r2
        L_0x0016:
            java.lang.Class r1 = r1.value()
            com.fasterxml.jackson.databind.jsontype.e r1 = r5.F(r6, r1)
            goto L_0x0033
        L_0x001f:
            if (r0 != 0) goto L_0x0022
            return r2
        L_0x0022:
            com.fasterxml.jackson.annotation.x$b r1 = r0.use()
            com.fasterxml.jackson.annotation.x$b r3 = com.fasterxml.jackson.annotation.x.b.NONE
            if (r1 != r3) goto L_0x002f
            com.fasterxml.jackson.databind.jsontype.impl.d r5 = r4._constructNoTypeResolverBuilder()
            return r5
        L_0x002f:
            com.fasterxml.jackson.databind.jsontype.impl.d r1 = r4._constructStdTypeResolverBuilder()
        L_0x0033:
            java.lang.Class<r6.g> r3 = r6.g.class
            java.lang.annotation.Annotation r3 = r4._findAnnotation(r6, r3)
            r6.g r3 = (r6.g) r3
            if (r3 != 0) goto L_0x003e
            goto L_0x0046
        L_0x003e:
            java.lang.Class r2 = r3.value()
            com.fasterxml.jackson.databind.jsontype.d r2 = r5.E(r6, r2)
        L_0x0046:
            if (r2 == 0) goto L_0x004b
            r2.c(r7)
        L_0x004b:
            com.fasterxml.jackson.annotation.x$b r5 = r0.use()
            com.fasterxml.jackson.databind.jsontype.e r5 = r1.c(r5, r2)
            com.fasterxml.jackson.annotation.x$a r7 = r0.include()
            com.fasterxml.jackson.annotation.x$a r1 = com.fasterxml.jackson.annotation.x.a.EXTERNAL_PROPERTY
            if (r7 != r1) goto L_0x0061
            boolean r6 = r6 instanceof com.fasterxml.jackson.databind.introspect.AnnotatedClass
            if (r6 == 0) goto L_0x0061
            com.fasterxml.jackson.annotation.x$a r7 = com.fasterxml.jackson.annotation.x.a.PROPERTY
        L_0x0061:
            com.fasterxml.jackson.databind.jsontype.e r5 = r5.g(r7)
            java.lang.String r6 = r0.property()
            com.fasterxml.jackson.databind.jsontype.e r5 = r5.d(r6)
            java.lang.Class r6 = r0.defaultImpl()
            java.lang.Class<com.fasterxml.jackson.annotation.x$c> r7 = com.fasterxml.jackson.annotation.x.c.class
            if (r6 == r7) goto L_0x007f
            boolean r7 = r6.isAnnotation()
            if (r7 != 0) goto L_0x007f
            com.fasterxml.jackson.databind.jsontype.e r5 = r5.e(r6)
        L_0x007f:
            boolean r6 = r0.visible()
            com.fasterxml.jackson.databind.jsontype.e r5 = r5.a(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector._findTypeResolver(com.fasterxml.jackson.databind.cfg.e, com.fasterxml.jackson.databind.introspect.a, com.fasterxml.jackson.databind.JavaType):com.fasterxml.jackson.databind.jsontype.e");
    }

    /* access modifiers changed from: protected */
    public boolean _isIgnorable(a aVar) {
        Boolean b10;
        com.fasterxml.jackson.annotation.l lVar = (com.fasterxml.jackson.annotation.l) _findAnnotation(aVar, com.fasterxml.jackson.annotation.l.class);
        if (lVar != null) {
            return lVar.value();
        }
        com.fasterxml.jackson.databind.ext.a aVar2 = f10023e;
        if (aVar2 == null || (b10 = aVar2.b(aVar)) == null) {
            return false;
        }
        return b10.booleanValue();
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.n _propertyName(String str, String str2) {
        if (str.isEmpty()) {
            return com.fasterxml.jackson.databind.n.f10198d;
        }
        if (str2 == null || str2.isEmpty()) {
            return com.fasterxml.jackson.databind.n.a(str);
        }
        return com.fasterxml.jackson.databind.n.b(str, str2);
    }

    public void a(com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotatedClass annotatedClass, List<BeanPropertyWriter> list) {
        r6.b bVar = (r6.b) _findAnnotation(annotatedClass, r6.b.class);
        if (bVar != null) {
            boolean prepend = bVar.prepend();
            JavaType javaType = null;
            b.a[] attrs = bVar.attrs();
            int length = attrs.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (javaType == null) {
                    javaType = eVar.f(Object.class);
                }
                BeanPropertyWriter _constructVirtualProperty = _constructVirtualProperty(attrs[i10], eVar, annotatedClass, javaType);
                if (prepend) {
                    list.add(i10, _constructVirtualProperty);
                } else {
                    list.add(_constructVirtualProperty);
                }
            }
            b.C0197b[] props = bVar.props();
            int length2 = props.length;
            for (int i11 = 0; i11 < length2; i11++) {
                BeanPropertyWriter _constructVirtualProperty2 = _constructVirtualProperty(props[i11], eVar, annotatedClass);
                if (prepend) {
                    list.add(i11, _constructVirtualProperty2);
                } else {
                    list.add(_constructVirtualProperty2);
                }
            }
        }
    }

    public Boolean a0(a aVar) {
        com.fasterxml.jackson.annotation.c cVar = (com.fasterxml.jackson.annotation.c) _findAnnotation(aVar, com.fasterxml.jackson.annotation.c.class);
        if (cVar == null) {
            return null;
        }
        return Boolean.valueOf(cVar.enabled());
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [com.fasterxml.jackson.databind.introspect.VisibilityChecker, com.fasterxml.jackson.databind.introspect.VisibilityChecker<?>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.introspect.VisibilityChecker<?> b(com.fasterxml.jackson.databind.introspect.AnnotatedClass r2, com.fasterxml.jackson.databind.introspect.VisibilityChecker<?> r3) {
        /*
            r1 = this;
            java.lang.Class<com.fasterxml.jackson.annotation.JsonAutoDetect> r0 = com.fasterxml.jackson.annotation.JsonAutoDetect.class
            java.lang.annotation.Annotation r2 = r1._findAnnotation(r2, r0)
            com.fasterxml.jackson.annotation.JsonAutoDetect r2 = (com.fasterxml.jackson.annotation.JsonAutoDetect) r2
            if (r2 != 0) goto L_0x000b
            goto L_0x000f
        L_0x000b:
            com.fasterxml.jackson.databind.introspect.VisibilityChecker r3 = r3.i(r2)
        L_0x000f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector.b(com.fasterxml.jackson.databind.introspect.AnnotatedClass, com.fasterxml.jackson.databind.introspect.VisibilityChecker):com.fasterxml.jackson.databind.introspect.VisibilityChecker");
    }

    @Deprecated
    public boolean b0(e eVar) {
        return _hasAnnotation(eVar, com.fasterxml.jackson.annotation.c.class);
    }

    public Object c(a aVar) {
        Class<? extends com.fasterxml.jackson.databind.f> contentUsing;
        c cVar = (c) _findAnnotation(aVar, c.class);
        if (cVar == null || (contentUsing = cVar.contentUsing()) == f.a.class) {
            return null;
        }
        return contentUsing;
    }

    public Boolean c0(a aVar) {
        com.fasterxml.jackson.annotation.d dVar = (com.fasterxml.jackson.annotation.d) _findAnnotation(aVar, com.fasterxml.jackson.annotation.d.class);
        if (dVar == null) {
            return null;
        }
        return Boolean.valueOf(dVar.enabled());
    }

    public Object d(a aVar) {
        Class<? extends com.fasterxml.jackson.databind.h> contentUsing;
        r6.f fVar = (r6.f) _findAnnotation(aVar, r6.f.class);
        if (fVar == null || (contentUsing = fVar.contentUsing()) == h.a.class) {
            return null;
        }
        return contentUsing;
    }

    public Boolean d0(a aVar) {
        a0 a0Var = (a0) _findAnnotation(aVar, a0.class);
        if (a0Var == null) {
            return null;
        }
        return Boolean.valueOf(a0Var.value());
    }

    public f.a e(com.fasterxml.jackson.databind.cfg.e<?> eVar, a aVar) {
        com.fasterxml.jackson.databind.ext.a aVar2;
        Boolean e10;
        com.fasterxml.jackson.annotation.f fVar = (com.fasterxml.jackson.annotation.f) _findAnnotation(aVar, com.fasterxml.jackson.annotation.f.class);
        if (fVar != null) {
            return fVar.mode();
        }
        if (!this.f10025b || !eVar.C(j.INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES) || !(aVar instanceof b) || (aVar2 = f10023e) == null || (e10 = aVar2.e(aVar)) == null || !e10.booleanValue()) {
            return null;
        }
        return f.a.PROPERTIES;
    }

    @Deprecated
    public boolean e0(e eVar) {
        a0 a0Var = (a0) _findAnnotation(eVar, a0.class);
        if (a0Var == null || !a0Var.value()) {
            return false;
        }
        return true;
    }

    @Deprecated
    public f.a f(a aVar) {
        com.fasterxml.jackson.annotation.f fVar = (com.fasterxml.jackson.annotation.f) _findAnnotation(aVar, com.fasterxml.jackson.annotation.f.class);
        if (fVar == null) {
            return null;
        }
        return fVar.mode();
    }

    @Deprecated
    public boolean f0(a aVar) {
        com.fasterxml.jackson.databind.ext.a aVar2;
        Boolean e10;
        com.fasterxml.jackson.annotation.f fVar = (com.fasterxml.jackson.annotation.f) _findAnnotation(aVar, com.fasterxml.jackson.annotation.f.class);
        if (fVar != null) {
            if (fVar.mode() != f.a.DISABLED) {
                return true;
            }
            return false;
        } else if (!this.f10025b || !(aVar instanceof b) || (aVar2 = f10023e) == null || (e10 = aVar2.e(aVar)) == null) {
            return false;
        } else {
            return e10.booleanValue();
        }
    }

    public Enum<?> g(Class<Enum<?>> cls) {
        return ClassUtil.r(cls, g.class);
    }

    public boolean g0(d dVar) {
        return _isIgnorable(dVar);
    }

    public Object h(d dVar) {
        c cVar = (c) _findAnnotation(dVar, c.class);
        if (cVar == null) {
            return null;
        }
        return _classIfExplicit(cVar.contentConverter(), h.a.class);
    }

    public Boolean h0(d dVar) {
        q qVar = (q) _findAnnotation(dVar, q.class);
        if (qVar != null) {
            return Boolean.valueOf(qVar.required());
        }
        return null;
    }

    public Object i(a aVar) {
        c cVar = (c) _findAnnotation(aVar, c.class);
        if (cVar == null) {
            return null;
        }
        return _classIfExplicit(cVar.converter(), h.a.class);
    }

    public boolean i0(Annotation annotation) {
        boolean z10;
        Class<? extends Annotation> annotationType = annotation.annotationType();
        Boolean b10 = this.f10024a.b(annotationType);
        if (b10 == null) {
            if (annotationType.getAnnotation(com.fasterxml.jackson.annotation.a.class) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            b10 = Boolean.valueOf(z10);
            this.f10024a.d(annotationType, b10);
        }
        return b10.booleanValue();
    }

    public Object j(a aVar) {
        Class<? extends com.fasterxml.jackson.databind.f> using;
        c cVar = (c) _findAnnotation(aVar, c.class);
        if (cVar == null || (using = cVar.using()) == f.a.class) {
            return null;
        }
        return using;
    }

    public Boolean j0(AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.annotation.m mVar = (com.fasterxml.jackson.annotation.m) _findAnnotation(annotatedClass, com.fasterxml.jackson.annotation.m.class);
        if (mVar == null) {
            return null;
        }
        return Boolean.valueOf(mVar.value());
    }

    public String[] k(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        q qVar;
        HashMap hashMap = null;
        for (Field field : ClassUtil.x(cls)) {
            if (field.isEnumConstant() && (qVar = (q) field.getAnnotation(q.class)) != null) {
                String value = qVar.value();
                if (!value.isEmpty()) {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    hashMap.put(field.getName(), value);
                }
            }
        }
        if (hashMap != null) {
            int length = enumArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                String str = (String) hashMap.get(enumArr[i10].name());
                if (str != null) {
                    strArr[i10] = str;
                }
            }
        }
        return strArr;
    }

    public Boolean k0(d dVar) {
        return Boolean.valueOf(_hasAnnotation(dVar, w.class));
    }

    public Object l(a aVar) {
        com.fasterxml.jackson.annotation.h hVar = (com.fasterxml.jackson.annotation.h) _findAnnotation(aVar, com.fasterxml.jackson.annotation.h.class);
        if (hVar == null) {
            return null;
        }
        String value = hVar.value();
        if (value.length() > 0) {
            return value;
        }
        return null;
    }

    public JsonFormat.Value m(a aVar) {
        JsonFormat jsonFormat = (JsonFormat) _findAnnotation(aVar, JsonFormat.class);
        if (jsonFormat == null) {
            return null;
        }
        return new JsonFormat.Value(jsonFormat);
    }

    public JavaType m0(com.fasterxml.jackson.databind.cfg.e<?> eVar, a aVar, JavaType javaType) throws JsonMappingException {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        TypeFactory y10 = eVar.y();
        c cVar = (c) _findAnnotation(aVar, c.class);
        if (cVar == null) {
            cls = null;
        } else {
            cls = _classIfExplicit(cVar.as());
        }
        if (cls != null && !javaType.x(cls) && !_primitiveAndWrapper(javaType, cls)) {
            try {
                javaType = y10.i(javaType, cls);
            } catch (IllegalArgumentException e10) {
                throw new JsonMappingException((Closeable) null, String.format("Failed to narrow type %s with annotation (value %s), from '%s': %s", new Object[]{javaType, cls.getName(), aVar.d(), e10.getMessage()}), (Throwable) e10);
            }
        }
        if (javaType.H()) {
            JavaType o10 = javaType.o();
            if (cVar == null) {
                cls3 = null;
            } else {
                cls3 = _classIfExplicit(cVar.keyAs());
            }
            if (cls3 != null && !_primitiveAndWrapper(o10, cls3)) {
                try {
                    javaType = ((MapLikeType) javaType).Z(y10.i(o10, cls3));
                } catch (IllegalArgumentException e11) {
                    throw new JsonMappingException((Closeable) null, String.format("Failed to narrow key type of %s with concrete-type annotation (value %s), from '%s': %s", new Object[]{javaType, cls3.getName(), aVar.d(), e11.getMessage()}), (Throwable) e11);
                }
            }
        }
        JavaType k10 = javaType.k();
        if (k10 == null) {
            return javaType;
        }
        if (cVar == null) {
            cls2 = null;
        } else {
            cls2 = _classIfExplicit(cVar.contentAs());
        }
        if (cls2 == null || _primitiveAndWrapper(k10, cls2)) {
            return javaType;
        }
        try {
            return javaType.O(y10.i(k10, cls2));
        } catch (IllegalArgumentException e12) {
            throw new JsonMappingException((Closeable) null, String.format("Failed to narrow value type of %s with concrete-type annotation (value %s), from '%s': %s", new Object[]{javaType, cls2.getName(), aVar.d(), e12.getMessage()}), (Throwable) e12);
        }
    }

    public String n(d dVar) {
        com.fasterxml.jackson.databind.n _findConstructorName = _findConstructorName(dVar);
        if (_findConstructorName == null) {
            return null;
        }
        return _findConstructorName.c();
    }

    public JavaType n0(com.fasterxml.jackson.databind.cfg.e<?> eVar, a aVar, JavaType javaType) throws JsonMappingException {
        Class<?> cls;
        Class<?> cls2;
        JavaType javaType2;
        Class<?> cls3;
        JavaType javaType3;
        TypeFactory y10 = eVar.y();
        r6.f fVar = (r6.f) _findAnnotation(aVar, r6.f.class);
        if (fVar == null) {
            cls = null;
        } else {
            cls = _classIfExplicit(fVar.as());
        }
        if (cls != null) {
            if (javaType.x(cls)) {
                javaType = javaType.S();
            } else {
                Class<?> p10 = javaType.p();
                try {
                    if (cls.isAssignableFrom(p10)) {
                        javaType = y10.f(javaType, cls);
                    } else if (p10.isAssignableFrom(cls)) {
                        javaType = y10.i(javaType, cls);
                    } else if (_primitiveAndWrapper(p10, cls)) {
                        javaType = javaType.S();
                    } else {
                        throw new JsonMappingException((Closeable) null, String.format("Cannot refine serialization type %s into %s; types not related", new Object[]{javaType, cls.getName()}));
                    }
                } catch (IllegalArgumentException e10) {
                    throw new JsonMappingException((Closeable) null, String.format("Failed to widen type %s with annotation (value %s), from '%s': %s", new Object[]{javaType, cls.getName(), aVar.d(), e10.getMessage()}), (Throwable) e10);
                }
            }
        }
        if (javaType.H()) {
            JavaType o10 = javaType.o();
            if (fVar == null) {
                cls3 = null;
            } else {
                cls3 = _classIfExplicit(fVar.keyAs());
            }
            if (cls3 != null) {
                if (o10.x(cls3)) {
                    javaType3 = o10.S();
                } else {
                    Class<?> p11 = o10.p();
                    try {
                        if (cls3.isAssignableFrom(p11)) {
                            javaType3 = y10.f(o10, cls3);
                        } else if (p11.isAssignableFrom(cls3)) {
                            javaType3 = y10.i(o10, cls3);
                        } else if (_primitiveAndWrapper(p11, cls3)) {
                            javaType3 = o10.S();
                        } else {
                            throw new JsonMappingException((Closeable) null, String.format("Cannot refine serialization key type %s into %s; types not related", new Object[]{o10, cls3.getName()}));
                        }
                    } catch (IllegalArgumentException e11) {
                        throw new JsonMappingException((Closeable) null, String.format("Failed to widen key type of %s with concrete-type annotation (value %s), from '%s': %s", new Object[]{javaType, cls3.getName(), aVar.d(), e11.getMessage()}), (Throwable) e11);
                    }
                }
                javaType = ((MapLikeType) javaType).Z(javaType3);
            }
        }
        JavaType k10 = javaType.k();
        if (k10 == null) {
            return javaType;
        }
        if (fVar == null) {
            cls2 = null;
        } else {
            cls2 = _classIfExplicit(fVar.contentAs());
        }
        if (cls2 == null) {
            return javaType;
        }
        if (k10.x(cls2)) {
            javaType2 = k10.S();
        } else {
            Class<?> p12 = k10.p();
            try {
                if (cls2.isAssignableFrom(p12)) {
                    javaType2 = y10.f(k10, cls2);
                } else if (p12.isAssignableFrom(cls2)) {
                    javaType2 = y10.i(k10, cls2);
                } else if (_primitiveAndWrapper(p12, cls2)) {
                    javaType2 = k10.S();
                } else {
                    throw new JsonMappingException((Closeable) null, String.format("Cannot refine serialization content type %s into %s; types not related", new Object[]{k10, cls2.getName()}));
                }
            } catch (IllegalArgumentException e12) {
                throw new JsonMappingException((Closeable) null, String.format("Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from '%s': %s", new Object[]{javaType, cls2.getName(), aVar.d(), e12.getMessage()}), (Throwable) e12);
            }
        }
        return javaType.O(javaType2);
    }

    public JacksonInject.Value o(d dVar) {
        String str;
        JacksonInject jacksonInject = (JacksonInject) _findAnnotation(dVar, JacksonInject.class);
        if (jacksonInject == null) {
            return null;
        }
        JacksonInject.Value c10 = JacksonInject.Value.c(jacksonInject);
        if (c10.e()) {
            return c10;
        }
        if (!(dVar instanceof e)) {
            str = dVar.e().getName();
        } else {
            e eVar = (e) dVar;
            if (eVar.v() == 0) {
                str = dVar.e().getName();
            } else {
                str = eVar.x(0).getName();
            }
        }
        return c10.f(str);
    }

    public e o0(com.fasterxml.jackson.databind.cfg.e<?> eVar, e eVar2, e eVar3) {
        Class<String> cls = String.class;
        Class<?> x10 = eVar2.x(0);
        Class<?> x11 = eVar3.x(0);
        if (x10.isPrimitive()) {
            if (!x11.isPrimitive()) {
                return eVar2;
            }
        } else if (x11.isPrimitive()) {
            return eVar3;
        }
        if (x10 == cls) {
            if (x11 != cls) {
                return eVar2;
            }
            return null;
        } else if (x11 == cls) {
            return eVar3;
        } else {
            return null;
        }
    }

    @Deprecated
    public Object p(d dVar) {
        JacksonInject.Value o10 = o(dVar);
        if (o10 == null) {
            return null;
        }
        return o10.d();
    }

    public Object q(a aVar) {
        Class<? extends com.fasterxml.jackson.databind.i> keyUsing;
        c cVar = (c) _findAnnotation(aVar, c.class);
        if (cVar == null || (keyUsing = cVar.keyUsing()) == i.a.class) {
            return null;
        }
        return keyUsing;
    }

    public Object r(a aVar) {
        Class<? extends com.fasterxml.jackson.databind.h> keyUsing;
        r6.f fVar = (r6.f) _findAnnotation(aVar, r6.f.class);
        if (fVar == null || (keyUsing = fVar.keyUsing()) == h.a.class) {
            return null;
        }
        return keyUsing;
    }

    /* access modifiers changed from: protected */
    public Object readResolve() {
        if (this.f10024a == null) {
            this.f10024a = new k<>(48, 48);
        }
        return this;
    }

    public Boolean s(a aVar) {
        p pVar = (p) _findAnnotation(aVar, p.class);
        if (pVar == null) {
            return null;
        }
        return pVar.value().asBoolean();
    }

    public com.fasterxml.jackson.databind.n t(a aVar) {
        boolean z10;
        JsonSetter jsonSetter = (JsonSetter) _findAnnotation(aVar, JsonSetter.class);
        if (jsonSetter != null) {
            String value = jsonSetter.value();
            if (!value.isEmpty()) {
                return com.fasterxml.jackson.databind.n.a(value);
            }
            z10 = true;
        } else {
            z10 = false;
        }
        q qVar = (q) _findAnnotation(aVar, q.class);
        if (qVar != null) {
            return com.fasterxml.jackson.databind.n.a(qVar.value());
        }
        if (z10 || _hasOneOf(aVar, f10022d)) {
            return com.fasterxml.jackson.databind.n.f10198d;
        }
        return null;
    }

    public com.fasterxml.jackson.databind.n u(a aVar) {
        boolean z10;
        com.fasterxml.jackson.annotation.i iVar = (com.fasterxml.jackson.annotation.i) _findAnnotation(aVar, com.fasterxml.jackson.annotation.i.class);
        if (iVar != null) {
            String value = iVar.value();
            if (!value.isEmpty()) {
                return com.fasterxml.jackson.databind.n.a(value);
            }
            z10 = true;
        } else {
            z10 = false;
        }
        q qVar = (q) _findAnnotation(aVar, q.class);
        if (qVar != null) {
            return com.fasterxml.jackson.databind.n.a(qVar.value());
        }
        if (z10 || _hasOneOf(aVar, f10021c)) {
            return com.fasterxml.jackson.databind.n.f10198d;
        }
        return null;
    }

    public Object v(AnnotatedClass annotatedClass) {
        r6.d dVar = (r6.d) _findAnnotation(annotatedClass, r6.d.class);
        if (dVar == null) {
            return null;
        }
        return dVar.value();
    }

    public Object w(a aVar) {
        Class<? extends com.fasterxml.jackson.databind.h> nullsUsing;
        r6.f fVar = (r6.f) _findAnnotation(aVar, r6.f.class);
        if (fVar == null || (nullsUsing = fVar.nullsUsing()) == h.a.class) {
            return null;
        }
        return nullsUsing;
    }

    public o x(a aVar) {
        com.fasterxml.jackson.annotation.j jVar = (com.fasterxml.jackson.annotation.j) _findAnnotation(aVar, com.fasterxml.jackson.annotation.j.class);
        if (jVar == null || jVar.generator() == f0.class) {
            return null;
        }
        return new o(com.fasterxml.jackson.databind.n.a(jVar.property()), jVar.scope(), jVar.generator(), jVar.resolver());
    }

    public o y(a aVar, o oVar) {
        com.fasterxml.jackson.annotation.k kVar = (com.fasterxml.jackson.annotation.k) _findAnnotation(aVar, com.fasterxml.jackson.annotation.k.class);
        if (kVar == null) {
            return oVar;
        }
        if (oVar == null) {
            oVar = o.a();
        }
        return oVar.g(kVar.alwaysAsId());
    }

    public Class<?> z(AnnotatedClass annotatedClass) {
        c cVar = (c) _findAnnotation(annotatedClass, c.class);
        if (cVar == null) {
            return null;
        }
        return _classIfExplicit(cVar.builder());
    }

    /* access modifiers changed from: protected */
    public Class<?> _classIfExplicit(Class<?> cls, Class<?> cls2) {
        Class<?> _classIfExplicit = _classIfExplicit(cls);
        if (_classIfExplicit == null || _classIfExplicit == cls2) {
            return null;
        }
        return _classIfExplicit;
    }

    private boolean _primitiveAndWrapper(JavaType javaType, Class<?> cls) {
        if (javaType.I()) {
            return javaType.x(ClassUtil.U(cls));
        }
        if (!cls.isPrimitive() || cls != ClassUtil.U(javaType.p())) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public BeanPropertyWriter _constructVirtualProperty(b.C0197b bVar, com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.m mVar = bVar.required() ? com.fasterxml.jackson.databind.m.f10171h : com.fasterxml.jackson.databind.m.f10172i;
        com.fasterxml.jackson.databind.n _propertyName = _propertyName(bVar.name(), bVar.namespace());
        JavaType f10 = eVar.f(bVar.type());
        com.fasterxml.jackson.databind.util.p M = com.fasterxml.jackson.databind.util.p.M(eVar, new r(annotatedClass, annotatedClass.e(), _propertyName.c(), f10), _propertyName, mVar, bVar.include());
        Class<? extends VirtualBeanPropertyWriter> value = bVar.value();
        eVar.u();
        return ((VirtualBeanPropertyWriter) ClassUtil.h(value, eVar.b())).A(eVar, annotatedClass, M, f10);
    }
}

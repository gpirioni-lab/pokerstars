package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfigBase;
import com.fasterxml.jackson.databind.cfg.a;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.introspect.p;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.jsontype.b;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.o;

public abstract class MapperConfigBase<CFG extends a, T extends MapperConfigBase<CFG, T>> extends e<T> {

    /* renamed from: l  reason: collision with root package name */
    protected static final b f9526l = b.a();

    /* renamed from: m  reason: collision with root package name */
    private static final int f9527m = e.c(j.class);

    /* renamed from: n  reason: collision with root package name */
    private static final int f9528n = ((((j.AUTO_DETECT_FIELDS.getMask() | j.AUTO_DETECT_GETTERS.getMask()) | j.AUTO_DETECT_IS_GETTERS.getMask()) | j.AUTO_DETECT_SETTERS.getMask()) | j.AUTO_DETECT_CREATORS.getMask());

    /* renamed from: e  reason: collision with root package name */
    protected final p f9529e;

    /* renamed from: f  reason: collision with root package name */
    protected final b f9530f;

    /* renamed from: g  reason: collision with root package name */
    protected final n f9531g;

    /* renamed from: h  reason: collision with root package name */
    protected final Class<?> f9532h;

    /* renamed from: i  reason: collision with root package name */
    protected final ContextAttributes f9533i;

    /* renamed from: j  reason: collision with root package name */
    protected final o f9534j;

    /* renamed from: k  reason: collision with root package name */
    protected final ConfigOverrides f9535k;

    protected MapperConfigBase(BaseSettings baseSettings, b bVar, p pVar, o oVar, ConfigOverrides configOverrides) {
        super(baseSettings, f9527m);
        this.f9529e = pVar;
        this.f9530f = bVar;
        this.f9534j = oVar;
        this.f9531g = null;
        this.f9532h = null;
        this.f9533i = ContextAttributes.b();
        this.f9535k = configOverrides;
    }

    public n G(JavaType javaType) {
        n nVar = this.f9531g;
        if (nVar != null) {
            return nVar;
        }
        return this.f9534j.a(javaType, this);
    }

    public n H(Class<?> cls) {
        n nVar = this.f9531g;
        if (nVar != null) {
            return nVar;
        }
        return this.f9534j.b(cls, this);
    }

    public final Class<?> I() {
        return this.f9532h;
    }

    public final ContextAttributes J() {
        return this.f9533i;
    }

    public Boolean K(Class<?> cls) {
        Boolean g10;
        b a10 = this.f9535k.a(cls);
        if (a10 == null || (g10 = a10.g()) == null) {
            return this.f9535k.c();
        }
        return g10;
    }

    public final JsonIgnoreProperties.Value L(Class<?> cls) {
        JsonIgnoreProperties.Value c10;
        b a10 = this.f9535k.a(cls);
        if (a10 == null || (c10 = a10.c()) == null) {
            return null;
        }
        return c10;
    }

    public final JsonIgnoreProperties.Value M(Class<?> cls, AnnotatedClass annotatedClass) {
        JsonIgnoreProperties.Value value;
        AnnotationIntrospector g10 = g();
        if (g10 == null) {
            value = null;
        } else {
            value = g10.G(annotatedClass);
        }
        return JsonIgnoreProperties.Value.g(value, L(cls));
    }

    public final n.b N() {
        return this.f9535k.b();
    }

    public final VisibilityChecker<?> O() {
        VisibilityChecker e10 = this.f9535k.e();
        int i10 = this.f9557a;
        int i11 = f9528n;
        if ((i10 & i11) == i11) {
            return e10;
        }
        if (!C(j.AUTO_DETECT_FIELDS)) {
            e10 = e10.c(JsonAutoDetect.b.NONE);
        }
        if (!C(j.AUTO_DETECT_GETTERS)) {
            e10 = e10.a(JsonAutoDetect.b.NONE);
        }
        if (!C(j.AUTO_DETECT_IS_GETTERS)) {
            e10 = e10.j(JsonAutoDetect.b.NONE);
        }
        if (!C(j.AUTO_DETECT_SETTERS)) {
            e10 = e10.l(JsonAutoDetect.b.NONE);
        }
        if (!C(j.AUTO_DETECT_CREATORS)) {
            return e10.g(JsonAutoDetect.b.NONE);
        }
        return e10;
    }

    public final com.fasterxml.jackson.databind.n P() {
        return this.f9531g;
    }

    public final b Q() {
        return this.f9530f;
    }

    public final T R(j jVar, boolean z10) {
        int i10;
        if (z10) {
            i10 = jVar.getMask() | this.f9557a;
        } else {
            i10 = (~jVar.getMask()) & this.f9557a;
        }
        if (i10 == this.f9557a) {
            return this;
        }
        return _withMapperFeatures(i10);
    }

    public final T S(j... jVarArr) {
        int i10 = this.f9557a;
        for (j mask : jVarArr) {
            i10 |= mask.getMask();
        }
        if (i10 == this.f9557a) {
            return this;
        }
        return _withMapperFeatures(i10);
    }

    public final T T(j... jVarArr) {
        int i10 = this.f9557a;
        for (j mask : jVarArr) {
            i10 &= ~mask.getMask();
        }
        if (i10 == this.f9557a) {
            return this;
        }
        return _withMapperFeatures(i10);
    }

    /* access modifiers changed from: protected */
    public abstract T _withBase(BaseSettings baseSettings);

    /* access modifiers changed from: protected */
    public abstract T _withMapperFeatures(int i10);

    public final Class<?> a(Class<?> cls) {
        return this.f9529e.a(cls);
    }

    public final b j(Class<?> cls) {
        b a10 = this.f9535k.a(cls);
        if (a10 == null) {
            return f9526l;
        }
        return a10;
    }

    public final n.b l(Class<?> cls, Class<?> cls2) {
        n.b e10 = j(cls2).e();
        n.b p10 = p(cls);
        if (p10 == null) {
            return e10;
        }
        return p10.m(e10);
    }

    public Boolean n() {
        return this.f9535k.c();
    }

    public final JsonFormat.Value o(Class<?> cls) {
        JsonFormat.Value b10;
        b a10 = this.f9535k.a(cls);
        if (a10 == null || (b10 = a10.b()) == null) {
            return e.f9556d;
        }
        return b10;
    }

    public final n.b p(Class<?> cls) {
        n.b d10 = j(cls).d();
        n.b N = N();
        if (N == null) {
            return d10;
        }
        return N.m(d10);
    }

    public final JsonSetter.Value r() {
        return this.f9535k.d();
    }

    public final VisibilityChecker<?> t(Class<?> cls, AnnotatedClass annotatedClass) {
        VisibilityChecker O = O();
        AnnotationIntrospector g10 = g();
        if (g10 != null) {
            O = g10.b(annotatedClass, O);
        }
        b a10 = this.f9535k.a(cls);
        if (a10 != null) {
            return O.d(a10.i());
        }
        return O;
    }

    protected MapperConfigBase(MapperConfigBase<CFG, T> mapperConfigBase, BaseSettings baseSettings) {
        super(mapperConfigBase, baseSettings);
        this.f9529e = mapperConfigBase.f9529e;
        this.f9530f = mapperConfigBase.f9530f;
        this.f9534j = mapperConfigBase.f9534j;
        this.f9531g = mapperConfigBase.f9531g;
        this.f9532h = mapperConfigBase.f9532h;
        this.f9533i = mapperConfigBase.f9533i;
        this.f9535k = mapperConfigBase.f9535k;
    }

    protected MapperConfigBase(MapperConfigBase<CFG, T> mapperConfigBase, int i10) {
        super(mapperConfigBase, i10);
        this.f9529e = mapperConfigBase.f9529e;
        this.f9530f = mapperConfigBase.f9530f;
        this.f9534j = mapperConfigBase.f9534j;
        this.f9531g = mapperConfigBase.f9531g;
        this.f9532h = mapperConfigBase.f9532h;
        this.f9533i = mapperConfigBase.f9533i;
        this.f9535k = mapperConfigBase.f9535k;
    }
}

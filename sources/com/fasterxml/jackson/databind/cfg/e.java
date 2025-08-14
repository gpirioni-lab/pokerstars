package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.introspect.a;
import com.fasterxml.jackson.databind.introspect.k;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.jsontype.d;
import com.fasterxml.jackson.databind.o;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;

public abstract class e<T extends e<T>> implements k.a, Serializable {

    /* renamed from: c  reason: collision with root package name */
    protected static final n.b f9555c = n.b.c();

    /* renamed from: d  reason: collision with root package name */
    protected static final JsonFormat.Value f9556d = JsonFormat.Value.a();
    private static final long serialVersionUID = 2;

    /* renamed from: a  reason: collision with root package name */
    protected final int f9557a;

    /* renamed from: b  reason: collision with root package name */
    protected final BaseSettings f9558b;

    protected e(BaseSettings baseSettings, int i10) {
        this.f9558b = baseSettings;
        this.f9557a = i10;
    }

    public static <F extends Enum<F> & a> int c(Class<F> cls) {
        int i10 = 0;
        for (Enum enumR : (Enum[]) cls.getEnumConstants()) {
            a aVar = (a) enumR;
            if (aVar.enabledByDefault()) {
                i10 |= aVar.getMask();
            }
        }
        return i10;
    }

    public b A(Class<?> cls) {
        return z(f(cls));
    }

    public final boolean B() {
        return C(j.USE_ANNOTATIONS);
    }

    public final boolean C(j jVar) {
        return (jVar.getMask() & this.f9557a) != 0;
    }

    public final boolean D() {
        return C(j.SORT_PROPERTIES_ALPHABETICALLY);
    }

    public d E(a aVar, Class<? extends d> cls) {
        u();
        return (d) ClassUtil.h(cls, b());
    }

    public com.fasterxml.jackson.databind.jsontype.e<?> F(a aVar, Class<? extends com.fasterxml.jackson.databind.jsontype.e<?>> cls) {
        u();
        return (com.fasterxml.jackson.databind.jsontype.e) ClassUtil.h(cls, b());
    }

    public final boolean b() {
        return C(j.CAN_OVERRIDE_ACCESS_MODIFIERS);
    }

    public com.fasterxml.jackson.core.k d(String str) {
        return new com.fasterxml.jackson.core.io.e(str);
    }

    public JavaType e(JavaType javaType, Class<?> cls) {
        return y().i(javaType, cls);
    }

    public final JavaType f(Class<?> cls) {
        return y().j(cls);
    }

    public AnnotationIntrospector g() {
        if (C(j.USE_ANNOTATIONS)) {
            return this.f9558b.a();
        }
        return com.fasterxml.jackson.databind.introspect.n.f10120a;
    }

    public Base64Variant h() {
        return this.f9558b.b();
    }

    public k i() {
        return this.f9558b.c();
    }

    public abstract b j(Class<?> cls);

    public final DateFormat k() {
        return this.f9558b.d();
    }

    public abstract n.b l(Class<?> cls, Class<?> cls2);

    public n.b m(Class<?> cls, Class<?> cls2, n.b bVar) {
        return n.b.j(bVar, j(cls).d(), j(cls2).e());
    }

    public abstract Boolean n();

    public abstract JsonFormat.Value o(Class<?> cls);

    public abstract n.b p(Class<?> cls);

    public n.b q(Class<?> cls, n.b bVar) {
        n.b d10 = j(cls).d();
        return d10 != null ? d10 : bVar;
    }

    public abstract JsonSetter.Value r();

    public final com.fasterxml.jackson.databind.jsontype.e<?> s(JavaType javaType) {
        return this.f9558b.j();
    }

    public abstract VisibilityChecker<?> t(Class<?> cls, AnnotatedClass annotatedClass);

    public final d u() {
        this.f9558b.e();
        return null;
    }

    public final Locale v() {
        return this.f9558b.f();
    }

    public final o w() {
        return this.f9558b.g();
    }

    public final TimeZone x() {
        return this.f9558b.h();
    }

    public final TypeFactory y() {
        return this.f9558b.i();
    }

    public b z(JavaType javaType) {
        return i().a(this, javaType, this);
    }

    protected e(e<T> eVar, int i10) {
        this.f9558b = eVar.f9558b;
        this.f9557a = i10;
    }

    protected e(e<T> eVar, BaseSettings baseSettings) {
        this.f9558b = baseSettings;
        this.f9557a = eVar.f9557a;
    }
}

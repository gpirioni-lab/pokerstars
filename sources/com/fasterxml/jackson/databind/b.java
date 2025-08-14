package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.introspect.o;
import com.fasterxml.jackson.databind.util.h;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Set;
import r6.e;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    protected final JavaType f9501a;

    protected b(JavaType javaType) {
        this.f9501a = javaType;
    }

    public abstract boolean A();

    public abstract Object B(boolean z10);

    public boolean C() {
        return u().q();
    }

    public abstract d a();

    public abstract d b();

    public abstract List<j> c();

    public abstract com.fasterxml.jackson.databind.introspect.b d();

    public abstract Class<?>[] e();

    public abstract h<Object, Object> f();

    public abstract JsonFormat.Value g(JsonFormat.Value value);

    public abstract Method h(Class<?>... clsArr);

    public abstract Map<Object, d> i();

    public abstract d j();

    @Deprecated
    public abstract e k();

    public abstract e l(String str, Class<?>[] clsArr);

    public abstract Class<?> m();

    public abstract e.a n();

    public abstract List<j> o();

    public abstract n.b p(n.b bVar);

    public abstract h<Object, Object> q();

    public abstract Constructor<?> r(Class<?>... clsArr);

    public Class<?> s() {
        return this.f9501a.p();
    }

    public abstract com.fasterxml.jackson.databind.util.b t();

    public abstract AnnotatedClass u();

    public abstract List<com.fasterxml.jackson.databind.introspect.b> v();

    public abstract List<com.fasterxml.jackson.databind.introspect.e> w();

    public abstract Set<String> x();

    public abstract o y();

    public JavaType z() {
        return this.f9501a;
    }
}

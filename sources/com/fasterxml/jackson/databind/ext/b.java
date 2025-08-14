package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.a;
import com.fasterxml.jackson.databind.introspect.g;
import com.fasterxml.jackson.databind.introspect.h;
import com.fasterxml.jackson.databind.n;
import java.beans.ConstructorProperties;
import java.beans.Transient;
import java.nio.file.Path;

public class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f9959b = ConstructorProperties.class;

    public b() {
        Class<Transient> cls = Transient.class;
    }

    public n a(g gVar) {
        ConstructorProperties c10;
        h r10 = gVar.r();
        if (r10 == null || (c10 = r10.c(ConstructorProperties.class)) == null) {
            return null;
        }
        String[] value = c10.value();
        int q10 = gVar.q();
        if (q10 < value.length) {
            return n.a(value[q10]);
        }
        return null;
    }

    public Boolean b(a aVar) {
        Transient c10 = aVar.c(Transient.class);
        if (c10 != null) {
            return Boolean.valueOf(c10.value());
        }
        return null;
    }

    public f<?> c(Class<?> cls) {
        if (cls == Path.class) {
            return new c();
        }
        return null;
    }

    public com.fasterxml.jackson.databind.h<?> d(Class<?> cls) {
        if (Path.class.isAssignableFrom(cls)) {
            return new d();
        }
        return null;
    }

    public Boolean e(a aVar) {
        if (aVar.c(ConstructorProperties.class) != null) {
            return Boolean.TRUE;
        }
        return null;
    }
}

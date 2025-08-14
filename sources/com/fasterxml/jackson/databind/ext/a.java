package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.g;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.util.logging.Logger;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private static final a f9958a;

    static {
        a aVar;
        try {
            aVar = (a) ClassUtil.h(b.class, false);
        } catch (Throwable unused) {
            Logger.getLogger(a.class.getName()).warning("Unable to load JDK7 types (annotations, java.nio.file.Path): no Java7 support added");
            aVar = null;
        }
        f9958a = aVar;
    }

    public static a f() {
        return f9958a;
    }

    public abstract n a(g gVar);

    public abstract Boolean b(com.fasterxml.jackson.databind.introspect.a aVar);

    public abstract f<?> c(Class<?> cls);

    public abstract h<?> d(Class<?> cls);

    public abstract Boolean e(com.fasterxml.jackson.databind.introspect.a aVar);
}

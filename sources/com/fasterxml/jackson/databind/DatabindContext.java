package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.h0;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.introspect.a;
import com.fasterxml.jackson.databind.introspect.o;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.h;
import java.lang.reflect.Type;

public abstract class DatabindContext {
    /* access modifiers changed from: protected */
    public String _colonConcat(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + ": " + str2;
    }

    /* access modifiers changed from: protected */
    public String _desc(String str) {
        return str == null ? "[N/A]" : _truncate(str);
    }

    /* access modifiers changed from: protected */
    public final String _format(String str, Object... objArr) {
        if (objArr.length > 0) {
            return String.format(str, objArr);
        }
        return str;
    }

    /* access modifiers changed from: protected */
    public String _quotedString(String str) {
        if (str == null) {
            return "[N/A]";
        }
        return String.format("\"%s\"", new Object[]{_truncate(str)});
    }

    /* access modifiers changed from: protected */
    public final String _truncate(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() <= 500) {
            return str;
        }
        return str.substring(0, 500) + "]...[" + str.substring(str.length() - 500);
    }

    public JavaType a(JavaType javaType, Class<?> cls) {
        if (javaType.p() == cls) {
            return javaType;
        }
        return d().e(javaType, cls);
    }

    public JavaType b(Type type) {
        if (type == null) {
            return null;
        }
        return e().j(type);
    }

    public h<Object, Object> c(a aVar, Object obj) throws JsonMappingException {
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
                e<?> d10 = d();
                d10.u();
                return (h) ClassUtil.h(cls, d10.b());
            }
            throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
        }
        throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
    }

    public abstract e<?> d();

    public abstract TypeFactory e();

    /* access modifiers changed from: protected */
    public abstract JsonMappingException f(JavaType javaType, String str, String str2);

    public d0<?> g(a aVar, o oVar) throws JsonMappingException {
        Class<? extends d0<?>> c10 = oVar.c();
        e<?> d10 = d();
        d10.u();
        return ((d0) ClassUtil.h(c10, d10.b())).b(oVar.f());
    }

    public h0 h(a aVar, o oVar) {
        Class<? extends h0> e10 = oVar.e();
        e<?> d10 = d();
        d10.u();
        return (h0) ClassUtil.h(e10, d10.b());
    }

    public abstract <T> T i(JavaType javaType, String str) throws JsonMappingException;

    public <T> T j(Class<?> cls, String str) throws JsonMappingException {
        return i(b(cls), str);
    }

    public JavaType k(JavaType javaType, String str) throws JsonMappingException {
        if (str.indexOf(60) > 0) {
            JavaType e10 = e().e(str);
            if (e10.K(javaType.p())) {
                return e10;
            }
        } else {
            try {
                Class<?> m10 = e().m(str);
                if (javaType.L(m10)) {
                    return e().i(javaType, m10);
                }
            } catch (ClassNotFoundException unused) {
                return null;
            } catch (Exception e11) {
                throw f(javaType, str, String.format("problem: (%s) %s", new Object[]{e11.getClass().getName(), ClassUtil.k(e11)}));
            }
        }
        throw f(javaType, str, "Not a subtype");
    }
}

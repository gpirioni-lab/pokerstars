package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.util.EnumMap;
import java.util.EnumSet;

public class ClassNameIdResolver extends f {
    public ClassNameIdResolver(JavaType javaType, TypeFactory typeFactory) {
        super(javaType, typeFactory);
    }

    /* access modifiers changed from: protected */
    public String _idFrom(Object obj, Class<?> cls, TypeFactory typeFactory) {
        boolean isAssignableFrom = Enum.class.isAssignableFrom(cls);
        Class<? super Object> cls2 = cls;
        if (isAssignableFrom) {
            boolean isEnum = cls.isEnum();
            cls2 = cls;
            if (!isEnum) {
                cls2 = cls.getSuperclass();
            }
        }
        String name = cls2.getName();
        if (name.startsWith("java.util.")) {
            if (obj instanceof EnumSet) {
                return typeFactory.d(EnumSet.class, ClassUtil.q((EnumSet) obj)).c();
            } else if (!(obj instanceof EnumMap)) {
                return name;
            } else {
                return typeFactory.h(EnumMap.class, ClassUtil.p((EnumMap) obj), Object.class).c();
            }
        } else if (name.indexOf(36) < 0 || ClassUtil.C(cls2) == null || ClassUtil.C(this.f10170b.p()) != null) {
            return name;
        } else {
            return this.f10170b.p().getName();
        }
    }

    /* access modifiers changed from: protected */
    public JavaType _typeFromId(String str, DatabindContext databindContext) throws IOException {
        JavaType k10 = databindContext.k(this.f10170b, str);
        if (k10 != null || !(databindContext instanceof DeserializationContext)) {
            return k10;
        }
        return ((DeserializationContext) databindContext).S(this.f10170b, str, this, "no such class found");
    }

    public String a(Object obj) {
        return _idFrom(obj, obj.getClass(), this.f10169a);
    }

    public String b() {
        return "class name used as type id";
    }

    public JavaType d(DatabindContext databindContext, String str) throws IOException {
        return _typeFromId(str, databindContext);
    }

    public String e(Object obj, Class<?> cls) {
        return _idFrom(obj, cls, this.f10169a);
    }
}

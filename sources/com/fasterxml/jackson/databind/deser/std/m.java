package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.deser.h;
import com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class m implements h, Serializable {
    private static final long serialVersionUID = 1;

    public static i b(DeserializationConfig deserializationConfig, JavaType javaType, f<?> fVar) {
        return new StdKeyDeserializer.a(javaType.p(), fVar);
    }

    public static i c(com.fasterxml.jackson.databind.util.i iVar) {
        return new StdKeyDeserializer.EnumKD(iVar, (e) null);
    }

    public static i d(com.fasterxml.jackson.databind.util.i iVar, e eVar) {
        return new StdKeyDeserializer.EnumKD(iVar, eVar);
    }

    public static i e(DeserializationConfig deserializationConfig, JavaType javaType) {
        Class<String> cls = String.class;
        b Z = deserializationConfig.Z(javaType);
        Constructor<?> r10 = Z.r(cls);
        if (r10 != null) {
            if (deserializationConfig.b()) {
                ClassUtil.c(r10, deserializationConfig.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            return new StdKeyDeserializer.StringCtorKeyDeserializer(r10);
        }
        Method h10 = Z.h(cls);
        if (h10 == null) {
            return null;
        }
        if (deserializationConfig.b()) {
            ClassUtil.c(h10, deserializationConfig.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new StdKeyDeserializer.StringFactoryKeyDeserializer(h10);
    }

    public i a(JavaType javaType, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException {
        Class<?> p10 = javaType.p();
        if (p10.isPrimitive()) {
            p10 = ClassUtil.h0(p10);
        }
        return StdKeyDeserializer.b(p10);
    }
}

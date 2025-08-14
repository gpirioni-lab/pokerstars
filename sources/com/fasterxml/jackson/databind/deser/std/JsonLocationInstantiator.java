package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.CreatorProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.introspect.g;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.b;

public class JsonLocationInstantiator extends ValueInstantiator.a {
    public JsonLocationInstantiator() {
        super((Class<?>) JsonLocation.class);
    }

    private static CreatorProperty C(String str, JavaType javaType, int i10) {
        return new CreatorProperty(n.a(str), javaType, (n) null, (c) null, (b) null, (g) null, i10, (Object) null, m.f10171h);
    }

    private static final int _int(Object obj) {
        if (obj == null) {
            return 0;
        }
        return ((Number) obj).intValue();
    }

    private static final long _long(Object obj) {
        if (obj == null) {
            return 0;
        }
        return ((Number) obj).longValue();
    }

    public boolean e() {
        return true;
    }

    public Object p(DeserializationContext deserializationContext, Object[] objArr) {
        return new JsonLocation(objArr[0], _long(objArr[1]), _long(objArr[2]), _int(objArr[3]), _int(objArr[4]));
    }

    public SettableBeanProperty[] z(DeserializationConfig deserializationConfig) {
        JavaType f10 = deserializationConfig.f(Integer.TYPE);
        JavaType f11 = deserializationConfig.f(Long.TYPE);
        return new SettableBeanProperty[]{C("sourceRef", deserializationConfig.f(Object.class), 0), C("byteOffset", f11, 1), C("charOffset", f11, 2), C("lineNr", f10, 3), C("columnNr", f10, 4)};
    }
}

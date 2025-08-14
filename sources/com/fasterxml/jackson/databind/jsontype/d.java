package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.JavaType;
import java.io.IOException;

public interface d {
    String a(Object obj);

    String b();

    void c(JavaType javaType);

    JavaType d(DatabindContext databindContext, String str) throws IOException;

    String e(Object obj, Class<?> cls);

    String f();
}

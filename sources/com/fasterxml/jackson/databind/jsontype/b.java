package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.d;
import java.util.Collection;

public abstract class b {
    public abstract Collection<a> a(e<?> eVar, AnnotatedClass annotatedClass);

    public abstract Collection<a> b(e<?> eVar, d dVar, JavaType javaType);

    public abstract Collection<a> c(e<?> eVar, AnnotatedClass annotatedClass);

    public abstract Collection<a> d(e<?> eVar, d dVar, JavaType javaType);
}

package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;

public abstract class a {
    protected a() {
    }

    public abstract AnnotatedElement b();

    public abstract <A extends Annotation> A c(Class<A> cls);

    public abstract String d();

    public abstract Class<?> e();

    public abstract boolean equals(Object obj);

    public abstract JavaType f();

    public abstract boolean g(Class<?> cls);

    public abstract boolean h(Class<? extends Annotation>[] clsArr);

    public abstract int hashCode();

    public abstract String toString();
}

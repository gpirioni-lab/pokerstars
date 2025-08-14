package com.fasterxml.jackson.databind.util;

import java.lang.annotation.Annotation;

public interface b {
    boolean a(Class<?> cls);

    boolean b(Class<? extends Annotation>[] clsArr);

    <A extends Annotation> A get(Class<A> cls);

    int size();
}

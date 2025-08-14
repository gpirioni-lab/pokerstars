package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.databind.util.ClassUtil;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private final Object f9789a;

    /* renamed from: b  reason: collision with root package name */
    private final JsonLocation f9790b;

    /* renamed from: c  reason: collision with root package name */
    private final Class<?> f9791c;

    public l(Object obj, Class<?> cls, JsonLocation jsonLocation) {
        this.f9789a = obj;
        this.f9791c = cls;
        this.f9790b = jsonLocation;
    }

    public String toString() {
        return String.format("Object id [%s] (for %s) at %s", new Object[]{this.f9789a, ClassUtil.Q(this.f9791c), this.f9790b});
    }
}

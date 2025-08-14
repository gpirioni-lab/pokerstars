package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.g0;
import com.fasterxml.jackson.databind.introspect.o;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;

public class e extends g0 {
    private static final long serialVersionUID = 1;

    /* renamed from: b  reason: collision with root package name */
    protected final BeanPropertyWriter f10332b;

    public e(o oVar, BeanPropertyWriter beanPropertyWriter) {
        this(oVar.f(), beanPropertyWriter);
    }

    public boolean a(d0<?> d0Var) {
        if (d0Var.getClass() != getClass()) {
            return false;
        }
        e eVar = (e) d0Var;
        if (eVar.d() == this.f9004a && eVar.f10332b == this.f10332b) {
            return true;
        }
        return false;
    }

    public d0<Object> b(Class<?> cls) {
        return cls == this.f9004a ? this : new e(cls, this.f10332b);
    }

    public Object c(Object obj) {
        try {
            return this.f10332b.k(obj);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IllegalStateException("Problem accessing property '" + this.f10332b.getName() + "': " + e11.getMessage(), e11);
        }
    }

    public d0.a f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d0.a(getClass(), this.f9004a, obj);
    }

    public d0<Object> h(Object obj) {
        return this;
    }

    protected e(Class<?> cls, BeanPropertyWriter beanPropertyWriter) {
        super(cls);
        this.f10332b = beanPropertyWriter;
    }
}

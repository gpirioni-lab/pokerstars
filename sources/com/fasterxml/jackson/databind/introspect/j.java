package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.n;
import java.util.Iterator;

public abstract class j implements n {

    /* renamed from: a  reason: collision with root package name */
    protected static final n.b f10113a = n.b.c();

    public abstract JavaType A();

    public abstract Class<?> B();

    public abstract e C();

    public abstract com.fasterxml.jackson.databind.n D();

    public abstract boolean E();

    public abstract boolean F();

    public boolean G(com.fasterxml.jackson.databind.n nVar) {
        return d().equals(nVar);
    }

    public abstract boolean H();

    public abstract boolean I();

    public boolean J() {
        return I();
    }

    public boolean K() {
        return false;
    }

    public abstract com.fasterxml.jackson.databind.n d();

    public abstract m getMetadata();

    public abstract String getName();

    public boolean l() {
        return x() != null;
    }

    public boolean m() {
        return s() != null;
    }

    public abstract n.b n();

    public o o() {
        return null;
    }

    public String p() {
        AnnotationIntrospector.a q10 = q();
        if (q10 == null) {
            return null;
        }
        return q10.b();
    }

    public AnnotationIntrospector.a q() {
        return null;
    }

    public Class<?>[] r() {
        return null;
    }

    public d s() {
        e w10 = w();
        if (w10 == null) {
            return v();
        }
        return w10;
    }

    public abstract g t();

    public Iterator<g> u() {
        return ClassUtil.j();
    }

    public abstract c v();

    public abstract e w();

    public d x() {
        g t10 = t();
        if (t10 != null) {
            return t10;
        }
        e C = C();
        if (C == null) {
            return v();
        }
        return C;
    }

    public d y() {
        e C = C();
        if (C == null) {
            return v();
        }
        return C;
    }

    public abstract d z();
}

package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.introspect.g;
import com.fasterxml.jackson.databind.introspect.h;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.IOException;

public abstract class ValueInstantiator {
    public g A() {
        return null;
    }

    public Class<?> B() {
        return Object.class;
    }

    /* access modifiers changed from: protected */
    public Object _createFromStringFallbacks(DeserializationContext deserializationContext, String str) throws IOException {
        if (a()) {
            String trim = str.trim();
            if (mpsrvConstants.PYRC2LTrue.equals(trim)) {
                return k(deserializationContext, true);
            }
            if (mpsrvConstants.PYRC2LFalse.equals(trim)) {
                return k(deserializationContext, false);
            }
        }
        if (str.length() == 0 && deserializationContext.Z(d.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) {
            return null;
        }
        return deserializationContext.L(B(), this, deserializationContext.I(), "no String-argument constructor/factory method to deserialize from String value ('%s')", str);
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public boolean h() {
        return w() != null;
    }

    public boolean i() {
        return false;
    }

    public boolean j() {
        if (h() || i() || g() || e() || f() || c() || d() || b() || a()) {
            return true;
        }
        return false;
    }

    public Object k(DeserializationContext deserializationContext, boolean z10) throws IOException {
        return deserializationContext.L(B(), this, (JsonParser) null, "no boolean/Boolean-argument constructor/factory method to deserialize from boolean value (%s)", Boolean.valueOf(z10));
    }

    public Object l(DeserializationContext deserializationContext, double d10) throws IOException {
        return deserializationContext.L(B(), this, (JsonParser) null, "no double/Double-argument constructor/factory method to deserialize from Number value (%s)", Double.valueOf(d10));
    }

    public Object m(DeserializationContext deserializationContext, int i10) throws IOException {
        return deserializationContext.L(B(), this, (JsonParser) null, "no int/Int-argument constructor/factory method to deserialize from Number value (%s)", Integer.valueOf(i10));
    }

    public Object n(DeserializationContext deserializationContext, long j10) throws IOException {
        return deserializationContext.L(B(), this, (JsonParser) null, "no long/Long-argument constructor/factory method to deserialize from Number value (%s)", Long.valueOf(j10));
    }

    public Object o(DeserializationContext deserializationContext, SettableBeanProperty[] settableBeanPropertyArr, PropertyValueBuffer propertyValueBuffer) throws IOException {
        return p(deserializationContext, propertyValueBuffer.f(settableBeanPropertyArr));
    }

    public Object p(DeserializationContext deserializationContext, Object[] objArr) throws IOException {
        return deserializationContext.L(B(), this, (JsonParser) null, "no creator with arguments specified", new Object[0]);
    }

    public Object q(DeserializationContext deserializationContext, String str) throws IOException {
        return _createFromStringFallbacks(deserializationContext, str);
    }

    public Object r(DeserializationContext deserializationContext, Object obj) throws IOException {
        return deserializationContext.L(B(), this, (JsonParser) null, "no array delegate creator specified", new Object[0]);
    }

    public Object s(DeserializationContext deserializationContext) throws IOException {
        return deserializationContext.L(B(), this, (JsonParser) null, "no default no-arguments constructor found", new Object[0]);
    }

    public Object t(DeserializationContext deserializationContext, Object obj) throws IOException {
        return deserializationContext.L(B(), this, (JsonParser) null, "no delegate creator specified", new Object[0]);
    }

    public h u() {
        return null;
    }

    public JavaType v(DeserializationConfig deserializationConfig) {
        return null;
    }

    public h w() {
        return null;
    }

    public h x() {
        return null;
    }

    public JavaType y(DeserializationConfig deserializationConfig) {
        return null;
    }

    public SettableBeanProperty[] z(DeserializationConfig deserializationConfig) {
        return null;
    }

    public static class a extends ValueInstantiator {

        /* renamed from: a  reason: collision with root package name */
        protected final Class<?> f9667a;

        public a(Class<?> cls) {
            this.f9667a = cls;
        }

        public Class<?> B() {
            return this.f9667a;
        }

        public a(JavaType javaType) {
            this.f9667a = javaType.p();
        }
    }
}

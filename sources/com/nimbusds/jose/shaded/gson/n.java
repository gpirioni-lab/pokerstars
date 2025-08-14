package com.nimbusds.jose.shaded.gson;

import java.math.BigInteger;
import java.util.Objects;
import zc.f;

public final class n extends i {

    /* renamed from: a  reason: collision with root package name */
    private final Object f21341a;

    public n(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f21341a = bool;
    }

    private static boolean n(n nVar) {
        Object obj = nVar.f21341a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f21341a == null) {
            if (nVar.f21341a == null) {
                return true;
            }
            return false;
        } else if (!n(this) || !n(nVar)) {
            Object obj2 = this.f21341a;
            if (!(obj2 instanceof Number) || !(nVar.f21341a instanceof Number)) {
                return obj2.equals(nVar.f21341a);
            }
            double doubleValue = j().doubleValue();
            double doubleValue2 = nVar.j().doubleValue();
            if (doubleValue == doubleValue2) {
                return true;
            }
            if (!Double.isNaN(doubleValue) || !Double.isNaN(doubleValue2)) {
                return false;
            }
            return true;
        } else if (j().longValue() == nVar.j().longValue()) {
            return true;
        } else {
            return false;
        }
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f21341a == null) {
            return 31;
        }
        if (n(this)) {
            doubleToLongBits = j().longValue();
        } else {
            Object obj = this.f21341a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(j().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public boolean i() {
        if (l()) {
            return ((Boolean) this.f21341a).booleanValue();
        }
        return Boolean.parseBoolean(k());
    }

    public Number j() {
        Object obj = this.f21341a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new f((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public String k() {
        Object obj = this.f21341a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (o()) {
            return j().toString();
        }
        if (l()) {
            return ((Boolean) this.f21341a).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f21341a.getClass());
    }

    public boolean l() {
        return this.f21341a instanceof Boolean;
    }

    public boolean o() {
        return this.f21341a instanceof Number;
    }

    public boolean q() {
        return this.f21341a instanceof String;
    }

    public n(Number number) {
        Objects.requireNonNull(number);
        this.f21341a = number;
    }

    public n(String str) {
        Objects.requireNonNull(str);
        this.f21341a = str;
    }
}

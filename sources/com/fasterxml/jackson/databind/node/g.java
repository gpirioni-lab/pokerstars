package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.io.NumberOutput;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

public class g extends n {

    /* renamed from: a  reason: collision with root package name */
    protected final double f10232a;

    public g(double d10) {
        this.f10232a = d10;
    }

    public static g H(double d10) {
        return new g(d10);
    }

    public long D() {
        return (long) this.f10232a;
    }

    public Number E() {
        return Double.valueOf(this.f10232a);
    }

    public boolean G() {
        return Double.isNaN(this.f10232a) || Double.isInfinite(this.f10232a);
    }

    public JsonParser.b b() {
        return JsonParser.b.DOUBLE;
    }

    public h c() {
        return h.VALUE_NUMBER_FLOAT;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.f1(this.f10232a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof g)) {
            return false;
        }
        if (Double.compare(this.f10232a, ((g) obj).f10232a) == 0) {
            return true;
        }
        return false;
    }

    public String g() {
        return NumberOutput.e(this.f10232a);
    }

    public BigInteger h() {
        return j().toBigInteger();
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f10232a);
        return ((int) doubleToLongBits) ^ ((int) (doubleToLongBits >> 32));
    }

    public BigDecimal j() {
        return BigDecimal.valueOf(this.f10232a);
    }

    public double l() {
        return this.f10232a;
    }

    public int u() {
        return (int) this.f10232a;
    }
}

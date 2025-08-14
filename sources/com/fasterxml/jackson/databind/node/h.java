package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.io.NumberOutput;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

public class h extends n {

    /* renamed from: a  reason: collision with root package name */
    protected final float f10233a;

    public h(float f10) {
        this.f10233a = f10;
    }

    public static h H(float f10) {
        return new h(f10);
    }

    public long D() {
        return (long) this.f10233a;
    }

    public Number E() {
        return Float.valueOf(this.f10233a);
    }

    public boolean G() {
        return Float.isNaN(this.f10233a) || Float.isInfinite(this.f10233a);
    }

    public JsonParser.b b() {
        return JsonParser.b.FLOAT;
    }

    public com.fasterxml.jackson.core.h c() {
        return com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.g1(this.f10233a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        if (Float.compare(this.f10233a, ((h) obj).f10233a) == 0) {
            return true;
        }
        return false;
    }

    public String g() {
        return NumberOutput.f(this.f10233a);
    }

    public BigInteger h() {
        return j().toBigInteger();
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f10233a);
    }

    public BigDecimal j() {
        return BigDecimal.valueOf((double) this.f10233a);
    }

    public double l() {
        return (double) this.f10233a;
    }

    public int u() {
        return (int) this.f10233a;
    }
}

package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.io.NumberOutput;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

public class k extends n {

    /* renamed from: a  reason: collision with root package name */
    protected final long f10236a;

    public k(long j10) {
        this.f10236a = j10;
    }

    public static k H(long j10) {
        return new k(j10);
    }

    public long D() {
        return this.f10236a;
    }

    public Number E() {
        return Long.valueOf(this.f10236a);
    }

    public JsonParser.b b() {
        return JsonParser.b.LONG;
    }

    public h c() {
        return h.VALUE_NUMBER_INT;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, f {
        jsonGenerator.i1(this.f10236a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof k) && ((k) obj).f10236a == this.f10236a) {
            return true;
        }
        return false;
    }

    public String g() {
        return NumberOutput.h(this.f10236a);
    }

    public BigInteger h() {
        return BigInteger.valueOf(this.f10236a);
    }

    public int hashCode() {
        long j10 = this.f10236a;
        return ((int) j10) ^ ((int) (j10 >> 32));
    }

    public BigDecimal j() {
        return BigDecimal.valueOf(this.f10236a);
    }

    public double l() {
        return (double) this.f10236a;
    }

    public int u() {
        return (int) this.f10236a;
    }
}

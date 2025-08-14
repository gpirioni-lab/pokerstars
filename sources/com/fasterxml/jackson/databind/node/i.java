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

public class i extends n {

    /* renamed from: b  reason: collision with root package name */
    private static final i[] f10234b = new i[12];

    /* renamed from: a  reason: collision with root package name */
    protected final int f10235a;

    static {
        for (int i10 = 0; i10 < 12; i10++) {
            f10234b[i10] = new i(i10 - 1);
        }
    }

    public i(int i10) {
        this.f10235a = i10;
    }

    public static i H(int i10) {
        if (i10 > 10 || i10 < -1) {
            return new i(i10);
        }
        return f10234b[i10 - -1];
    }

    public long D() {
        return (long) this.f10235a;
    }

    public Number E() {
        return Integer.valueOf(this.f10235a);
    }

    public JsonParser.b b() {
        return JsonParser.b.INT;
    }

    public h c() {
        return h.VALUE_NUMBER_INT;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, f {
        jsonGenerator.h1(this.f10235a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof i) && ((i) obj).f10235a == this.f10235a) {
            return true;
        }
        return false;
    }

    public String g() {
        return NumberOutput.g(this.f10235a);
    }

    public BigInteger h() {
        return BigInteger.valueOf((long) this.f10235a);
    }

    public int hashCode() {
        return this.f10235a;
    }

    public BigDecimal j() {
        return BigDecimal.valueOf((long) this.f10235a);
    }

    public double l() {
        return (double) this.f10235a;
    }

    public int u() {
        return this.f10235a;
    }
}

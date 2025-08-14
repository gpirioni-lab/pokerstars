package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

public class b extends n {

    /* renamed from: b  reason: collision with root package name */
    private static final BigInteger f10215b = BigInteger.valueOf(-2147483648L);

    /* renamed from: c  reason: collision with root package name */
    private static final BigInteger f10216c = BigInteger.valueOf(2147483647L);

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f10217d = BigInteger.valueOf(Long.MIN_VALUE);

    /* renamed from: e  reason: collision with root package name */
    private static final BigInteger f10218e = BigInteger.valueOf(Long.MAX_VALUE);

    /* renamed from: a  reason: collision with root package name */
    protected final BigInteger f10219a;

    public b(BigInteger bigInteger) {
        this.f10219a = bigInteger;
    }

    public static b H(BigInteger bigInteger) {
        return new b(bigInteger);
    }

    public long D() {
        return this.f10219a.longValue();
    }

    public Number E() {
        return this.f10219a;
    }

    public JsonParser.b b() {
        return JsonParser.b.BIG_INTEGER;
    }

    public h c() {
        return h.VALUE_NUMBER_INT;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, f {
        jsonGenerator.l1(this.f10219a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof b)) {
            return ((b) obj).f10219a.equals(this.f10219a);
        }
        return false;
    }

    public String g() {
        return this.f10219a.toString();
    }

    public BigInteger h() {
        return this.f10219a;
    }

    public int hashCode() {
        return this.f10219a.hashCode();
    }

    public BigDecimal j() {
        return new BigDecimal(this.f10219a);
    }

    public double l() {
        return this.f10219a.doubleValue();
    }

    public int u() {
        return this.f10219a.intValue();
    }
}

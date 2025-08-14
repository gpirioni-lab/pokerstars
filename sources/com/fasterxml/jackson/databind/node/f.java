package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

public class f extends n {

    /* renamed from: b  reason: collision with root package name */
    public static final f f10226b = new f(BigDecimal.ZERO);

    /* renamed from: c  reason: collision with root package name */
    private static final BigDecimal f10227c = BigDecimal.valueOf(-2147483648L);

    /* renamed from: d  reason: collision with root package name */
    private static final BigDecimal f10228d = BigDecimal.valueOf(2147483647L);

    /* renamed from: e  reason: collision with root package name */
    private static final BigDecimal f10229e = BigDecimal.valueOf(Long.MIN_VALUE);

    /* renamed from: f  reason: collision with root package name */
    private static final BigDecimal f10230f = BigDecimal.valueOf(Long.MAX_VALUE);

    /* renamed from: a  reason: collision with root package name */
    protected final BigDecimal f10231a;

    public f(BigDecimal bigDecimal) {
        this.f10231a = bigDecimal;
    }

    public static f H(BigDecimal bigDecimal) {
        return new f(bigDecimal);
    }

    public long D() {
        return this.f10231a.longValue();
    }

    public Number E() {
        return this.f10231a;
    }

    public JsonParser.b b() {
        return JsonParser.b.BIG_DECIMAL;
    }

    public h c() {
        return h.VALUE_NUMBER_FLOAT;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, com.fasterxml.jackson.core.f {
        jsonGenerator.k1(this.f10231a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof f) && ((f) obj).f10231a.compareTo(this.f10231a) == 0) {
            return true;
        }
        return false;
    }

    public String g() {
        return this.f10231a.toString();
    }

    public BigInteger h() {
        return this.f10231a.toBigInteger();
    }

    public int hashCode() {
        return Double.valueOf(l()).hashCode();
    }

    public BigDecimal j() {
        return this.f10231a;
    }

    public double l() {
        return this.f10231a.doubleValue();
    }

    public int u() {
        return this.f10231a.intValue();
    }
}

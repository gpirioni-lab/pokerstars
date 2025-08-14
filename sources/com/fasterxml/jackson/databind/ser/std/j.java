package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.ser.f;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

@r6.a
public class j extends q<Number> implements f {

    /* renamed from: d  reason: collision with root package name */
    public static final j f10456d = new j(Number.class);

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f10457c;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10458a;

        static {
            int[] iArr = new int[JsonFormat.c.values().length];
            f10458a = iArr;
            try {
                iArr[JsonFormat.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(Class<? extends Number> cls) {
        super(cls, false);
        boolean z10 = false;
        this.f10457c = cls == BigInteger.class ? true : z10;
    }

    public h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        JsonFormat.Value n10 = n(serializerProvider, cVar, c());
        if (n10 == null || a.f10458a[n10.f().ordinal()] != 1) {
            return this;
        }
        return t.f10467c;
    }

    /* renamed from: u */
    public void f(Number number, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (number instanceof BigDecimal) {
            jsonGenerator.k1((BigDecimal) number);
        } else if (number instanceof BigInteger) {
            jsonGenerator.l1((BigInteger) number);
        } else if (number instanceof Long) {
            jsonGenerator.i1(number.longValue());
        } else if (number instanceof Double) {
            jsonGenerator.f1(number.doubleValue());
        } else if (number instanceof Float) {
            jsonGenerator.g1(number.floatValue());
        } else if ((number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            jsonGenerator.h1(number.intValue());
        } else {
            jsonGenerator.j1(number.toString());
        }
    }
}

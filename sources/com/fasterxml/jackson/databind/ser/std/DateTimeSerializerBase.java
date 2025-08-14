package com.fasterxml.jackson.databind.ser.std;

import androidx.camera.view.h;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import t6.a;
import t6.d;

public abstract class DateTimeSerializerBase<T> extends q<T> implements f {

    /* renamed from: c  reason: collision with root package name */
    protected final Boolean f10384c;

    /* renamed from: d  reason: collision with root package name */
    protected final DateFormat f10385d;

    /* renamed from: e  reason: collision with root package name */
    protected final AtomicReference<DateFormat> f10386e;

    protected DateTimeSerializerBase(Class<T> cls, Boolean bool, DateFormat dateFormat) {
        super(cls);
        AtomicReference<DateFormat> atomicReference;
        this.f10384c = bool;
        this.f10385d = dateFormat;
        if (dateFormat == null) {
            atomicReference = null;
        } else {
            atomicReference = new AtomicReference<>();
        }
        this.f10386e = atomicReference;
    }

    /* access modifiers changed from: protected */
    public void _acceptJsonFormatVisitor(a aVar, JavaType javaType, boolean z10) throws JsonMappingException {
        if (z10) {
            q(aVar, javaType, JsonParser.b.LONG, d.UTC_MILLISEC);
        } else {
            r(aVar, javaType, d.DATE_TIME);
        }
    }

    /* access modifiers changed from: protected */
    public boolean _asTimestamp(SerializerProvider serializerProvider) {
        Boolean bool = this.f10384c;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.f10385d != null) {
            return false;
        }
        if (serializerProvider != null) {
            return serializerProvider.U(q.WRITE_DATES_AS_TIMESTAMPS);
        }
        throw new IllegalArgumentException("Null SerializerProvider passed for " + c().getName());
    }

    /* access modifiers changed from: protected */
    public void _serializeAsString(Date date, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (this.f10385d == null) {
            serializerProvider.o(date, jsonGenerator);
            return;
        }
        DateFormat andSet = this.f10386e.getAndSet((Object) null);
        if (andSet == null) {
            andSet = (DateFormat) this.f10385d.clone();
        }
        jsonGenerator.B1(andSet.format(date));
        h.a(this.f10386e, (Object) null, andSet);
    }

    /* access modifiers changed from: protected */
    public abstract long _timestamp(T t10);

    public com.fasterxml.jackson.databind.h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        boolean z10;
        SimpleDateFormat simpleDateFormat;
        Locale locale;
        TimeZone timeZone;
        JsonFormat.Value n10 = n(serializerProvider, cVar, c());
        if (n10 == null) {
            return this;
        }
        JsonFormat.c f10 = n10.f();
        if (f10.isNumeric()) {
            return u(Boolean.TRUE, (DateFormat) null);
        }
        if (n10.i()) {
            if (n10.h()) {
                locale = n10.d();
            } else {
                locale = serializerProvider.M();
            }
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(n10.e(), locale);
            if (n10.k()) {
                timeZone = n10.g();
            } else {
                timeZone = serializerProvider.N();
            }
            simpleDateFormat2.setTimeZone(timeZone);
            return u(Boolean.FALSE, simpleDateFormat2);
        }
        boolean h10 = n10.h();
        boolean k10 = n10.k();
        boolean z11 = true;
        if (f10 == JsonFormat.c.STRING) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!h10 && !k10 && !z10) {
            return this;
        }
        DateFormat k11 = serializerProvider.d().k();
        if (k11 instanceof StdDateFormat) {
            StdDateFormat stdDateFormat = (StdDateFormat) k11;
            if (n10.h()) {
                stdDateFormat = stdDateFormat.l(n10.d());
            }
            if (n10.k()) {
                stdDateFormat = stdDateFormat.m(n10.g());
            }
            return u(Boolean.FALSE, stdDateFormat);
        }
        if (!(k11 instanceof SimpleDateFormat)) {
            serializerProvider.j(c(), String.format("Configured `DateFormat` (%s) not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`", new Object[]{k11.getClass().getName()}));
        }
        SimpleDateFormat simpleDateFormat3 = (SimpleDateFormat) k11;
        if (h10) {
            simpleDateFormat = new SimpleDateFormat(simpleDateFormat3.toPattern(), n10.d());
        } else {
            simpleDateFormat = (SimpleDateFormat) simpleDateFormat3.clone();
        }
        TimeZone g10 = n10.g();
        if (g10 == null || g10.equals(simpleDateFormat.getTimeZone())) {
            z11 = false;
        }
        if (z11) {
            simpleDateFormat.setTimeZone(g10);
        }
        return u(Boolean.FALSE, simpleDateFormat);
    }

    public boolean d(SerializerProvider serializerProvider, T t10) {
        return false;
    }

    public abstract DateTimeSerializerBase<T> u(Boolean bool, DateFormat dateFormat);
}

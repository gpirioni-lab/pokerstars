package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import r6.a;

@a
public class DateSerializer extends DateTimeSerializerBase<Date> {

    /* renamed from: f  reason: collision with root package name */
    public static final DateSerializer f10383f = new DateSerializer();

    public DateSerializer() {
        this((Boolean) null, (DateFormat) null);
    }

    /* renamed from: v */
    public void f(Date date, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (_asTimestamp(serializerProvider)) {
            jsonGenerator.i1(_timestamp(date));
        } else {
            _serializeAsString(date, jsonGenerator, serializerProvider);
        }
    }

    /* renamed from: w */
    public DateSerializer u(Boolean bool, DateFormat dateFormat) {
        return new DateSerializer(bool, dateFormat);
    }

    public DateSerializer(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }

    /* access modifiers changed from: protected */
    public long _timestamp(Date date) {
        if (date == null) {
            return 0;
        }
        return date.getTime();
    }
}

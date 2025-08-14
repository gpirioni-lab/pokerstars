package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import r6.a;

@a
public class SqlDateSerializer extends DateTimeSerializerBase<Date> {
    public SqlDateSerializer() {
        this((Boolean) null, (DateFormat) null);
    }

    /* renamed from: v */
    public void f(Date date, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (_asTimestamp(serializerProvider)) {
            jsonGenerator.i1(_timestamp(date));
        } else if (this.f10385d == null) {
            jsonGenerator.B1(date.toString());
        } else {
            _serializeAsString(date, jsonGenerator, serializerProvider);
        }
    }

    /* renamed from: w */
    public SqlDateSerializer u(Boolean bool, DateFormat dateFormat) {
        return new SqlDateSerializer(bool, dateFormat);
    }

    protected SqlDateSerializer(Boolean bool, DateFormat dateFormat) {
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

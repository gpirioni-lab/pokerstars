package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import java.sql.Time;
import r6.a;

@a
public class n extends q<Time> {
    public n() {
        super(Time.class);
    }

    /* renamed from: u */
    public void f(Time time, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.B1(time.toString());
    }
}

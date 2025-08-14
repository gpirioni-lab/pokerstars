package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.b;
import com.fasterxml.jackson.databind.ser.i;

public class h implements b, com.fasterxml.jackson.databind.ser.h {

    static class a implements com.fasterxml.jackson.databind.ser.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f10355a;

        a(b bVar) {
            this.f10355a = bVar;
        }

        public void b(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, i iVar) throws Exception {
            this.f10355a.a(obj, jsonGenerator, serializerProvider, (BeanPropertyWriter) iVar);
        }
    }

    public static com.fasterxml.jackson.databind.ser.h c(b bVar) {
        return new a(bVar);
    }
}

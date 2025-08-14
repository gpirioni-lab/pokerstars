package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.g;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import r6.a;

@a
public class m extends StdSerializer<g> {

    /* renamed from: c  reason: collision with root package name */
    public static final m f10466c = new m();

    protected m() {
        super(g.class);
    }

    /* renamed from: u */
    public boolean d(SerializerProvider serializerProvider, g gVar) {
        if (gVar instanceof g.a) {
            return ((g.a) gVar).f(serializerProvider);
        }
        return false;
    }

    /* renamed from: v */
    public void f(g gVar, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        gVar.e(jsonGenerator, serializerProvider);
    }

    /* renamed from: w */
    public final void g(g gVar, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        gVar.d(jsonGenerator, serializerProvider, typeSerializer);
    }
}

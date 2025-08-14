package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.ser.std.CalendarSerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.Calendar;
import javax.xml.datatype.XMLGregorianCalendar;

public class CoreXMLSerializers$XMLGregorianCalendarSerializer extends StdSerializer<XMLGregorianCalendar> implements f {

    /* renamed from: d  reason: collision with root package name */
    static final CoreXMLSerializers$XMLGregorianCalendarSerializer f9955d = new CoreXMLSerializers$XMLGregorianCalendarSerializer();

    /* renamed from: c  reason: collision with root package name */
    final h<Object> f9956c;

    public CoreXMLSerializers$XMLGregorianCalendarSerializer() {
        this(CalendarSerializer.f10382f);
    }

    /* access modifiers changed from: protected */
    public Calendar _convert(XMLGregorianCalendar xMLGregorianCalendar) {
        if (xMLGregorianCalendar == null) {
            return null;
        }
        return xMLGregorianCalendar.toGregorianCalendar();
    }

    public h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        h<?> P = serializerProvider.P(this.f9956c, cVar);
        if (P != this.f9956c) {
            return new CoreXMLSerializers$XMLGregorianCalendarSerializer(P);
        }
        return this;
    }

    /* renamed from: u */
    public boolean d(SerializerProvider serializerProvider, XMLGregorianCalendar xMLGregorianCalendar) {
        return this.f9956c.d(serializerProvider, _convert(xMLGregorianCalendar));
    }

    /* renamed from: v */
    public void f(XMLGregorianCalendar xMLGregorianCalendar, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        this.f9956c.f(_convert(xMLGregorianCalendar), jsonGenerator, serializerProvider);
    }

    /* renamed from: w */
    public void g(XMLGregorianCalendar xMLGregorianCalendar, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        this.f9956c.g(_convert(xMLGregorianCalendar), jsonGenerator, serializerProvider, typeSerializer);
    }

    protected CoreXMLSerializers$XMLGregorianCalendarSerializer(h<?> hVar) {
        super(XMLGregorianCalendar.class);
        this.f9956c = hVar;
    }
}

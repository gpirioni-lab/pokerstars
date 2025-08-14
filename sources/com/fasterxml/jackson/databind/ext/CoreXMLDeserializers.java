package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.g;
import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import java.io.IOException;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;

public class CoreXMLDeserializers extends g.a {

    /* renamed from: a  reason: collision with root package name */
    static final DatatypeFactory f9953a;

    public static class Std extends FromStringDeserializer<Object> {
        private static final long serialVersionUID = 1;

        /* renamed from: d  reason: collision with root package name */
        protected final int f9954d;

        /* access modifiers changed from: protected */
        public Object _deserialize(String str, DeserializationContext deserializationContext) throws IOException {
            int i10 = this.f9954d;
            if (i10 == 1) {
                return CoreXMLDeserializers.f9953a.newDuration(str);
            }
            if (i10 == 2) {
                try {
                    return _gregorianFromDate(deserializationContext, _parseDate(str, deserializationContext));
                } catch (JsonMappingException unused) {
                    return CoreXMLDeserializers.f9953a.newXMLGregorianCalendar(str);
                }
            } else if (i10 == 3) {
                return QName.valueOf(str);
            } else {
                throw new IllegalStateException();
            }
        }

        /* access modifiers changed from: protected */
        public XMLGregorianCalendar _gregorianFromDate(DeserializationContext deserializationContext, Date date) {
            if (date == null) {
                return null;
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTime(date);
            TimeZone J = deserializationContext.J();
            if (J != null) {
                gregorianCalendar.setTimeZone(J);
            }
            return CoreXMLDeserializers.f9953a.newXMLGregorianCalendar(gregorianCalendar);
        }

        public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            if (this.f9954d != 2 || !jsonParser.l1(h.VALUE_NUMBER_INT)) {
                return super.d(jsonParser, deserializationContext);
            }
            return _gregorianFromDate(deserializationContext, _parseDate(jsonParser, deserializationContext));
        }
    }

    static {
        try {
            f9953a = DatatypeFactory.newInstance();
        } catch (DatatypeConfigurationException e10) {
            throw new RuntimeException(e10);
        }
    }
}

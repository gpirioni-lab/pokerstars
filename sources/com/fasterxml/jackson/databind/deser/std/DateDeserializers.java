package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.TimeZone;

public class DateDeserializers {

    /* renamed from: a  reason: collision with root package name */
    private static final HashSet<String> f9802a = new HashSet<>();

    @r6.a
    public static class b extends DateBasedDeserializer<Date> {

        /* renamed from: f  reason: collision with root package name */
        public static final b f9806f = new b();

        public b() {
            super(Date.class);
        }

        /* renamed from: E */
        public Date d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            return _parseDate(jsonParser, deserializationContext);
        }

        /* access modifiers changed from: protected */
        /* renamed from: F */
        public b D(DateFormat dateFormat, String str) {
            return new b(this, dateFormat, str);
        }

        public /* bridge */ /* synthetic */ f a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            return super.a(deserializationContext, cVar);
        }

        public b(b bVar, DateFormat dateFormat, String str) {
            super(bVar, dateFormat, str);
        }
    }

    public static class c extends DateBasedDeserializer<java.sql.Date> {
        public c() {
            super(java.sql.Date.class);
        }

        /* renamed from: E */
        public java.sql.Date d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            Date _parseDate = _parseDate(jsonParser, deserializationContext);
            if (_parseDate == null) {
                return null;
            }
            return new java.sql.Date(_parseDate.getTime());
        }

        /* access modifiers changed from: protected */
        /* renamed from: F */
        public c D(DateFormat dateFormat, String str) {
            return new c(this, dateFormat, str);
        }

        public /* bridge */ /* synthetic */ f a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            return super.a(deserializationContext, cVar);
        }

        public c(c cVar, DateFormat dateFormat, String str) {
            super(cVar, dateFormat, str);
        }
    }

    public static class d extends DateBasedDeserializer<Timestamp> {
        public d() {
            super(Timestamp.class);
        }

        /* renamed from: E */
        public Timestamp d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            Date _parseDate = _parseDate(jsonParser, deserializationContext);
            if (_parseDate == null) {
                return null;
            }
            return new Timestamp(_parseDate.getTime());
        }

        /* access modifiers changed from: protected */
        /* renamed from: F */
        public d D(DateFormat dateFormat, String str) {
            return new d(this, dateFormat, str);
        }

        public /* bridge */ /* synthetic */ f a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            return super.a(deserializationContext, cVar);
        }

        public d(d dVar, DateFormat dateFormat, String str) {
            super(dVar, dateFormat, str);
        }
    }

    static {
        Class[] clsArr = {Calendar.class, GregorianCalendar.class, java.sql.Date.class, Date.class, Timestamp.class};
        for (int i10 = 0; i10 < 5; i10++) {
            f9802a.add(clsArr[i10].getName());
        }
    }

    public static f<?> a(Class<?> cls, String str) {
        if (!f9802a.contains(str)) {
            return null;
        }
        if (cls == Calendar.class) {
            return new a();
        }
        if (cls == Date.class) {
            return b.f9806f;
        }
        if (cls == java.sql.Date.class) {
            return new c();
        }
        if (cls == Timestamp.class) {
            return new d();
        }
        if (cls == GregorianCalendar.class) {
            return new a(GregorianCalendar.class);
        }
        return null;
    }

    @r6.a
    public static class a extends DateBasedDeserializer<Calendar> {

        /* renamed from: f  reason: collision with root package name */
        protected final Constructor<Calendar> f9805f;

        public a() {
            super(Calendar.class);
            this.f9805f = null;
        }

        /* renamed from: E */
        public Calendar d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            Date _parseDate = _parseDate(jsonParser, deserializationContext);
            if (_parseDate == null) {
                return null;
            }
            Constructor<Calendar> constructor = this.f9805f;
            if (constructor == null) {
                return deserializationContext.n(_parseDate);
            }
            try {
                Calendar newInstance = constructor.newInstance(new Object[0]);
                newInstance.setTimeInMillis(_parseDate.getTime());
                TimeZone J = deserializationContext.J();
                if (J != null) {
                    newInstance.setTimeZone(J);
                }
                return newInstance;
            } catch (Exception e10) {
                return (Calendar) deserializationContext.K(m(), _parseDate, e10);
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: F */
        public a D(DateFormat dateFormat, String str) {
            return new a(this, dateFormat, str);
        }

        public /* bridge */ /* synthetic */ f a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            return super.a(deserializationContext, cVar);
        }

        public a(Class<? extends Calendar> cls) {
            super(cls);
            this.f9805f = ClassUtil.m(cls, false);
        }

        public a(a aVar, DateFormat dateFormat, String str) {
            super(aVar, dateFormat, str);
            this.f9805f = aVar.f9805f;
        }
    }

    protected static abstract class DateBasedDeserializer<T> extends n<T> implements com.fasterxml.jackson.databind.deser.b {

        /* renamed from: d  reason: collision with root package name */
        protected final DateFormat f9803d;

        /* renamed from: e  reason: collision with root package name */
        protected final String f9804e;

        protected DateBasedDeserializer(Class<?> cls) {
            super(cls);
            this.f9803d = null;
            this.f9804e = null;
        }

        /* access modifiers changed from: protected */
        public abstract DateBasedDeserializer<T> D(DateFormat dateFormat, String str);

        /* access modifiers changed from: protected */
        public Date _parseDate(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            Date parse;
            if (this.f9803d == null || !jsonParser.l1(h.VALUE_STRING)) {
                return super._parseDate(jsonParser, deserializationContext);
            }
            String trim = jsonParser.X0().trim();
            if (trim.length() == 0) {
                return (Date) i(deserializationContext);
            }
            synchronized (this.f9803d) {
                try {
                    parse = this.f9803d.parse(trim);
                } catch (ParseException unused) {
                    return (Date) deserializationContext.W(m(), trim, "expected format \"%s\"", this.f9804e);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return parse;
        }

        public f<?> a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            StdDateFormat stdDateFormat;
            StdDateFormat stdDateFormat2;
            Locale locale;
            Locale locale2;
            JsonFormat.Value v10 = v(deserializationContext, cVar, m());
            if (v10 != null) {
                TimeZone g10 = v10.g();
                Boolean c10 = v10.c();
                if (v10.i()) {
                    String e10 = v10.e();
                    if (v10.h()) {
                        locale2 = v10.d();
                    } else {
                        locale2 = deserializationContext.G();
                    }
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(e10, locale2);
                    if (g10 == null) {
                        g10 = deserializationContext.J();
                    }
                    simpleDateFormat.setTimeZone(g10);
                    if (c10 != null) {
                        simpleDateFormat.setLenient(c10.booleanValue());
                    }
                    return D(simpleDateFormat, e10);
                } else if (g10 != null) {
                    DateFormat k10 = deserializationContext.d().k();
                    if (k10.getClass() == StdDateFormat.class) {
                        if (v10.h()) {
                            locale = v10.d();
                        } else {
                            locale = deserializationContext.G();
                        }
                        StdDateFormat l10 = ((StdDateFormat) k10).m(g10).l(locale);
                        stdDateFormat2 = l10;
                        if (c10 != null) {
                            stdDateFormat2 = l10.k(c10);
                        }
                    } else {
                        DateFormat dateFormat = (DateFormat) k10.clone();
                        dateFormat.setTimeZone(g10);
                        stdDateFormat2 = dateFormat;
                        if (c10 != null) {
                            dateFormat.setLenient(c10.booleanValue());
                            stdDateFormat2 = dateFormat;
                        }
                    }
                    return D(stdDateFormat2, this.f9804e);
                } else if (c10 != null) {
                    DateFormat k11 = deserializationContext.d().k();
                    String str = this.f9804e;
                    if (k11.getClass() == StdDateFormat.class) {
                        StdDateFormat k12 = ((StdDateFormat) k11).k(c10);
                        str = k12.j();
                        stdDateFormat = k12;
                    } else {
                        DateFormat dateFormat2 = (DateFormat) k11.clone();
                        dateFormat2.setLenient(c10.booleanValue());
                        boolean z10 = dateFormat2 instanceof SimpleDateFormat;
                        stdDateFormat = dateFormat2;
                        if (z10) {
                            ((SimpleDateFormat) dateFormat2).toPattern();
                            stdDateFormat = dateFormat2;
                        }
                    }
                    if (str == null) {
                        str = "[unknown]";
                    }
                    return D(stdDateFormat, str);
                }
            }
            return this;
        }

        protected DateBasedDeserializer(DateBasedDeserializer<T> dateBasedDeserializer, DateFormat dateFormat, String str) {
            super(dateBasedDeserializer.f9880a);
            this.f9803d = dateFormat;
            this.f9804e = str;
        }
    }
}

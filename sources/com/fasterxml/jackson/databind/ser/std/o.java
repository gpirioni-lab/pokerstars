package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.d;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

public class o {

    public static class a extends q<AtomicBoolean> {
        public a() {
            super(AtomicBoolean.class, false);
        }

        /* renamed from: u */
        public void f(AtomicBoolean atomicBoolean, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, d {
            jsonGenerator.X0(atomicBoolean.get());
        }
    }

    public static class b extends q<AtomicInteger> {
        public b() {
            super(AtomicInteger.class, false);
        }

        /* renamed from: u */
        public void f(AtomicInteger atomicInteger, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, d {
            jsonGenerator.h1(atomicInteger.get());
        }
    }

    public static class c extends q<AtomicLong> {
        public c() {
            super(AtomicLong.class, false);
        }

        /* renamed from: u */
        public void f(AtomicLong atomicLong, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, d {
            jsonGenerator.i1(atomicLong.get());
        }
    }

    public static Collection<Map.Entry<Class<?>, Object>> a() {
        HashMap hashMap = new HashMap();
        hashMap.put(URL.class, new t(URL.class));
        hashMap.put(URI.class, new t(URI.class));
        hashMap.put(Currency.class, new t(Currency.class));
        hashMap.put(UUID.class, new UUIDSerializer());
        hashMap.put(Pattern.class, new t(Pattern.class));
        hashMap.put(Locale.class, new t(Locale.class));
        hashMap.put(AtomicBoolean.class, a.class);
        hashMap.put(AtomicInteger.class, b.class);
        hashMap.put(AtomicLong.class, c.class);
        hashMap.put(File.class, e.class);
        hashMap.put(Class.class, d.class);
        i iVar = i.f10455c;
        hashMap.put(Void.class, iVar);
        hashMap.put(Void.TYPE, iVar);
        try {
            hashMap.put(Timestamp.class, DateSerializer.f10383f);
            hashMap.put(Date.class, SqlDateSerializer.class);
            hashMap.put(Time.class, n.class);
        } catch (NoClassDefFoundError unused) {
        }
        return hashMap.entrySet();
    }
}

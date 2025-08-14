package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.deser.g;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.ser.l;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class e implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private static final Class<?> f9961a = Node.class;

    /* renamed from: b  reason: collision with root package name */
    private static final Class<?> f9962b;

    /* renamed from: c  reason: collision with root package name */
    private static final a f9963c;

    /* renamed from: d  reason: collision with root package name */
    public static final e f9964d = new e();
    private static final long serialVersionUID = 1;

    static {
        a aVar = null;
        Class<Document> cls = Document.class;
        f9962b = cls;
        try {
            aVar = a.f();
        } catch (Throwable unused) {
        }
        f9963c = aVar;
    }

    protected e() {
    }

    private boolean c(Class<?> cls, String str) {
        boolean startsWith;
        do {
            Class<? super Object> superclass = r3.getSuperclass();
            Class<? super Object> cls2 = cls;
            if (superclass == null || superclass == Object.class) {
                return false;
            }
            startsWith = superclass.getName().startsWith(str);
            cls2 = superclass;
        } while (!startsWith);
        return true;
    }

    private Object d(String str) {
        try {
            return ClassUtil.h(Class.forName(str), false);
        } catch (Exception | LinkageError unused) {
            return null;
        }
    }

    public f<?> a(JavaType javaType, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException {
        Object d10;
        f<?> c10;
        Class<?> p10 = javaType.p();
        a aVar = f9963c;
        if (aVar != null && (c10 = aVar.c(p10)) != null) {
            return c10;
        }
        Class<?> cls = f9961a;
        if (cls != null && cls.isAssignableFrom(p10)) {
            return (f) d("com.fasterxml.jackson.databind.ext.DOMDeserializer$NodeDeserializer");
        }
        Class<?> cls2 = f9962b;
        if (cls2 != null && cls2.isAssignableFrom(p10)) {
            return (f) d("com.fasterxml.jackson.databind.ext.DOMDeserializer$DocumentDeserializer");
        }
        if ((p10.getName().startsWith("javax.xml.") || c(p10, "javax.xml.")) && (d10 = d("com.fasterxml.jackson.databind.ext.CoreXMLDeserializers")) != null) {
            return ((g) d10).d(javaType, deserializationConfig, bVar);
        }
        return null;
    }

    public h<?> b(SerializationConfig serializationConfig, JavaType javaType, b bVar) {
        Object d10;
        h<?> d11;
        Class<?> p10 = javaType.p();
        a aVar = f9963c;
        if (aVar != null && (d11 = aVar.d(p10)) != null) {
            return d11;
        }
        Class<?> cls = f9961a;
        if (cls != null && cls.isAssignableFrom(p10)) {
            return (h) d("com.fasterxml.jackson.databind.ext.DOMSerializer");
        }
        if ((p10.getName().startsWith("javax.xml.") || c(p10, "javax.xml.")) && (d10 = d("com.fasterxml.jackson.databind.ext.CoreXMLSerializers")) != null) {
            return ((l) d10).c(serializationConfig, javaType, bVar);
        }
        return null;
    }
}

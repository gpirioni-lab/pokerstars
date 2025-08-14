package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final HashSet<String> f9932a = new HashSet<>();

    static {
        Class[] clsArr = {UUID.class, AtomicBoolean.class, StackTraceElement.class, ByteBuffer.class, Void.class};
        for (int i10 = 0; i10 < 5; i10++) {
            f9932a.add(clsArr[i10].getName());
        }
        for (Class name : FromStringDeserializer.E()) {
            f9932a.add(name.getName());
        }
    }

    public static com.fasterxml.jackson.databind.f<?> a(Class<?> cls, String str) {
        if (!f9932a.contains(str)) {
            return null;
        }
        FromStringDeserializer.Std D = FromStringDeserializer.D(cls);
        if (D != null) {
            return D;
        }
        if (cls == UUID.class) {
            return new UUIDDeserializer();
        }
        if (cls == StackTraceElement.class) {
            return new l();
        }
        if (cls == AtomicBoolean.class) {
            return new b();
        }
        if (cls == ByteBuffer.class) {
            return new d();
        }
        if (cls == Void.class) {
            return i.f9939d;
        }
        return null;
    }
}

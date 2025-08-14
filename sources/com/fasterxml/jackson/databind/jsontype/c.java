package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import java.io.IOException;

public abstract class c {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10138a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.fasterxml.jackson.core.h[] r0 = com.fasterxml.jackson.core.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10138a = r0
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_STRING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10138a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NUMBER_INT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10138a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10138a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_TRUE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10138a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_FALSE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.jsontype.c.a.<clinit>():void");
        }
    }

    public static Object a(JsonParser jsonParser, DeserializationContext deserializationContext, JavaType javaType) throws IOException {
        return b(jsonParser, deserializationContext, javaType.p());
    }

    public static Object b(JsonParser jsonParser, DeserializationContext deserializationContext, Class<?> cls) throws IOException {
        Class<Boolean> cls2 = Boolean.class;
        h W = jsonParser.W();
        if (W == null) {
            return null;
        }
        int i10 = a.f10138a[W.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5 && cls.isAssignableFrom(cls2)) {
                            return Boolean.FALSE;
                        }
                    } else if (cls.isAssignableFrom(cls2)) {
                        return Boolean.TRUE;
                    }
                } else if (cls.isAssignableFrom(Double.class)) {
                    return Double.valueOf(jsonParser.a0());
                }
            } else if (cls.isAssignableFrom(Integer.class)) {
                return Integer.valueOf(jsonParser.f0());
            }
        } else if (cls.isAssignableFrom(String.class)) {
            return jsonParser.X0();
        }
        return null;
    }

    public abstract Object c(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException;

    public abstract Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException;

    public abstract Object e(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException;

    public abstract Object f(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException;

    public abstract c g(com.fasterxml.jackson.databind.c cVar);

    public abstract Class<?> h();

    public abstract String i();

    public abstract d j();

    public abstract x.a k();
}

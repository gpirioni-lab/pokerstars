package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.l;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.f;
import java.io.Closeable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import okhttp3.HttpUrl;

public class JsonMappingException extends f {
    private static final long serialVersionUID = 1;

    /* renamed from: b  reason: collision with root package name */
    protected LinkedList<a> f9412b;

    /* renamed from: c  reason: collision with root package name */
    protected transient Closeable f9413c;

    public JsonMappingException(Closeable closeable, String str) {
        super(str);
        this.f9413c = closeable;
        if (closeable instanceof JsonParser) {
            this.f9080a = ((JsonParser) closeable).b1();
        }
    }

    public static JsonMappingException e(JsonGenerator jsonGenerator, String str) {
        return new JsonMappingException((Closeable) jsonGenerator, str, (Throwable) null);
    }

    public static JsonMappingException f(JsonGenerator jsonGenerator, String str, Throwable th2) {
        return new JsonMappingException((Closeable) jsonGenerator, str, th2);
    }

    public static JsonMappingException g(JsonParser jsonParser, String str) {
        return new JsonMappingException(jsonParser, str);
    }

    public static JsonMappingException h(JsonParser jsonParser, String str, Throwable th2) {
        return new JsonMappingException((Closeable) jsonParser, str, th2);
    }

    public static JsonMappingException i(DeserializationContext deserializationContext, String str) {
        return new JsonMappingException(deserializationContext.I(), str);
    }

    public static JsonMappingException j(DeserializationContext deserializationContext, String str, Throwable th2) {
        return new JsonMappingException((Closeable) deserializationContext.I(), str, th2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.io.Closeable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.fasterxml.jackson.databind.JsonMappingException n(java.lang.Throwable r4, com.fasterxml.jackson.databind.JsonMappingException.a r5) {
        /*
            boolean r0 = r4 instanceof com.fasterxml.jackson.databind.JsonMappingException
            if (r0 == 0) goto L_0x0007
            com.fasterxml.jackson.databind.JsonMappingException r4 = (com.fasterxml.jackson.databind.JsonMappingException) r4
            goto L_0x004a
        L_0x0007:
            java.lang.String r0 = com.fasterxml.jackson.databind.util.ClassUtil.k(r4)
            if (r0 == 0) goto L_0x0013
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0031
        L_0x0013:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "(was "
            r0.append(r1)
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L_0x0031:
            r1 = 0
            boolean r2 = r4 instanceof com.fasterxml.jackson.core.f
            if (r2 == 0) goto L_0x0044
            r2 = r4
            com.fasterxml.jackson.core.f r2 = (com.fasterxml.jackson.core.f) r2
            java.lang.Object r2 = r2.d()
            boolean r3 = r2 instanceof java.io.Closeable
            if (r3 == 0) goto L_0x0044
            r1 = r2
            java.io.Closeable r1 = (java.io.Closeable) r1
        L_0x0044:
            com.fasterxml.jackson.databind.JsonMappingException r2 = new com.fasterxml.jackson.databind.JsonMappingException
            r2.<init>((java.io.Closeable) r1, (java.lang.String) r0, (java.lang.Throwable) r4)
            r4 = r2
        L_0x004a:
            r4.l(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.JsonMappingException.n(java.lang.Throwable, com.fasterxml.jackson.databind.JsonMappingException$a):com.fasterxml.jackson.databind.JsonMappingException");
    }

    public static JsonMappingException o(Throwable th2, Object obj, int i10) {
        return n(th2, new a(obj, i10));
    }

    public static JsonMappingException p(Throwable th2, Object obj, String str) {
        return n(th2, new a(obj, str));
    }

    /* access modifiers changed from: protected */
    public void _appendPathDesc(StringBuilder sb2) {
        LinkedList<a> linkedList = this.f9412b;
        if (linkedList != null) {
            Iterator<a> it = linkedList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().toString());
                if (it.hasNext()) {
                    sb2.append("->");
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public String _buildMessage() {
        StringBuilder sb2;
        String message = super.getMessage();
        if (this.f9412b == null) {
            return message;
        }
        if (message == null) {
            sb2 = new StringBuilder();
        } else {
            sb2 = new StringBuilder(message);
        }
        sb2.append(" (through reference chain: ");
        StringBuilder k10 = k(sb2);
        k10.append(')');
        return k10.toString();
    }

    @l
    public Object d() {
        return this.f9413c;
    }

    public String getLocalizedMessage() {
        return _buildMessage();
    }

    public String getMessage() {
        return _buildMessage();
    }

    public StringBuilder k(StringBuilder sb2) {
        _appendPathDesc(sb2);
        return sb2;
    }

    public void l(a aVar) {
        if (this.f9412b == null) {
            this.f9412b = new LinkedList<>();
        }
        if (this.f9412b.size() < 1000) {
            this.f9412b.addFirst(aVar);
        }
    }

    public void m(Object obj, String str) {
        l(new a(obj, str));
    }

    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }

    public static class a implements Serializable {
        private static final long serialVersionUID = 2;

        /* renamed from: a  reason: collision with root package name */
        protected transient Object f9414a;

        /* renamed from: b  reason: collision with root package name */
        protected String f9415b;

        /* renamed from: c  reason: collision with root package name */
        protected int f9416c;

        /* renamed from: d  reason: collision with root package name */
        protected String f9417d;

        protected a() {
            this.f9416c = -1;
        }

        public String a() {
            Class<?> cls;
            if (this.f9417d == null) {
                StringBuilder sb2 = new StringBuilder();
                Object obj = this.f9414a;
                if (obj != null) {
                    if (obj instanceof Class) {
                        cls = (Class) obj;
                    } else {
                        cls = obj.getClass();
                    }
                    int i10 = 0;
                    while (cls.isArray()) {
                        cls = cls.getComponentType();
                        i10++;
                    }
                    sb2.append(cls.getName());
                    while (true) {
                        i10--;
                        if (i10 < 0) {
                            break;
                        }
                        sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                    }
                } else {
                    sb2.append("UNKNOWN");
                }
                sb2.append('[');
                if (this.f9415b != null) {
                    sb2.append('\"');
                    sb2.append(this.f9415b);
                    sb2.append('\"');
                } else {
                    int i11 = this.f9416c;
                    if (i11 >= 0) {
                        sb2.append(i11);
                    } else {
                        sb2.append('?');
                    }
                }
                sb2.append(']');
                this.f9417d = sb2.toString();
            }
            return this.f9417d;
        }

        public String toString() {
            return a();
        }

        /* access modifiers changed from: package-private */
        public Object writeReplace() {
            a();
            return this;
        }

        public a(Object obj, String str) {
            this.f9416c = -1;
            this.f9414a = obj;
            if (str != null) {
                this.f9415b = str;
                return;
            }
            throw new NullPointerException("Cannot pass null fieldName");
        }

        public a(Object obj, int i10) {
            this.f9414a = obj;
            this.f9416c = i10;
        }
    }

    public JsonMappingException(Closeable closeable, String str, Throwable th2) {
        super(str, th2);
        this.f9413c = closeable;
        if (closeable instanceof JsonParser) {
            this.f9080a = ((JsonParser) closeable).b1();
        }
    }

    public JsonMappingException(Closeable closeable, String str, JsonLocation jsonLocation) {
        super(str, jsonLocation);
        this.f9413c = closeable;
    }
}

package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.DefaultSerializerProvider;
import com.fasterxml.jackson.databind.ser.impl.f;
import com.fasterxml.jackson.databind.ser.impl.i;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

public class SequenceWriter implements Closeable, Flushable {

    /* renamed from: a  reason: collision with root package name */
    protected final DefaultSerializerProvider f9468a;

    /* renamed from: b  reason: collision with root package name */
    protected final SerializationConfig f9469b;

    /* renamed from: c  reason: collision with root package name */
    protected final JsonGenerator f9470c;

    /* renamed from: d  reason: collision with root package name */
    protected final h<Object> f9471d;

    /* renamed from: e  reason: collision with root package name */
    protected final TypeSerializer f9472e;

    /* renamed from: f  reason: collision with root package name */
    protected final boolean f9473f;

    /* renamed from: g  reason: collision with root package name */
    protected final boolean f9474g;

    /* renamed from: h  reason: collision with root package name */
    protected final boolean f9475h;

    /* renamed from: i  reason: collision with root package name */
    protected f f9476i = f.d();

    /* renamed from: j  reason: collision with root package name */
    protected boolean f9477j;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f9478k;

    public SequenceWriter(DefaultSerializerProvider defaultSerializerProvider, JsonGenerator jsonGenerator, boolean z10, ObjectWriter.a aVar) throws IOException {
        this.f9468a = defaultSerializerProvider;
        this.f9470c = jsonGenerator;
        this.f9473f = z10;
        this.f9471d = aVar.c();
        this.f9472e = aVar.b();
        SerializationConfig H = defaultSerializerProvider.d();
        this.f9469b = H;
        this.f9474g = H.Y(q.FLUSH_AFTER_WRITE_VALUE);
        this.f9475h = H.Y(q.CLOSE_CLOSEABLE);
    }

    private final h<Object> _findAndAddDynamic(Class<?> cls) throws JsonMappingException {
        f.d dVar;
        TypeSerializer typeSerializer = this.f9472e;
        if (typeSerializer == null) {
            dVar = this.f9476i.i(cls, this.f9468a);
        } else {
            dVar = this.f9476i.b(cls, new i(typeSerializer, this.f9468a.D(cls, (c) null)));
        }
        this.f9476i = dVar.f10342b;
        return dVar.f10341a;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0034 A[SYNTHETIC, Splitter:B:18:0x0034] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.SequenceWriter _writeCloseableValue(java.lang.Object r6) throws java.io.IOException {
        /*
            r5 = this;
            r0 = r6
            java.io.Closeable r0 = (java.io.Closeable) r0
            r1 = 0
            com.fasterxml.jackson.databind.h<java.lang.Object> r2 = r5.f9471d     // Catch:{ all -> 0x0031 }
            if (r2 != 0) goto L_0x001a
            java.lang.Class r2 = r6.getClass()     // Catch:{ all -> 0x0031 }
            com.fasterxml.jackson.databind.ser.impl.f r3 = r5.f9476i     // Catch:{ all -> 0x0031 }
            com.fasterxml.jackson.databind.h r3 = r3.m(r2)     // Catch:{ all -> 0x0031 }
            if (r3 != 0) goto L_0x0019
            com.fasterxml.jackson.databind.h r2 = r5._findAndAddDynamic((java.lang.Class<?>) r2)     // Catch:{ all -> 0x0031 }
            goto L_0x001a
        L_0x0019:
            r2 = r3
        L_0x001a:
            com.fasterxml.jackson.databind.ser.DefaultSerializerProvider r3 = r5.f9468a     // Catch:{ all -> 0x0031 }
            com.fasterxml.jackson.core.JsonGenerator r4 = r5.f9470c     // Catch:{ all -> 0x0031 }
            r3.i0(r4, r6, r1, r2)     // Catch:{ all -> 0x0031 }
            boolean r6 = r5.f9474g     // Catch:{ all -> 0x0031 }
            if (r6 == 0) goto L_0x002a
            com.fasterxml.jackson.core.JsonGenerator r6 = r5.f9470c     // Catch:{ all -> 0x0031 }
            r6.flush()     // Catch:{ all -> 0x0031 }
        L_0x002a:
            r0.close()     // Catch:{ all -> 0x002e }
            return r5
        L_0x002e:
            r6 = move-exception
            r0 = r1
            goto L_0x0032
        L_0x0031:
            r6 = move-exception
        L_0x0032:
            if (r0 == 0) goto L_0x0037
            r0.close()     // Catch:{ IOException -> 0x0037 }
        L_0x0037:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.SequenceWriter._writeCloseableValue(java.lang.Object):com.fasterxml.jackson.databind.SequenceWriter");
    }

    public SequenceWriter a(boolean z10) throws IOException {
        if (z10) {
            this.f9470c.w1();
            this.f9477j = true;
        }
        return this;
    }

    public void close() throws IOException {
        if (!this.f9478k) {
            this.f9478k = true;
            if (this.f9477j) {
                this.f9477j = false;
                this.f9470c.Z0();
            }
            if (this.f9473f) {
                this.f9470c.close();
            }
        }
    }

    public void flush() throws IOException {
        if (!this.f9478k) {
            this.f9470c.flush();
        }
    }

    private final h<Object> _findAndAddDynamic(JavaType javaType) throws JsonMappingException {
        f.d dVar;
        TypeSerializer typeSerializer = this.f9472e;
        if (typeSerializer == null) {
            dVar = this.f9476i.h(javaType, this.f9468a);
        } else {
            dVar = this.f9476i.a(javaType, new i(typeSerializer, this.f9468a.B(javaType, (c) null)));
        }
        this.f9476i = dVar.f10342b;
        return dVar.f10341a;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002f A[SYNTHETIC, Splitter:B:16:0x002f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.SequenceWriter _writeCloseableValue(java.lang.Object r5, com.fasterxml.jackson.databind.JavaType r6) throws java.io.IOException {
        /*
            r4 = this;
            r0 = r5
            java.io.Closeable r0 = (java.io.Closeable) r0
            com.fasterxml.jackson.databind.ser.impl.f r1 = r4.f9476i     // Catch:{ all -> 0x002c }
            java.lang.Class r2 = r6.p()     // Catch:{ all -> 0x002c }
            com.fasterxml.jackson.databind.h r1 = r1.m(r2)     // Catch:{ all -> 0x002c }
            if (r1 != 0) goto L_0x0013
            com.fasterxml.jackson.databind.h r1 = r4._findAndAddDynamic((com.fasterxml.jackson.databind.JavaType) r6)     // Catch:{ all -> 0x002c }
        L_0x0013:
            com.fasterxml.jackson.databind.ser.DefaultSerializerProvider r2 = r4.f9468a     // Catch:{ all -> 0x002c }
            com.fasterxml.jackson.core.JsonGenerator r3 = r4.f9470c     // Catch:{ all -> 0x002c }
            r2.i0(r3, r5, r6, r1)     // Catch:{ all -> 0x002c }
            boolean r5 = r4.f9474g     // Catch:{ all -> 0x002c }
            if (r5 == 0) goto L_0x0023
            com.fasterxml.jackson.core.JsonGenerator r5 = r4.f9470c     // Catch:{ all -> 0x002c }
            r5.flush()     // Catch:{ all -> 0x002c }
        L_0x0023:
            r5 = 0
            r0.close()     // Catch:{ all -> 0x0028 }
            return r4
        L_0x0028:
            r6 = move-exception
            r0 = r5
            r5 = r6
            goto L_0x002d
        L_0x002c:
            r5 = move-exception
        L_0x002d:
            if (r0 == 0) goto L_0x0032
            r0.close()     // Catch:{ IOException -> 0x0032 }
        L_0x0032:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.SequenceWriter._writeCloseableValue(java.lang.Object, com.fasterxml.jackson.databind.JavaType):com.fasterxml.jackson.databind.SequenceWriter");
    }
}

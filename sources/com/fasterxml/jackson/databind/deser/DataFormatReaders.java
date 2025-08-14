package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.format.b;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.MergedStream;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.ObjectReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class DataFormatReaders {

    /* renamed from: a  reason: collision with root package name */
    protected final ObjectReader[] f9631a;

    /* renamed from: b  reason: collision with root package name */
    protected final p6.a f9632b;

    /* renamed from: c  reason: collision with root package name */
    protected final p6.a f9633c;

    /* renamed from: d  reason: collision with root package name */
    protected final int f9634d;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        protected final InputStream f9636a;

        /* renamed from: b  reason: collision with root package name */
        protected final byte[] f9637b;

        /* renamed from: c  reason: collision with root package name */
        protected final int f9638c;

        /* renamed from: d  reason: collision with root package name */
        protected final int f9639d;

        /* renamed from: e  reason: collision with root package name */
        protected final ObjectReader f9640e;

        /* renamed from: f  reason: collision with root package name */
        protected final p6.a f9641f;

        protected b(InputStream inputStream, byte[] bArr, int i10, int i11, ObjectReader objectReader, p6.a aVar) {
            this.f9636a = inputStream;
            this.f9637b = bArr;
            this.f9638c = i10;
            this.f9639d = i11;
            this.f9640e = objectReader;
            this.f9641f = aVar;
        }

        public JsonParser a() throws IOException {
            ObjectReader objectReader = this.f9640e;
            if (objectReader == null) {
                return null;
            }
            JsonFactory c10 = objectReader.c();
            if (this.f9636a == null) {
                return c10.f(this.f9637b, this.f9638c, this.f9639d);
            }
            return c10.c(b());
        }

        public InputStream b() {
            if (this.f9636a == null) {
                return new ByteArrayInputStream(this.f9637b, this.f9638c, this.f9639d);
            }
            return new MergedStream((IOContext) null, this.f9636a, this.f9637b, this.f9638c, this.f9639d);
        }

        public ObjectReader c() {
            return this.f9640e;
        }

        public boolean d() {
            return this.f9640e != null;
        }
    }

    private DataFormatReaders(ObjectReader[] objectReaderArr, p6.a aVar, p6.a aVar2, int i10) {
        this.f9631a = objectReaderArr;
        this.f9632b = aVar;
        this.f9633c = aVar2;
        this.f9634d = i10;
    }

    private b _findFormat(a aVar) throws IOException {
        ObjectReader[] objectReaderArr = this.f9631a;
        int length = objectReaderArr.length;
        ObjectReader objectReader = null;
        p6.a aVar2 = null;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            ObjectReader objectReader2 = objectReaderArr[i10];
            aVar.c();
            p6.a i11 = objectReader2.c().i(aVar);
            if (i11 != null && i11.ordinal() >= this.f9633c.ordinal() && (objectReader == null || aVar2.ordinal() < i11.ordinal())) {
                if (i11.ordinal() >= this.f9632b.ordinal()) {
                    objectReader = objectReader2;
                    aVar2 = i11;
                    break;
                }
                objectReader = objectReader2;
                aVar2 = i11;
            }
            i10++;
        }
        return aVar.d(objectReader, aVar2);
    }

    public b a(InputStream inputStream) throws IOException {
        return _findFormat(new a(inputStream, new byte[this.f9634d]));
    }

    public b b(byte[] bArr, int i10, int i11) throws IOException {
        return _findFormat(new a(bArr, i10, i11));
    }

    public DataFormatReaders c(DeserializationConfig deserializationConfig) {
        int length = this.f9631a.length;
        ObjectReader[] objectReaderArr = new ObjectReader[length];
        for (int i10 = 0; i10 < length; i10++) {
            objectReaderArr[i10] = this.f9631a[i10].d(deserializationConfig);
        }
        return new DataFormatReaders(objectReaderArr, this.f9632b, this.f9633c, this.f9634d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        ObjectReader[] objectReaderArr = this.f9631a;
        int length = objectReaderArr.length;
        if (length > 0) {
            sb2.append(objectReaderArr[0].c().h());
            for (int i10 = 1; i10 < length; i10++) {
                sb2.append(", ");
                sb2.append(this.f9631a[i10].c().h());
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    protected class a extends b.a {
        public a(InputStream inputStream, byte[] bArr) {
            super(inputStream, bArr);
        }

        public b d(ObjectReader objectReader, p6.a aVar) {
            InputStream inputStream = this.f9114a;
            byte[] bArr = this.f9115b;
            int i10 = this.f9116c;
            return new b(inputStream, bArr, i10, this.f9117d - i10, objectReader, aVar);
        }

        public a(byte[] bArr, int i10, int i11) {
            super(bArr, i10, i11);
        }
    }
}

package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.h;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MappingIterator<T> implements Iterator<T>, Closeable {

    /* renamed from: i  reason: collision with root package name */
    protected static final MappingIterator<?> f9418i = new MappingIterator((JavaType) null, (JsonParser) null, (DeserializationContext) null, (f<?>) null, false, (Object) null);

    /* renamed from: a  reason: collision with root package name */
    protected final JavaType f9419a;

    /* renamed from: b  reason: collision with root package name */
    protected final DeserializationContext f9420b;

    /* renamed from: c  reason: collision with root package name */
    protected final f<T> f9421c;

    /* renamed from: d  reason: collision with root package name */
    protected final JsonParser f9422d;

    /* renamed from: e  reason: collision with root package name */
    protected final g f9423e;

    /* renamed from: f  reason: collision with root package name */
    protected final T f9424f;

    /* renamed from: g  reason: collision with root package name */
    protected final boolean f9425g;

    /* renamed from: h  reason: collision with root package name */
    protected int f9426h;

    protected MappingIterator(JavaType javaType, JsonParser jsonParser, DeserializationContext deserializationContext, f<?> fVar, boolean z10, Object obj) {
        this.f9419a = javaType;
        this.f9422d = jsonParser;
        this.f9420b = deserializationContext;
        this.f9421c = fVar;
        this.f9425g = z10;
        if (obj == null) {
            this.f9424f = null;
        } else {
            this.f9424f = obj;
        }
        if (jsonParser == null) {
            this.f9423e = null;
            this.f9426h = 0;
            return;
        }
        g J0 = jsonParser.J0();
        if (!z10 || !jsonParser.o1()) {
            h W = jsonParser.W();
            if (W == h.START_OBJECT || W == h.START_ARRAY) {
                J0 = J0.e();
            }
        } else {
            jsonParser.d();
        }
        this.f9423e = J0;
        this.f9426h = 2;
    }

    /* access modifiers changed from: protected */
    public <R> R _handleIOException(IOException iOException) {
        throw new RuntimeException(iOException.getMessage(), iOException);
    }

    /* access modifiers changed from: protected */
    public <R> R _handleMappingException(JsonMappingException jsonMappingException) {
        throw new p(jsonMappingException.getMessage(), jsonMappingException);
    }

    /* access modifiers changed from: protected */
    public void _resync() throws IOException {
        JsonParser jsonParser = this.f9422d;
        if (jsonParser.J0() != this.f9423e) {
            while (true) {
                h t12 = jsonParser.t1();
                if (t12 == h.END_ARRAY || t12 == h.END_OBJECT) {
                    if (jsonParser.J0() == this.f9423e) {
                        jsonParser.d();
                        return;
                    }
                } else if (t12 == h.START_ARRAY || t12 == h.START_OBJECT) {
                    jsonParser.C1();
                } else if (t12 == null) {
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public <R> R _throwNoSuchElement() {
        throw new NoSuchElementException();
    }

    public boolean a() throws IOException {
        h t12;
        JsonParser jsonParser;
        int i10 = this.f9426h;
        if (i10 == 0) {
            return false;
        }
        if (i10 == 1) {
            _resync();
        } else if (i10 != 2) {
            return true;
        }
        if (this.f9422d.W() == null && ((t12 = this.f9422d.t1()) == null || t12 == h.END_ARRAY)) {
            this.f9426h = 0;
            if (this.f9425g && (jsonParser = this.f9422d) != null) {
                jsonParser.close();
            }
            return false;
        }
        this.f9426h = 3;
        return true;
    }

    public T b() throws IOException {
        T t10;
        int i10 = this.f9426h;
        if (i10 == 0) {
            return _throwNoSuchElement();
        }
        int i11 = 2;
        i11 = 1;
        if ((i10 == i11 || i10 == i11) && !a()) {
            return _throwNoSuchElement();
        }
        try {
            T t11 = this.f9424f;
            if (t11 == null) {
                t10 = this.f9421c.d(this.f9422d, this.f9420b);
            } else {
                this.f9421c.e(this.f9422d, this.f9420b, t11);
                t10 = this.f9424f;
            }
            return t10;
        } finally {
            this.f9426h = i11;
            this.f9422d.d();
        }
    }

    public void close() throws IOException {
        if (this.f9426h != 0) {
            this.f9426h = 0;
            JsonParser jsonParser = this.f9422d;
            if (jsonParser != null) {
                jsonParser.close();
            }
        }
    }

    public boolean hasNext() {
        try {
            return a();
        } catch (JsonMappingException e10) {
            return ((Boolean) _handleMappingException(e10)).booleanValue();
        } catch (IOException e11) {
            return ((Boolean) _handleIOException(e11)).booleanValue();
        }
    }

    public T next() {
        try {
            return b();
        } catch (JsonMappingException e10) {
            throw new p(e10.getMessage(), e10);
        } catch (IOException e11) {
            throw new RuntimeException(e11.getMessage(), e11);
        }
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }
}

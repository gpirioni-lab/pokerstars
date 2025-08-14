package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.f;
import java.io.IOException;
import q6.b;

public abstract class ArraySerializerBase<T> extends ContainerSerializer<T> implements f {

    /* renamed from: c  reason: collision with root package name */
    protected final c f10362c;

    /* renamed from: d  reason: collision with root package name */
    protected final Boolean f10363d;

    protected ArraySerializerBase(Class<T> cls) {
        super(cls);
        this.f10362c = null;
        this.f10363d = null;
    }

    /* access modifiers changed from: protected */
    public final boolean _shouldUnwrapSingle(SerializerProvider serializerProvider) {
        Boolean bool = this.f10363d;
        if (bool == null) {
            return serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED);
        }
        return bool.booleanValue();
    }

    public abstract h<?> _withResolved(c cVar, Boolean bool);

    public h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        JsonFormat.Value n10;
        Boolean b10;
        if (cVar == null || (n10 = n(serializerProvider, cVar, c())) == null || (b10 = n10.b(JsonFormat.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) == this.f10363d) {
            return this;
        }
        return _withResolved(cVar, b10);
    }

    public void f(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (!_shouldUnwrapSingle(serializerProvider) || !u(t10)) {
            jsonGenerator.V(t10);
            jsonGenerator.w1();
            w(t10, jsonGenerator, serializerProvider);
            jsonGenerator.Z0();
            return;
        }
        w(t10, jsonGenerator, serializerProvider);
    }

    public final void g(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        jsonGenerator.V(t10);
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(t10, com.fasterxml.jackson.core.h.START_ARRAY));
        w(t10, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }

    /* access modifiers changed from: protected */
    public abstract void w(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException;

    protected ArraySerializerBase(ArraySerializerBase<?> arraySerializerBase, c cVar, Boolean bool) {
        super(arraySerializerBase.f10443a, false);
        this.f10362c = cVar;
        this.f10363d = bool;
    }
}

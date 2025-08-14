package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonPointer;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import q6.b;

public class ArrayNode extends e<ArrayNode> {

    /* renamed from: b  reason: collision with root package name */
    private final List<JsonNode> f10203b = new ArrayList();

    public ArrayNode(JsonNodeFactory jsonNodeFactory) {
        super(jsonNodeFactory);
    }

    public ArrayNode H(JsonNode jsonNode) {
        if (jsonNode == null) {
            jsonNode = G();
        }
        _add(jsonNode);
        return this;
    }

    /* renamed from: I */
    public ArrayNode k() {
        ArrayNode arrayNode = new ArrayNode(this.f10225a);
        for (JsonNode k10 : this.f10203b) {
            arrayNode.f10203b.add(k10.k());
        }
        return arrayNode;
    }

    public ArrayNode J(int i10, JsonNode jsonNode) {
        if (jsonNode == null) {
            jsonNode = G();
        }
        _insert(i10, jsonNode);
        return this;
    }

    public JsonNode K(int i10) {
        if (i10 < 0 || i10 >= this.f10203b.size()) {
            return null;
        }
        return this.f10203b.remove(i10);
    }

    public JsonNode L(int i10, JsonNode jsonNode) {
        if (jsonNode == null) {
            jsonNode = G();
        }
        if (i10 >= 0 && i10 < this.f10203b.size()) {
            return this.f10203b.set(i10, jsonNode);
        }
        throw new IndexOutOfBoundsException("Illegal index " + i10 + ", array size " + size());
    }

    /* access modifiers changed from: protected */
    public ArrayNode _add(JsonNode jsonNode) {
        this.f10203b.add(jsonNode);
        return this;
    }

    /* access modifiers changed from: protected */
    public JsonNode _at(JsonPointer jsonPointer) {
        return q(jsonPointer.a());
    }

    /* access modifiers changed from: protected */
    public boolean _childrenEqual(ArrayNode arrayNode) {
        return this.f10203b.equals(arrayNode.f10203b);
    }

    /* access modifiers changed from: protected */
    public ArrayNode _insert(int i10, JsonNode jsonNode) {
        if (i10 < 0) {
            this.f10203b.add(0, jsonNode);
        } else if (i10 >= this.f10203b.size()) {
            this.f10203b.add(jsonNode);
        } else {
            this.f10203b.add(i10, jsonNode);
        }
        return this;
    }

    public h c() {
        return h.START_ARRAY;
    }

    public void d(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(this, h.START_ARRAY));
        Iterator<JsonNode> it = this.f10203b.iterator();
        while (it.hasNext()) {
            ((a) it.next()).e(jsonGenerator, serializerProvider);
        }
        typeSerializer.h(jsonGenerator, g10);
    }

    public void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        List<JsonNode> list = this.f10203b;
        int size = list.size();
        jsonGenerator.x1(size);
        for (int i10 = 0; i10 < size; i10++) {
            ((a) list.get(i10)).e(jsonGenerator, serializerProvider);
        }
        jsonGenerator.Z0();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ArrayNode)) {
            return this.f10203b.equals(((ArrayNode) obj).f10203b);
        }
        return false;
    }

    public boolean f(SerializerProvider serializerProvider) {
        return this.f10203b.isEmpty();
    }

    public int hashCode() {
        return this.f10203b.hashCode();
    }

    public Iterator<JsonNode> n() {
        return this.f10203b.iterator();
    }

    public JsonNode q(int i10) {
        if (i10 < 0 || i10 >= this.f10203b.size()) {
            return null;
        }
        return this.f10203b.get(i10);
    }

    public JsonNode r(String str) {
        return null;
    }

    public j s() {
        return j.ARRAY;
    }

    public int size() {
        return this.f10203b.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() << 4) + 16);
        sb2.append('[');
        int size = this.f10203b.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            sb2.append(this.f10203b.get(i10).toString());
        }
        sb2.append(']');
        return sb2.toString();
    }

    public boolean v() {
        return true;
    }
}

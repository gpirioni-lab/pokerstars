package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonPointer;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import q6.b;

public class ObjectNode extends e<ObjectNode> {

    /* renamed from: b  reason: collision with root package name */
    protected final Map<String, JsonNode> f10208b = new LinkedHashMap();

    public ObjectNode(JsonNodeFactory jsonNodeFactory) {
        super(jsonNodeFactory);
    }

    public final boolean B() {
        return true;
    }

    /* renamed from: H */
    public ObjectNode k() {
        ObjectNode objectNode = new ObjectNode(this.f10225a);
        for (Map.Entry next : this.f10208b.entrySet()) {
            objectNode.f10208b.put(next.getKey(), ((JsonNode) next.getValue()).k());
        }
        return objectNode;
    }

    public JsonNode I(String str) {
        return this.f10208b.remove(str);
    }

    public JsonNode J(String str, JsonNode jsonNode) {
        if (jsonNode == null) {
            jsonNode = G();
        }
        return this.f10208b.put(str, jsonNode);
    }

    public JsonNode K(String str, JsonNode jsonNode) {
        if (jsonNode == null) {
            jsonNode = G();
        }
        this.f10208b.put(str, jsonNode);
        return this;
    }

    /* access modifiers changed from: protected */
    public JsonNode _at(JsonPointer jsonPointer) {
        return r(jsonPointer.b());
    }

    /* access modifiers changed from: protected */
    public boolean _childrenEqual(ObjectNode objectNode) {
        return this.f10208b.equals(objectNode.f10208b);
    }

    /* access modifiers changed from: protected */
    public ObjectNode _put(String str, JsonNode jsonNode) {
        this.f10208b.put(str, jsonNode);
        return this;
    }

    public h c() {
        return h.START_OBJECT;
    }

    public void d(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        boolean z10;
        if (serializerProvider == null || serializerProvider.U(q.WRITE_EMPTY_JSON_ARRAYS)) {
            z10 = false;
        } else {
            z10 = true;
        }
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(this, h.START_OBJECT));
        for (Map.Entry next : this.f10208b.entrySet()) {
            a aVar = (a) next.getValue();
            if (!z10 || !aVar.v() || !aVar.f(serializerProvider)) {
                jsonGenerator.d1((String) next.getKey());
                aVar.e(jsonGenerator, serializerProvider);
            }
        }
        typeSerializer.h(jsonGenerator, g10);
    }

    public void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        boolean z10;
        if (serializerProvider == null || serializerProvider.U(q.WRITE_EMPTY_JSON_ARRAYS)) {
            z10 = false;
        } else {
            z10 = true;
        }
        jsonGenerator.z1(this);
        for (Map.Entry next : this.f10208b.entrySet()) {
            a aVar = (a) next.getValue();
            if (!z10 || !aVar.v() || !aVar.f(serializerProvider)) {
                jsonGenerator.d1((String) next.getKey());
                aVar.e(jsonGenerator, serializerProvider);
            }
        }
        jsonGenerator.a1();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ObjectNode)) {
            return _childrenEqual((ObjectNode) obj);
        }
        return false;
    }

    public boolean f(SerializerProvider serializerProvider) {
        return this.f10208b.isEmpty();
    }

    public int hashCode() {
        return this.f10208b.hashCode();
    }

    public Iterator<JsonNode> n() {
        return this.f10208b.values().iterator();
    }

    public Iterator<Map.Entry<String, JsonNode>> o() {
        return this.f10208b.entrySet().iterator();
    }

    public JsonNode q(int i10) {
        return null;
    }

    public JsonNode r(String str) {
        return this.f10208b.get(str);
    }

    public j s() {
        return j.OBJECT;
    }

    public int size() {
        return this.f10208b.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() << 4) + 32);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_START);
        int i10 = 0;
        for (Map.Entry next : this.f10208b.entrySet()) {
            if (i10 > 0) {
                sb2.append(",");
            }
            i10++;
            o.G(sb2, (String) next.getKey());
            sb2.append(':');
            sb2.append(((JsonNode) next.getValue()).toString());
        }
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }
}

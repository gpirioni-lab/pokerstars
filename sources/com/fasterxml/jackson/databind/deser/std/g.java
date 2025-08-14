package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.m;
import java.io.IOException;

public class g extends BaseNodeDeserializer<JsonNode> {

    /* renamed from: e  reason: collision with root package name */
    private static final g f9933e = new g();

    static final class a extends BaseNodeDeserializer<ArrayNode> {

        /* renamed from: e  reason: collision with root package name */
        protected static final a f9934e = new a();
        private static final long serialVersionUID = 1;

        protected a() {
            super(ArrayNode.class, Boolean.TRUE);
        }

        public static a L() {
            return f9934e;
        }

        /* renamed from: J */
        public ArrayNode d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            if (jsonParser.o1()) {
                return E(jsonParser, deserializationContext, deserializationContext.H());
            }
            return (ArrayNode) deserializationContext.P(ArrayNode.class, jsonParser);
        }

        /* renamed from: K */
        public ArrayNode e(JsonParser jsonParser, DeserializationContext deserializationContext, ArrayNode arrayNode) throws IOException {
            if (jsonParser.o1()) {
                return (ArrayNode) H(jsonParser, deserializationContext, arrayNode);
            }
            return (ArrayNode) deserializationContext.P(ArrayNode.class, jsonParser);
        }
    }

    static final class b extends BaseNodeDeserializer<ObjectNode> {

        /* renamed from: e  reason: collision with root package name */
        protected static final b f9935e = new b();
        private static final long serialVersionUID = 1;

        protected b() {
            super(ObjectNode.class, Boolean.TRUE);
        }

        public static b L() {
            return f9935e;
        }

        /* renamed from: J */
        public ObjectNode d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            if (jsonParser.p1()) {
                return F(jsonParser, deserializationContext, deserializationContext.H());
            }
            if (jsonParser.l1(h.FIELD_NAME)) {
                return G(jsonParser, deserializationContext, deserializationContext.H());
            }
            if (jsonParser.l1(h.END_OBJECT)) {
                return deserializationContext.H().k();
            }
            return (ObjectNode) deserializationContext.P(ObjectNode.class, jsonParser);
        }

        /* renamed from: K */
        public ObjectNode e(JsonParser jsonParser, DeserializationContext deserializationContext, ObjectNode objectNode) throws IOException {
            if (jsonParser.p1() || jsonParser.l1(h.FIELD_NAME)) {
                return (ObjectNode) I(jsonParser, deserializationContext, objectNode);
            }
            return (ObjectNode) deserializationContext.P(ObjectNode.class, jsonParser);
        }
    }

    protected g() {
        super(JsonNode.class, (Boolean) null);
    }

    public static f<? extends JsonNode> K(Class<?> cls) {
        if (cls == ObjectNode.class) {
            return b.L();
        }
        if (cls == ArrayNode.class) {
            return a.L();
        }
        return f9933e;
    }

    /* renamed from: J */
    public JsonNode d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        int X = jsonParser.X();
        if (X == 1) {
            return F(jsonParser, deserializationContext, deserializationContext.H());
        }
        if (X != 3) {
            return D(jsonParser, deserializationContext, deserializationContext.H());
        }
        return E(jsonParser, deserializationContext, deserializationContext.H());
    }

    /* renamed from: L */
    public JsonNode b(DeserializationContext deserializationContext) {
        return m.G();
    }

    public /* bridge */ /* synthetic */ Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return super.f(jsonParser, deserializationContext, cVar);
    }

    public /* bridge */ /* synthetic */ boolean n() {
        return super.n();
    }

    public /* bridge */ /* synthetic */ Boolean o(DeserializationConfig deserializationConfig) {
        return super.o(deserializationConfig);
    }
}

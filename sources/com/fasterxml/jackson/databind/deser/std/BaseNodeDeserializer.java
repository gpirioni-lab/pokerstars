package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.util.RawValue;
import java.io.IOException;

abstract class BaseNodeDeserializer<T extends JsonNode> extends StdDeserializer<T> {

    /* renamed from: d  reason: collision with root package name */
    protected final Boolean f9792d;

    public BaseNodeDeserializer(Class<T> cls, Boolean bool) {
        super((Class<?>) cls);
        this.f9792d = bool;
    }

    /* access modifiers changed from: protected */
    public final JsonNode D(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        int X = jsonParser.X();
        if (X == 2) {
            return jsonNodeFactory.k();
        }
        switch (X) {
            case 5:
                return G(jsonParser, deserializationContext, jsonNodeFactory);
            case 6:
                return jsonNodeFactory.n(jsonParser.X0());
            case 7:
                return _fromInt(jsonParser, deserializationContext, jsonNodeFactory);
            case 8:
                return _fromFloat(jsonParser, deserializationContext, jsonNodeFactory);
            case 9:
                return jsonNodeFactory.c(true);
            case 10:
                return jsonNodeFactory.c(false);
            case 11:
                return jsonNodeFactory.d();
            case 12:
                return _fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory);
            default:
                return (JsonNode) deserializationContext.P(m(), jsonParser);
        }
    }

    /* access modifiers changed from: protected */
    public final ArrayNode E(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        ArrayNode a10 = jsonNodeFactory.a();
        while (true) {
            switch (jsonParser.t1().id()) {
                case 1:
                    a10.H(F(jsonParser, deserializationContext, jsonNodeFactory));
                    break;
                case 3:
                    a10.H(E(jsonParser, deserializationContext, jsonNodeFactory));
                    break;
                case 4:
                    return a10;
                case 6:
                    a10.H(jsonNodeFactory.n(jsonParser.X0()));
                    break;
                case 7:
                    a10.H(_fromInt(jsonParser, deserializationContext, jsonNodeFactory));
                    break;
                case 9:
                    a10.H(jsonNodeFactory.c(true));
                    break;
                case 10:
                    a10.H(jsonNodeFactory.c(false));
                    break;
                case 11:
                    a10.H(jsonNodeFactory.d());
                    break;
                case 12:
                    a10.H(_fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory));
                    break;
                default:
                    a10.H(D(jsonParser, deserializationContext, jsonNodeFactory));
                    break;
            }
        }
    }

    /* access modifiers changed from: protected */
    public final ObjectNode F(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        JsonNode jsonNode;
        ObjectNode k10 = jsonNodeFactory.k();
        String r12 = jsonParser.r1();
        while (r12 != null) {
            h t12 = jsonParser.t1();
            if (t12 == null) {
                t12 = h.NOT_AVAILABLE;
            }
            int id2 = t12.id();
            if (id2 == 1) {
                jsonNode = F(jsonParser, deserializationContext, jsonNodeFactory);
            } else if (id2 == 3) {
                jsonNode = E(jsonParser, deserializationContext, jsonNodeFactory);
            } else if (id2 == 6) {
                jsonNode = jsonNodeFactory.n(jsonParser.X0());
            } else if (id2 != 7) {
                switch (id2) {
                    case 9:
                        jsonNode = jsonNodeFactory.c(true);
                        break;
                    case 10:
                        jsonNode = jsonNodeFactory.c(false);
                        break;
                    case 11:
                        jsonNode = jsonNodeFactory.d();
                        break;
                    case 12:
                        jsonNode = _fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory);
                        break;
                    default:
                        jsonNode = D(jsonParser, deserializationContext, jsonNodeFactory);
                        break;
                }
            } else {
                jsonNode = _fromInt(jsonParser, deserializationContext, jsonNodeFactory);
            }
            JsonNode jsonNode2 = jsonNode;
            JsonNode J = k10.J(r12, jsonNode2);
            if (J != null) {
                _handleDuplicateField(jsonParser, deserializationContext, jsonNodeFactory, r12, k10, J, jsonNode2);
            }
            r12 = jsonParser.r1();
        }
        return k10;
    }

    /* access modifiers changed from: protected */
    public final ObjectNode G(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        JsonNode jsonNode;
        ObjectNode k10 = jsonNodeFactory.k();
        String V = jsonParser.V();
        while (V != null) {
            h t12 = jsonParser.t1();
            if (t12 == null) {
                t12 = h.NOT_AVAILABLE;
            }
            int id2 = t12.id();
            if (id2 == 1) {
                jsonNode = F(jsonParser, deserializationContext, jsonNodeFactory);
            } else if (id2 == 3) {
                jsonNode = E(jsonParser, deserializationContext, jsonNodeFactory);
            } else if (id2 == 6) {
                jsonNode = jsonNodeFactory.n(jsonParser.X0());
            } else if (id2 != 7) {
                switch (id2) {
                    case 9:
                        jsonNode = jsonNodeFactory.c(true);
                        break;
                    case 10:
                        jsonNode = jsonNodeFactory.c(false);
                        break;
                    case 11:
                        jsonNode = jsonNodeFactory.d();
                        break;
                    case 12:
                        jsonNode = _fromEmbedded(jsonParser, deserializationContext, jsonNodeFactory);
                        break;
                    default:
                        jsonNode = D(jsonParser, deserializationContext, jsonNodeFactory);
                        break;
                }
            } else {
                jsonNode = _fromInt(jsonParser, deserializationContext, jsonNodeFactory);
            }
            JsonNode jsonNode2 = jsonNode;
            JsonNode J = k10.J(V, jsonNode2);
            if (J != null) {
                _handleDuplicateField(jsonParser, deserializationContext, jsonNodeFactory, V, k10, J, jsonNode2);
            }
            V = jsonParser.r1();
        }
        return k10;
    }

    /* access modifiers changed from: protected */
    public final JsonNode H(JsonParser jsonParser, DeserializationContext deserializationContext, ArrayNode arrayNode) throws IOException {
        JsonNodeFactory H = deserializationContext.H();
        while (true) {
            switch (jsonParser.t1().id()) {
                case 1:
                    arrayNode.H(F(jsonParser, deserializationContext, H));
                    break;
                case 3:
                    arrayNode.H(E(jsonParser, deserializationContext, H));
                    break;
                case 4:
                    return arrayNode;
                case 6:
                    arrayNode.H(H.n(jsonParser.X0()));
                    break;
                case 7:
                    arrayNode.H(_fromInt(jsonParser, deserializationContext, H));
                    break;
                case 9:
                    arrayNode.H(H.c(true));
                    break;
                case 10:
                    arrayNode.H(H.c(false));
                    break;
                case 11:
                    arrayNode.H(H.d());
                    break;
                case 12:
                    arrayNode.H(_fromEmbedded(jsonParser, deserializationContext, H));
                    break;
                default:
                    arrayNode.H(D(jsonParser, deserializationContext, H));
                    break;
            }
        }
    }

    /* access modifiers changed from: protected */
    public final JsonNode I(JsonParser jsonParser, DeserializationContext deserializationContext, ObjectNode objectNode) throws IOException {
        String str;
        JsonNode jsonNode;
        if (jsonParser.p1()) {
            str = jsonParser.r1();
        } else if (!jsonParser.l1(h.FIELD_NAME)) {
            return (JsonNode) d(jsonParser, deserializationContext);
        } else {
            str = jsonParser.V();
        }
        while (str != null) {
            h t12 = jsonParser.t1();
            JsonNode r10 = objectNode.r(str);
            if (r10 != null) {
                if (r10 instanceof ObjectNode) {
                    JsonNode I = I(jsonParser, deserializationContext, (ObjectNode) r10);
                    if (I != r10) {
                        objectNode.K(str, I);
                    }
                } else if (r10 instanceof ArrayNode) {
                    JsonNode H = H(jsonParser, deserializationContext, (ArrayNode) r10);
                    if (H != r10) {
                        objectNode.K(str, H);
                    }
                }
                str = jsonParser.r1();
            }
            if (t12 == null) {
                t12 = h.NOT_AVAILABLE;
            }
            JsonNodeFactory H2 = deserializationContext.H();
            int id2 = t12.id();
            if (id2 == 1) {
                jsonNode = F(jsonParser, deserializationContext, H2);
            } else if (id2 == 3) {
                jsonNode = E(jsonParser, deserializationContext, H2);
            } else if (id2 == 6) {
                jsonNode = H2.n(jsonParser.X0());
            } else if (id2 != 7) {
                switch (id2) {
                    case 9:
                        jsonNode = H2.c(true);
                        break;
                    case 10:
                        jsonNode = H2.c(false);
                        break;
                    case 11:
                        jsonNode = H2.d();
                        break;
                    case 12:
                        jsonNode = _fromEmbedded(jsonParser, deserializationContext, H2);
                        break;
                    default:
                        jsonNode = D(jsonParser, deserializationContext, H2);
                        break;
                }
            } else {
                jsonNode = _fromInt(jsonParser, deserializationContext, H2);
            }
            JsonNode jsonNode2 = jsonNode;
            if (r10 != null) {
                _handleDuplicateField(jsonParser, deserializationContext, H2, str, objectNode, r10, jsonNode2);
            }
            objectNode.K(str, jsonNode2);
            str = jsonParser.r1();
        }
        return objectNode;
    }

    /* access modifiers changed from: protected */
    public final JsonNode _fromEmbedded(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        Object b02 = jsonParser.b0();
        if (b02 == null) {
            return jsonNodeFactory.d();
        }
        if (b02.getClass() == byte[].class) {
            return jsonNodeFactory.b((byte[]) b02);
        }
        if (b02 instanceof RawValue) {
            return jsonNodeFactory.m((RawValue) b02);
        }
        if (b02 instanceof JsonNode) {
            return (JsonNode) b02;
        }
        return jsonNodeFactory.l(b02);
    }

    /* access modifiers changed from: protected */
    public final JsonNode _fromFloat(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        JsonParser.b h02 = jsonParser.h0();
        if (h02 == JsonParser.b.BIG_DECIMAL) {
            return jsonNodeFactory.i(jsonParser.Y());
        }
        if (deserializationContext.Z(d.USE_BIG_DECIMAL_FOR_FLOATS)) {
            if (jsonParser.q1()) {
                return jsonNodeFactory.e(jsonParser.a0());
            }
            return jsonNodeFactory.i(jsonParser.Y());
        } else if (h02 == JsonParser.b.FLOAT) {
            return jsonNodeFactory.f(jsonParser.c0());
        } else {
            return jsonNodeFactory.e(jsonParser.a0());
        }
    }

    /* access modifiers changed from: protected */
    public final JsonNode _fromInt(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        JsonParser.b bVar;
        int F = deserializationContext.F();
        if ((StdDeserializer.f9878b & F) == 0) {
            bVar = jsonParser.h0();
        } else if (d.USE_BIG_INTEGER_FOR_INTS.enabledIn(F)) {
            bVar = JsonParser.b.BIG_INTEGER;
        } else if (d.USE_LONG_FOR_INTS.enabledIn(F)) {
            bVar = JsonParser.b.LONG;
        } else {
            bVar = jsonParser.h0();
        }
        if (bVar == JsonParser.b.INT) {
            return jsonNodeFactory.g(jsonParser.f0());
        }
        if (bVar == JsonParser.b.LONG) {
            return jsonNodeFactory.h(jsonParser.g0());
        }
        return jsonNodeFactory.j(jsonParser.p());
    }

    /* access modifiers changed from: protected */
    public void _handleDuplicateField(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory, String str, ObjectNode objectNode, JsonNode jsonNode, JsonNode jsonNode2) throws f {
        if (deserializationContext.Z(d.FAIL_ON_READING_DUP_TREE_KEY)) {
            deserializationContext.l0(JsonNode.class, "Duplicate field '%s' for ObjectNode: not allowed when FAIL_ON_READING_DUP_TREE_KEY enabled", str);
        }
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return cVar.c(jsonParser, deserializationContext);
    }

    public boolean n() {
        return true;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return this.f9792d;
    }
}

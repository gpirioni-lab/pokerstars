package u6;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.EnumSet;
import u6.g;

class b implements f {

    /* renamed from: a  reason: collision with root package name */
    private JsonNode f15608a;

    /* renamed from: b  reason: collision with root package name */
    private EnumSet<a> f15609b;

    b(JsonNode jsonNode, EnumSet<a> enumSet) {
        this.f15608a = jsonNode;
        this.f15609b = enumSet;
    }

    private void g(g gVar, JsonNode jsonNode, JsonNode jsonNode2) {
        ArrayNode arrayNode = (ArrayNode) jsonNode2;
        int d10 = gVar.e().d();
        if (d10 == Integer.MIN_VALUE) {
            arrayNode.H(jsonNode);
        } else if (d10 <= arrayNode.size()) {
            arrayNode.J(d10, jsonNode);
        } else {
            throw new e("Array index " + d10 + " out of bounds", i.ADD, gVar.c());
        }
    }

    private void h(g gVar, JsonNode jsonNode, JsonNode jsonNode2) {
        ((ObjectNode) jsonNode).K(gVar.e().c(), jsonNode2);
    }

    private void i(g gVar, JsonNode jsonNode, i iVar) throws h {
        if (gVar.d()) {
            this.f15608a = jsonNode;
            return;
        }
        JsonNode b10 = gVar.c().b(this.f15608a);
        if (!b10.x()) {
            throw new e("Cannot reference past scalar value", iVar, gVar.c());
        } else if (b10.v()) {
            g(gVar, jsonNode, b10);
        } else {
            h(gVar, b10, jsonNode);
        }
    }

    private static String j(JsonNode jsonNode) {
        if (jsonNode == null || jsonNode.y()) {
            return "null";
        }
        if (jsonNode.v()) {
            return "array";
        }
        if (jsonNode.B()) {
            return "object";
        }
        return "value " + jsonNode.toString();
    }

    public void a(g gVar, g gVar2) throws h {
        JsonNode b10 = gVar.b(this.f15608a);
        f(gVar);
        i(gVar2, b10, i.MOVE);
    }

    public void b(g gVar, JsonNode jsonNode) throws h {
        i(gVar, jsonNode, i.ADD);
    }

    public void c(g gVar, g gVar2) throws h {
        JsonNode jsonNode;
        JsonNode b10 = gVar.b(this.f15608a);
        if (b10 != null) {
            jsonNode = b10.k();
        } else {
            jsonNode = null;
        }
        i(gVar2, jsonNode, i.COPY);
    }

    public void d(g gVar, JsonNode jsonNode) throws h {
        JsonNode b10 = gVar.b(this.f15608a);
        if (!b10.equals(jsonNode)) {
            throw new e("Expected " + j(jsonNode) + " but found " + j(b10), i.TEST, gVar);
        }
    }

    public void e(g gVar, JsonNode jsonNode) throws h {
        if (gVar.d()) {
            this.f15608a = jsonNode;
            return;
        }
        JsonNode b10 = gVar.c().b(this.f15608a);
        g.a e10 = gVar.e();
        if (b10.B()) {
            if (this.f15609b.contains(a.ALLOW_MISSING_TARGET_OBJECT_ON_REPLACE) || b10.t(e10.c())) {
                ((ObjectNode) b10).J(e10.c(), jsonNode);
                return;
            }
            throw new e("Missing field \"" + e10.c() + "\"", i.REPLACE, gVar.c());
        } else if (!b10.v()) {
            throw new e("Can't reference past scalar value", i.REPLACE, gVar.c());
        } else if (e10.d() < b10.size()) {
            ((ArrayNode) b10).L(e10.d(), jsonNode);
        } else {
            throw new e("Array index " + e10.d() + " out of bounds", i.REPLACE, gVar.c());
        }
    }

    public void f(g gVar) throws h {
        if (!gVar.d()) {
            JsonNode b10 = gVar.c().b(this.f15608a);
            g.a e10 = gVar.e();
            if (b10.B()) {
                ((ObjectNode) b10).I(e10.c());
            } else if (!b10.v()) {
                throw new e("Cannot reference past scalar value", i.REPLACE, gVar.c());
            } else if (this.f15609b.contains(a.REMOVE_NONE_EXISTING_ARRAY_ELEMENT) || e10.d() < b10.size()) {
                ((ArrayNode) b10).K(e10.d());
            } else {
                throw new e("Array index " + e10.d() + " out of bounds", i.REPLACE, gVar.c());
            }
        } else {
            throw new e("Cannot remove document root", i.REMOVE, gVar);
        }
    }
}

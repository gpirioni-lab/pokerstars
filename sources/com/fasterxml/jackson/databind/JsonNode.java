package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonPointer;
import com.fasterxml.jackson.core.m;
import com.fasterxml.jackson.databind.g;
import com.fasterxml.jackson.databind.node.j;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;

public abstract class JsonNode extends g.a implements m, Iterable<JsonNode> {
    protected JsonNode() {
    }

    public boolean B() {
        return false;
    }

    public final boolean C() {
        return s() == j.POJO;
    }

    public long D() {
        return 0;
    }

    public Number E() {
        return null;
    }

    public String F() {
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract JsonNode _at(JsonPointer jsonPointer);

    public abstract boolean equals(Object obj);

    public abstract String g();

    public BigInteger h() {
        return BigInteger.ZERO;
    }

    public byte[] i() throws IOException {
        return null;
    }

    public final Iterator<JsonNode> iterator() {
        return n();
    }

    public BigDecimal j() {
        return BigDecimal.ZERO;
    }

    public abstract <T extends JsonNode> T k();

    public double l() {
        return 0.0d;
    }

    public Iterator<JsonNode> n() {
        return ClassUtil.j();
    }

    public Iterator<Map.Entry<String, JsonNode>> o() {
        return ClassUtil.j();
    }

    public abstract JsonNode q(int i10);

    public JsonNode r(String str) {
        return null;
    }

    public abstract j s();

    public int size() {
        return 0;
    }

    public boolean t(String str) {
        return r(str) != null;
    }

    public abstract String toString();

    public int u() {
        return 0;
    }

    public boolean v() {
        return false;
    }

    public final boolean w() {
        return s() == j.BINARY;
    }

    public final boolean x() {
        j s10 = s();
        if (s10 == j.OBJECT || s10 == j.ARRAY) {
            return true;
        }
        return false;
    }

    public final boolean y() {
        return s() == j.NULL;
    }

    public final boolean z() {
        return s() == j.NUMBER;
    }
}

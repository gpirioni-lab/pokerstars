package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.util.RawValue;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

public class JsonNodeFactory implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    private static final JsonNodeFactory f10204b;

    /* renamed from: c  reason: collision with root package name */
    private static final JsonNodeFactory f10205c = new JsonNodeFactory(true);

    /* renamed from: d  reason: collision with root package name */
    public static final JsonNodeFactory f10206d;
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f10207a;

    static {
        JsonNodeFactory jsonNodeFactory = new JsonNodeFactory(false);
        f10204b = jsonNodeFactory;
        f10206d = jsonNodeFactory;
    }

    public JsonNodeFactory(boolean z10) {
        this.f10207a = z10;
    }

    /* access modifiers changed from: protected */
    public boolean _inIntRange(long j10) {
        return ((long) ((int) j10)) == j10;
    }

    public ArrayNode a() {
        return new ArrayNode(this);
    }

    public c b(byte[] bArr) {
        return c.G(bArr);
    }

    public d c(boolean z10) {
        return z10 ? d.H() : d.G();
    }

    public m d() {
        return m.G();
    }

    public n e(double d10) {
        return g.H(d10);
    }

    public n f(float f10) {
        return h.H(f10);
    }

    public n g(int i10) {
        return i.H(i10);
    }

    public n h(long j10) {
        return k.H(j10);
    }

    public ValueNode i(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return d();
        }
        if (this.f10207a) {
            return f.H(bigDecimal);
        }
        if (bigDecimal.compareTo(BigDecimal.ZERO) == 0) {
            return f.f10226b;
        }
        return f.H(bigDecimal.stripTrailingZeros());
    }

    public ValueNode j(BigInteger bigInteger) {
        if (bigInteger == null) {
            return d();
        }
        return b.H(bigInteger);
    }

    public ObjectNode k() {
        return new ObjectNode(this);
    }

    public ValueNode l(Object obj) {
        return new POJONode(obj);
    }

    public ValueNode m(RawValue rawValue) {
        return new POJONode(rawValue);
    }

    public o n(String str) {
        return o.I(str);
    }

    protected JsonNodeFactory() {
        this(false);
    }
}

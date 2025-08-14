package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.IOException;

public class d extends ValueNode {

    /* renamed from: b  reason: collision with root package name */
    public static final d f10222b = new d(true);

    /* renamed from: c  reason: collision with root package name */
    public static final d f10223c = new d(false);

    /* renamed from: a  reason: collision with root package name */
    private final boolean f10224a;

    protected d(boolean z10) {
        this.f10224a = z10;
    }

    public static d G() {
        return f10223c;
    }

    public static d H() {
        return f10222b;
    }

    public h c() {
        return this.f10224a ? h.VALUE_TRUE : h.VALUE_FALSE;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.X0(this.f10224a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof d) && this.f10224a == ((d) obj).f10224a) {
            return true;
        }
        return false;
    }

    public String g() {
        return this.f10224a ? mpsrvConstants.PYRC2LTrue : mpsrvConstants.PYRC2LFalse;
    }

    public int hashCode() {
        return this.f10224a ? 3 : 1;
    }

    public j s() {
        return j.BOOLEAN;
    }
}

package com.nimbusds.jose.shaded.gson;

import java.util.Map;
import java.util.Set;
import zc.g;

public final class l extends i {

    /* renamed from: a  reason: collision with root package name */
    private final g<String, i> f21340a = new g<>(false);

    public Set<Map.Entry<String, i>> entrySet() {
        return this.f21340a.entrySet();
    }

    public boolean equals(Object obj) {
        if (obj == this || ((obj instanceof l) && ((l) obj).f21340a.equals(this.f21340a))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f21340a.hashCode();
    }

    public void i(String str, i iVar) {
        g<String, i> gVar = this.f21340a;
        if (iVar == null) {
            iVar = k.f21339a;
        }
        gVar.put(str, iVar);
    }
}

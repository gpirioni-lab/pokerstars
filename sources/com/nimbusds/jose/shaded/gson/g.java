package com.nimbusds.jose.shaded.gson;

import java.util.ArrayList;
import java.util.Iterator;

public final class g extends i implements Iterable<i> {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<i> f21338a = new ArrayList<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof g) && ((g) obj).f21338a.equals(this.f21338a));
    }

    public int hashCode() {
        return this.f21338a.hashCode();
    }

    public void i(i iVar) {
        if (iVar == null) {
            iVar = k.f21339a;
        }
        this.f21338a.add(iVar);
    }

    public Iterator<i> iterator() {
        return this.f21338a.iterator();
    }
}

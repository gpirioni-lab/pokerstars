package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.JsonPointer;

public class JsonPointerBasedFilter extends TokenFilter {

    /* renamed from: b  reason: collision with root package name */
    protected final JsonPointer f9097b;

    public JsonPointerBasedFilter(JsonPointer jsonPointer) {
        this.f9097b = jsonPointer;
    }

    /* access modifiers changed from: protected */
    public boolean _includeScalar() {
        return this.f9097b.f();
    }

    public TokenFilter c() {
        return this;
    }

    public TokenFilter d() {
        return this;
    }

    public TokenFilter g(int i10) {
        JsonPointer d10 = this.f9097b.d(i10);
        if (d10 == null) {
            return null;
        }
        if (d10.f()) {
            return TokenFilter.f9098a;
        }
        return new JsonPointerBasedFilter(d10);
    }

    public TokenFilter o(String str) {
        JsonPointer e10 = this.f9097b.e(str);
        if (e10 == null) {
            return null;
        }
        if (e10.f()) {
            return TokenFilter.f9098a;
        }
        return new JsonPointerBasedFilter(e10);
    }

    public String toString() {
        return "[JsonPointerFilter at: " + this.f9097b + "]";
    }
}

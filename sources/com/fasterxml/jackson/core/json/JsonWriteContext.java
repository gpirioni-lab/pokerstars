package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.d;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.g;

public class JsonWriteContext extends g {

    /* renamed from: c  reason: collision with root package name */
    protected final JsonWriteContext f9200c;

    /* renamed from: d  reason: collision with root package name */
    protected b f9201d;

    /* renamed from: e  reason: collision with root package name */
    protected JsonWriteContext f9202e;

    /* renamed from: f  reason: collision with root package name */
    protected String f9203f;

    /* renamed from: g  reason: collision with root package name */
    protected Object f9204g;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f9205h;

    protected JsonWriteContext(int i10, JsonWriteContext jsonWriteContext, b bVar) {
        this.f9119a = i10;
        this.f9200c = jsonWriteContext;
        this.f9201d = bVar;
        this.f9120b = -1;
    }

    private final void _checkDup(b bVar, String str) throws f {
        JsonGenerator jsonGenerator;
        if (bVar.c(str)) {
            Object b10 = bVar.b();
            String str2 = "Duplicate field '" + str + "'";
            if (b10 instanceof JsonGenerator) {
                jsonGenerator = (JsonGenerator) b10;
            } else {
                jsonGenerator = null;
            }
            throw new d(str2, jsonGenerator);
        }
    }

    public static JsonWriteContext n(b bVar) {
        return new JsonWriteContext(0, (JsonWriteContext) null, bVar);
    }

    public final String b() {
        return this.f9203f;
    }

    public Object c() {
        return this.f9204g;
    }

    public void i(Object obj) {
        this.f9204g = obj;
    }

    public JsonWriteContext k() {
        this.f9204g = null;
        return this.f9200c;
    }

    public JsonWriteContext l() {
        b bVar;
        JsonWriteContext jsonWriteContext = this.f9202e;
        if (jsonWriteContext != null) {
            return jsonWriteContext.q(1);
        }
        b bVar2 = this.f9201d;
        if (bVar2 == null) {
            bVar = null;
        } else {
            bVar = bVar2.a();
        }
        JsonWriteContext jsonWriteContext2 = new JsonWriteContext(1, this, bVar);
        this.f9202e = jsonWriteContext2;
        return jsonWriteContext2;
    }

    public JsonWriteContext m() {
        b bVar;
        JsonWriteContext jsonWriteContext = this.f9202e;
        if (jsonWriteContext != null) {
            return jsonWriteContext.q(2);
        }
        b bVar2 = this.f9201d;
        if (bVar2 == null) {
            bVar = null;
        } else {
            bVar = bVar2.a();
        }
        JsonWriteContext jsonWriteContext2 = new JsonWriteContext(2, this, bVar);
        this.f9202e = jsonWriteContext2;
        return jsonWriteContext2;
    }

    public b o() {
        return this.f9201d;
    }

    /* renamed from: p */
    public final JsonWriteContext e() {
        return this.f9200c;
    }

    /* access modifiers changed from: protected */
    public JsonWriteContext q(int i10) {
        this.f9119a = i10;
        this.f9120b = -1;
        this.f9203f = null;
        this.f9205h = false;
        this.f9204g = null;
        b bVar = this.f9201d;
        if (bVar != null) {
            bVar.d();
        }
        return this;
    }

    public JsonWriteContext r(b bVar) {
        this.f9201d = bVar;
        return this;
    }

    public int s(String str) throws f {
        if (this.f9119a != 2 || this.f9205h) {
            return 4;
        }
        this.f9205h = true;
        this.f9203f = str;
        b bVar = this.f9201d;
        if (bVar != null) {
            _checkDup(bVar, str);
        }
        if (this.f9120b < 0) {
            return 0;
        }
        return 1;
    }

    public int t() {
        int i10 = this.f9119a;
        if (i10 == 2) {
            if (!this.f9205h) {
                return 5;
            }
            this.f9205h = false;
            this.f9120b++;
            return 2;
        } else if (i10 == 1) {
            int i11 = this.f9120b;
            this.f9120b = i11 + 1;
            if (i11 < 0) {
                return 0;
            }
            return 1;
        } else {
            int i12 = this.f9120b + 1;
            this.f9120b = i12;
            if (i12 == 0) {
                return 0;
            }
            return 3;
        }
    }
}

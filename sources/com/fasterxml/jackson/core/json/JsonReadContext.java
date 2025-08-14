package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.g;

public final class JsonReadContext extends g {

    /* renamed from: c  reason: collision with root package name */
    protected final JsonReadContext f9193c;

    /* renamed from: d  reason: collision with root package name */
    protected b f9194d;

    /* renamed from: e  reason: collision with root package name */
    protected JsonReadContext f9195e;

    /* renamed from: f  reason: collision with root package name */
    protected String f9196f;

    /* renamed from: g  reason: collision with root package name */
    protected Object f9197g;

    /* renamed from: h  reason: collision with root package name */
    protected int f9198h;

    /* renamed from: i  reason: collision with root package name */
    protected int f9199i;

    public JsonReadContext(JsonReadContext jsonReadContext, b bVar, int i10, int i11, int i12) {
        this.f9193c = jsonReadContext;
        this.f9194d = bVar;
        this.f9119a = i10;
        this.f9198h = i11;
        this.f9199i = i12;
        this.f9120b = -1;
    }

    private void _checkDup(b bVar, String str) throws f {
        JsonParser jsonParser;
        if (bVar.c(str)) {
            Object b10 = bVar.b();
            if (b10 instanceof JsonParser) {
                jsonParser = (JsonParser) b10;
            } else {
                jsonParser = null;
            }
            throw new e(jsonParser, "Duplicate field '" + str + "'");
        }
    }

    public static JsonReadContext n(b bVar) {
        return new JsonReadContext((JsonReadContext) null, bVar, 0, 1, 0);
    }

    public String b() {
        return this.f9196f;
    }

    public Object c() {
        return this.f9197g;
    }

    public void i(Object obj) {
        this.f9197g = obj;
    }

    public JsonReadContext k() {
        this.f9197g = null;
        return this.f9193c;
    }

    public JsonReadContext l(int i10, int i11) {
        b bVar;
        JsonReadContext jsonReadContext = this.f9195e;
        if (jsonReadContext == null) {
            b bVar2 = this.f9194d;
            if (bVar2 == null) {
                bVar = null;
            } else {
                bVar = bVar2.a();
            }
            jsonReadContext = new JsonReadContext(this, bVar, 1, i10, i11);
            this.f9195e = jsonReadContext;
        } else {
            jsonReadContext.s(1, i10, i11);
        }
        return jsonReadContext;
    }

    public JsonReadContext m(int i10, int i11) {
        b bVar;
        JsonReadContext jsonReadContext = this.f9195e;
        if (jsonReadContext == null) {
            b bVar2 = this.f9194d;
            if (bVar2 == null) {
                bVar = null;
            } else {
                bVar = bVar2.a();
            }
            JsonReadContext jsonReadContext2 = new JsonReadContext(this, bVar, 2, i10, i11);
            this.f9195e = jsonReadContext2;
            return jsonReadContext2;
        }
        jsonReadContext.s(2, i10, i11);
        return jsonReadContext;
    }

    public boolean o() {
        int i10 = this.f9120b + 1;
        this.f9120b = i10;
        if (this.f9119a == 0 || i10 <= 0) {
            return false;
        }
        return true;
    }

    public b p() {
        return this.f9194d;
    }

    /* renamed from: q */
    public JsonReadContext e() {
        return this.f9193c;
    }

    public JsonLocation r(Object obj) {
        return new JsonLocation(obj, -1, this.f9198h, this.f9199i);
    }

    /* access modifiers changed from: protected */
    public void s(int i10, int i11, int i12) {
        this.f9119a = i10;
        this.f9120b = -1;
        this.f9198h = i11;
        this.f9199i = i12;
        this.f9196f = null;
        this.f9197g = null;
        b bVar = this.f9194d;
        if (bVar != null) {
            bVar.d();
        }
    }

    public void t(String str) throws f {
        this.f9196f = str;
        b bVar = this.f9194d;
        if (bVar != null) {
            _checkDup(bVar, str);
        }
    }

    public JsonReadContext u(b bVar) {
        this.f9194d = bVar;
        return this;
    }
}

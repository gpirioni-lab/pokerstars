package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class h extends g {

    /* renamed from: c  reason: collision with root package name */
    protected final JsonParser[] f9362c;

    /* renamed from: d  reason: collision with root package name */
    protected final boolean f9363d;

    /* renamed from: e  reason: collision with root package name */
    protected int f9364e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f9365f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected h(boolean z10, JsonParser[] jsonParserArr) {
        super(jsonParserArr[0]);
        boolean z11 = false;
        this.f9363d = z10;
        if (z10 && this.f9361b.j1()) {
            z11 = true;
        }
        this.f9365f = z11;
        this.f9362c = jsonParserArr;
        this.f9364e = 1;
    }

    public static h E1(boolean z10, JsonParser jsonParser, JsonParser jsonParser2) {
        boolean z11 = jsonParser instanceof h;
        if (z11 || (jsonParser2 instanceof h)) {
            ArrayList arrayList = new ArrayList();
            if (z11) {
                ((h) jsonParser).D1(arrayList);
            } else {
                arrayList.add(jsonParser);
            }
            if (jsonParser2 instanceof h) {
                ((h) jsonParser2).D1(arrayList);
            } else {
                arrayList.add(jsonParser2);
            }
            return new h(z10, (JsonParser[]) arrayList.toArray(new JsonParser[arrayList.size()]));
        }
        return new h(z10, new JsonParser[]{jsonParser, jsonParser2});
    }

    public JsonParser C1() throws IOException {
        if (this.f9361b.g() != com.fasterxml.jackson.core.h.START_OBJECT && this.f9361b.g() != com.fasterxml.jackson.core.h.START_ARRAY) {
            return this;
        }
        int i10 = 1;
        while (true) {
            com.fasterxml.jackson.core.h t12 = t1();
            if (t12 == null) {
                return this;
            }
            if (t12.isStructStart()) {
                i10++;
            } else if (t12.isStructEnd() && i10 - 1 == 0) {
                return this;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void D1(List<JsonParser> list) {
        int length = this.f9362c.length;
        for (int i10 = this.f9364e - 1; i10 < length; i10++) {
            JsonParser jsonParser = this.f9362c[i10];
            if (jsonParser instanceof h) {
                ((h) jsonParser).D1(list);
            } else {
                list.add(jsonParser);
            }
        }
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.core.h F1() throws IOException {
        com.fasterxml.jackson.core.h t12;
        do {
            int i10 = this.f9364e;
            JsonParser[] jsonParserArr = this.f9362c;
            if (i10 >= jsonParserArr.length) {
                return null;
            }
            this.f9364e = i10 + 1;
            JsonParser jsonParser = jsonParserArr[i10];
            this.f9361b = jsonParser;
            if (this.f9363d && jsonParser.j1()) {
                return this.f9361b.W();
            }
            t12 = this.f9361b.t1();
        } while (t12 == null);
        return t12;
    }

    /* access modifiers changed from: protected */
    public boolean G1() {
        int i10 = this.f9364e;
        JsonParser[] jsonParserArr = this.f9362c;
        if (i10 >= jsonParserArr.length) {
            return false;
        }
        this.f9364e = i10 + 1;
        this.f9361b = jsonParserArr[i10];
        return true;
    }

    public void close() throws IOException {
        do {
            this.f9361b.close();
        } while (G1());
    }

    public com.fasterxml.jackson.core.h t1() throws IOException {
        JsonParser jsonParser = this.f9361b;
        if (jsonParser == null) {
            return null;
        }
        if (this.f9365f) {
            this.f9365f = false;
            return jsonParser.g();
        }
        com.fasterxml.jackson.core.h t12 = jsonParser.t1();
        if (t12 == null) {
            return F1();
        }
        return t12;
    }
}

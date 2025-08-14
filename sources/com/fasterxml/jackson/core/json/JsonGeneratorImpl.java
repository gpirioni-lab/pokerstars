package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.base.GeneratorBase;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.a;
import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import java.io.IOException;

public abstract class JsonGeneratorImpl extends GeneratorBase {

    /* renamed from: m  reason: collision with root package name */
    protected static final int[] f9187m = a.e();

    /* renamed from: h  reason: collision with root package name */
    protected final IOContext f9188h;

    /* renamed from: i  reason: collision with root package name */
    protected int[] f9189i = f9187m;

    /* renamed from: j  reason: collision with root package name */
    protected int f9190j;

    /* renamed from: k  reason: collision with root package name */
    protected k f9191k = DefaultPrettyPrinter.f9334h;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f9192l;

    public JsonGeneratorImpl(IOContext iOContext, int i10, i iVar) {
        super(i10, iVar);
        this.f9188h = iOContext;
        if (JsonGenerator.b.ESCAPE_NON_ASCII.enabledIn(i10)) {
            this.f9190j = 127;
        }
        this.f9192l = !JsonGenerator.b.QUOTE_FIELD_NAMES.enabledIn(i10);
    }

    public final void D1(String str, String str2) throws IOException {
        d1(str);
        B1(str2);
    }

    public JsonGenerator X(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f9190j = i10;
        return this;
    }

    /* access modifiers changed from: protected */
    public void _checkStdFeatureChanges(int i10, int i11) {
        super._checkStdFeatureChanges(i10, i11);
        this.f9192l = !JsonGenerator.b.QUOTE_FIELD_NAMES.enabledIn(i10);
    }

    /* access modifiers changed from: protected */
    public void _reportCantWriteValueExpectName(String str) throws IOException {
        _reportError(String.format("Can not %s, expecting field name (context: %s)", new Object[]{str, this.f9051e.j()}));
    }

    /* access modifiers changed from: protected */
    public void _verifyPrettyValueWrite(String str, int i10) throws IOException {
        if (i10 != 0) {
            if (i10 == 1) {
                this.f9029a.c(this);
            } else if (i10 == 2) {
                this.f9029a.h(this);
            } else if (i10 == 3) {
                this.f9029a.b(this);
            } else if (i10 != 5) {
                _throwInternal();
            } else {
                _reportCantWriteValueExpectName(str);
            }
        } else if (this.f9051e.f()) {
            this.f9029a.e(this);
        } else if (this.f9051e.g()) {
            this.f9029a.d(this);
        }
    }

    public JsonGenerator a0(k kVar) {
        this.f9191k = kVar;
        return this;
    }

    public JsonGenerator m(JsonGenerator.b bVar) {
        super.m(bVar);
        if (bVar == JsonGenerator.b.QUOTE_FIELD_NAMES) {
            this.f9192l = true;
        }
        return this;
    }
}

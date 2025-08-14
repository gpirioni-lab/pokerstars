package com.fasterxml.jackson.core.base;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.json.JsonWriteContext;
import com.fasterxml.jackson.core.json.b;
import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;

public abstract class GeneratorBase extends JsonGenerator {

    /* renamed from: g  reason: collision with root package name */
    protected static final int f9047g = ((JsonGenerator.b.WRITE_NUMBERS_AS_STRINGS.getMask() | JsonGenerator.b.ESCAPE_NON_ASCII.getMask()) | JsonGenerator.b.STRICT_DUPLICATE_DETECTION.getMask());

    /* renamed from: b  reason: collision with root package name */
    protected i f9048b;

    /* renamed from: c  reason: collision with root package name */
    protected int f9049c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f9050d;

    /* renamed from: e  reason: collision with root package name */
    protected JsonWriteContext f9051e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f9052f;

    protected GeneratorBase(int i10, i iVar) {
        b bVar;
        this.f9049c = i10;
        this.f9048b = iVar;
        if (JsonGenerator.b.STRICT_DUPLICATE_DETECTION.enabledIn(i10)) {
            bVar = b.e(this);
        } else {
            bVar = null;
        }
        this.f9051e = JsonWriteContext.n(bVar);
        this.f9050d = JsonGenerator.b.WRITE_NUMBERS_AS_STRINGS.enabledIn(i10);
    }

    public g A() {
        return this.f9051e;
    }

    public void A1(k kVar) throws IOException {
        B1(kVar.getValue());
    }

    public final boolean H1(JsonGenerator.b bVar) {
        return (bVar.getMask() & this.f9049c) != 0;
    }

    public JsonGenerator L(int i10, int i11) {
        int i12 = this.f9049c;
        int i13 = (i10 & i11) | ((~i11) & i12);
        int i14 = i12 ^ i13;
        if (i14 != 0) {
            this.f9049c = i13;
            _checkStdFeatureChanges(i13, i14);
        }
        return this;
    }

    public void V(Object obj) {
        this.f9051e.i(obj);
    }

    @Deprecated
    public JsonGenerator W(int i10) {
        int i11 = this.f9049c ^ i10;
        this.f9049c = i10;
        if (i11 != 0) {
            _checkStdFeatureChanges(i10, i11);
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public String _asString(BigDecimal bigDecimal) throws IOException {
        if (!JsonGenerator.b.WRITE_BIGDECIMAL_AS_PLAIN.enabledIn(this.f9049c)) {
            return bigDecimal.toString();
        }
        int scale = bigDecimal.scale();
        if (scale < -9999 || scale > 9999) {
            _reportError(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", new Object[]{Integer.valueOf(scale), 9999, 9999}));
        }
        return bigDecimal.toPlainString();
    }

    /* access modifiers changed from: protected */
    public void _checkStdFeatureChanges(int i10, int i11) {
        if ((f9047g & i11) != 0) {
            this.f9050d = JsonGenerator.b.WRITE_NUMBERS_AS_STRINGS.enabledIn(i10);
            JsonGenerator.b bVar = JsonGenerator.b.ESCAPE_NON_ASCII;
            if (bVar.enabledIn(i11)) {
                if (bVar.enabledIn(i10)) {
                    X(127);
                } else {
                    X(0);
                }
            }
            JsonGenerator.b bVar2 = JsonGenerator.b.STRICT_DUPLICATE_DETECTION;
            if (!bVar2.enabledIn(i11)) {
                return;
            }
            if (!bVar2.enabledIn(i10)) {
                this.f9051e = this.f9051e.r((b) null);
            } else if (this.f9051e.o() == null) {
                this.f9051e = this.f9051e.r(b.e(this));
            }
        }
    }

    /* access modifiers changed from: protected */
    public j _constructDefaultPrettyPrinter() {
        return new DefaultPrettyPrinter();
    }

    /* access modifiers changed from: protected */
    public final int _decodeSurrogate(int i10, int i11) throws IOException {
        if (i11 < 56320 || i11 > 57343) {
            _reportError("Incomplete surrogate pair: first char 0x" + Integer.toHexString(i10) + ", second 0x" + Integer.toHexString(i11));
        }
        return ((i10 - 55296) << 10) + 65536 + (i11 - 56320);
    }

    /* access modifiers changed from: protected */
    public abstract void _releaseBuffers();

    /* access modifiers changed from: protected */
    public abstract void _verifyValueWrite(String str) throws IOException;

    public void c1(k kVar) throws IOException {
        d1(kVar.getValue());
    }

    public void close() throws IOException {
        this.f9052f = true;
    }

    public int h0(Base64Variant base64Variant, InputStream inputStream, int i10) throws IOException {
        _reportUnsupportedOperation();
        return 0;
    }

    public JsonGenerator m(JsonGenerator.b bVar) {
        int mask = bVar.getMask();
        this.f9049c &= ~mask;
        if ((mask & f9047g) != 0) {
            if (bVar == JsonGenerator.b.WRITE_NUMBERS_AS_STRINGS) {
                this.f9050d = false;
            } else if (bVar == JsonGenerator.b.ESCAPE_NON_ASCII) {
                X(0);
            } else if (bVar == JsonGenerator.b.STRICT_DUPLICATE_DETECTION) {
                this.f9051e = this.f9051e.r((b) null);
            }
        }
        return this;
    }

    public i p() {
        return this.f9048b;
    }

    public int u() {
        return this.f9049c;
    }

    public void u1(k kVar) throws IOException {
        _verifyValueWrite("write raw value");
        r1(kVar);
    }

    public void v1(String str) throws IOException {
        _verifyValueWrite("write raw value");
        s1(str);
    }

    public void writeObject(Object obj) throws IOException {
        if (obj == null) {
            e1();
            return;
        }
        i iVar = this.f9048b;
        if (iVar != null) {
            iVar.a(this, obj);
        } else {
            _writeSimpleObject(obj);
        }
    }

    public void z1(Object obj) throws IOException {
        y1();
        JsonWriteContext jsonWriteContext = this.f9051e;
        if (!(jsonWriteContext == null || obj == null)) {
            jsonWriteContext.i(obj);
        }
        V(obj);
    }
}

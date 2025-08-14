package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

public class TreeTraversingParser extends ParserMinimalBase {

    /* renamed from: n  reason: collision with root package name */
    protected i f10210n;

    /* renamed from: o  reason: collision with root package name */
    protected h f10211o;

    /* renamed from: p  reason: collision with root package name */
    protected boolean f10212p;

    /* renamed from: q  reason: collision with root package name */
    protected boolean f10213q;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10214a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.fasterxml.jackson.core.h[] r0 = com.fasterxml.jackson.core.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10214a = r0
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.FIELD_NAME     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10214a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_STRING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10214a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NUMBER_INT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10214a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10214a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_EMBEDDED_OBJECT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.node.TreeTraversingParser.a.<clinit>():void");
        }
    }

    public byte[] A(Base64Variant base64Variant) throws IOException, e {
        JsonNode H1 = H1();
        if (H1 == null) {
            return null;
        }
        if (H1 instanceof o) {
            return ((o) H1).H(base64Variant);
        }
        return H1.i();
    }

    public JsonParser C1() throws IOException, e {
        h hVar = this.f9076b;
        if (hVar == h.START_OBJECT) {
            this.f10212p = false;
            this.f9076b = h.END_OBJECT;
        } else if (hVar == h.START_ARRAY) {
            this.f10212p = false;
            this.f9076b = h.END_ARRAY;
        }
        return this;
    }

    public i E() {
        return this.f10210n;
    }

    /* access modifiers changed from: protected */
    public JsonNode H1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public JsonNode I1() throws e {
        h hVar;
        JsonNode H1 = H1();
        if (H1 != null && H1.z()) {
            return H1;
        }
        if (H1 == null) {
            hVar = null;
        } else {
            hVar = H1.c();
        }
        throw _constructError("Current token (" + hVar + ") not numeric, cannot use numeric value accessors");
    }

    public g J0() {
        return null;
    }

    public JsonLocation L() {
        return JsonLocation.f9031f;
    }

    public String V() {
        return null;
    }

    public String X0() {
        JsonNode H1;
        if (this.f10213q) {
            return null;
        }
        int i10 = a.f10214a[this.f9076b.ordinal()];
        if (i10 == 1) {
            throw null;
        } else if (i10 == 2) {
            return H1().F();
        } else {
            if (i10 == 3 || i10 == 4) {
                return String.valueOf(H1().E());
            }
            if (i10 == 5 && (H1 = H1()) != null && H1.w()) {
                return H1.g();
            }
            h hVar = this.f9076b;
            if (hVar == null) {
                return null;
            }
            return hVar.asString();
        }
    }

    public BigDecimal Y() throws IOException, e {
        return I1().j();
    }

    public char[] Y0() throws IOException, e {
        return X0().toCharArray();
    }

    public int Z0() throws IOException, e {
        return X0().length();
    }

    /* access modifiers changed from: protected */
    public void _handleEOF() throws e {
        _throwInternal();
    }

    public double a0() throws IOException, e {
        return I1().l();
    }

    public int a1() throws IOException, e {
        return 0;
    }

    public Object b0() {
        JsonNode H1;
        if (this.f10213q || (H1 = H1()) == null) {
            return null;
        }
        if (H1.C()) {
            return ((POJONode) H1).G();
        }
        if (H1.w()) {
            return ((c) H1).i();
        }
        return null;
    }

    public JsonLocation b1() {
        return JsonLocation.f9031f;
    }

    public float c0() throws IOException, e {
        return (float) I1().l();
    }

    public void close() throws IOException {
        if (!this.f10213q) {
            this.f10213q = true;
            this.f9076b = null;
        }
    }

    public int f0() throws IOException, e {
        return I1().u();
    }

    public long g0() throws IOException, e {
        return I1().D();
    }

    public JsonParser.b h0() throws IOException, e {
        JsonNode I1 = I1();
        if (I1 == null) {
            return null;
        }
        return I1.b();
    }

    public boolean k1() {
        return false;
    }

    public BigInteger p() throws IOException, e {
        return I1().h();
    }

    public Number q0() throws IOException, e {
        return I1().E();
    }

    public boolean q1() {
        if (this.f10213q) {
            return false;
        }
        JsonNode H1 = H1();
        if (H1 instanceof n) {
            return ((n) H1).G();
        }
        return false;
    }

    public h t1() throws IOException, e {
        h hVar = this.f10211o;
        if (hVar != null) {
            this.f9076b = hVar;
            this.f10211o = null;
            return hVar;
        } else if (!this.f10212p) {
            this.f10213q = true;
            return null;
        } else {
            this.f10212p = false;
            throw null;
        }
    }

    public int x1(Base64Variant base64Variant, OutputStream outputStream) throws IOException, e {
        byte[] A = A(base64Variant);
        if (A == null) {
            return 0;
        }
        outputStream.write(A, 0, A.length);
        return A.length;
    }
}

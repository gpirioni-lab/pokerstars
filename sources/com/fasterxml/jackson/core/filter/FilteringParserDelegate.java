package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.util.g;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

public class FilteringParserDelegate extends g {

    /* renamed from: c  reason: collision with root package name */
    protected TokenFilter f9087c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f9088d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f9089e;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    protected boolean f9090f;

    /* renamed from: g  reason: collision with root package name */
    protected h f9091g;

    /* renamed from: h  reason: collision with root package name */
    protected h f9092h;

    /* renamed from: i  reason: collision with root package name */
    protected TokenFilterContext f9093i;

    /* renamed from: j  reason: collision with root package name */
    protected TokenFilterContext f9094j;

    /* renamed from: k  reason: collision with root package name */
    protected TokenFilter f9095k;

    /* renamed from: l  reason: collision with root package name */
    protected int f9096l;

    public FilteringParserDelegate(JsonParser jsonParser, TokenFilter tokenFilter, boolean z10, boolean z11) {
        super(jsonParser);
        this.f9087c = tokenFilter;
        this.f9095k = tokenFilter;
        this.f9093i = TokenFilterContext.q(tokenFilter);
        this.f9089e = z10;
        this.f9088d = z11;
    }

    private h _nextBuffered(TokenFilterContext tokenFilterContext) throws IOException {
        this.f9094j = tokenFilterContext;
        h v10 = tokenFilterContext.v();
        if (v10 != null) {
            return v10;
        }
        while (tokenFilterContext != this.f9093i) {
            tokenFilterContext = this.f9094j.r(tokenFilterContext);
            this.f9094j = tokenFilterContext;
            if (tokenFilterContext != null) {
                h v11 = tokenFilterContext.v();
                if (v11 != null) {
                    return v11;
                }
            } else {
                throw _constructError("Unexpected problem: chain of filtered context broken");
            }
        }
        throw _constructError("Internal error: failed to locate expected buffered tokens");
    }

    private final boolean _verifyAllowedMatches() throws IOException {
        int i10 = this.f9096l;
        if (i10 != 0 && !this.f9088d) {
            return false;
        }
        this.f9096l = i10 + 1;
        return true;
    }

    public byte[] A(Base64Variant base64Variant) throws IOException {
        return this.f9361b.A(base64Variant);
    }

    public JsonParser C1() throws IOException {
        h hVar = this.f9091g;
        if (hVar != h.START_OBJECT && hVar != h.START_ARRAY) {
            return this;
        }
        int i10 = 1;
        while (true) {
            h t12 = t1();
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

    public byte D() throws IOException {
        return this.f9361b.D();
    }

    public com.fasterxml.jackson.core.g J0() {
        return _filterContext();
    }

    public JsonLocation L() {
        return this.f9361b.L();
    }

    public short T0() throws IOException {
        return this.f9361b.T0();
    }

    public String V() throws IOException {
        com.fasterxml.jackson.core.g _filterContext = _filterContext();
        h hVar = this.f9091g;
        if (hVar != h.START_OBJECT && hVar != h.START_ARRAY) {
            return _filterContext.b();
        }
        com.fasterxml.jackson.core.g e10 = _filterContext.e();
        if (e10 == null) {
            return null;
        }
        return e10.b();
    }

    public h W() {
        return this.f9091g;
    }

    public final int X() {
        h hVar = this.f9091g;
        if (hVar == null) {
            return 0;
        }
        return hVar.id();
    }

    public String X0() throws IOException {
        return this.f9361b.X0();
    }

    public BigDecimal Y() throws IOException {
        return this.f9361b.Y();
    }

    public char[] Y0() throws IOException {
        return this.f9361b.Y0();
    }

    public int Z0() throws IOException {
        return this.f9361b.Z0();
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.core.g _filterContext() {
        TokenFilterContext tokenFilterContext = this.f9094j;
        if (tokenFilterContext != null) {
            return tokenFilterContext;
        }
        return this.f9093i;
    }

    /* access modifiers changed from: protected */
    public final h _nextToken2() throws IOException {
        h _nextTokenWithBuffering;
        h _nextTokenWithBuffering2;
        h _nextTokenWithBuffering3;
        TokenFilter l10;
        while (true) {
            h t12 = this.f9361b.t1();
            if (t12 == null) {
                this.f9091g = t12;
                return t12;
            }
            int id2 = t12.id();
            if (id2 != 1) {
                if (id2 != 2) {
                    if (id2 == 3) {
                        TokenFilter tokenFilter = this.f9095k;
                        TokenFilter tokenFilter2 = TokenFilter.f9098a;
                        if (tokenFilter == tokenFilter2) {
                            this.f9093i = this.f9093i.o(tokenFilter, true);
                            this.f9091g = t12;
                            return t12;
                        } else if (tokenFilter == null) {
                            this.f9361b.C1();
                        } else {
                            TokenFilter l11 = this.f9093i.l(tokenFilter);
                            if (l11 == null) {
                                this.f9361b.C1();
                            } else {
                                if (l11 != tokenFilter2) {
                                    l11 = l11.c();
                                }
                                this.f9095k = l11;
                                if (l11 == tokenFilter2) {
                                    this.f9093i = this.f9093i.o(l11, true);
                                    this.f9091g = t12;
                                    return t12;
                                }
                                TokenFilterContext o10 = this.f9093i.o(l11, false);
                                this.f9093i = o10;
                                if (this.f9089e && (_nextTokenWithBuffering2 = _nextTokenWithBuffering(o10)) != null) {
                                    this.f9091g = _nextTokenWithBuffering2;
                                    return _nextTokenWithBuffering2;
                                }
                            }
                        }
                    } else if (id2 != 4) {
                        if (id2 != 5) {
                            TokenFilter tokenFilter3 = this.f9095k;
                            TokenFilter tokenFilter4 = TokenFilter.f9098a;
                            if (tokenFilter3 == tokenFilter4) {
                                this.f9091g = t12;
                                return t12;
                            } else if (tokenFilter3 != null && (((l10 = this.f9093i.l(tokenFilter3)) == tokenFilter4 || (l10 != null && l10.s(this.f9361b))) && _verifyAllowedMatches())) {
                                this.f9091g = t12;
                                return t12;
                            }
                        } else {
                            String V = this.f9361b.V();
                            TokenFilter x10 = this.f9093i.x(V);
                            TokenFilter tokenFilter5 = TokenFilter.f9098a;
                            if (x10 == tokenFilter5) {
                                this.f9095k = x10;
                                this.f9091g = t12;
                                return t12;
                            } else if (x10 == null) {
                                this.f9361b.t1();
                                this.f9361b.C1();
                            } else {
                                TokenFilter o11 = x10.o(V);
                                if (o11 == null) {
                                    this.f9361b.t1();
                                    this.f9361b.C1();
                                } else {
                                    this.f9095k = o11;
                                    if (o11 == tokenFilter5) {
                                        if (_verifyAllowedMatches() && this.f9089e) {
                                            this.f9091g = t12;
                                            return t12;
                                        }
                                    } else if (this.f9089e && (_nextTokenWithBuffering3 = _nextTokenWithBuffering(this.f9093i)) != null) {
                                        this.f9091g = _nextTokenWithBuffering3;
                                        return _nextTokenWithBuffering3;
                                    }
                                }
                            }
                        }
                    }
                }
                boolean u10 = this.f9093i.u();
                TokenFilter s10 = this.f9093i.s();
                if (!(s10 == null || s10 == TokenFilter.f9098a)) {
                    s10.a();
                }
                TokenFilterContext t10 = this.f9093i.e();
                this.f9093i = t10;
                this.f9095k = t10.s();
                if (u10) {
                    this.f9091g = t12;
                    return t12;
                }
            } else {
                TokenFilter tokenFilter6 = this.f9095k;
                TokenFilter tokenFilter7 = TokenFilter.f9098a;
                if (tokenFilter6 == tokenFilter7) {
                    this.f9093i = this.f9093i.p(tokenFilter6, true);
                    this.f9091g = t12;
                    return t12;
                } else if (tokenFilter6 == null) {
                    this.f9361b.C1();
                } else {
                    TokenFilter l12 = this.f9093i.l(tokenFilter6);
                    if (l12 == null) {
                        this.f9361b.C1();
                    } else {
                        if (l12 != tokenFilter7) {
                            l12 = l12.d();
                        }
                        this.f9095k = l12;
                        if (l12 == tokenFilter7) {
                            this.f9093i = this.f9093i.p(l12, true);
                            this.f9091g = t12;
                            return t12;
                        }
                        TokenFilterContext p10 = this.f9093i.p(l12, false);
                        this.f9093i = p10;
                        if (this.f9089e && (_nextTokenWithBuffering = _nextTokenWithBuffering(p10)) != null) {
                            this.f9091g = _nextTokenWithBuffering;
                            return _nextTokenWithBuffering;
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public final h _nextTokenWithBuffering(TokenFilterContext tokenFilterContext) throws IOException {
        boolean z10;
        TokenFilter l10;
        while (true) {
            h t12 = this.f9361b.t1();
            if (t12 == null) {
                return t12;
            }
            int id2 = t12.id();
            boolean z11 = false;
            if (id2 != 1) {
                if (id2 != 2) {
                    if (id2 == 3) {
                        TokenFilter l11 = this.f9093i.l(this.f9095k);
                        if (l11 == null) {
                            this.f9361b.C1();
                        } else {
                            TokenFilter tokenFilter = TokenFilter.f9098a;
                            if (l11 != tokenFilter) {
                                l11 = l11.c();
                            }
                            this.f9095k = l11;
                            if (l11 == tokenFilter) {
                                this.f9093i = this.f9093i.o(l11, true);
                                return _nextBuffered(tokenFilterContext);
                            }
                            this.f9093i = this.f9093i.o(l11, false);
                        }
                    } else if (id2 != 4) {
                        if (id2 != 5) {
                            TokenFilter tokenFilter2 = this.f9095k;
                            TokenFilter tokenFilter3 = TokenFilter.f9098a;
                            if (tokenFilter2 == tokenFilter3) {
                                return _nextBuffered(tokenFilterContext);
                            }
                            if (tokenFilter2 != null && (((l10 = this.f9093i.l(tokenFilter2)) == tokenFilter3 || (l10 != null && l10.s(this.f9361b))) && _verifyAllowedMatches())) {
                                return _nextBuffered(tokenFilterContext);
                            }
                        } else {
                            String V = this.f9361b.V();
                            TokenFilter x10 = this.f9093i.x(V);
                            TokenFilter tokenFilter4 = TokenFilter.f9098a;
                            if (x10 == tokenFilter4) {
                                this.f9095k = x10;
                                return _nextBuffered(tokenFilterContext);
                            } else if (x10 == null) {
                                this.f9361b.t1();
                                this.f9361b.C1();
                            } else {
                                TokenFilter o10 = x10.o(V);
                                if (o10 == null) {
                                    this.f9361b.t1();
                                    this.f9361b.C1();
                                } else {
                                    this.f9095k = o10;
                                    if (o10 != tokenFilter4) {
                                        continue;
                                    } else if (_verifyAllowedMatches()) {
                                        return _nextBuffered(tokenFilterContext);
                                    } else {
                                        this.f9095k = this.f9093i.x(V);
                                    }
                                }
                            }
                        }
                    }
                }
                TokenFilter s10 = this.f9093i.s();
                if (!(s10 == null || s10 == TokenFilter.f9098a)) {
                    s10.a();
                }
                TokenFilterContext tokenFilterContext2 = this.f9093i;
                if (tokenFilterContext2 == tokenFilterContext) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && tokenFilterContext2.u()) {
                    z11 = true;
                }
                TokenFilterContext t10 = this.f9093i.e();
                this.f9093i = t10;
                this.f9095k = t10.s();
                if (z11) {
                    return t12;
                }
            } else {
                TokenFilter tokenFilter5 = this.f9095k;
                TokenFilter tokenFilter6 = TokenFilter.f9098a;
                if (tokenFilter5 == tokenFilter6) {
                    this.f9093i = this.f9093i.p(tokenFilter5, true);
                    return t12;
                } else if (tokenFilter5 == null) {
                    this.f9361b.C1();
                } else {
                    TokenFilter l12 = this.f9093i.l(tokenFilter5);
                    if (l12 == null) {
                        this.f9361b.C1();
                    } else {
                        if (l12 != tokenFilter6) {
                            l12 = l12.d();
                        }
                        this.f9095k = l12;
                        if (l12 == tokenFilter6) {
                            this.f9093i = this.f9093i.p(l12, true);
                            return _nextBuffered(tokenFilterContext);
                        }
                        this.f9093i = this.f9093i.p(l12, false);
                    }
                }
            }
        }
    }

    public double a0() throws IOException {
        return this.f9361b.a0();
    }

    public int a1() throws IOException {
        return this.f9361b.a1();
    }

    public Object b0() throws IOException {
        return this.f9361b.b0();
    }

    public JsonLocation b1() {
        return this.f9361b.b1();
    }

    public float c0() throws IOException {
        return this.f9361b.c0();
    }

    public void d() {
        h hVar = this.f9091g;
        if (hVar != null) {
            this.f9092h = hVar;
            this.f9091g = null;
        }
    }

    public int d1() throws IOException {
        return this.f9361b.d1();
    }

    public int e1(int i10) throws IOException {
        return this.f9361b.e1(i10);
    }

    public int f0() throws IOException {
        return this.f9361b.f0();
    }

    public long f1() throws IOException {
        return this.f9361b.f1();
    }

    public h g() {
        return this.f9091g;
    }

    public long g0() throws IOException {
        return this.f9361b.g0();
    }

    public long g1(long j10) throws IOException {
        return this.f9361b.g1(j10);
    }

    public JsonParser.b h0() throws IOException {
        return this.f9361b.h0();
    }

    public String h1() throws IOException {
        return this.f9361b.h1();
    }

    public String i1(String str) throws IOException {
        return this.f9361b.i1(str);
    }

    public boolean j1() {
        return this.f9091g != null;
    }

    public boolean k1() {
        return this.f9361b.k1();
    }

    public final boolean l1(h hVar) {
        return this.f9091g == hVar;
    }

    public boolean m1(int i10) {
        h hVar = this.f9091g;
        if (hVar == null) {
            if (i10 == 0) {
                return true;
            }
            return false;
        } else if (hVar.id() == i10) {
            return true;
        } else {
            return false;
        }
    }

    public boolean o1() {
        return this.f9091g == h.START_ARRAY;
    }

    public BigInteger p() throws IOException {
        return this.f9361b.p();
    }

    public boolean p1() {
        return this.f9091g == h.START_OBJECT;
    }

    public Number q0() throws IOException {
        return this.f9361b.q0();
    }

    public h t1() throws IOException {
        h _nextTokenWithBuffering;
        h _nextTokenWithBuffering2;
        h _nextTokenWithBuffering3;
        TokenFilter l10;
        h hVar;
        if (this.f9088d || (hVar = this.f9091g) == null || this.f9094j != null || !hVar.isScalarValue() || this.f9093i.u() || this.f9089e || this.f9095k != TokenFilter.f9098a) {
            TokenFilterContext tokenFilterContext = this.f9094j;
            if (tokenFilterContext != null) {
                do {
                    h v10 = tokenFilterContext.v();
                    if (v10 != null) {
                        this.f9091g = v10;
                        return v10;
                    }
                    TokenFilterContext tokenFilterContext2 = this.f9093i;
                    if (tokenFilterContext == tokenFilterContext2) {
                        this.f9094j = null;
                        if (tokenFilterContext.f()) {
                            h W = this.f9361b.W();
                            this.f9091g = W;
                            return W;
                        }
                    } else {
                        tokenFilterContext = tokenFilterContext2.r(tokenFilterContext);
                        this.f9094j = tokenFilterContext;
                    }
                } while (tokenFilterContext != null);
                throw _constructError("Unexpected problem: chain of filtered context broken");
            }
            h t12 = this.f9361b.t1();
            if (t12 == null) {
                this.f9091g = t12;
                return t12;
            }
            int id2 = t12.id();
            if (id2 != 1) {
                if (id2 != 2) {
                    if (id2 == 3) {
                        TokenFilter tokenFilter = this.f9095k;
                        TokenFilter tokenFilter2 = TokenFilter.f9098a;
                        if (tokenFilter == tokenFilter2) {
                            this.f9093i = this.f9093i.o(tokenFilter, true);
                            this.f9091g = t12;
                            return t12;
                        } else if (tokenFilter == null) {
                            this.f9361b.C1();
                        } else {
                            TokenFilter l11 = this.f9093i.l(tokenFilter);
                            if (l11 == null) {
                                this.f9361b.C1();
                            } else {
                                if (l11 != tokenFilter2) {
                                    l11 = l11.c();
                                }
                                this.f9095k = l11;
                                if (l11 == tokenFilter2) {
                                    this.f9093i = this.f9093i.o(l11, true);
                                    this.f9091g = t12;
                                    return t12;
                                }
                                TokenFilterContext o10 = this.f9093i.o(l11, false);
                                this.f9093i = o10;
                                if (this.f9089e && (_nextTokenWithBuffering2 = _nextTokenWithBuffering(o10)) != null) {
                                    this.f9091g = _nextTokenWithBuffering2;
                                    return _nextTokenWithBuffering2;
                                }
                            }
                        }
                    } else if (id2 != 4) {
                        if (id2 != 5) {
                            TokenFilter tokenFilter3 = this.f9095k;
                            TokenFilter tokenFilter4 = TokenFilter.f9098a;
                            if (tokenFilter3 == tokenFilter4) {
                                this.f9091g = t12;
                                return t12;
                            } else if (tokenFilter3 != null && (((l10 = this.f9093i.l(tokenFilter3)) == tokenFilter4 || (l10 != null && l10.s(this.f9361b))) && _verifyAllowedMatches())) {
                                this.f9091g = t12;
                                return t12;
                            }
                        } else {
                            String V = this.f9361b.V();
                            TokenFilter x10 = this.f9093i.x(V);
                            TokenFilter tokenFilter5 = TokenFilter.f9098a;
                            if (x10 == tokenFilter5) {
                                this.f9095k = x10;
                                if (!this.f9089e && this.f9090f && !this.f9093i.u()) {
                                    t12 = this.f9093i.v();
                                    this.f9094j = this.f9093i;
                                }
                                this.f9091g = t12;
                                return t12;
                            } else if (x10 == null) {
                                this.f9361b.t1();
                                this.f9361b.C1();
                            } else {
                                TokenFilter o11 = x10.o(V);
                                if (o11 == null) {
                                    this.f9361b.t1();
                                    this.f9361b.C1();
                                } else {
                                    this.f9095k = o11;
                                    if (o11 == tokenFilter5) {
                                        if (!_verifyAllowedMatches()) {
                                            this.f9361b.t1();
                                            this.f9361b.C1();
                                        } else if (this.f9089e) {
                                            this.f9091g = t12;
                                            return t12;
                                        }
                                    }
                                    if (this.f9089e && (_nextTokenWithBuffering3 = _nextTokenWithBuffering(this.f9093i)) != null) {
                                        this.f9091g = _nextTokenWithBuffering3;
                                        return _nextTokenWithBuffering3;
                                    }
                                }
                            }
                        }
                    }
                }
                boolean u10 = this.f9093i.u();
                TokenFilter s10 = this.f9093i.s();
                if (!(s10 == null || s10 == TokenFilter.f9098a)) {
                    s10.a();
                }
                TokenFilterContext t10 = this.f9093i.e();
                this.f9093i = t10;
                this.f9095k = t10.s();
                if (u10) {
                    this.f9091g = t12;
                    return t12;
                }
            } else {
                TokenFilter tokenFilter6 = this.f9095k;
                TokenFilter tokenFilter7 = TokenFilter.f9098a;
                if (tokenFilter6 == tokenFilter7) {
                    this.f9093i = this.f9093i.p(tokenFilter6, true);
                    this.f9091g = t12;
                    return t12;
                } else if (tokenFilter6 == null) {
                    this.f9361b.C1();
                } else {
                    TokenFilter l12 = this.f9093i.l(tokenFilter6);
                    if (l12 == null) {
                        this.f9361b.C1();
                    } else {
                        if (l12 != tokenFilter7) {
                            l12 = l12.d();
                        }
                        this.f9095k = l12;
                        if (l12 == tokenFilter7) {
                            this.f9093i = this.f9093i.p(l12, true);
                            this.f9091g = t12;
                            return t12;
                        }
                        TokenFilterContext p10 = this.f9093i.p(l12, false);
                        this.f9093i = p10;
                        if (this.f9089e && (_nextTokenWithBuffering = _nextTokenWithBuffering(p10)) != null) {
                            this.f9091g = _nextTokenWithBuffering;
                            return _nextTokenWithBuffering;
                        }
                    }
                }
            }
            return _nextToken2();
        }
        this.f9091g = null;
        return null;
    }

    public h u1() throws IOException {
        h t12 = t1();
        if (t12 == h.FIELD_NAME) {
            return t1();
        }
        return t12;
    }

    public int x1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        return this.f9361b.x1(base64Variant, outputStream);
    }
}

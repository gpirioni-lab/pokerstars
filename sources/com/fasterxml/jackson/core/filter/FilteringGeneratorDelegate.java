package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.core.util.f;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

public class FilteringGeneratorDelegate extends f {

    /* renamed from: d  reason: collision with root package name */
    protected boolean f9081d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f9082e;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    protected boolean f9083f;

    /* renamed from: g  reason: collision with root package name */
    protected TokenFilterContext f9084g;

    /* renamed from: h  reason: collision with root package name */
    protected TokenFilter f9085h;

    /* renamed from: i  reason: collision with root package name */
    protected int f9086i;

    public g A() {
        return this.f9084g;
    }

    public void A1(k kVar) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.r(kVar.getValue())) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.A1(kVar);
        }
    }

    public void B1(String str) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.r(str)) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.B1(str);
        }
    }

    public void C1(char[] cArr, int i10, int i11) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                String str = new String(cArr, i10, i11);
                TokenFilter l10 = this.f9084g.l(this.f9085h);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.r(str)) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.C1(cArr, i10, i11);
        }
    }

    public void E1(Object obj) throws IOException {
        if (this.f9085h != null) {
            this.f9359b.E1(obj);
        }
    }

    public void X0(boolean z10) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.f(z10)) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.X0(z10);
        }
    }

    public void Z0() throws IOException {
        TokenFilterContext m10 = this.f9084g.m(this.f9359b);
        this.f9084g = m10;
        if (m10 != null) {
            this.f9085h = m10.s();
        }
    }

    /* access modifiers changed from: protected */
    public boolean _checkBinaryWrite() throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter == null) {
            return false;
        }
        if (tokenFilter == TokenFilter.f9098a) {
            return true;
        }
        if (!tokenFilter.e()) {
            return false;
        }
        _checkParentPath();
        return true;
    }

    /* access modifiers changed from: protected */
    public void _checkParentPath() throws IOException {
        this.f9086i++;
        if (this.f9082e) {
            this.f9084g.A(this.f9359b);
        }
        if (!this.f9081d) {
            this.f9084g.y();
        }
    }

    /* access modifiers changed from: protected */
    public void _checkPropertyParentPath() throws IOException {
        this.f9086i++;
        if (this.f9082e) {
            this.f9084g.A(this.f9359b);
        } else if (this.f9083f) {
            this.f9084g.z(this.f9359b);
        }
        if (!this.f9081d) {
            this.f9084g.y();
        }
    }

    /* access modifiers changed from: protected */
    public boolean _checkRawValueWrite() throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter == null) {
            return false;
        }
        if (tokenFilter == TokenFilter.f9098a) {
            return true;
        }
        if (!tokenFilter.p()) {
            return false;
        }
        _checkParentPath();
        return true;
    }

    public void a1() throws IOException {
        TokenFilterContext n10 = this.f9084g.n(this.f9359b);
        this.f9084g = n10;
        if (n10 != null) {
            this.f9085h = n10.s();
        }
    }

    public void c1(k kVar) throws IOException {
        TokenFilter x10 = this.f9084g.x(kVar.getValue());
        if (x10 == null) {
            this.f9085h = null;
            return;
        }
        TokenFilter tokenFilter = TokenFilter.f9098a;
        if (x10 == tokenFilter) {
            this.f9085h = x10;
            this.f9359b.c1(kVar);
            return;
        }
        TokenFilter o10 = x10.o(kVar.getValue());
        this.f9085h = o10;
        if (o10 == tokenFilter) {
            _checkPropertyParentPath();
        }
    }

    public void d1(String str) throws IOException {
        TokenFilter x10 = this.f9084g.x(str);
        if (x10 == null) {
            this.f9085h = null;
            return;
        }
        TokenFilter tokenFilter = TokenFilter.f9098a;
        if (x10 == tokenFilter) {
            this.f9085h = x10;
            this.f9359b.d1(str);
            return;
        }
        TokenFilter o10 = x10.o(str);
        this.f9085h = o10;
        if (o10 == tokenFilter) {
            _checkPropertyParentPath();
        }
    }

    public void e1() throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.h()) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.e1();
        }
    }

    public void f1(double d10) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.i(d10)) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.f1(d10);
        }
    }

    public void g1(float f10) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.j(f10)) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.g1(f10);
        }
    }

    public int h0(Base64Variant base64Variant, InputStream inputStream, int i10) throws IOException {
        if (_checkBinaryWrite()) {
            return this.f9359b.h0(base64Variant, inputStream, i10);
        }
        return -1;
    }

    public void h1(int i10) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.k(i10)) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.h1(i10);
        }
    }

    public void i1(long j10) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.l(j10)) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.i1(j10);
        }
    }

    public void j1(String str) throws IOException, UnsupportedOperationException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.p()) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.j1(str);
        }
    }

    public void k1(BigDecimal bigDecimal) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.m(bigDecimal)) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.k1(bigDecimal);
        }
    }

    public void l1(BigInteger bigInteger) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.n(bigInteger)) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.l1(bigInteger);
        }
    }

    public void m1(short s10) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter != null) {
            TokenFilter tokenFilter2 = TokenFilter.f9098a;
            if (tokenFilter != tokenFilter2) {
                TokenFilter l10 = this.f9084g.l(tokenFilter);
                if (l10 != null) {
                    if (l10 == tokenFilter2 || l10.k(s10)) {
                        _checkParentPath();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f9359b.m1(s10);
        }
    }

    public void n1(Object obj) throws IOException {
        if (this.f9085h != null) {
            this.f9359b.n1(obj);
        }
    }

    public void o1(Object obj) throws IOException {
        if (this.f9085h != null) {
            this.f9359b.o1(obj);
        }
    }

    public void p1(String str) throws IOException {
        if (this.f9085h != null) {
            this.f9359b.p1(str);
        }
    }

    public void q1(char c10) throws IOException {
        if (_checkRawValueWrite()) {
            this.f9359b.q1(c10);
        }
    }

    public void r1(k kVar) throws IOException {
        if (_checkRawValueWrite()) {
            this.f9359b.r1(kVar);
        }
    }

    public void s1(String str) throws IOException {
        if (_checkRawValueWrite()) {
            this.f9359b.s1(str);
        }
    }

    public void t1(char[] cArr, int i10, int i11) throws IOException {
        if (_checkRawValueWrite()) {
            this.f9359b.t1(cArr, i10, i11);
        }
    }

    public void v1(String str) throws IOException {
        if (_checkRawValueWrite()) {
            this.f9359b.s1(str);
        }
    }

    public void w1() throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter == null) {
            this.f9084g = this.f9084g.o((TokenFilter) null, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f9098a;
        if (tokenFilter == tokenFilter2) {
            this.f9084g = this.f9084g.o(tokenFilter, true);
            this.f9359b.w1();
            return;
        }
        TokenFilter l10 = this.f9084g.l(tokenFilter);
        this.f9085h = l10;
        if (l10 == null) {
            this.f9084g = this.f9084g.o((TokenFilter) null, false);
            return;
        }
        if (l10 != tokenFilter2) {
            this.f9085h = l10.c();
        }
        TokenFilter tokenFilter3 = this.f9085h;
        if (tokenFilter3 == tokenFilter2) {
            _checkParentPath();
            this.f9084g = this.f9084g.o(this.f9085h, true);
            this.f9359b.w1();
            return;
        }
        this.f9084g = this.f9084g.o(tokenFilter3, false);
    }

    public void x1(int i10) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter == null) {
            this.f9084g = this.f9084g.o((TokenFilter) null, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f9098a;
        if (tokenFilter == tokenFilter2) {
            this.f9084g = this.f9084g.o(tokenFilter, true);
            this.f9359b.x1(i10);
            return;
        }
        TokenFilter l10 = this.f9084g.l(tokenFilter);
        this.f9085h = l10;
        if (l10 == null) {
            this.f9084g = this.f9084g.o((TokenFilter) null, false);
            return;
        }
        if (l10 != tokenFilter2) {
            this.f9085h = l10.c();
        }
        TokenFilter tokenFilter3 = this.f9085h;
        if (tokenFilter3 == tokenFilter2) {
            _checkParentPath();
            this.f9084g = this.f9084g.o(this.f9085h, true);
            this.f9359b.x1(i10);
            return;
        }
        this.f9084g = this.f9084g.o(tokenFilter3, false);
    }

    public void y1() throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter == null) {
            this.f9084g = this.f9084g.p(tokenFilter, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f9098a;
        if (tokenFilter == tokenFilter2) {
            this.f9084g = this.f9084g.p(tokenFilter, true);
            this.f9359b.y1();
            return;
        }
        TokenFilter l10 = this.f9084g.l(tokenFilter);
        if (l10 != null) {
            if (l10 != tokenFilter2) {
                l10 = l10.d();
            }
            if (l10 == tokenFilter2) {
                _checkParentPath();
                this.f9084g = this.f9084g.p(l10, true);
                this.f9359b.y1();
                return;
            }
            this.f9084g = this.f9084g.p(l10, false);
        }
    }

    public void z0(Base64Variant base64Variant, byte[] bArr, int i10, int i11) throws IOException {
        if (_checkBinaryWrite()) {
            this.f9359b.z0(base64Variant, bArr, i10, i11);
        }
    }

    public void z1(Object obj) throws IOException {
        TokenFilter tokenFilter = this.f9085h;
        if (tokenFilter == null) {
            this.f9084g = this.f9084g.p(tokenFilter, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f9098a;
        if (tokenFilter == tokenFilter2) {
            this.f9084g = this.f9084g.p(tokenFilter, true);
            this.f9359b.z1(obj);
            return;
        }
        TokenFilter l10 = this.f9084g.l(tokenFilter);
        if (l10 != null) {
            if (l10 != tokenFilter2) {
                l10 = l10.d();
            }
            if (l10 == tokenFilter2) {
                _checkParentPath();
                this.f9084g = this.f9084g.p(l10, true);
                this.f9359b.z1(obj);
                return;
            }
            this.f9084g = this.f9084g.p(l10, false);
        }
    }
}

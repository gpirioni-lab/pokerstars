package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.h;
import java.io.IOException;

public class TokenFilterContext extends g {

    /* renamed from: c  reason: collision with root package name */
    protected final TokenFilterContext f9099c;

    /* renamed from: d  reason: collision with root package name */
    protected TokenFilterContext f9100d;

    /* renamed from: e  reason: collision with root package name */
    protected String f9101e;

    /* renamed from: f  reason: collision with root package name */
    protected TokenFilter f9102f;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f9103g;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f9104h = false;

    protected TokenFilterContext(int i10, TokenFilterContext tokenFilterContext, TokenFilter tokenFilter, boolean z10) {
        this.f9119a = i10;
        this.f9099c = tokenFilterContext;
        this.f9102f = tokenFilter;
        this.f9120b = -1;
        this.f9103g = z10;
    }

    private void _writePath(JsonGenerator jsonGenerator) throws IOException {
        TokenFilter tokenFilter = this.f9102f;
        if (tokenFilter != null && tokenFilter != TokenFilter.f9098a) {
            TokenFilterContext tokenFilterContext = this.f9099c;
            if (tokenFilterContext != null) {
                tokenFilterContext._writePath(jsonGenerator);
            }
            if (!this.f9103g) {
                this.f9103g = true;
                int i10 = this.f9119a;
                if (i10 == 2) {
                    jsonGenerator.y1();
                    if (this.f9104h) {
                        this.f9104h = false;
                        jsonGenerator.d1(this.f9101e);
                    }
                } else if (i10 == 1) {
                    jsonGenerator.w1();
                }
            } else if (this.f9104h) {
                this.f9104h = false;
                jsonGenerator.d1(this.f9101e);
            }
        }
    }

    public static TokenFilterContext q(TokenFilter tokenFilter) {
        return new TokenFilterContext(0, (TokenFilterContext) null, tokenFilter, true);
    }

    public void A(JsonGenerator jsonGenerator) throws IOException {
        TokenFilter tokenFilter = this.f9102f;
        if (tokenFilter != null && tokenFilter != TokenFilter.f9098a) {
            TokenFilterContext tokenFilterContext = this.f9099c;
            if (tokenFilterContext != null) {
                tokenFilterContext._writePath(jsonGenerator);
            }
            if (!this.f9103g) {
                this.f9103g = true;
                int i10 = this.f9119a;
                if (i10 == 2) {
                    jsonGenerator.y1();
                    jsonGenerator.d1(this.f9101e);
                } else if (i10 == 1) {
                    jsonGenerator.w1();
                }
            } else if (this.f9104h) {
                jsonGenerator.d1(this.f9101e);
            }
        }
    }

    public final String b() {
        return this.f9101e;
    }

    public Object c() {
        return null;
    }

    public void i(Object obj) {
    }

    /* access modifiers changed from: protected */
    public void k(StringBuilder sb2) {
        TokenFilterContext tokenFilterContext = this.f9099c;
        if (tokenFilterContext != null) {
            tokenFilterContext.k(sb2);
        }
        int i10 = this.f9119a;
        if (i10 == 2) {
            sb2.append('{');
            if (this.f9101e != null) {
                sb2.append('\"');
                sb2.append(this.f9101e);
                sb2.append('\"');
            } else {
                sb2.append('?');
            }
            sb2.append('}');
        } else if (i10 == 1) {
            sb2.append('[');
            sb2.append(a());
            sb2.append(']');
        } else {
            sb2.append("/");
        }
    }

    public TokenFilter l(TokenFilter tokenFilter) {
        int i10 = this.f9119a;
        if (i10 == 2) {
            return tokenFilter;
        }
        int i11 = this.f9120b + 1;
        this.f9120b = i11;
        if (i10 == 1) {
            return tokenFilter.g(i11);
        }
        return tokenFilter.q(i11);
    }

    public TokenFilterContext m(JsonGenerator jsonGenerator) throws IOException {
        if (this.f9103g) {
            jsonGenerator.Z0();
        }
        TokenFilter tokenFilter = this.f9102f;
        if (!(tokenFilter == null || tokenFilter == TokenFilter.f9098a)) {
            tokenFilter.a();
        }
        return this.f9099c;
    }

    public TokenFilterContext n(JsonGenerator jsonGenerator) throws IOException {
        if (this.f9103g) {
            jsonGenerator.a1();
        }
        TokenFilter tokenFilter = this.f9102f;
        if (!(tokenFilter == null || tokenFilter == TokenFilter.f9098a)) {
            tokenFilter.b();
        }
        return this.f9099c;
    }

    public TokenFilterContext o(TokenFilter tokenFilter, boolean z10) {
        TokenFilterContext tokenFilterContext = this.f9100d;
        if (tokenFilterContext != null) {
            return tokenFilterContext.w(1, tokenFilter, z10);
        }
        TokenFilterContext tokenFilterContext2 = new TokenFilterContext(1, this, tokenFilter, z10);
        this.f9100d = tokenFilterContext2;
        return tokenFilterContext2;
    }

    public TokenFilterContext p(TokenFilter tokenFilter, boolean z10) {
        TokenFilterContext tokenFilterContext = this.f9100d;
        if (tokenFilterContext != null) {
            return tokenFilterContext.w(2, tokenFilter, z10);
        }
        TokenFilterContext tokenFilterContext2 = new TokenFilterContext(2, this, tokenFilter, z10);
        this.f9100d = tokenFilterContext2;
        return tokenFilterContext2;
    }

    public TokenFilterContext r(TokenFilterContext tokenFilterContext) {
        TokenFilterContext tokenFilterContext2 = this.f9099c;
        if (tokenFilterContext2 == tokenFilterContext) {
            return this;
        }
        while (tokenFilterContext2 != null) {
            TokenFilterContext tokenFilterContext3 = tokenFilterContext2.f9099c;
            if (tokenFilterContext3 == tokenFilterContext) {
                return tokenFilterContext2;
            }
            tokenFilterContext2 = tokenFilterContext3;
        }
        return null;
    }

    public TokenFilter s() {
        return this.f9102f;
    }

    /* renamed from: t */
    public final TokenFilterContext e() {
        return this.f9099c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        k(sb2);
        return sb2.toString();
    }

    public boolean u() {
        return this.f9103g;
    }

    public h v() {
        if (!this.f9103g) {
            this.f9103g = true;
            if (this.f9119a == 2) {
                return h.START_OBJECT;
            }
            return h.START_ARRAY;
        } else if (!this.f9104h || this.f9119a != 2) {
            return null;
        } else {
            this.f9104h = false;
            return h.FIELD_NAME;
        }
    }

    /* access modifiers changed from: protected */
    public TokenFilterContext w(int i10, TokenFilter tokenFilter, boolean z10) {
        this.f9119a = i10;
        this.f9102f = tokenFilter;
        this.f9120b = -1;
        this.f9101e = null;
        this.f9103g = z10;
        this.f9104h = false;
        return this;
    }

    public TokenFilter x(String str) throws f {
        this.f9101e = str;
        this.f9104h = true;
        return this.f9102f;
    }

    public void y() {
        this.f9102f = null;
        for (TokenFilterContext tokenFilterContext = this.f9099c; tokenFilterContext != null; tokenFilterContext = tokenFilterContext.f9099c) {
            this.f9099c.f9102f = null;
        }
    }

    public void z(JsonGenerator jsonGenerator) throws IOException {
        TokenFilter tokenFilter = this.f9102f;
        if (tokenFilter != null && tokenFilter != TokenFilter.f9098a) {
            if (!this.f9103g) {
                this.f9103g = true;
                int i10 = this.f9119a;
                if (i10 == 2) {
                    jsonGenerator.y1();
                    if (this.f9104h) {
                        jsonGenerator.d1(this.f9101e);
                    }
                } else if (i10 == 1) {
                    jsonGenerator.w1();
                }
            } else if (this.f9104h) {
                jsonGenerator.d1(this.f9101e);
            }
        }
    }
}

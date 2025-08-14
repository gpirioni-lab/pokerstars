package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.JsonParser;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

public class TokenFilter {

    /* renamed from: a  reason: collision with root package name */
    public static final TokenFilter f9098a = new TokenFilter();

    protected TokenFilter() {
    }

    /* access modifiers changed from: protected */
    public boolean _includeScalar() {
        return true;
    }

    public void a() {
    }

    public void b() {
    }

    public TokenFilter c() {
        return this;
    }

    public TokenFilter d() {
        return this;
    }

    public boolean e() {
        return _includeScalar();
    }

    public boolean f(boolean z10) {
        return _includeScalar();
    }

    public TokenFilter g(int i10) {
        return this;
    }

    public boolean h() {
        return _includeScalar();
    }

    public boolean i(double d10) {
        return _includeScalar();
    }

    public boolean j(float f10) {
        return _includeScalar();
    }

    public boolean k(int i10) {
        return _includeScalar();
    }

    public boolean l(long j10) {
        return _includeScalar();
    }

    public boolean m(BigDecimal bigDecimal) {
        return _includeScalar();
    }

    public boolean n(BigInteger bigInteger) {
        return _includeScalar();
    }

    public TokenFilter o(String str) {
        return this;
    }

    public boolean p() {
        return _includeScalar();
    }

    public TokenFilter q(int i10) {
        return this;
    }

    public boolean r(String str) {
        return _includeScalar();
    }

    public boolean s(JsonParser jsonParser) throws IOException {
        return _includeScalar();
    }

    public String toString() {
        if (this == f9098a) {
            return "TokenFilter.INCLUDE_ALL";
        }
        return super.toString();
    }
}

package org.joda.time;

public final class g extends oo.g {

    /* renamed from: b  reason: collision with root package name */
    public static final g f45430b = new g(0);
    private static final long serialVersionUID = 2471658376918L;

    public g(long j10) {
        super(j10);
    }

    public long d() {
        return getMillis() / 86400000;
    }

    public long g() {
        return getMillis() / 3600000;
    }

    public g l() {
        if (getMillis() != Long.MIN_VALUE) {
            return new g(-getMillis());
        }
        throw new ArithmeticException("Negation of this duration would overflow");
    }

    public g(long j10, long j11) {
        super(j10, j11);
    }

    public g(s sVar, s sVar2) {
        super(sVar, sVar2);
    }
}

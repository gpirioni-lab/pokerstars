package com.google.android.play.integrity.internal;

import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class d extends e {

    /* renamed from: a  reason: collision with root package name */
    private final long f17584a;

    d(int i10, long j10) {
        this.f17584a = j10;
    }

    public final int a() {
        return 3;
    }

    public final long b() {
        return this.f17584a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            eVar.a();
            if (this.f17584a == eVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f17584a;
        return -724379968 ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        long j10 = this.f17584a;
        return "EventRecord{eventType=3, eventTimestamp=" + j10 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}

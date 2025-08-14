package com.google.android.play.core.integrity;

import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class f extends IntegrityTokenResponse {

    /* renamed from: a  reason: collision with root package name */
    private final String f17551a;

    /* synthetic */ f(String str, e eVar) {
        this.f17551a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenResponse) {
            return this.f17551a.equals(((IntegrityTokenResponse) obj).token());
        }
        return false;
    }

    public final int hashCode() {
        return this.f17551a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String str = this.f17551a;
        return "IntegrityTokenResponse{token=" + str + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    public final String token() {
        return this.f17551a;
    }
}

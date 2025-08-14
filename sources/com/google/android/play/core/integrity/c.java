package com.google.android.play.core.integrity;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class c extends IntegrityTokenRequest {

    /* renamed from: a  reason: collision with root package name */
    private final String f17548a;

    /* renamed from: b  reason: collision with root package name */
    private final Long f17549b;

    /* synthetic */ c(String str, Long l10, b bVar) {
        this.f17548a = str;
        this.f17549b = l10;
    }

    @Nullable
    public final Long cloudProjectNumber() {
        return this.f17549b;
    }

    public final boolean equals(Object obj) {
        Long l10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (!this.f17548a.equals(integrityTokenRequest.nonce()) || ((l10 = this.f17549b) != null ? !l10.equals(integrityTokenRequest.cloudProjectNumber()) : integrityTokenRequest.cloudProjectNumber() != null)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.f17548a.hashCode() ^ 1000003;
        Long l10 = this.f17549b;
        if (l10 == null) {
            i10 = 0;
        } else {
            i10 = l10.hashCode();
        }
        return (hashCode * 1000003) ^ i10;
    }

    public final String nonce() {
        return this.f17548a;
    }

    public final String toString() {
        String str = this.f17548a;
        Long l10 = this.f17549b;
        return "IntegrityTokenRequest{nonce=" + str + ", cloudProjectNumber=" + l10 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}

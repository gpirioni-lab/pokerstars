package com.google.android.play.core.review;

import android.app.PendingIntent;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zza extends ReviewInfo {
    private final PendingIntent zza;
    private final boolean zzb;

    zza(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent != null) {
            this.zza = pendingIntent;
            this.zzb = z10;
            return;
        }
        throw new NullPointerException("Null pendingIntent");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            ReviewInfo reviewInfo = (ReviewInfo) obj;
            if (!this.zza.equals(reviewInfo.zza()) || this.zzb != reviewInfo.zzb()) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza.hashCode() ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : 1231);
    }

    public final String toString() {
        String obj = this.zza.toString();
        boolean z10 = this.zzb;
        StringBuilder sb2 = new StringBuilder(obj.length() + 40);
        sb2.append("ReviewInfo{pendingIntent=");
        sb2.append(obj);
        sb2.append(", isNoOp=");
        sb2.append(z10);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    public final PendingIntent zza() {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    public final boolean zzb() {
        return this.zzb;
    }
}

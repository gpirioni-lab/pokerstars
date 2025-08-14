package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.base.Optional;
import com.google.common.base.Supplier;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zzfv extends zzgu {
    private final Context zza;
    private final Supplier<Optional<zzgh>> zzb;

    zzfv(Context context, Supplier<Optional<zzgh>> supplier) {
        if (context != null) {
            this.zza = context;
            this.zzb = supplier;
            return;
        }
        throw new NullPointerException("Null context");
    }

    public final boolean equals(Object obj) {
        Supplier<Optional<zzgh>> supplier;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgu) {
            zzgu zzgu = (zzgu) obj;
            if (!this.zza.equals(zzgu.zza()) || ((supplier = this.zzb) != null ? !supplier.equals(zzgu.zzb()) : zzgu.zzb() != null)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        Supplier<Optional<zzgh>> supplier = this.zzb;
        if (supplier == null) {
            i10 = 0;
        } else {
            i10 = supplier.hashCode();
        }
        return hashCode ^ i10;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zza);
        String valueOf2 = String.valueOf(this.zzb);
        return "FlagsContext{context=" + valueOf + ", hermeticFileOverrides=" + valueOf2 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    /* access modifiers changed from: package-private */
    public final Context zza() {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    public final Supplier<Optional<zzgh>> zzb() {
        return this.zzb;
    }
}

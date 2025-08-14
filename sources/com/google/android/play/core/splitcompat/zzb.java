package com.google.android.play.core.splitcompat;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.File;

final class zzb extends zzs {
    private final File zza;
    private final String zzb;

    zzb(File file, String str) {
        if (file != null) {
            this.zza = file;
            if (str != null) {
                this.zzb = str;
                return;
            }
            throw new NullPointerException("Null splitId");
        }
        throw new NullPointerException("Null splitFile");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzs) {
            zzs zzs = (zzs) obj;
            if (!this.zza.equals(zzs.zza()) || !this.zzb.equals(zzs.zzb())) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
    }

    public final String toString() {
        String obj = this.zza.toString();
        String str = this.zzb;
        StringBuilder sb2 = new StringBuilder(obj.length() + 35 + str.length());
        sb2.append("SplitFileInfo{splitFile=");
        sb2.append(obj);
        sb2.append(", splitId=");
        sb2.append(str);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public final File zza() {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public final String zzb() {
        return this.zzb;
    }
}

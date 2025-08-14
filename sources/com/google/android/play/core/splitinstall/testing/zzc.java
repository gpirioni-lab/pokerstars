package com.google.android.play.core.splitinstall.testing;

import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Map;

final class zzc extends zzt {
    private final Integer zzb;
    private final Map zzc;

    /* synthetic */ zzc(Integer num, Map map, zzb zzb2) {
        this.zzb = num;
        this.zzc = map;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzt) {
            zzt zzt = (zzt) obj;
            Integer num = this.zzb;
            if (num != null ? num.equals(zzt.zza()) : zzt.zza() == null) {
                if (this.zzc.equals(zzt.zzb())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        Integer num = this.zzb;
        if (num == null) {
            i10 = 0;
        } else {
            i10 = num.hashCode();
        }
        return ((i10 ^ 1000003) * 1000003) ^ this.zzc.hashCode();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzb);
        String valueOf2 = String.valueOf(this.zzc);
        StringBuilder sb2 = new StringBuilder(valueOf.length() + 81 + valueOf2.length());
        sb2.append("LocalTestingConfig{defaultSplitInstallErrorCode=");
        sb2.append(valueOf);
        sb2.append(", splitInstallErrorCodeByModule=");
        sb2.append(valueOf2);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    @SplitInstallErrorCode
    @Nullable
    public final Integer zza() {
        return this.zzb;
    }

    public final Map zzb() {
        return this.zzc;
    }
}

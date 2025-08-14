package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzgfz extends zzgah {
    private final zzghd zza;

    public zzgfz(zzghd zzghd) {
        this.zza = zzghd;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgfz)) {
            return false;
        }
        zzghd zzghd = ((zzgfz) obj).zza;
        if (!this.zza.zzc().zzf().equals(zzghd.zzc().zzf()) || !this.zza.zzc().zzh().equals(zzghd.zzc().zzh()) || !this.zza.zzc().zzg().equals(zzghd.zzc().zzg())) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        zzghd zzghd = this.zza;
        return Arrays.hashCode(new Object[]{zzghd.zzc(), zzghd.zzd()});
    }

    public final String toString() {
        String str;
        Object[] objArr = new Object[2];
        objArr[0] = this.zza.zzc().zzh();
        zzgnw zzf = this.zza.zzc().zzf();
        zzgnw zzgnw = zzgnw.UNKNOWN_PREFIX;
        int ordinal = zzf.ordinal();
        if (ordinal == 1) {
            str = "TINK";
        } else if (ordinal == 2) {
            str = "LEGACY";
        } else if (ordinal == 3) {
            str = "RAW";
        } else if (ordinal != 4) {
            str = "UNKNOWN";
        } else {
            str = "CRUNCHY";
        }
        objArr[1] = str;
        return String.format("(typeUrl=%s, outputPrefixType=%s)", objArr);
    }

    public final zzghd zza() {
        return this.zza;
    }
}

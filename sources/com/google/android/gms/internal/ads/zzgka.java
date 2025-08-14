package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;

public final class zzgka {
    private final zzgjt zza;
    private final List zzb;
    private final Integer zzc;

    /* synthetic */ zzgka(zzgjt zzgjt, List list, Integer num, zzgjz zzgjz) {
        this.zza = zzgjt;
        this.zzb = list;
        this.zzc = num;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgka)) {
            return false;
        }
        zzgka zzgka = (zzgka) obj;
        if (this.zza.equals(zzgka.zza) && this.zzb.equals(zzgka.zzb)) {
            Integer num = this.zzc;
            Integer num2 = zzgka.zzc;
            if (num == num2) {
                return true;
            }
            if (num == null || !num.equals(num2)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", new Object[]{this.zza, this.zzb, this.zzc});
    }
}

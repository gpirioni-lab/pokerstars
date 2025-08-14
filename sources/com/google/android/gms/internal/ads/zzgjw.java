package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;

public final class zzgjw {
    private ArrayList zza = new ArrayList();
    private zzgjt zzb = zzgjt.zza;
    private Integer zzc = null;

    public final zzgjw zza(zzfzu zzfzu, int i10, String str, String str2) {
        ArrayList arrayList = this.zza;
        if (arrayList != null) {
            arrayList.add(new zzgjy(zzfzu, i10, str, str2, (zzgjx) null));
            return this;
        }
        throw new IllegalStateException("addEntry cannot be called after build()");
    }

    public final zzgjw zzb(zzgjt zzgjt) {
        if (this.zza != null) {
            this.zzb = zzgjt;
            return this;
        }
        throw new IllegalStateException("setAnnotations cannot be called after build()");
    }

    public final zzgjw zzc(int i10) {
        if (this.zza != null) {
            this.zzc = Integer.valueOf(i10);
            return this;
        }
        throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
    }

    public final zzgka zzd() throws GeneralSecurityException {
        if (this.zza != null) {
            Integer num = this.zzc;
            if (num != null) {
                int intValue = num.intValue();
                ArrayList arrayList = this.zza;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    int zza2 = ((zzgjy) arrayList.get(i10)).zza();
                    i10++;
                    if (zza2 == intValue) {
                    }
                }
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            zzgka zzgka = new zzgka(this.zzb, Collections.unmodifiableList(this.zza), this.zzc, (zzgjz) null);
            this.zza = null;
            return zzgka;
        }
        throw new IllegalStateException("cannot call build() twice");
    }
}

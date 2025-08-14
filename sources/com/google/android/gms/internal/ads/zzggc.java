package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

public final class zzggc {
    public static final zzgju zza = new zzggb((zzgga) null);

    public static zzgka zza(zzgao zzgao) {
        zzfzu zzfzu;
        zzgjw zzgjw = new zzgjw();
        zzgjw.zzb(zzgao.zzb());
        for (List it : zzgao.zzd()) {
            Iterator it2 = it.iterator();
            while (true) {
                if (it2.hasNext()) {
                    zzgak zzgak = (zzgak) it2.next();
                    int zzh = zzgak.zzh() - 2;
                    if (zzh == 1) {
                        zzfzu = zzfzu.zza;
                    } else if (zzh == 2) {
                        zzfzu = zzfzu.zzb;
                    } else if (zzh == 3) {
                        zzfzu = zzfzu.zzc;
                    } else {
                        throw new IllegalStateException("Unknown key status");
                    }
                    int zza2 = zzgak.zza();
                    String zzf = zzgak.zzf();
                    if (zzf.startsWith("type.googleapis.com/google.crypto.")) {
                        zzf = zzf.substring(34);
                    }
                    zzgjw.zza(zzfzu, zza2, zzf, zzgak.zzc().name());
                }
            }
        }
        if (zzgao.zza() != null) {
            zzgjw.zzc(zzgao.zza().zza());
        }
        try {
            return zzgjw.zzd();
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }
}

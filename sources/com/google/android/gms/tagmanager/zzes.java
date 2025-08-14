package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zzrr;
import com.google.android.gms.internal.gtm.zzrz;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class zzes {
    private final Set zza = new HashSet();
    private final Map zzb = new HashMap();
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private final Map zze = new HashMap();
    private zzrr zzf;

    public final zzrr zza() {
        return this.zzf;
    }

    public final Map zzb() {
        return this.zzd;
    }

    public final Map zzc() {
        return this.zzb;
    }

    public final Map zzd() {
        return this.zze;
    }

    public final Map zze() {
        return this.zzc;
    }

    public final Set zzf() {
        return this.zza;
    }

    public final void zzg(zzrz zzrz, zzrr zzrr) {
        List list = (List) this.zzb.get(zzrz);
        if (list == null) {
            list = new ArrayList();
            this.zzb.put(zzrz, list);
        }
        list.add(zzrr);
    }

    public final void zzh(zzrz zzrz, String str) {
        List list = (List) this.zzd.get(zzrz);
        if (list == null) {
            list = new ArrayList();
            this.zzd.put(zzrz, list);
        }
        list.add(mpsrvConstants.PYRStatusUnknown);
    }

    public final void zzi(zzrz zzrz, zzrr zzrr) {
        List list = (List) this.zzc.get(zzrz);
        if (list == null) {
            list = new ArrayList();
            this.zzc.put(zzrz, list);
        }
        list.add(zzrr);
    }

    public final void zzj(zzrz zzrz, String str) {
        List list = (List) this.zze.get(zzrz);
        if (list == null) {
            list = new ArrayList();
            this.zze.put(zzrz, list);
        }
        list.add(mpsrvConstants.PYRStatusUnknown);
    }

    public final void zzk(zzrz zzrz) {
        this.zza.add(zzrz);
    }

    public final void zzl(zzrr zzrr) {
        this.zzf = zzrr;
    }
}

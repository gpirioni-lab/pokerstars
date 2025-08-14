package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.collection.g;
import java.util.ArrayList;

public final class zzdin {
    public static final zzdin zza = new zzdin(new zzdil());
    @Nullable
    private final zzbfx zzb;
    @Nullable
    private final zzbfu zzc;
    @Nullable
    private final zzbgk zzd;
    @Nullable
    private final zzbgh zze;
    @Nullable
    private final zzblj zzf;
    private final g zzg;
    private final g zzh;

    private zzdin(zzdil zzdil) {
        this.zzb = zzdil.zza;
        this.zzc = zzdil.zzb;
        this.zzd = zzdil.zzc;
        this.zzg = new g(zzdil.zzf);
        this.zzh = new g(zzdil.zzg);
        this.zze = zzdil.zzd;
        this.zzf = zzdil.zze;
    }

    @Nullable
    public final zzbfu zza() {
        return this.zzc;
    }

    @Nullable
    public final zzbfx zzb() {
        return this.zzb;
    }

    @Nullable
    public final zzbga zzc(String str) {
        return (zzbga) this.zzh.get(str);
    }

    @Nullable
    public final zzbgd zzd(String str) {
        return (zzbgd) this.zzg.get(str);
    }

    @Nullable
    public final zzbgh zze() {
        return this.zze;
    }

    @Nullable
    public final zzbgk zzf() {
        return this.zzd;
    }

    @Nullable
    public final zzblj zzg() {
        return this.zzf;
    }

    public final ArrayList zzh() {
        ArrayList arrayList = new ArrayList(this.zzg.size());
        for (int i10 = 0; i10 < this.zzg.size(); i10++) {
            arrayList.add((String) this.zzg.i(i10));
        }
        return arrayList;
    }

    public final ArrayList zzi() {
        ArrayList arrayList = new ArrayList();
        if (this.zzd != null) {
            arrayList.add(Integer.toString(6));
        }
        if (this.zzb != null) {
            arrayList.add(Integer.toString(1));
        }
        if (this.zzc != null) {
            arrayList.add(Integer.toString(2));
        }
        if (!this.zzg.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (this.zzf != null) {
            arrayList.add(Integer.toString(7));
        }
        return arrayList;
    }
}

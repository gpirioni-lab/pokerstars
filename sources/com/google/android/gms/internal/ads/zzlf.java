package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class zzlf {
    private final zzoh zza;
    private final List zzb = new ArrayList();
    private final IdentityHashMap zzc = new IdentityHashMap();
    private final Map zzd = new HashMap();
    private final zzle zze;
    private final HashMap zzf;
    private final Set zzg;
    /* access modifiers changed from: private */
    public final zzlx zzh;
    /* access modifiers changed from: private */
    public final zzej zzi;
    private boolean zzj;
    @Nullable
    private zzhk zzk;
    private zzvm zzl = new zzvm(0);

    public zzlf(zzle zzle, zzlx zzlx, zzej zzej, zzoh zzoh) {
        this.zza = zzoh;
        this.zze = zzle;
        this.zzh = zzlx;
        this.zzi = zzej;
        this.zzf = new HashMap();
        this.zzg = new HashSet();
    }

    private final void zzr(int i10, int i11) {
        while (i10 < this.zzb.size()) {
            ((zzld) this.zzb.get(i10)).zzd += i11;
            i10++;
        }
    }

    private final void zzs(zzld zzld) {
        zzlc zzlc = (zzlc) this.zzf.get(zzld);
        if (zzlc != null) {
            zzlc.zza.zzi(zzlc.zzb);
        }
    }

    private final void zzt() {
        Iterator it = this.zzg.iterator();
        while (it.hasNext()) {
            zzld zzld = (zzld) it.next();
            if (zzld.zzc.isEmpty()) {
                zzs(zzld);
                it.remove();
            }
        }
    }

    private final void zzu(zzld zzld) {
        if (zzld.zze && zzld.zzc.isEmpty()) {
            zzlc zzlc = (zzlc) this.zzf.remove(zzld);
            zzlc.getClass();
            zzlc.zza.zzp(zzlc.zzb);
            zzlc.zza.zzs(zzlc.zzc);
            zzlc.zza.zzr(zzlc.zzc);
            this.zzg.remove(zzld);
        }
    }

    private final void zzv(zzld zzld) {
        zztn zztn = zzld.zza;
        zzkv zzkv = new zzkv(this);
        zzlb zzlb = new zzlb(this, zzld);
        this.zzf.put(zzld, new zzlc(zztn, zzkv, zzlb));
        zztn.zzh(new Handler(zzfk.zzv(), (Handler.Callback) null), zzlb);
        zztn.zzg(new Handler(zzfk.zzv(), (Handler.Callback) null), zzlb);
        zztn.zzm(zzkv, this.zzk, this.zza);
    }

    private final void zzw(int i10, int i11) {
        while (true) {
            i11--;
            if (i11 >= i10) {
                zzld zzld = (zzld) this.zzb.remove(i11);
                this.zzd.remove(zzld.zzb);
                zzr(i11, -zzld.zza.zzC().zzc());
                zzld.zze = true;
                if (this.zzj) {
                    zzu(zzld);
                }
            } else {
                return;
            }
        }
    }

    public final int zza() {
        return this.zzb.size();
    }

    public final zzcw zzb() {
        if (this.zzb.isEmpty()) {
            return zzcw.zza;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.zzb.size(); i11++) {
            zzld zzld = (zzld) this.zzb.get(i11);
            zzld.zzd = i10;
            i10 += zzld.zza.zzC().zzc();
        }
        return new zzll(this.zzb, this.zzl);
    }

    public final zzcw zzc(int i10, int i11, List list) {
        boolean z10;
        boolean z11 = true;
        if (i10 < 0 || i10 > i11 || i11 > zza()) {
            z10 = false;
        } else {
            z10 = true;
        }
        zzdy.zzd(z10);
        if (list.size() != i11 - i10) {
            z11 = false;
        }
        zzdy.zzd(z11);
        for (int i12 = i10; i12 < i11; i12++) {
            ((zzld) this.zzb.get(i12)).zza.zzt((zzbp) list.get(i12 - i10));
        }
        return zzb();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzf(zztu zztu, zzcw zzcw) {
        this.zze.zzh();
    }

    public final void zzg(@Nullable zzhk zzhk) {
        zzdy.zzf(!this.zzj);
        this.zzk = zzhk;
        for (int i10 = 0; i10 < this.zzb.size(); i10++) {
            zzld zzld = (zzld) this.zzb.get(i10);
            zzv(zzld);
            this.zzg.add(zzld);
        }
        this.zzj = true;
    }

    public final void zzh() {
        for (zzlc zzlc : this.zzf.values()) {
            try {
                zzlc.zza.zzp(zzlc.zzb);
            } catch (RuntimeException e10) {
                zzes.zzd("MediaSourceList", "Failed to release child source.", e10);
            }
            zzlc.zza.zzs(zzlc.zzc);
            zzlc.zza.zzr(zzlc.zzc);
        }
        this.zzf.clear();
        this.zzg.clear();
        this.zzj = false;
    }

    public final void zzi(zztq zztq) {
        zzld zzld = (zzld) this.zzc.remove(zztq);
        zzld.getClass();
        zzld.zza.zzG(zztq);
        zzld.zzc.remove(((zztk) zztq).zza);
        if (!this.zzc.isEmpty()) {
            zzt();
        }
        zzu(zzld);
    }

    public final boolean zzj() {
        return this.zzj;
    }

    public final zzcw zzk(int i10, List list, zzvm zzvm) {
        if (!list.isEmpty()) {
            this.zzl = zzvm;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                zzld zzld = (zzld) list.get(i11 - i10);
                if (i11 > 0) {
                    zzld zzld2 = (zzld) this.zzb.get(i11 - 1);
                    zzld.zzc(zzld2.zzd + zzld2.zza.zzC().zzc());
                } else {
                    zzld.zzc(0);
                }
                zzr(i11, zzld.zza.zzC().zzc());
                this.zzb.add(i11, zzld);
                this.zzd.put(zzld.zzb, zzld);
                if (this.zzj) {
                    zzv(zzld);
                    if (this.zzc.isEmpty()) {
                        this.zzg.add(zzld);
                    } else {
                        zzs(zzld);
                    }
                }
            }
        }
        return zzb();
    }

    public final zzcw zzl(int i10, int i11, int i12, zzvm zzvm) {
        boolean z10;
        if (zza() >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzd(z10);
        this.zzl = null;
        return zzb();
    }

    public final zzcw zzm(int i10, int i11, zzvm zzvm) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11 && i11 <= zza()) {
            z10 = true;
        }
        zzdy.zzd(z10);
        this.zzl = zzvm;
        zzw(i10, i11);
        return zzb();
    }

    public final zzcw zzn(List list, zzvm zzvm) {
        zzw(0, this.zzb.size());
        return zzk(this.zzb.size(), list, zzvm);
    }

    public final zzcw zzo(zzvm zzvm) {
        int zza2 = zza();
        if (zzvm.zzc() != zza2) {
            zzvm = zzvm.zzf().zzg(0, zza2);
        }
        this.zzl = zzvm;
        return zzb();
    }

    public final zztq zzp(zzts zzts, zzxu zzxu, long j10) {
        Object obj = zzts.zza;
        int i10 = zzll.zzc;
        Object obj2 = ((Pair) obj).first;
        zzts zzc2 = zzts.zzc(((Pair) obj).second);
        zzld zzld = (zzld) this.zzd.get(obj2);
        zzld.getClass();
        this.zzg.add(zzld);
        zzlc zzlc = (zzlc) this.zzf.get(zzld);
        if (zzlc != null) {
            zzlc.zza.zzk(zzlc.zzb);
        }
        zzld.zzc.add(zzc2);
        zztk zzH = zzld.zza.zzI(zzc2, zzxu, j10);
        this.zzc.put(zzH, zzld);
        zzt();
        return zzH;
    }

    public final zzvm zzq() {
        return this.zzl;
    }
}

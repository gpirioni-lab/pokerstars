package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

final class zznx {
    private final zzct zza;
    /* access modifiers changed from: private */
    public zzfud zzb = zzfud.zzl();
    private zzfug zzc = zzfug.zzd();
    @Nullable
    private zzts zzd;
    private zzts zze;
    private zzts zzf;

    public zznx(zzct zzct) {
        this.zza = zzct;
    }

    @Nullable
    private static zzts zzj(zzcp zzcp, zzfud zzfud, @Nullable zzts zzts, zzct zzct) {
        Object obj;
        int i10;
        zzcw zzn = zzcp.zzn();
        int zze2 = zzcp.zze();
        if (zzn.zzo()) {
            obj = null;
        } else {
            obj = zzn.zzf(zze2);
        }
        if (zzcp.zzx() || zzn.zzo()) {
            i10 = -1;
        } else {
            i10 = zzn.zzd(zze2, zzct, false).zzc(zzfk.zzp(zzcp.zzk()));
        }
        for (int i11 = 0; i11 < zzfud.size(); i11++) {
            zzts zzts2 = (zzts) zzfud.get(i11);
            if (zzm(zzts2, obj, zzcp.zzx(), zzcp.zzb(), zzcp.zzc(), i10)) {
                return zzts2;
            }
        }
        if (zzfud.isEmpty() && zzts != null) {
            if (zzm(zzts, obj, zzcp.zzx(), zzcp.zzb(), zzcp.zzc(), i10)) {
                return zzts;
            }
        }
        return null;
    }

    private final void zzk(zzfuf zzfuf, @Nullable zzts zzts, zzcw zzcw) {
        if (zzts != null) {
            if (zzcw.zza(zzts.zza) != -1) {
                zzfuf.zza(zzts, zzcw);
                return;
            }
            zzcw zzcw2 = (zzcw) this.zzc.get(zzts);
            if (zzcw2 != null) {
                zzfuf.zza(zzts, zzcw2);
            }
        }
    }

    private final void zzl(zzcw zzcw) {
        zzfuf zzfuf = new zzfuf();
        if (this.zzb.isEmpty()) {
            zzk(zzfuf, this.zze, zzcw);
            if (!zzfrd.zza(this.zzf, this.zze)) {
                zzk(zzfuf, this.zzf, zzcw);
            }
            if (!zzfrd.zza(this.zzd, this.zze) && !zzfrd.zza(this.zzd, this.zzf)) {
                zzk(zzfuf, this.zzd, zzcw);
            }
        } else {
            for (int i10 = 0; i10 < this.zzb.size(); i10++) {
                zzk(zzfuf, (zzts) this.zzb.get(i10), zzcw);
            }
            if (!this.zzb.contains(this.zzd)) {
                zzk(zzfuf, this.zzd, zzcw);
            }
        }
        this.zzc = zzfuf.zzc();
    }

    private static boolean zzm(zzts zzts, @Nullable Object obj, boolean z10, int i10, int i11, int i12) {
        if (!zzts.zza.equals(obj)) {
            return false;
        }
        if (z10) {
            if (!(zzts.zzb == i10 && zzts.zzc == i11)) {
                return false;
            }
        } else if (!(zzts.zzb == -1 && zzts.zze == i12)) {
            return false;
        }
        return true;
    }

    @Nullable
    public final zzcw zza(zzts zzts) {
        return (zzcw) this.zzc.get(zzts);
    }

    @Nullable
    public final zzts zzb() {
        return this.zzd;
    }

    @Nullable
    public final zzts zzc() {
        Object obj;
        Object next;
        if (this.zzb.isEmpty()) {
            return null;
        }
        zzfud zzfud = this.zzb;
        if (!(zzfud instanceof List)) {
            Iterator it = zzfud.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            obj = next;
        } else if (!zzfud.isEmpty()) {
            obj = zzfud.get(zzfud.size() - 1);
        } else {
            throw new NoSuchElementException();
        }
        return (zzts) obj;
    }

    @Nullable
    public final zzts zzd() {
        return this.zze;
    }

    @Nullable
    public final zzts zze() {
        return this.zzf;
    }

    public final void zzg(zzcp zzcp) {
        this.zzd = zzj(zzcp, this.zzb, this.zze, this.zza);
    }

    public final void zzh(List list, @Nullable zzts zzts, zzcp zzcp) {
        this.zzb = zzfud.zzj(list);
        if (!list.isEmpty()) {
            this.zze = (zzts) list.get(0);
            zzts.getClass();
            this.zzf = zzts;
        }
        if (this.zzd == null) {
            this.zzd = zzj(zzcp, this.zzb, this.zze, this.zza);
        }
        zzl(zzcp.zzn());
    }

    public final void zzi(zzcp zzcp) {
        this.zzd = zzj(zzcp, this.zzb, this.zze, this.zza);
        zzl(zzcp.zzn());
    }
}

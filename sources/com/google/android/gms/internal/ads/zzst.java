package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;

public abstract class zzst implements zztu {
    private final ArrayList zza = new ArrayList(1);
    private final HashSet zzb = new HashSet(1);
    private final zzub zzc = new zzub();
    private final zzqt zzd = new zzqt();
    @Nullable
    private Looper zze;
    @Nullable
    private zzcw zzf;
    @Nullable
    private zzoh zzg;

    public /* synthetic */ zzcw zzM() {
        return null;
    }

    /* access modifiers changed from: protected */
    public final zzoh zzb() {
        zzoh zzoh = this.zzg;
        zzdy.zzb(zzoh);
        return zzoh;
    }

    /* access modifiers changed from: protected */
    public final zzqt zzc(@Nullable zzts zzts) {
        return this.zzd.zza(0, zzts);
    }

    /* access modifiers changed from: protected */
    public final zzqt zzd(int i10, @Nullable zzts zzts) {
        return this.zzd.zza(0, zzts);
    }

    /* access modifiers changed from: protected */
    public final zzub zze(@Nullable zzts zzts) {
        return this.zzc.zza(0, zzts);
    }

    /* access modifiers changed from: protected */
    public final zzub zzf(int i10, @Nullable zzts zzts) {
        return this.zzc.zza(0, zzts);
    }

    public final void zzg(Handler handler, zzqu zzqu) {
        this.zzd.zzb(handler, zzqu);
    }

    public final void zzh(Handler handler, zzuc zzuc) {
        this.zzc.zzb(handler, zzuc);
    }

    public final void zzi(zztt zztt) {
        boolean z10 = !this.zzb.isEmpty();
        this.zzb.remove(zztt);
        if (z10 && this.zzb.isEmpty()) {
            zzj();
        }
    }

    /* access modifiers changed from: protected */
    public void zzj() {
    }

    public final void zzk(zztt zztt) {
        this.zze.getClass();
        boolean isEmpty = this.zzb.isEmpty();
        this.zzb.add(zztt);
        if (isEmpty) {
            zzl();
        }
    }

    /* access modifiers changed from: protected */
    public void zzl() {
    }

    public final void zzm(zztt zztt, @Nullable zzhk zzhk, zzoh zzoh) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.zze;
        boolean z10 = true;
        if (!(looper == null || looper == myLooper)) {
            z10 = false;
        }
        zzdy.zzd(z10);
        this.zzg = zzoh;
        zzcw zzcw = this.zzf;
        this.zza.add(zztt);
        if (this.zze == null) {
            this.zze = myLooper;
            this.zzb.add(zztt);
            zzn(zzhk);
        } else if (zzcw != null) {
            zzk(zztt);
            zztt.zza(this, zzcw);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void zzn(@Nullable zzhk zzhk);

    /* access modifiers changed from: protected */
    public final void zzo(zzcw zzcw) {
        this.zzf = zzcw;
        ArrayList arrayList = this.zza;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((zztt) arrayList.get(i10)).zza(this, zzcw);
        }
    }

    public final void zzp(zztt zztt) {
        this.zza.remove(zztt);
        if (this.zza.isEmpty()) {
            this.zze = null;
            this.zzf = null;
            this.zzg = null;
            this.zzb.clear();
            zzq();
            return;
        }
        zzi(zztt);
    }

    /* access modifiers changed from: protected */
    public abstract void zzq();

    public final void zzr(zzqu zzqu) {
        this.zzd.zzc(zzqu);
    }

    public final void zzs(zzuc zzuc) {
        this.zzc.zzh(zzuc);
    }

    public /* synthetic */ void zzt(zzbp zzbp) {
        throw null;
    }

    /* access modifiers changed from: protected */
    public final boolean zzu() {
        return !this.zzb.isEmpty();
    }

    public /* synthetic */ boolean zzv() {
        return true;
    }
}

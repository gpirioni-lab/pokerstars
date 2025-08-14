package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

public abstract class zzatm implements Callable {
    protected final String zza = getClass().getSimpleName();
    protected final zzary zzb;
    protected final String zzc;
    protected final String zzd;
    protected final zzanv zze;
    protected Method zzf;
    protected final int zzg;
    protected final int zzh;

    public zzatm(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11) {
        this.zzb = zzary;
        this.zzc = str;
        this.zzd = str2;
        this.zze = zzanv;
        this.zzg = i10;
        this.zzh = i11;
    }

    public /* bridge */ /* synthetic */ Object call() throws Exception {
        zzl();
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract void zza() throws IllegalAccessException, InvocationTargetException;

    public Void zzl() throws Exception {
        int i10;
        try {
            long nanoTime = System.nanoTime();
            Method zzj = this.zzb.zzj(this.zzc, this.zzd);
            this.zzf = zzj;
            if (zzj == null) {
                return null;
            }
            zza();
            zzaqs zzd2 = this.zzb.zzd();
            if (!(zzd2 == null || (i10 = this.zzg) == Integer.MIN_VALUE)) {
                zzd2.zzc(this.zzh, i10, (System.nanoTime() - nanoTime) / 1000, (String) null, (Exception) null);
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }
}

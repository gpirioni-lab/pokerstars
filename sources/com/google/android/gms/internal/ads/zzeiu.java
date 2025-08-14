package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.internal.client.zze;

public class zzeiu extends zzbok {
    private final zzcwg zza;
    private final zzddu zzb;
    private final zzcxa zzc;
    private final zzcxp zzd;
    private final zzcxu zze;
    private final zzdbc zzf;
    private final zzcyo zzg;
    private final zzdem zzh;
    private final zzday zzi;
    private final zzcwv zzj;

    public zzeiu(zzcwg zzcwg, zzddu zzddu, zzcxa zzcxa, zzcxp zzcxp, zzcxu zzcxu, zzdbc zzdbc, zzcyo zzcyo, zzdem zzdem, zzday zzday, zzcwv zzcwv) {
        this.zza = zzcwg;
        this.zzb = zzddu;
        this.zzc = zzcxa;
        this.zzd = zzcxp;
        this.zze = zzcxu;
        this.zzf = zzdbc;
        this.zzg = zzcyo;
        this.zzh = zzdem;
        this.zzi = zzday;
        this.zzj = zzcwv;
    }

    public final void zze() {
        this.zza.onAdClicked();
        this.zzb.zzbK();
    }

    public final void zzf() {
        this.zzg.zzby(4);
    }

    public final void zzg(int i10) {
    }

    public final void zzh(zze zze2) {
    }

    public final void zzi(int i10, String str) {
    }

    @Deprecated
    public final void zzj(int i10) throws RemoteException {
        zzk(new zze(i10, "", AdError.UNDEFINED_DOMAIN, (zze) null, (IBinder) null));
    }

    public final void zzk(zze zze2) {
        this.zzj.zza(zzfdb.zzc(8, zze2));
    }

    public final void zzl(String str) {
        zzk(new zze(0, str, AdError.UNDEFINED_DOMAIN, (zze) null, (IBinder) null));
    }

    public void zzm() {
        this.zzc.zza();
        this.zzi.zzb();
    }

    public final void zzn() {
        this.zzd.zzb();
    }

    public final void zzo() {
        this.zze.zzr();
    }

    public final void zzp() {
        this.zzg.zzbv();
        this.zzi.zza();
    }

    public final void zzq(String str, String str2) {
        this.zzf.zzb(str, str2);
    }

    public final void zzr(zzbfq zzbfq, String str) {
    }

    public void zzs(zzbvp zzbvp) {
    }

    public void zzt(zzbvt zzbvt) throws RemoteException {
    }

    public void zzu() throws RemoteException {
    }

    public void zzv() {
        this.zzh.zza();
    }

    public final void zzw() {
        this.zzh.zzb();
    }

    public final void zzx() throws RemoteException {
        this.zzh.zzc();
    }

    public void zzy() {
        this.zzh.zzd();
    }
}

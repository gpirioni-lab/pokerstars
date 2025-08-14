package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzcs;
import com.google.android.gms.ads.internal.client.zzcw;
import com.google.android.gms.ads.internal.client.zzdg;
import com.google.android.gms.ads.internal.client.zzdn;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;
import java.util.List;

public final class zzdml extends zzbgs {
    @Nullable
    private final String zza;
    private final zzdhx zzb;
    private final zzdic zzc;
    private final zzdrh zzd;

    public zzdml(@Nullable String str, zzdhx zzdhx, zzdic zzdic, zzdrh zzdrh) {
        this.zza = str;
        this.zzb = zzdhx;
        this.zzc = zzdic;
        this.zzd = zzdrh;
    }

    public final void zzA() {
        this.zzb.zzF();
    }

    public final void zzB(Bundle bundle) throws RemoteException {
        this.zzb.zzJ(bundle);
    }

    public final void zzC() {
        this.zzb.zzL();
    }

    public final void zzD(zzcs zzcs) throws RemoteException {
        this.zzb.zzM(zzcs);
    }

    public final void zzE(zzdg zzdg) throws RemoteException {
        try {
            if (!zzdg.zzf()) {
                this.zzd.zze();
            }
        } catch (RemoteException e10) {
            zzcaa.zzf("Error in making CSI ping for reporting paid event callback", e10);
        }
        this.zzb.zzN(zzdg);
    }

    public final void zzF(zzbgq zzbgq) throws RemoteException {
        this.zzb.zzO(zzbgq);
    }

    public final boolean zzG() {
        return this.zzb.zzT();
    }

    public final boolean zzH() throws RemoteException {
        if (this.zzc.zzH().isEmpty() || this.zzc.zzk() == null) {
            return false;
        }
        return true;
    }

    public final boolean zzI(Bundle bundle) throws RemoteException {
        return this.zzb.zzW(bundle);
    }

    public final double zze() throws RemoteException {
        return this.zzc.zza();
    }

    public final Bundle zzf() throws RemoteException {
        return this.zzc.zzd();
    }

    @Nullable
    public final zzdn zzg() throws RemoteException {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzgF)).booleanValue()) {
            return null;
        }
        return this.zzb.zzl();
    }

    public final zzdq zzh() throws RemoteException {
        return this.zzc.zzj();
    }

    public final zzbeo zzi() throws RemoteException {
        return this.zzc.zzl();
    }

    public final zzbet zzj() throws RemoteException {
        return this.zzb.zzc().zza();
    }

    public final zzbew zzk() throws RemoteException {
        return this.zzc.zzn();
    }

    public final IObjectWrapper zzl() throws RemoteException {
        return this.zzc.zzv();
    }

    public final IObjectWrapper zzm() throws RemoteException {
        return ObjectWrapper.wrap(this.zzb);
    }

    public final String zzn() throws RemoteException {
        return this.zzc.zzx();
    }

    public final String zzo() throws RemoteException {
        return this.zzc.zzy();
    }

    public final String zzp() throws RemoteException {
        return this.zzc.zzz();
    }

    public final String zzq() throws RemoteException {
        return this.zzc.zzB();
    }

    public final String zzr() throws RemoteException {
        return this.zza;
    }

    public final String zzs() throws RemoteException {
        return this.zzc.zzD();
    }

    public final String zzt() throws RemoteException {
        return this.zzc.zzE();
    }

    public final List zzu() throws RemoteException {
        return this.zzc.zzG();
    }

    public final List zzv() throws RemoteException {
        if (zzH()) {
            return this.zzc.zzH();
        }
        return Collections.emptyList();
    }

    public final void zzw() throws RemoteException {
        this.zzb.zzt();
    }

    public final void zzx() throws RemoteException {
        this.zzb.zzb();
    }

    public final void zzy(@Nullable zzcw zzcw) throws RemoteException {
        this.zzb.zzA(zzcw);
    }

    public final void zzz(Bundle bundle) throws RemoteException {
        this.zzb.zzE(bundle);
    }
}

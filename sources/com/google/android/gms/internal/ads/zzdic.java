package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.collection.g;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.client.zzel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

public final class zzdic {
    private int zza;
    private zzdq zzb;
    private zzbeo zzc;
    private View zzd;
    private List zze;
    private List zzf = Collections.emptyList();
    private zzel zzg;
    private Bundle zzh;
    private zzcfi zzi;
    private zzcfi zzj;
    @Nullable
    private zzcfi zzk;
    @Nullable
    private zzfip zzl;
    @Nullable
    private ListenableFuture zzm;
    @Nullable
    private zzcas zzn;
    private View zzo;
    private View zzp;
    private IObjectWrapper zzq;
    private double zzr;
    private zzbew zzs;
    private zzbew zzt;
    private String zzu;
    private final g zzv = new g();
    private final g zzw = new g();
    private float zzx;
    @Nullable
    private String zzy;

    @Nullable
    public static zzdic zzag(zzboq zzboq) {
        try {
            zzdib zzak = zzak(zzboq.zzg(), (zzbou) null);
            zzbeo zzh2 = zzboq.zzh();
            String zzo2 = zzboq.zzo();
            List zzr2 = zzboq.zzr();
            String zzm2 = zzboq.zzm();
            Bundle zzf2 = zzboq.zzf();
            String zzn2 = zzboq.zzn();
            IObjectWrapper zzl2 = zzboq.zzl();
            String zzq2 = zzboq.zzq();
            String zzp2 = zzboq.zzp();
            double zze2 = zzboq.zze();
            zzbew zzi2 = zzboq.zzi();
            zzdic zzdic = new zzdic();
            zzdic.zza = 2;
            zzdic.zzb = zzak;
            zzdic.zzc = zzh2;
            zzdic.zzd = (View) zzam(zzboq.zzj());
            zzdic.zzZ("headline", zzo2);
            zzdic.zze = zzr2;
            zzdic.zzZ("body", zzm2);
            zzdic.zzh = zzf2;
            zzdic.zzZ("call_to_action", zzn2);
            zzdic.zzo = (View) zzam(zzboq.zzk());
            zzdic.zzq = zzl2;
            zzdic.zzZ("store", zzq2);
            zzdic.zzZ("price", zzp2);
            zzdic.zzr = zze2;
            zzdic.zzs = zzi2;
            return zzdic;
        } catch (RemoteException e10) {
            zzcaa.zzk("Failed to get native ad from app install ad mapper", e10);
            return null;
        }
    }

    @Nullable
    public static zzdic zzah(zzbor zzbor) {
        try {
            zzdib zzak = zzak(zzbor.zzf(), (zzbou) null);
            zzbeo zzg2 = zzbor.zzg();
            String zzo2 = zzbor.zzo();
            List zzp2 = zzbor.zzp();
            String zzm2 = zzbor.zzm();
            Bundle zze2 = zzbor.zze();
            String zzn2 = zzbor.zzn();
            IObjectWrapper zzk2 = zzbor.zzk();
            String zzl2 = zzbor.zzl();
            zzbew zzh2 = zzbor.zzh();
            zzdic zzdic = new zzdic();
            zzdic.zza = 1;
            zzdic.zzb = zzak;
            zzdic.zzc = zzg2;
            zzdic.zzd = (View) zzam(zzbor.zzi());
            zzdic.zzZ("headline", zzo2);
            zzdic.zze = zzp2;
            zzdic.zzZ("body", zzm2);
            zzdic.zzh = zze2;
            zzdic.zzZ("call_to_action", zzn2);
            zzdic.zzo = (View) zzam(zzbor.zzj());
            zzdic.zzq = zzk2;
            zzdic.zzZ("advertiser", zzl2);
            zzdic.zzt = zzh2;
            return zzdic;
        } catch (RemoteException e10) {
            zzcaa.zzk("Failed to get native ad from content ad mapper", e10);
            return null;
        }
    }

    @Nullable
    public static zzdic zzai(zzboq zzboq) {
        try {
            return zzal(zzak(zzboq.zzg(), (zzbou) null), zzboq.zzh(), (View) zzam(zzboq.zzj()), zzboq.zzo(), zzboq.zzr(), zzboq.zzm(), zzboq.zzf(), zzboq.zzn(), (View) zzam(zzboq.zzk()), zzboq.zzl(), zzboq.zzq(), zzboq.zzp(), zzboq.zze(), zzboq.zzi(), (String) null, 0.0f);
        } catch (RemoteException e10) {
            zzcaa.zzk("Failed to get native ad assets from app install ad mapper", e10);
            return null;
        }
    }

    @Nullable
    public static zzdic zzaj(zzbor zzbor) {
        try {
            return zzal(zzak(zzbor.zzf(), (zzbou) null), zzbor.zzg(), (View) zzam(zzbor.zzi()), zzbor.zzo(), zzbor.zzp(), zzbor.zzm(), zzbor.zze(), zzbor.zzn(), (View) zzam(zzbor.zzj()), zzbor.zzk(), (String) null, (String) null, -1.0d, zzbor.zzh(), zzbor.zzl(), 0.0f);
        } catch (RemoteException e10) {
            zzcaa.zzk("Failed to get native ad assets from content ad mapper", e10);
            return null;
        }
    }

    @Nullable
    private static zzdib zzak(zzdq zzdq, @Nullable zzbou zzbou) {
        if (zzdq == null) {
            return null;
        }
        return new zzdib(zzdq, zzbou);
    }

    private static zzdic zzal(zzdq zzdq, zzbeo zzbeo, View view, String str, List list, String str2, Bundle bundle, String str3, View view2, IObjectWrapper iObjectWrapper, String str4, String str5, double d10, zzbew zzbew, String str6, float f10) {
        zzdic zzdic = new zzdic();
        zzdic.zza = 6;
        zzdic.zzb = zzdq;
        zzdic.zzc = zzbeo;
        zzdic.zzd = view;
        String str7 = str;
        zzdic.zzZ("headline", str);
        zzdic.zze = list;
        String str8 = str2;
        zzdic.zzZ("body", str2);
        zzdic.zzh = bundle;
        String str9 = str3;
        zzdic.zzZ("call_to_action", str3);
        zzdic.zzo = view2;
        zzdic.zzq = iObjectWrapper;
        String str10 = str4;
        zzdic.zzZ("store", str4);
        String str11 = str5;
        zzdic.zzZ("price", str5);
        zzdic.zzr = d10;
        zzdic.zzs = zzbew;
        zzdic.zzZ("advertiser", str6);
        zzdic.zzR(f10);
        return zzdic;
    }

    private static Object zzam(@Nullable IObjectWrapper iObjectWrapper) {
        if (iObjectWrapper == null) {
            return null;
        }
        return ObjectWrapper.unwrap(iObjectWrapper);
    }

    @Nullable
    public static zzdic zzt(zzbou zzbou) {
        try {
            return zzal(zzak(zzbou.zzj(), zzbou), zzbou.zzk(), (View) zzam(zzbou.zzm()), zzbou.zzs(), zzbou.zzv(), zzbou.zzq(), zzbou.zzi(), zzbou.zzr(), (View) zzam(zzbou.zzn()), zzbou.zzo(), zzbou.zzu(), zzbou.zzt(), zzbou.zze(), zzbou.zzl(), zzbou.zzp(), zzbou.zzf());
        } catch (RemoteException e10) {
            zzcaa.zzk("Failed to get native ad assets from unified ad mapper", e10);
            return null;
        }
    }

    public final synchronized String zzA() {
        return this.zzu;
    }

    public final synchronized String zzB() {
        return zzF("headline");
    }

    @Nullable
    public final synchronized String zzC() {
        return this.zzy;
    }

    public final synchronized String zzD() {
        return zzF("price");
    }

    public final synchronized String zzE() {
        return zzF("store");
    }

    public final synchronized String zzF(String str) {
        return (String) this.zzw.get(str);
    }

    public final synchronized List zzG() {
        return this.zze;
    }

    public final synchronized List zzH() {
        return this.zzf;
    }

    public final synchronized void zzI() {
        zzcfi zzcfi = this.zzi;
        if (zzcfi != null) {
            zzcfi.destroy();
            this.zzi = null;
        }
        zzcfi zzcfi2 = this.zzj;
        if (zzcfi2 != null) {
            zzcfi2.destroy();
            this.zzj = null;
        }
        zzcfi zzcfi3 = this.zzk;
        if (zzcfi3 != null) {
            zzcfi3.destroy();
            this.zzk = null;
        }
        ListenableFuture listenableFuture = this.zzm;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
            this.zzm = null;
        }
        zzcas zzcas = this.zzn;
        if (zzcas != null) {
            zzcas.cancel(false);
            this.zzn = null;
        }
        this.zzl = null;
        this.zzv.clear();
        this.zzw.clear();
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = null;
        this.zzh = null;
        this.zzo = null;
        this.zzp = null;
        this.zzq = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
    }

    public final synchronized void zzJ(zzbeo zzbeo) {
        this.zzc = zzbeo;
    }

    public final synchronized void zzK(String str) {
        this.zzu = str;
    }

    public final synchronized void zzL(@Nullable zzel zzel) {
        this.zzg = zzel;
    }

    public final synchronized void zzM(zzbew zzbew) {
        this.zzs = zzbew;
    }

    public final synchronized void zzN(String str, zzbei zzbei) {
        if (zzbei == null) {
            this.zzv.remove(str);
        } else {
            this.zzv.put(str, zzbei);
        }
    }

    public final synchronized void zzO(zzcfi zzcfi) {
        this.zzj = zzcfi;
    }

    public final synchronized void zzP(List list) {
        this.zze = list;
    }

    public final synchronized void zzQ(zzbew zzbew) {
        this.zzt = zzbew;
    }

    public final synchronized void zzR(float f10) {
        this.zzx = f10;
    }

    public final synchronized void zzS(List list) {
        this.zzf = list;
    }

    public final synchronized void zzT(zzcfi zzcfi) {
        this.zzk = zzcfi;
    }

    public final synchronized void zzU(ListenableFuture listenableFuture) {
        this.zzm = listenableFuture;
    }

    public final synchronized void zzV(@Nullable String str) {
        this.zzy = str;
    }

    public final synchronized void zzW(zzfip zzfip) {
        this.zzl = zzfip;
    }

    public final synchronized void zzX(zzcas zzcas) {
        this.zzn = zzcas;
    }

    public final synchronized void zzY(double d10) {
        this.zzr = d10;
    }

    public final synchronized void zzZ(String str, String str2) {
        if (str2 == null) {
            this.zzw.remove(str);
        } else {
            this.zzw.put(str, str2);
        }
    }

    public final synchronized double zza() {
        return this.zzr;
    }

    public final synchronized void zzaa(int i10) {
        this.zza = i10;
    }

    public final synchronized void zzab(zzdq zzdq) {
        this.zzb = zzdq;
    }

    public final synchronized void zzac(View view) {
        this.zzo = view;
    }

    public final synchronized void zzad(zzcfi zzcfi) {
        this.zzi = zzcfi;
    }

    public final synchronized void zzae(View view) {
        this.zzp = view;
    }

    public final synchronized boolean zzaf() {
        return this.zzj != null;
    }

    public final synchronized float zzb() {
        return this.zzx;
    }

    public final synchronized int zzc() {
        return this.zza;
    }

    public final synchronized Bundle zzd() {
        if (this.zzh == null) {
            this.zzh = new Bundle();
        }
        return this.zzh;
    }

    public final synchronized View zze() {
        return this.zzd;
    }

    public final synchronized View zzf() {
        return this.zzo;
    }

    public final synchronized View zzg() {
        return this.zzp;
    }

    public final synchronized g zzh() {
        return this.zzv;
    }

    public final synchronized g zzi() {
        return this.zzw;
    }

    public final synchronized zzdq zzj() {
        return this.zzb;
    }

    @Nullable
    public final synchronized zzel zzk() {
        return this.zzg;
    }

    public final synchronized zzbeo zzl() {
        return this.zzc;
    }

    @Nullable
    public final zzbew zzm() {
        List list = this.zze;
        if (list != null && !list.isEmpty()) {
            Object obj = this.zze.get(0);
            if (obj instanceof IBinder) {
                return zzbev.zzg((IBinder) obj);
            }
        }
        return null;
    }

    public final synchronized zzbew zzn() {
        return this.zzs;
    }

    public final synchronized zzbew zzo() {
        return this.zzt;
    }

    @Nullable
    public final synchronized zzcas zzp() {
        return this.zzn;
    }

    public final synchronized zzcfi zzq() {
        return this.zzj;
    }

    @Nullable
    public final synchronized zzcfi zzr() {
        return this.zzk;
    }

    public final synchronized zzcfi zzs() {
        return this.zzi;
    }

    @Nullable
    public final synchronized zzfip zzu() {
        return this.zzl;
    }

    public final synchronized IObjectWrapper zzv() {
        return this.zzq;
    }

    @Nullable
    public final synchronized ListenableFuture zzw() {
        return this.zzm;
    }

    public final synchronized String zzx() {
        return zzF("advertiser");
    }

    public final synchronized String zzy() {
        return zzF("body");
    }

    public final synchronized String zzz() {
        return zzF("call_to_action");
    }
}

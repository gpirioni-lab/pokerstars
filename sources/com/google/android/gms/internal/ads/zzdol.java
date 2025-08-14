package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzb;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.Executor;

public final class zzdol {
    private final zzcwg zza;
    private final zzddu zzb;
    /* access modifiers changed from: private */
    public final zzcxp zzc;
    private final zzcyc zzd;
    private final zzcyo zze;
    private final zzdbc zzf;
    private final Executor zzg;
    private final zzddq zzh;
    private final zzcoy zzi;
    private final zzb zzj;
    private final zzbxb zzk;
    private final zzaqx zzl;
    /* access modifiers changed from: private */
    public final zzdat zzm;
    private final zzech zzn;
    private final zzfik zzo;
    private final zzdrh zzp;
    private final zzfgo zzq;
    private final zzcob zzr;
    private final zzdor zzs;

    public zzdol(zzcwg zzcwg, zzcxp zzcxp, zzcyc zzcyc, zzcyo zzcyo, zzdbc zzdbc, Executor executor, zzddq zzddq, zzcoy zzcoy, zzb zzb2, @Nullable zzbxb zzbxb, zzaqx zzaqx, zzdat zzdat, zzech zzech, zzfik zzfik, zzdrh zzdrh, zzfgo zzfgo, zzddu zzddu, zzcob zzcob, zzdor zzdor) {
        this.zza = zzcwg;
        this.zzc = zzcxp;
        this.zzd = zzcyc;
        this.zze = zzcyo;
        this.zzf = zzdbc;
        this.zzg = executor;
        this.zzh = zzddq;
        this.zzi = zzcoy;
        this.zzj = zzb2;
        this.zzk = zzbxb;
        this.zzl = zzaqx;
        this.zzm = zzdat;
        this.zzn = zzech;
        this.zzo = zzfik;
        this.zzp = zzdrh;
        this.zzq = zzfgo;
        this.zzb = zzddu;
        this.zzr = zzcob;
        this.zzs = zzdor;
    }

    public static final ListenableFuture zzj(zzcfi zzcfi, String str, String str2) {
        zzcas zzcas = new zzcas();
        zzcfi.zzN().zzA(new zzdoj(zzcas));
        zzcfi.zzab(str, str2, (String) null);
        return zzcas;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc() {
        this.zza.onAdClicked();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzd(String str, String str2) {
        this.zzf.zzb(str, str2);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zze() {
        this.zzc.zzb();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzf(View view) {
        this.zzj.zza();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzg(zzcfi zzcfi, zzcfi zzcfi2, Map map) {
        this.zzi.zzh(zzcfi);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ boolean zzh(View view, MotionEvent motionEvent) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjo)).booleanValue() && motionEvent != null && motionEvent.getAction() == 0) {
            this.zzs.zzb(motionEvent);
        }
        this.zzj.zza();
        if (view == null) {
            return false;
        }
        view.performClick();
        return false;
    }

    public final void zzi(zzcfi zzcfi, boolean z10, zzbit zzbit) {
        zzcfi zzcfi2 = zzcfi;
        zzcgv zzN = zzcfi.zzN();
        zzdoc zzdoc = r4;
        zzdoc zzdoc2 = new zzdoc(this);
        zzcyc zzcyc = this.zzd;
        zzcyo zzcyo = this.zze;
        zzdod zzdod = r7;
        zzdod zzdod2 = new zzdod(this);
        zzdoe zzdoe = r10;
        zzdoe zzdoe2 = new zzdoe(this);
        zzb zzb2 = this.zzj;
        zzdok zzdok = r12;
        zzdok zzdok2 = new zzdok(this);
        zzN.zzM(zzdoc, zzcyc, zzcyo, zzdod, zzdoe, z10, zzbit, zzb2, zzdok, this.zzk, this.zzn, this.zzo, this.zzp, this.zzq, (zzbjk) null, this.zzb, (zzbjj) null, (zzbjd) null, this.zzr);
        zzcfi zzcfi3 = zzcfi;
        zzcfi3.setOnTouchListener(new zzdof(this));
        zzcfi3.setOnClickListener(new zzdog(this));
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzcr)).booleanValue()) {
            this.zzl.zzc().zzo((View) zzcfi3);
        }
        this.zzh.zzo(zzcfi3, this.zzg);
        this.zzh.zzo(new zzdoh(zzcfi3), this.zzg);
        this.zzh.zza((View) zzcfi3);
        zzcfi3.zzad("/trackActiveViewUnit", new zzdoi(this, zzcfi3));
        this.zzi.zzi(zzcfi3);
    }
}

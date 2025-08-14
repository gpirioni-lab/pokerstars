package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;

public final class zzcpw extends zzcse {
    @Nullable
    private final zzcfi zzc;
    private final int zzd;
    private final Context zze;
    private final zzcpl zzf;
    private final zzdfy zzg;
    private final zzdde zzh;
    private final zzcwv zzi;
    private final boolean zzj;
    private final zzbzn zzk;
    private boolean zzl = false;

    zzcpw(zzcsd zzcsd, Context context, @Nullable zzcfi zzcfi, int i10, zzcpl zzcpl, zzdfy zzdfy, zzdde zzdde, zzcwv zzcwv, zzbzn zzbzn) {
        super(zzcsd);
        this.zzc = zzcfi;
        this.zze = context;
        this.zzd = i10;
        this.zzf = zzcpl;
        this.zzg = zzdfy;
        this.zzh = zzdde;
        this.zzi = zzcwv;
        this.zzj = ((Boolean) zzba.zzc().zzb(zzbbr.zzff)).booleanValue();
        this.zzk = zzbzn;
    }

    public final int zza() {
        return this.zzd;
    }

    public final void zzb() {
        super.zzb();
        zzcfi zzcfi = this.zzc;
        if (zzcfi != null) {
            zzcfi.destroy();
        }
    }

    public final void zzc(zzavs zzavs) {
        zzcfi zzcfi = this.zzc;
        if (zzcfi != null) {
            zzcfi.zzah(zzavs);
        }
    }

    /* JADX WARNING: type inference failed for: r3v13, types: [android.content.Context] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzd(android.app.Activity r3, com.google.android.gms.internal.ads.zzawf r4, boolean r5) throws android.os.RemoteException {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x0004
            android.content.Context r3 = r2.zze
        L_0x0004:
            boolean r4 = r2.zzj
            if (r4 == 0) goto L_0x000d
            com.google.android.gms.internal.ads.zzdde r4 = r2.zzh
            r4.zzb()
        L_0x000d:
            com.google.android.gms.internal.ads.zzbbj r4 = com.google.android.gms.internal.ads.zzbbr.zzaB
            com.google.android.gms.internal.ads.zzbbp r0 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r4 = r0.zzb(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x0061
            com.google.android.gms.ads.internal.zzt.zzp()
            boolean r4 = com.google.android.gms.ads.internal.util.zzs.zzD(r3)
            if (r4 == 0) goto L_0x0061
            java.lang.String r4 = "Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies"
            com.google.android.gms.internal.ads.zzcaa.zzj(r4)
            com.google.android.gms.internal.ads.zzcwv r4 = r2.zzi
            r4.zzb()
            com.google.android.gms.internal.ads.zzbbj r4 = com.google.android.gms.internal.ads.zzbbr.zzaC
            com.google.android.gms.internal.ads.zzbbp r5 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r4 = r5.zzb(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x00d2
            com.google.android.gms.internal.ads.zzfln r4 = new com.google.android.gms.internal.ads.zzfln
            android.content.Context r3 = r3.getApplicationContext()
            com.google.android.gms.ads.internal.util.zzbv r5 = com.google.android.gms.ads.internal.zzt.zzt()
            android.os.Looper r5 = r5.zzb()
            r4.<init>(r3, r5)
            com.google.android.gms.internal.ads.zzfbr r3 = r2.zza
            com.google.android.gms.internal.ads.zzfbq r3 = r3.zzb
            com.google.android.gms.internal.ads.zzfbi r3 = r3.zzb
            java.lang.String r3 = r3.zzb
            r4.zza(r3)
            return
        L_0x0061:
            com.google.android.gms.internal.ads.zzbbj r4 = com.google.android.gms.internal.ads.zzbbr.zzkC
            com.google.android.gms.internal.ads.zzbbp r0 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r4 = r0.zzb(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            r0 = 0
            if (r4 == 0) goto L_0x00a0
            com.google.android.gms.internal.ads.zzcfi r4 = r2.zzc
            if (r4 == 0) goto L_0x00a0
            com.google.android.gms.internal.ads.zzfbe r4 = r4.zzD()
            if (r4 == 0) goto L_0x00a0
            boolean r1 = r4.zzar
            if (r1 == 0) goto L_0x00a0
            int r4 = r4.zzas
            com.google.android.gms.internal.ads.zzbzn r1 = r2.zzk
            int r1 = r1.zzb()
            if (r4 != r1) goto L_0x008d
            goto L_0x00a0
        L_0x008d:
            java.lang.String r3 = "The app open consent form has been shown."
            com.google.android.gms.internal.ads.zzcaa.zzj(r3)
            com.google.android.gms.internal.ads.zzcwv r3 = r2.zzi
            r4 = 12
            java.lang.String r5 = "The consent form has already been shown."
            com.google.android.gms.ads.internal.client.zze r4 = com.google.android.gms.internal.ads.zzfdb.zzd(r4, r5, r0)
            r3.zza(r4)
            return
        L_0x00a0:
            boolean r4 = r2.zzl
            if (r4 == 0) goto L_0x00b4
            java.lang.String r4 = "App open interstitial ad is already visible."
            com.google.android.gms.internal.ads.zzcaa.zzj(r4)
            com.google.android.gms.internal.ads.zzcwv r4 = r2.zzi
            r1 = 10
            com.google.android.gms.ads.internal.client.zze r0 = com.google.android.gms.internal.ads.zzfdb.zzd(r1, r0, r0)
            r4.zza(r0)
        L_0x00b4:
            boolean r4 = r2.zzl
            if (r4 != 0) goto L_0x00d2
            com.google.android.gms.internal.ads.zzdfy r4 = r2.zzg     // Catch:{ zzdfx -> 0x00cc }
            com.google.android.gms.internal.ads.zzcwv r0 = r2.zzi     // Catch:{ zzdfx -> 0x00cc }
            r4.zza(r5, r3, r0)     // Catch:{ zzdfx -> 0x00cc }
            boolean r3 = r2.zzj     // Catch:{ zzdfx -> 0x00cc }
            if (r3 == 0) goto L_0x00c8
            com.google.android.gms.internal.ads.zzdde r3 = r2.zzh     // Catch:{ zzdfx -> 0x00cc }
            r3.zza()     // Catch:{ zzdfx -> 0x00cc }
        L_0x00c8:
            r3 = 1
            r2.zzl = r3
            return
        L_0x00cc:
            r3 = move-exception
            com.google.android.gms.internal.ads.zzcwv r4 = r2.zzi
            r4.zzc(r3)
        L_0x00d2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcpw.zzd(android.app.Activity, com.google.android.gms.internal.ads.zzawf, boolean):void");
    }

    public final void zze(long j10, int i10) {
        this.zzf.zza(j10, i10);
    }
}

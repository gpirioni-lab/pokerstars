package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

public final class zzob implements zzof {
    public static final zzfry zza = zznz.zza;
    private static final Random zzb = new Random();
    /* access modifiers changed from: private */
    public final zzcv zzc;
    /* access modifiers changed from: private */
    public final zzct zzd;
    private final HashMap zze;
    private final zzfry zzf;
    private zzoe zzg;
    private zzcw zzh;
    @Nullable
    private String zzi;
    private long zzj;

    public zzob() {
        throw null;
    }

    /* access modifiers changed from: private */
    public final long zzl() {
        zzoa zzoa = (zzoa) this.zze.get(this.zzi);
        if (zzoa == null || zzoa.zzd == -1) {
            return this.zzj + 1;
        }
        return zzoa.zzd;
    }

    private final zzoa zzm(int i10, @Nullable zzts zzts) {
        int i11;
        long j10 = Long.MAX_VALUE;
        zzoa zzoa = null;
        for (zzoa zzoa2 : this.zze.values()) {
            zzoa2.zzg(i10, zzts);
            if (zzoa2.zzj(i10, zzts)) {
                long zzb2 = zzoa2.zzd;
                if (zzb2 == -1 || zzb2 < j10) {
                    zzoa = zzoa2;
                    j10 = zzb2;
                } else if (i11 == 0) {
                    int i12 = zzfk.zza;
                    if (!(zzoa.zze == null || zzoa2.zze == null)) {
                        zzoa = zzoa2;
                    }
                }
            }
        }
        if (zzoa != null) {
            return zzoa;
        }
        String zzn = zzn();
        zzoa zzoa3 = new zzoa(this, zzn, i10, zzts);
        this.zze.put(zzn, zzoa3);
        return zzoa3;
    }

    /* access modifiers changed from: private */
    public static String zzn() {
        byte[] bArr = new byte[12];
        zzb.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    private final void zzo(zzoa zzoa) {
        if (zzoa.zzd != -1) {
            this.zzj = zzoa.zzd;
        }
        this.zzi = null;
    }

    private final void zzp(zzly zzly) {
        if (zzly.zzb.zzo()) {
            String str = this.zzi;
            if (str != null) {
                zzoa zzoa = (zzoa) this.zze.get(str);
                zzoa.getClass();
                zzo(zzoa);
                return;
            }
            return;
        }
        zzoa zzoa2 = (zzoa) this.zze.get(this.zzi);
        zzoa zzm = zzm(zzly.zzc, zzly.zzd);
        this.zzi = zzm.zzb;
        zzi(zzly);
        zzts zzts = zzly.zzd;
        if (zzts != null && zzts.zzb()) {
            if (zzoa2 == null || zzoa2.zzd != zzly.zzd.zzd || zzoa2.zze == null || zzoa2.zze.zzb != zzly.zzd.zzb || zzoa2.zze.zzc != zzly.zzd.zzc) {
                zzts zzts2 = zzly.zzd;
                String unused = zzm(zzly.zzc, new zzts(zzts2.zza, zzts2.zzd)).zzb;
                String unused2 = zzm.zzb;
            }
        }
    }

    @Nullable
    public final synchronized String zze() {
        return this.zzi;
    }

    public final synchronized String zzf(zzcw zzcw, zzts zzts) {
        return zzm(zzcw.zzn(zzts.zza, this.zzd).zzd, zzts).zzb;
    }

    public final synchronized void zzg(zzly zzly) {
        zzoe zzoe;
        String str = this.zzi;
        if (str != null) {
            zzoa zzoa = (zzoa) this.zze.get(str);
            zzoa.getClass();
            zzo(zzoa);
        }
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zzoa zzoa2 = (zzoa) it.next();
            it.remove();
            if (zzoa2.zzf && (zzoe = this.zzg) != null) {
                zzoe.zzd(zzly, zzoa2.zzb, false);
            }
        }
    }

    public final void zzh(zzoe zzoe) {
        this.zzg = zzoe;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ca, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzi(com.google.android.gms.internal.ads.zzly r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            com.google.android.gms.internal.ads.zzoe r0 = r9.zzg     // Catch:{ all -> 0x00cb }
            r0.getClass()
            com.google.android.gms.internal.ads.zzcw r0 = r10.zzb     // Catch:{ all -> 0x00cb }
            boolean r0 = r0.zzo()     // Catch:{ all -> 0x00cb }
            if (r0 == 0) goto L_0x0010
            monitor-exit(r9)
            return
        L_0x0010:
            com.google.android.gms.internal.ads.zzts r0 = r10.zzd     // Catch:{ all -> 0x00cb }
            if (r0 == 0) goto L_0x0041
            long r0 = r0.zzd     // Catch:{ all -> 0x00cb }
            long r2 = r9.zzl()     // Catch:{ all -> 0x00cb }
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x0020
            monitor-exit(r9)
            return
        L_0x0020:
            java.util.HashMap r0 = r9.zze     // Catch:{ all -> 0x00cb }
            java.lang.String r1 = r9.zzi     // Catch:{ all -> 0x00cb }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x00cb }
            com.google.android.gms.internal.ads.zzoa r0 = (com.google.android.gms.internal.ads.zzoa) r0     // Catch:{ all -> 0x00cb }
            if (r0 == 0) goto L_0x0041
            long r1 = r0.zzd     // Catch:{ all -> 0x00cb }
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x0041
            int r0 = r0.zzc     // Catch:{ all -> 0x00cb }
            int r1 = r10.zzc     // Catch:{ all -> 0x00cb }
            if (r0 != r1) goto L_0x003f
            goto L_0x0041
        L_0x003f:
            monitor-exit(r9)
            return
        L_0x0041:
            int r0 = r10.zzc     // Catch:{ all -> 0x00cb }
            com.google.android.gms.internal.ads.zzts r1 = r10.zzd     // Catch:{ all -> 0x00cb }
            com.google.android.gms.internal.ads.zzoa r0 = r9.zzm(r0, r1)     // Catch:{ all -> 0x00cb }
            java.lang.String r1 = r9.zzi     // Catch:{ all -> 0x00cb }
            if (r1 != 0) goto L_0x0053
            java.lang.String r1 = r0.zzb     // Catch:{ all -> 0x00cb }
            r9.zzi = r1     // Catch:{ all -> 0x00cb }
        L_0x0053:
            com.google.android.gms.internal.ads.zzts r1 = r10.zzd     // Catch:{ all -> 0x00cb }
            r2 = 1
            if (r1 == 0) goto L_0x009d
            boolean r3 = r1.zzb()     // Catch:{ all -> 0x00cb }
            if (r3 == 0) goto L_0x009d
            com.google.android.gms.internal.ads.zzts r3 = new com.google.android.gms.internal.ads.zzts     // Catch:{ all -> 0x00cb }
            java.lang.Object r4 = r1.zza     // Catch:{ all -> 0x00cb }
            long r5 = r1.zzd     // Catch:{ all -> 0x00cb }
            int r1 = r1.zzb     // Catch:{ all -> 0x00cb }
            r3.<init>(r4, r5, r1)     // Catch:{ all -> 0x00cb }
            int r1 = r10.zzc     // Catch:{ all -> 0x00cb }
            com.google.android.gms.internal.ads.zzoa r1 = r9.zzm(r1, r3)     // Catch:{ all -> 0x00cb }
            boolean r3 = r1.zzf     // Catch:{ all -> 0x00cb }
            if (r3 != 0) goto L_0x009d
            r1.zzf = true     // Catch:{ all -> 0x00cb }
            com.google.android.gms.internal.ads.zzcw r3 = r10.zzb     // Catch:{ all -> 0x00cb }
            com.google.android.gms.internal.ads.zzts r4 = r10.zzd     // Catch:{ all -> 0x00cb }
            java.lang.Object r4 = r4.zza     // Catch:{ all -> 0x00cb }
            com.google.android.gms.internal.ads.zzct r5 = r9.zzd     // Catch:{ all -> 0x00cb }
            r3.zzn(r4, r5)     // Catch:{ all -> 0x00cb }
            com.google.android.gms.internal.ads.zzct r3 = r9.zzd     // Catch:{ all -> 0x00cb }
            com.google.android.gms.internal.ads.zzts r4 = r10.zzd     // Catch:{ all -> 0x00cb }
            int r4 = r4.zzb     // Catch:{ all -> 0x00cb }
            r3.zzi(r4)     // Catch:{ all -> 0x00cb }
            r3 = 0
            long r5 = com.google.android.gms.internal.ads.zzfk.zzr(r3)     // Catch:{ all -> 0x00cb }
            long r7 = com.google.android.gms.internal.ads.zzfk.zzr(r3)     // Catch:{ all -> 0x00cb }
            long r5 = r5 + r7
            java.lang.Math.max(r3, r5)     // Catch:{ all -> 0x00cb }
            java.lang.String unused = r1.zzb     // Catch:{ all -> 0x00cb }
        L_0x009d:
            boolean r1 = r0.zzf     // Catch:{ all -> 0x00cb }
            if (r1 != 0) goto L_0x00a9
            r0.zzf = true     // Catch:{ all -> 0x00cb }
            java.lang.String unused = r0.zzb     // Catch:{ all -> 0x00cb }
        L_0x00a9:
            java.lang.String r1 = r0.zzb     // Catch:{ all -> 0x00cb }
            java.lang.String r3 = r9.zzi     // Catch:{ all -> 0x00cb }
            boolean r1 = r1.equals(r3)     // Catch:{ all -> 0x00cb }
            if (r1 == 0) goto L_0x00c9
            boolean r1 = r0.zzg     // Catch:{ all -> 0x00cb }
            if (r1 != 0) goto L_0x00c9
            r0.zzg = true     // Catch:{ all -> 0x00cb }
            com.google.android.gms.internal.ads.zzoe r1 = r9.zzg     // Catch:{ all -> 0x00cb }
            java.lang.String r0 = r0.zzb     // Catch:{ all -> 0x00cb }
            r1.zzc(r10, r0)     // Catch:{ all -> 0x00cb }
            monitor-exit(r9)
            return
        L_0x00c9:
            monitor-exit(r9)
            return
        L_0x00cb:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzob.zzi(com.google.android.gms.internal.ads.zzly):void");
    }

    public final synchronized void zzj(zzly zzly, int i10) {
        this.zzg.getClass();
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zzoa zzoa = (zzoa) it.next();
            if (zzoa.zzk(zzly)) {
                it.remove();
                if (zzoa.zzf) {
                    boolean equals = zzoa.zzb.equals(this.zzi);
                    boolean z10 = false;
                    if (i10 == 0 && equals && zzoa.zzg) {
                        z10 = true;
                    }
                    if (equals) {
                        zzo(zzoa);
                    }
                    this.zzg.zzd(zzly, zzoa.zzb, z10);
                }
            }
        }
        zzp(zzly);
    }

    public final synchronized void zzk(zzly zzly) {
        this.zzg.getClass();
        zzcw zzcw = this.zzh;
        this.zzh = zzly.zzb;
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zzoa zzoa = (zzoa) it.next();
            if (!zzoa.zzl(zzcw, this.zzh) || zzoa.zzk(zzly)) {
                it.remove();
                if (zzoa.zzf) {
                    if (zzoa.zzb.equals(this.zzi)) {
                        zzo(zzoa);
                    }
                    this.zzg.zzd(zzly, zzoa.zzb, false);
                }
            }
        }
        zzp(zzly);
    }

    public zzob(zzfry zzfry) {
        this.zzf = zzfry;
        this.zzc = new zzcv();
        this.zzd = new zzct();
        this.zze = new HashMap();
        this.zzh = zzcw.zza;
        this.zzj = -1;
    }
}

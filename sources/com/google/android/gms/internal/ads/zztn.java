package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;

public final class zztn extends zzvu {
    private final boolean zzb;
    private final zzcv zzc;
    private final zzct zzd;
    private zztl zze;
    @Nullable
    private zztk zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public zztn(zztu zztu, boolean z10) {
        super(zztu);
        boolean z11;
        if (z10) {
            zztu.zzv();
            z11 = true;
        } else {
            z11 = false;
        }
        this.zzb = z11;
        this.zzc = new zzcv();
        this.zzd = new zzct();
        zztu.zzM();
        this.zze = zztl.zzq(zztu.zzJ());
    }

    private final Object zzK(Object obj) {
        if (this.zze.zzf == null || !obj.equals(zztl.zzd)) {
            return obj;
        }
        return this.zze.zzf;
    }

    private final void zzL(long j10) {
        zztk zztk = this.zzf;
        int zza = this.zze.zza(zztk.zza.zza);
        if (zza != -1) {
            zztl zztl = this.zze;
            zzct zzct = this.zzd;
            zztl.zzd(zza, zzct, false);
            long j11 = zzct.zze;
            if (j11 != C.TIME_UNSET && j10 >= j11) {
                j10 = Math.max(0, j11 - 1);
            }
            zztk.zzs(j10);
        }
    }

    public final zzcw zzC() {
        return this.zze;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final zzts zzD(zzts zzts) {
        Object obj = zzts.zza;
        if (this.zze.zzf != null && this.zze.zzf.equals(obj)) {
            obj = zztl.zzd;
        }
        return zzts.zzc(obj);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzE(com.google.android.gms.internal.ads.zzcw r15) {
        /*
            r14 = this;
            boolean r0 = r14.zzh
            r1 = 0
            if (r0 == 0) goto L_0x001a
            com.google.android.gms.internal.ads.zztl r0 = r14.zze
            com.google.android.gms.internal.ads.zztl r15 = r0.zzp(r15)
            r14.zze = r15
            com.google.android.gms.internal.ads.zztk r15 = r14.zzf
            if (r15 == 0) goto L_0x009b
            long r2 = r15.zzn()
            r14.zzL(r2)
            goto L_0x009b
        L_0x001a:
            boolean r0 = r15.zzo()
            if (r0 == 0) goto L_0x0036
            boolean r0 = r14.zzi
            if (r0 == 0) goto L_0x002b
            com.google.android.gms.internal.ads.zztl r0 = r14.zze
            com.google.android.gms.internal.ads.zztl r15 = r0.zzp(r15)
            goto L_0x0033
        L_0x002b:
            java.lang.Object r0 = com.google.android.gms.internal.ads.zzcv.zza
            java.lang.Object r2 = com.google.android.gms.internal.ads.zztl.zzd
            com.google.android.gms.internal.ads.zztl r15 = com.google.android.gms.internal.ads.zztl.zzr(r15, r0, r2)
        L_0x0033:
            r14.zze = r15
            goto L_0x009b
        L_0x0036:
            com.google.android.gms.internal.ads.zzcv r0 = r14.zzc
            r2 = 0
            r3 = 0
            r15.zze(r2, r0, r3)
            com.google.android.gms.internal.ads.zzcv r0 = r14.zzc
            java.lang.Object r0 = r0.zzc
            com.google.android.gms.internal.ads.zztk r5 = r14.zzf
            if (r5 == 0) goto L_0x0062
            long r6 = r5.zzq()
            com.google.android.gms.internal.ads.zztl r8 = r14.zze
            com.google.android.gms.internal.ads.zzts r5 = r5.zza
            java.lang.Object r5 = r5.zza
            com.google.android.gms.internal.ads.zzct r9 = r14.zzd
            r8.zzn(r5, r9)
            com.google.android.gms.internal.ads.zztl r5 = r14.zze
            com.google.android.gms.internal.ads.zzcv r8 = r14.zzc
            r5.zze(r2, r8, r3)
            int r2 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x0062
            r12 = r6
            goto L_0x0063
        L_0x0062:
            r12 = r3
        L_0x0063:
            com.google.android.gms.internal.ads.zzcv r9 = r14.zzc
            com.google.android.gms.internal.ads.zzct r10 = r14.zzd
            r11 = 0
            r8 = r15
            android.util.Pair r2 = r8.zzl(r9, r10, r11, r12)
            java.lang.Object r3 = r2.first
            java.lang.Object r2 = r2.second
            java.lang.Long r2 = (java.lang.Long) r2
            long r4 = r2.longValue()
            boolean r2 = r14.zzi
            if (r2 == 0) goto L_0x0082
            com.google.android.gms.internal.ads.zztl r0 = r14.zze
            com.google.android.gms.internal.ads.zztl r15 = r0.zzp(r15)
            goto L_0x0086
        L_0x0082:
            com.google.android.gms.internal.ads.zztl r15 = com.google.android.gms.internal.ads.zztl.zzr(r15, r0, r3)
        L_0x0086:
            r14.zze = r15
            com.google.android.gms.internal.ads.zztk r15 = r14.zzf
            if (r15 == 0) goto L_0x009b
            r14.zzL(r4)
            com.google.android.gms.internal.ads.zzts r15 = r15.zza
            java.lang.Object r0 = r15.zza
            java.lang.Object r0 = r14.zzK(r0)
            com.google.android.gms.internal.ads.zzts r1 = r15.zzc(r0)
        L_0x009b:
            r15 = 1
            r14.zzi = r15
            r14.zzh = r15
            com.google.android.gms.internal.ads.zztl r15 = r14.zze
            r14.zzo(r15)
            if (r1 == 0) goto L_0x00af
            com.google.android.gms.internal.ads.zztk r15 = r14.zzf
            r15.getClass()
            r15.zzr(r1)
        L_0x00af:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztn.zzE(com.google.android.gms.internal.ads.zzcw):void");
    }

    public final void zzF() {
        if (!this.zzb) {
            this.zzg = true;
            zzB((Object) null, this.zza);
        }
    }

    public final void zzG(zztq zztq) {
        ((zztk) zztq).zzt();
        if (zztq == this.zzf) {
            this.zzf = null;
        }
    }

    /* renamed from: zzH */
    public final zztk zzI(zzts zzts, zzxu zzxu, long j10) {
        zztk zztk = new zztk(zzts, zzxu, j10);
        zztk.zzu(this.zza);
        if (this.zzh) {
            zztk.zzr(zzts.zzc(zzK(zzts.zza)));
        } else {
            this.zzf = zztk;
            if (!this.zzg) {
                this.zzg = true;
                zzB((Object) null, this.zza);
            }
        }
        return zztk;
    }

    public final void zzq() {
        this.zzh = false;
        this.zzg = false;
        super.zzq();
    }

    public final void zzt(zzbp zzbp) {
        if (this.zzi) {
            this.zze = this.zze.zzp(new zzvq(this.zze.zzc, zzbp));
        } else {
            this.zze = zztl.zzq(zzbp);
        }
        this.zza.zzt(zzbp);
    }

    public final void zzz() {
    }
}

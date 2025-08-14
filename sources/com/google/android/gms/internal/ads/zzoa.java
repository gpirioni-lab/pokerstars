package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzoa {
    final /* synthetic */ zzob zza;
    /* access modifiers changed from: private */
    public final String zzb;
    /* access modifiers changed from: private */
    public int zzc;
    /* access modifiers changed from: private */
    public long zzd;
    /* access modifiers changed from: private */
    public zzts zze;
    /* access modifiers changed from: private */
    public boolean zzf;
    /* access modifiers changed from: private */
    public boolean zzg;

    public zzoa(zzob zzob, String str, @Nullable int i10, zzts zzts) {
        this.zza = zzob;
        this.zzb = str;
        this.zzc = i10;
        this.zzd = zzts == null ? -1 : zzts.zzd;
        if (zzts != null && zzts.zzb()) {
            this.zze = zzts;
        }
    }

    public final void zzg(int i10, @Nullable zzts zzts) {
        if (this.zzd == -1 && i10 == this.zzc && zzts != null && zzts.zzd >= this.zza.zzl()) {
            this.zzd = zzts.zzd;
        }
    }

    public final boolean zzj(int i10, @Nullable zzts zzts) {
        if (zzts == null) {
            return i10 == this.zzc;
        }
        zzts zzts2 = this.zze;
        return zzts2 == null ? !zzts.zzb() && zzts.zzd == this.zzd : zzts.zzd == zzts2.zzd && zzts.zzb == zzts2.zzb && zzts.zzc == zzts2.zzc;
    }

    public final boolean zzk(zzly zzly) {
        zzts zzts = zzly.zzd;
        if (zzts != null) {
            long j10 = this.zzd;
            if (j10 == -1) {
                return false;
            }
            if (zzts.zzd > j10) {
                return true;
            }
            if (this.zze == null) {
                return false;
            }
            int zza2 = zzly.zzb.zza(zzts.zza);
            int zza3 = zzly.zzb.zza(this.zze.zza);
            zzts zzts2 = zzly.zzd;
            if (zzts2.zzd < this.zze.zzd || zza2 < zza3) {
                return false;
            }
            if (zza2 > zza3) {
                return true;
            }
            if (zzts2.zzb()) {
                zzts zzts3 = zzly.zzd;
                int i10 = zzts3.zzb;
                int i11 = zzts3.zzc;
                zzts zzts4 = this.zze;
                int i12 = zzts4.zzb;
                if (i10 > i12) {
                    return true;
                }
                if (i10 != i12 || i11 <= zzts4.zzc) {
                    return false;
                }
                return true;
            }
            int i13 = zzly.zzd.zze;
            if (i13 == -1 || i13 > this.zze.zzb) {
                return true;
            }
            return false;
        } else if (this.zzc != zzly.zzc) {
            return true;
        } else {
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000e, code lost:
        if (r0 < r8.zzc()) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zzl(com.google.android.gms.internal.ads.zzcw r7, com.google.android.gms.internal.ads.zzcw r8) {
        /*
            r6 = this;
            int r0 = r6.zzc
            int r1 = r7.zzc()
            r2 = 0
            r3 = -1
            if (r0 < r1) goto L_0x0013
            int r7 = r8.zzc()
            if (r0 >= r7) goto L_0x0011
            goto L_0x004a
        L_0x0011:
            r0 = -1
            goto L_0x004a
        L_0x0013:
            com.google.android.gms.internal.ads.zzob r1 = r6.zza
            com.google.android.gms.internal.ads.zzcv r1 = r1.zzc
            r4 = 0
            r7.zze(r0, r1, r4)
            com.google.android.gms.internal.ads.zzob r0 = r6.zza
            com.google.android.gms.internal.ads.zzcv r0 = r0.zzc
            int r0 = r0.zzp
        L_0x0026:
            com.google.android.gms.internal.ads.zzob r1 = r6.zza
            com.google.android.gms.internal.ads.zzcv r1 = r1.zzc
            int r1 = r1.zzq
            if (r0 > r1) goto L_0x0011
            java.lang.Object r1 = r7.zzf(r0)
            int r1 = r8.zza(r1)
            if (r1 == r3) goto L_0x0047
            com.google.android.gms.internal.ads.zzob r7 = r6.zza
            com.google.android.gms.internal.ads.zzct r7 = r7.zzd
            com.google.android.gms.internal.ads.zzct r7 = r8.zzd(r1, r7, r2)
            int r0 = r7.zzd
            goto L_0x004a
        L_0x0047:
            int r0 = r0 + 1
            goto L_0x0026
        L_0x004a:
            r6.zzc = r0
            if (r0 != r3) goto L_0x004f
            return r2
        L_0x004f:
            com.google.android.gms.internal.ads.zzts r7 = r6.zze
            r0 = 1
            if (r7 != 0) goto L_0x0055
            return r0
        L_0x0055:
            java.lang.Object r7 = r7.zza
            int r7 = r8.zza(r7)
            if (r7 == r3) goto L_0x005e
            return r0
        L_0x005e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzoa.zzl(com.google.android.gms.internal.ads.zzcw, com.google.android.gms.internal.ads.zzcw):boolean");
    }
}

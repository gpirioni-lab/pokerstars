package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;

final class zzkt {
    private final zzct zza = new zzct();
    private final zzcv zzb = new zzcv();
    private final zzlx zzc;
    private final zzej zzd;
    private long zze;
    private int zzf;
    private boolean zzg;
    @Nullable
    private zzkq zzh;
    @Nullable
    private zzkq zzi;
    @Nullable
    private zzkq zzj;
    private int zzk;
    @Nullable
    private Object zzl;
    private long zzm;

    public zzkt(zzlx zzlx, zzej zzej) {
        this.zzc = zzlx;
        this.zzd = zzej;
    }

    private final boolean zzA(zzcw zzcw, zzts zzts) {
        if (!zzC(zzts)) {
            return false;
        }
        int i10 = zzcw.zzn(zzts.zza, this.zza).zzd;
        if (zzcw.zze(i10, this.zzb, 0).zzq == zzcw.zza(zzts.zza)) {
            return true;
        }
        return false;
    }

    private final boolean zzB(zzcw zzcw) {
        zzkq zzkq = this.zzh;
        if (zzkq == null) {
            return true;
        }
        int zza2 = zzcw.zza(zzkq.zzb);
        while (true) {
            zza2 = zzcw.zzi(zza2, this.zza, this.zzb, this.zzf, this.zzg);
            while (zzkq.zzg() != null && !zzkq.zzf.zzg) {
                zzkq = zzkq.zzg();
            }
            zzkq zzg2 = zzkq.zzg();
            if (zza2 == -1 || zzg2 == null || zzcw.zza(zzg2.zzb) != zza2) {
                boolean zzm2 = zzm(zzkq);
                zzkq.zzf = zzg(zzcw, zzkq.zzf);
            } else {
                zzkq = zzg2;
            }
        }
        boolean zzm22 = zzm(zzkq);
        zzkq.zzf = zzg(zzcw, zzkq.zzf);
        if (!zzm22) {
            return true;
        }
        return false;
    }

    private static final boolean zzC(zzts zzts) {
        return !zzts.zzb() && zzts.zze == -1;
    }

    private final long zzs(zzcw zzcw, Object obj, int i10) {
        zzcw.zzn(obj, this.zza);
        this.zza.zzi(i10);
        this.zza.zzk(i10);
        return 0;
    }

    @Nullable
    private final zzkr zzt(zzcw zzcw, zzkq zzkq, long j10) {
        long j11;
        zzcw zzcw2 = zzcw;
        zzkr zzkr = zzkq.zzf;
        long zze2 = (zzkq.zze() + zzkr.zze) - j10;
        if (zzkr.zzg) {
            long j12 = 0;
            int zzi2 = zzcw.zzi(zzcw2.zza(zzkr.zza.zza), this.zza, this.zzb, this.zzf, this.zzg);
            if (zzi2 != -1) {
                int i10 = zzcw2.zzd(zzi2, this.zza, true).zzd;
                Object obj = this.zza.zzc;
                obj.getClass();
                long j13 = zzkr.zza.zzd;
                if (zzcw2.zze(i10, this.zzb, 0).zzp == zzi2) {
                    Pair zzm2 = zzcw.zzm(this.zzb, this.zza, i10, C.TIME_UNSET, Math.max(0, zze2));
                    if (zzm2 != null) {
                        obj = zzm2.first;
                        long longValue = ((Long) zzm2.second).longValue();
                        zzkq zzg2 = zzkq.zzg();
                        if (zzg2 == null || !zzg2.zzb.equals(obj)) {
                            j13 = this.zze;
                            this.zze = 1 + j13;
                        } else {
                            j13 = zzg2.zzf.zza.zzd;
                        }
                        j11 = longValue;
                        j12 = C.TIME_UNSET;
                    }
                } else {
                    j11 = 0;
                }
                zzts zzx = zzx(zzcw, obj, j11, j13, this.zzb, this.zza);
                if (!(j12 == C.TIME_UNSET || zzkr.zzc == C.TIME_UNSET)) {
                    zzcw2.zzn(zzkr.zza.zza, this.zza).zzb();
                    this.zza.zzg();
                }
                return zzu(zzcw, zzx, j12, j11);
            }
        } else {
            zzts zzts = zzkr.zza;
            zzcw2.zzn(zzts.zza, this.zza);
            if (zzts.zzb()) {
                int i11 = zzts.zzb;
                if (this.zza.zza(i11) != -1) {
                    int zzf2 = this.zza.zzf(i11, zzts.zzc);
                    if (zzf2 < 0) {
                        return zzv(zzcw, zzts.zza, i11, zzf2, zzkr.zzc, zzts.zzd);
                    }
                    long j14 = zzkr.zzc;
                    if (j14 == C.TIME_UNSET) {
                        zzcv zzcv = this.zzb;
                        zzct zzct = this.zza;
                        Pair zzm3 = zzcw.zzm(zzcv, zzct, zzct.zzd, C.TIME_UNSET, Math.max(0, zze2));
                        if (zzm3 != null) {
                            j14 = ((Long) zzm3.second).longValue();
                        }
                    }
                    zzs(zzcw2, zzts.zza, zzts.zzb);
                    return zzw(zzcw, zzts.zza, Math.max(0, j14), zzkr.zzc, zzts.zzd);
                }
            } else {
                int i12 = zzts.zze;
                if (i12 != -1) {
                    this.zza.zzm(i12);
                }
                int zze3 = this.zza.zze(zzts.zze);
                this.zza.zzn(zzts.zze);
                if (zze3 != this.zza.zza(zzts.zze)) {
                    return zzv(zzcw, zzts.zza, zzts.zze, zze3, zzkr.zze, zzts.zzd);
                }
                zzs(zzcw2, zzts.zza, zzts.zze);
                return zzw(zzcw, zzts.zza, 0, zzkr.zze, zzts.zzd);
            }
        }
        return null;
    }

    @Nullable
    private final zzkr zzu(zzcw zzcw, zzts zzts, long j10, long j11) {
        zzts zzts2 = zzts;
        zzcw zzcw2 = zzcw;
        zzcw.zzn(zzts2.zza, this.zza);
        if (zzts.zzb()) {
            return zzv(zzcw, zzts2.zza, zzts2.zzb, zzts2.zzc, j10, zzts2.zzd);
        }
        return zzw(zzcw, zzts2.zza, j11, j10, zzts2.zzd);
    }

    private final zzkr zzv(zzcw zzcw, Object obj, int i10, int i11, long j10, long j11) {
        zzts zzts = new zzts(obj, i10, i11, j11);
        long zzh2 = zzcw.zzn(zzts.zza, this.zza).zzh(zzts.zzb, zzts.zzc);
        if (i11 == this.zza.zze(i10)) {
            this.zza.zzj();
        }
        this.zza.zzn(zzts.zzb);
        long j12 = 0;
        if (zzh2 != C.TIME_UNSET && zzh2 <= 0) {
            j12 = Math.max(0, -1 + zzh2);
        }
        return new zzkr(zzts, j12, j10, C.TIME_UNSET, zzh2, false, false, false, false);
    }

    private final zzkr zzw(zzcw zzcw, Object obj, long j10, long j11, long j12) {
        long j13;
        long j14;
        long j15;
        zzcw zzcw2 = zzcw;
        Object obj2 = obj;
        long j16 = j10;
        zzcw2.zzn(obj2, this.zza);
        int zzc2 = this.zza.zzc(j16);
        if (zzc2 != -1) {
            this.zza.zzm(zzc2);
        }
        if (zzc2 == -1) {
            this.zza.zzb();
        } else {
            this.zza.zzn(zzc2);
        }
        zzts zzts = new zzts(obj2, j12, zzc2);
        boolean zzC = zzC(zzts);
        boolean zzA = zzA(zzcw2, zzts);
        boolean zzz = zzz(zzcw2, zzts, zzC);
        if (zzc2 != -1) {
            this.zza.zzn(zzc2);
        }
        if (zzc2 != -1) {
            this.zza.zzi(zzc2);
            j13 = 0;
        } else {
            j13 = -9223372036854775807L;
        }
        if (j13 != C.TIME_UNSET) {
            j15 = 0;
            j14 = 0;
        } else {
            j15 = j13;
            j14 = this.zza.zze;
        }
        if (j14 != C.TIME_UNSET && j16 >= j14) {
            j16 = Math.max(0, j14 - 1);
        }
        return new zzkr(zzts, j16, j11, j15, j14, false, zzC, zzA, zzz);
    }

    private static zzts zzx(zzcw zzcw, Object obj, long j10, long j11, zzcv zzcv, zzct zzct) {
        zzcw zzcw2 = zzcw;
        Object obj2 = obj;
        long j12 = j10;
        zzct zzct2 = zzct;
        zzcw.zzn(obj, zzct2);
        zzcv zzcv2 = zzcv;
        zzcw.zze(zzct2.zzd, zzcv, 0);
        zzcw.zza(obj);
        zzct.zzb();
        zzcw.zzn(obj, zzct2);
        int zzd2 = zzct2.zzd(j10);
        if (zzd2 == -1) {
            long j13 = j11;
            return new zzts(obj, j11, zzct2.zzc(j10));
        }
        long j14 = j11;
        return new zzts(obj, zzd2, zzct2.zze(zzd2), j11);
    }

    private final void zzy() {
        zzts zzts;
        zzfua zzfua = new zzfua();
        for (zzkq zzkq = this.zzh; zzkq != null; zzkq = zzkq.zzg()) {
            zzfua.zzf(zzkq.zzf.zza);
        }
        zzkq zzkq2 = this.zzi;
        if (zzkq2 == null) {
            zzts = null;
        } else {
            zzts = zzkq2.zzf.zza;
        }
        this.zzd.zzh(new zzks(this, zzfua, zzts));
    }

    private final boolean zzz(zzcw zzcw, zzts zzts, boolean z10) {
        int zza2 = zzcw.zza(zzts.zza);
        if (!zzcw.zze(zzcw.zzd(zza2, this.zza, false).zzd, this.zzb, 0).zzj) {
            if (zzcw.zzi(zza2, this.zza, this.zzb, this.zzf, this.zzg) != -1 || !z10) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Nullable
    public final zzkq zza() {
        zzkq zzkq = this.zzh;
        if (zzkq == null) {
            return null;
        }
        if (zzkq == this.zzi) {
            this.zzi = zzkq.zzg();
        }
        zzkq.zzn();
        int i10 = this.zzk - 1;
        this.zzk = i10;
        if (i10 == 0) {
            this.zzj = null;
            zzkq zzkq2 = this.zzh;
            this.zzl = zzkq2.zzb;
            this.zzm = zzkq2.zzf.zza.zzd;
        }
        this.zzh = this.zzh.zzg();
        zzy();
        return this.zzh;
    }

    public final zzkq zzb() {
        zzkq zzkq = this.zzi;
        boolean z10 = false;
        if (!(zzkq == null || zzkq.zzg() == null)) {
            z10 = true;
        }
        zzdy.zzf(z10);
        this.zzi = this.zzi.zzg();
        zzy();
        return this.zzi;
    }

    @Nullable
    public final zzkq zzc() {
        return this.zzj;
    }

    @Nullable
    public final zzkq zzd() {
        return this.zzh;
    }

    @Nullable
    public final zzkq zze() {
        return this.zzi;
    }

    @Nullable
    public final zzkr zzf(long j10, zzlg zzlg) {
        zzkq zzkq = this.zzj;
        if (zzkq != null) {
            return zzt(zzlg.zza, zzkq, j10);
        }
        return zzu(zzlg.zza, zzlg.zzb, zzlg.zzc, zzlg.zzr);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.zzkr zzg(com.google.android.gms.internal.ads.zzcw r19, com.google.android.gms.internal.ads.zzkr r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            com.google.android.gms.internal.ads.zzts r3 = r2.zza
            boolean r12 = zzC(r3)
            boolean r13 = r0.zzA(r1, r3)
            boolean r14 = r0.zzz(r1, r3, r12)
            com.google.android.gms.internal.ads.zzts r4 = r2.zza
            java.lang.Object r4 = r4.zza
            com.google.android.gms.internal.ads.zzct r5 = r0.zza
            r1.zzn(r4, r5)
            boolean r1 = r3.zzb()
            r4 = -1
            r5 = 0
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L_0x0037
            int r1 = r3.zze
            if (r1 != r4) goto L_0x0030
            goto L_0x0037
        L_0x0030:
            com.google.android.gms.internal.ads.zzct r9 = r0.zza
            r9.zzi(r1)
            r9 = r5
            goto L_0x0038
        L_0x0037:
            r9 = r7
        L_0x0038:
            boolean r1 = r3.zzb()
            if (r1 == 0) goto L_0x004b
            com.google.android.gms.internal.ads.zzct r1 = r0.zza
            int r5 = r3.zzb
            int r6 = r3.zzc
            long r5 = r1.zzh(r5, r6)
        L_0x0048:
            r7 = r9
            r9 = r5
            goto L_0x0057
        L_0x004b:
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L_0x0052
            r7 = r5
            r9 = r7
            goto L_0x0057
        L_0x0052:
            com.google.android.gms.internal.ads.zzct r1 = r0.zza
            long r5 = r1.zze
            goto L_0x0048
        L_0x0057:
            boolean r1 = r3.zzb()
            if (r1 == 0) goto L_0x0065
            com.google.android.gms.internal.ads.zzct r1 = r0.zza
            int r4 = r3.zzb
            r1.zzn(r4)
            goto L_0x006e
        L_0x0065:
            int r1 = r3.zze
            if (r1 == r4) goto L_0x006e
            com.google.android.gms.internal.ads.zzct r4 = r0.zza
            r4.zzn(r1)
        L_0x006e:
            com.google.android.gms.internal.ads.zzkr r15 = new com.google.android.gms.internal.ads.zzkr
            long r4 = r2.zzb
            long r1 = r2.zzc
            r11 = 0
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.zzg(com.google.android.gms.internal.ads.zzcw, com.google.android.gms.internal.ads.zzkr):com.google.android.gms.internal.ads.zzkr");
    }

    public final zzts zzh(zzcw zzcw, Object obj, long j10) {
        long j11;
        int zza2;
        int i10 = zzcw.zzn(obj, this.zza).zzd;
        Object obj2 = this.zzl;
        if (obj2 == null || (zza2 = zzcw.zza(obj2)) == -1 || zzcw.zzd(zza2, this.zza, false).zzd != i10) {
            zzkq zzkq = this.zzh;
            while (true) {
                if (zzkq == null) {
                    zzkq zzkq2 = this.zzh;
                    while (true) {
                        if (zzkq2 != null) {
                            int zza3 = zzcw.zza(zzkq2.zzb);
                            if (zza3 != -1 && zzcw.zzd(zza3, this.zza, false).zzd == i10) {
                                j11 = zzkq2.zzf.zza.zzd;
                                break;
                            }
                            zzkq2 = zzkq2.zzg();
                        } else {
                            j11 = this.zze;
                            this.zze = 1 + j11;
                            if (this.zzh == null) {
                                this.zzl = obj;
                                this.zzm = j11;
                            }
                        }
                    }
                } else if (zzkq.zzb.equals(obj)) {
                    j11 = zzkq.zzf.zza.zzd;
                    break;
                } else {
                    zzkq = zzkq.zzg();
                }
            }
        } else {
            j11 = this.zzm;
        }
        long j12 = j11;
        zzcw.zzn(obj, this.zza);
        zzcw.zze(this.zza.zzd, this.zzb, 0);
        int zza4 = zzcw.zza(obj);
        Object obj3 = obj;
        while (true) {
            zzcv zzcv = this.zzb;
            if (zza4 < zzcv.zzp) {
                return zzx(zzcw, obj3, j10, j12, zzcv, this.zza);
            }
            zzcw.zzd(zza4, this.zza, true);
            this.zza.zzb();
            zzct zzct = this.zza;
            if (zzct.zzd(zzct.zze) != -1) {
                obj3 = this.zza.zzc;
                obj3.getClass();
            }
            zza4--;
        }
    }

    public final void zzi() {
        if (this.zzk != 0) {
            zzkq zzkq = this.zzh;
            zzdy.zzb(zzkq);
            this.zzl = zzkq.zzb;
            this.zzm = zzkq.zzf.zza.zzd;
            while (zzkq != null) {
                zzkq.zzn();
                zzkq = zzkq.zzg();
            }
            this.zzh = null;
            this.zzj = null;
            this.zzi = null;
            this.zzk = 0;
            zzy();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzj(zzfua zzfua, zzts zzts) {
        this.zzc.zzQ(zzfua.zzi(), zzts);
    }

    public final void zzk(long j10) {
        zzkq zzkq = this.zzj;
        if (zzkq != null) {
            zzkq.zzm(j10);
        }
    }

    public final boolean zzl(zztq zztq) {
        zzkq zzkq = this.zzj;
        return zzkq != null && zzkq.zza == zztq;
    }

    public final boolean zzm(zzkq zzkq) {
        boolean z10;
        boolean z11 = false;
        if (zzkq != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzf(z10);
        if (zzkq.equals(this.zzj)) {
            return false;
        }
        this.zzj = zzkq;
        while (zzkq.zzg() != null) {
            zzkq = zzkq.zzg();
            if (zzkq == this.zzi) {
                this.zzi = this.zzh;
                z11 = true;
            }
            zzkq.zzn();
            this.zzk--;
        }
        this.zzj.zzo((zzkq) null);
        zzy();
        return z11;
    }

    public final boolean zzn() {
        zzkq zzkq = this.zzj;
        if (zzkq == null) {
            return true;
        }
        if (zzkq.zzf.zzi || !zzkq.zzr() || this.zzj.zzf.zze == C.TIME_UNSET || this.zzk >= 100) {
            return false;
        }
        return true;
    }

    public final boolean zzo(zzcw zzcw, long j10, long j11) {
        zzkr zzkr;
        long j12;
        boolean z10;
        zzcw zzcw2 = zzcw;
        zzkq zzkq = this.zzh;
        zzkq zzkq2 = null;
        while (zzkq != null) {
            zzkr zzkr2 = zzkq.zzf;
            if (zzkq2 == null) {
                zzkr = zzg(zzcw2, zzkr2);
                long j13 = j10;
            } else {
                zzkr zzt = zzt(zzcw2, zzkq2, j10);
                if (zzt == null) {
                    if (!zzm(zzkq2)) {
                        return true;
                    }
                    return false;
                } else if (zzkr2.zzb == zzt.zzb && zzkr2.zza.equals(zzt.zza)) {
                    zzkr = zzt;
                } else if (!zzm(zzkq2)) {
                    return true;
                } else {
                    return false;
                }
            }
            zzkq.zzf = zzkr.zza(zzkr2.zzc);
            long j14 = zzkr2.zze;
            int i10 = (j14 > C.TIME_UNSET ? 1 : (j14 == C.TIME_UNSET ? 0 : -1));
            long j15 = zzkr.zze;
            if (i10 == 0 || j14 == j15) {
                zzkq2 = zzkq;
                zzkq = zzkq.zzg();
            } else {
                zzkq.zzq();
                long j16 = zzkr.zze;
                if (j16 == C.TIME_UNSET) {
                    j12 = Long.MAX_VALUE;
                } else {
                    j12 = j16 + zzkq.zze();
                }
                if (zzkq == this.zzi) {
                    boolean z11 = zzkq.zzf.zzf;
                    if (j11 == Long.MIN_VALUE || j11 >= j12) {
                        z10 = true;
                        if (!zzm(zzkq) || z10) {
                            return false;
                        }
                        return true;
                    }
                }
                z10 = false;
                if (!zzm(zzkq)) {
                }
                return false;
            }
        }
        return true;
    }

    public final boolean zzp(zzcw zzcw, int i10) {
        this.zzf = i10;
        return zzB(zzcw);
    }

    public final boolean zzq(zzcw zzcw, boolean z10) {
        this.zzg = z10;
        return zzB(zzcw);
    }

    public final zzkq zzr(zzlp[] zzlpArr, zzxl zzxl, zzxu zzxu, zzlf zzlf, zzkr zzkr, zzxm zzxm) {
        long j10;
        zzkq zzkq = this.zzj;
        if (zzkq == null) {
            j10 = 1000000000000L;
            zzkr zzkr2 = zzkr;
        } else {
            j10 = (zzkq.zze() + zzkq.zzf.zze) - zzkr.zzb;
        }
        zzkq zzkq2 = new zzkq(zzlpArr, j10, zzxl, zzxu, zzlf, zzkr, zzxm);
        zzkq zzkq3 = this.zzj;
        if (zzkq3 != null) {
            zzkq3.zzo(zzkq2);
        } else {
            this.zzh = zzkq2;
            this.zzi = zzkq2;
        }
        this.zzl = null;
        this.zzj = zzkq2;
        this.zzk++;
        zzy();
        return zzkq2;
    }
}

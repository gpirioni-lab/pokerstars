package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import java.io.IOException;
import java.util.List;

public final class zzny implements zzlx {
    private final zzdz zza;
    private final zzct zzb;
    private final zzcv zzc = new zzcv();
    private final zznx zzd;
    private final SparseArray zze;
    private zzep zzf;
    private zzcp zzg;
    private zzej zzh;
    private boolean zzi;

    public zzny(zzdz zzdz) {
        zzdz.getClass();
        this.zza = zzdz;
        this.zzf = new zzep(zzfk.zzv(), zzdz, zzmh.zza);
        zzct zzct = new zzct();
        this.zzb = zzct;
        this.zzd = new zznx(zzct);
        this.zze = new SparseArray();
    }

    public static /* synthetic */ void zzT(zzny zzny) {
        zzly zzR = zzny.zzR();
        zzny.zzW(zzR, AnalyticsListener.EVENT_PLAYER_RELEASED, new zzmt(zzR));
        zzny.zzf.zze();
    }

    private final zzly zzX(@Nullable zzts zzts) {
        zzcw zzcw;
        this.zzg.getClass();
        if (zzts == null) {
            zzcw = null;
        } else {
            zzcw = this.zzd.zza(zzts);
        }
        if (zzts != null && zzcw != null) {
            return zzS(zzcw, zzcw.zzn(zzts.zza, this.zzb).zzd, zzts);
        }
        int zzd2 = this.zzg.zzd();
        zzcw zzn = this.zzg.zzn();
        if (zzd2 >= zzn.zzc()) {
            zzn = zzcw.zza;
        }
        return zzS(zzn, zzd2, (zzts) null);
    }

    private final zzly zzY(int i10, @Nullable zzts zzts) {
        zzcp zzcp = this.zzg;
        zzcp.getClass();
        if (zzts == null) {
            zzcw zzn = zzcp.zzn();
            if (i10 >= zzn.zzc()) {
                zzn = zzcw.zza;
            }
            return zzS(zzn, i10, (zzts) null);
        } else if (this.zzd.zza(zzts) != null) {
            return zzX(zzts);
        } else {
            return zzS(zzcw.zza, i10, zzts);
        }
    }

    private final zzly zzZ() {
        return zzX(this.zzd.zzd());
    }

    private final zzly zzaa() {
        return zzX(this.zzd.zze());
    }

    private final zzly zzab(@Nullable zzcf zzcf) {
        zzbw zzbw;
        if (!(zzcf instanceof zzil) || (zzbw = ((zzil) zzcf).zzj) == null) {
            return zzR();
        }
        return zzX(new zzts(zzbw));
    }

    public final void zzA(zzam zzam, @Nullable zzie zzie) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1009, new zznl(zzaa, zzam, zzie));
    }

    public final void zzB(long j10) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1010, new zzno(zzaa, j10));
    }

    public final void zzC(Exception exc) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1014, new zzml(zzaa, exc));
    }

    public final void zzD(int i10, long j10, long j11) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1011, new zzme(zzaa, i10, j10, j11));
    }

    public final void zzE(int i10, long j10) {
        zzly zzZ = zzZ();
        zzW(zzZ, 1018, new zzmw(zzZ, i10, j10));
    }

    public final void zzF(Object obj, long j10) {
        zzly zzaa = zzaa();
        zzW(zzaa, 26, new zzns(zzaa, obj, j10));
    }

    public final void zzG(Exception exc) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1030, new zzmj(zzaa, exc));
    }

    public final void zzH(String str, long j10, long j11) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1016, new zzms(zzaa, str, j11, j10));
    }

    public final void zzI(String str) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1019, new zzmd(zzaa, str));
    }

    public final void zzJ(zzid zzid) {
        zzly zzZ = zzZ();
        zzW(zzZ, 1020, new zznr(zzZ, zzid));
    }

    public final void zzK(zzid zzid) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1015, new zzmx(zzaa, zzid));
    }

    public final void zzL(long j10, int i10) {
        zzly zzZ = zzZ();
        zzW(zzZ, 1021, new zzmn(zzZ, j10, i10));
    }

    public final void zzM(zzam zzam, @Nullable zzie zzie) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1017, new zzmc(zzaa, zzam, zzie));
    }

    public final void zzN() {
        zzej zzej = this.zzh;
        zzdy.zzb(zzej);
        zzej.zzh(new zznn(this));
    }

    public final void zzO(zzma zzma) {
        this.zzf.zzf(zzma);
    }

    public final void zzP(zzcp zzcp, Looper looper) {
        boolean z10 = true;
        if (this.zzg != null && !this.zzd.zzb.isEmpty()) {
            z10 = false;
        }
        zzdy.zzf(z10);
        zzcp.getClass();
        this.zzg = zzcp;
        this.zzh = this.zza.zzb(looper, (Handler.Callback) null);
        this.zzf = this.zzf.zza(looper, new zzmr(this, zzcp));
    }

    public final void zzQ(List list, @Nullable zzts zzts) {
        zznx zznx = this.zzd;
        zzcp zzcp = this.zzg;
        zzcp.getClass();
        zznx.zzh(list, zzts, zzcp);
    }

    /* access modifiers changed from: protected */
    public final zzly zzR() {
        return zzX(this.zzd.zzb());
    }

    /* access modifiers changed from: protected */
    public final zzly zzS(zzcw zzcw, int i10, @Nullable zzts zzts) {
        zzts zzts2;
        zzcw zzcw2 = zzcw;
        int i11 = i10;
        boolean z10 = true;
        if (true == zzcw.zzo()) {
            zzts2 = null;
        } else {
            zzts2 = zzts;
        }
        long zza2 = this.zza.zza();
        if (!zzcw2.equals(this.zzg.zzn()) || i11 != this.zzg.zzd()) {
            z10 = false;
        }
        long j10 = 0;
        if (zzts2 == null || !zzts2.zzb()) {
            if (z10) {
                j10 = this.zzg.zzj();
            } else if (!zzcw.zzo()) {
                long j11 = zzcw2.zze(i11, this.zzc, 0).zzn;
                j10 = zzfk.zzr(0);
            }
        } else if (z10 && this.zzg.zzb() == zzts2.zzb && this.zzg.zzc() == zzts2.zzc) {
            j10 = this.zzg.zzk();
        }
        return new zzly(zza2, zzcw, i10, zzts2, j10, this.zzg.zzn(), this.zzg.zzd(), this.zzd.zzb(), this.zzg.zzk(), this.zzg.zzm());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzU(zzcp zzcp, zzma zzma, zzah zzah) {
        zzma.zzi(zzcp, new zzlz(zzah, this.zze));
    }

    public final void zzV(int i10, long j10, long j11) {
        zzly zzX = zzX(this.zzd.zzc());
        zzW(zzX, 1006, new zzmk(zzX, i10, j10, j11));
    }

    /* access modifiers changed from: protected */
    public final void zzW(zzly zzly, int i10, zzem zzem) {
        this.zze.put(i10, zzly);
        zzep zzep = this.zzf;
        zzep.zzd(i10, zzem);
        zzep.zzc();
    }

    public final void zza(zzcl zzcl) {
        zzly zzR = zzR();
        zzW(zzR, 13, new zzmo(zzR, zzcl));
    }

    public final void zzac(int i10, @Nullable zzts zzts, zzto zzto) {
        zzly zzY = zzY(i10, zzts);
        zzW(zzY, 1004, new zzmi(zzY, zzto));
    }

    public final void zzad(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto) {
        zzly zzY = zzY(i10, zzts);
        zzW(zzY, 1002, new zzmy(zzY, zztj, zzto));
    }

    public final void zzae(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto) {
        zzly zzY = zzY(i10, zzts);
        zzW(zzY, 1001, new zzni(zzY, zztj, zzto));
    }

    public final void zzaf(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto, IOException iOException, boolean z10) {
        zzly zzY = zzY(i10, zzts);
        zzW(zzY, 1003, new zzmu(zzY, zztj, zzto, iOException, z10));
    }

    public final void zzag(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto) {
        zzly zzY = zzY(i10, zzts);
        zzW(zzY, 1000, new zznd(zzY, zztj, zzto));
    }

    public final void zzb(boolean z10) {
        zzly zzR = zzR();
        zzW(zzR, 3, new zznv(zzR, z10));
    }

    public final void zzc(boolean z10) {
        zzly zzR = zzR();
        zzW(zzR, 7, new zzne(zzR, z10));
    }

    public final void zzd(@Nullable zzbp zzbp, int i10) {
        zzly zzR = zzR();
        zzW(zzR, 1, new zznh(zzR, zzbp, i10));
    }

    public final void zze(zzbv zzbv) {
        zzly zzR = zzR();
        zzW(zzR, 14, new zznk(zzR, zzbv));
    }

    public final void zzf(boolean z10, int i10) {
        zzly zzR = zzR();
        zzW(zzR, 5, new zznc(zzR, z10, i10));
    }

    public final void zzg(zzch zzch) {
        zzly zzR = zzR();
        zzW(zzR, 12, new zzmg(zzR, zzch));
    }

    public final void zzh(int i10) {
        zzly zzR = zzR();
        zzW(zzR, 4, new zzng(zzR, i10));
    }

    public final void zzi(int i10) {
        zzly zzR = zzR();
        zzW(zzR, 6, new zznu(zzR, i10));
    }

    public final void zzj(zzcf zzcf) {
        zzly zzab = zzab(zzcf);
        zzW(zzab, 10, new zzmz(zzab, zzcf));
    }

    public final void zzk(@Nullable zzcf zzcf) {
        zzly zzab = zzab(zzcf);
        zzW(zzab, 10, new zznj(zzab, zzcf));
    }

    public final void zzl(boolean z10, int i10) {
        zzly zzR = zzR();
        zzW(zzR, -1, new zzmb(zzR, z10, i10));
    }

    public final void zzm(zzco zzco, zzco zzco2, int i10) {
        if (i10 == 1) {
            this.zzi = false;
            i10 = 1;
        }
        zznx zznx = this.zzd;
        zzcp zzcp = this.zzg;
        zzcp.getClass();
        zznx.zzg(zzcp);
        zzly zzR = zzR();
        zzW(zzR, 11, new zzmm(zzR, i10, zzco, zzco2));
    }

    public final void zzn(boolean z10) {
        zzly zzaa = zzaa();
        zzW(zzaa, 23, new zznf(zzaa, z10));
    }

    public final void zzo(int i10, int i11) {
        zzly zzaa = zzaa();
        zzW(zzaa, 24, new zznt(zzaa, i10, i11));
    }

    public final void zzp(zzcw zzcw, int i10) {
        zznx zznx = this.zzd;
        zzcp zzcp = this.zzg;
        zzcp.getClass();
        zznx.zzi(zzcp);
        zzly zzR = zzR();
        zzW(zzR, 0, new zzmv(zzR, i10));
    }

    public final void zzq(zzdh zzdh) {
        zzly zzR = zzR();
        zzW(zzR, 2, new zzmp(zzR, zzdh));
    }

    public final void zzr(zzdn zzdn) {
        zzly zzaa = zzaa();
        zzW(zzaa, 25, new zznq(zzaa, zzdn));
    }

    public final void zzs(float f10) {
        zzly zzaa = zzaa();
        zzW(zzaa, 22, new zzmf(zzaa, f10));
    }

    public final void zzt(zzma zzma) {
        this.zzf.zzb(zzma);
    }

    public final void zzu() {
        if (!this.zzi) {
            zzly zzR = zzR();
            this.zzi = true;
            zzW(zzR, -1, new zznp(zzR));
        }
    }

    public final void zzv(Exception exc) {
        zzly zzaa = zzaa();
        zzW(zzaa, AnalyticsListener.EVENT_AUDIO_CODEC_ERROR, new zzmq(zzaa, exc));
    }

    public final void zzw(String str, long j10, long j11) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1008, new zzna(zzaa, str, j11, j10));
    }

    public final void zzx(String str) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1012, new zznw(zzaa, str));
    }

    public final void zzy(zzid zzid) {
        zzly zzZ = zzZ();
        zzW(zzZ, 1013, new zznm(zzZ, zzid));
    }

    public final void zzz(zzid zzid) {
        zzly zzaa = zzaa();
        zzW(zzaa, 1007, new zznb(zzaa, zzid));
    }
}

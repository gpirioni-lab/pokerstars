package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

final class zzyy {
    private final zzzk zza;
    private final zzyz zzb;
    private final ArrayDeque zzc = new ArrayDeque();
    private final ArrayDeque zzd = new ArrayDeque();
    private final zzdj zze;
    private Handler zzf;
    @Nullable
    private zzdl zzg;
    @Nullable
    private CopyOnWriteArrayList zzh;
    private zzdz zzi;
    @Nullable
    private Pair zzj;
    private boolean zzk = true;
    private final zzdn zzl = zzdn.zza;

    public zzyy(zzdj zzdj, zzzk zzzk, zzyz zzyz) {
        this.zze = zzdj;
        this.zza = zzzk;
        this.zzb = zzyz;
    }

    public final void zza(String str) {
        Context zzah = this.zzb.zze;
        if (zzfk.zza >= 29) {
            int i10 = zzah.getApplicationContext().getApplicationInfo().targetSdkVersion;
        }
    }

    public final void zzb(Surface surface, zzfc zzfc) {
        Pair pair = this.zzj;
        if (pair == null || !((Surface) pair.first).equals(surface) || !((zzfc) this.zzj.second).equals(zzfc)) {
            this.zzj = Pair.create(surface, zzfc);
        }
    }

    public final void zzc(List list) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.zzh;
        if (copyOnWriteArrayList == null) {
            this.zzh = new CopyOnWriteArrayList(list);
            return;
        }
        copyOnWriteArrayList.clear();
        this.zzh.addAll(list);
    }

    public final boolean zzd(zzam zzam, long j10, zzdz zzdz) throws zzil {
        Pair pair;
        int i10;
        if (!this.zzk) {
            return false;
        }
        if (this.zzh == null) {
            this.zzk = false;
            return false;
        }
        this.zzf = zzfk.zzu((Handler.Callback) null);
        this.zzi = zzdz;
        zzs zzs = zzam.zzy;
        zzs zzs2 = zzs.zza;
        if (zzs != null) {
            int i11 = zzs.zzf;
            if (i11 == 7) {
                zzr zzc2 = zzs.zzc();
                zzc2.zzc(6);
                pair = Pair.create(zzs, zzc2.zzd());
            } else if (i11 == 6) {
                pair = Pair.create(zzs, zzs);
            }
            if (!zzyz.zzaS() && (i10 = zzam.zzu) != 0) {
                this.zzh.add(0, zzyx.zza((float) i10));
            }
            Handler handler = this.zzf;
            handler.getClass();
            this.zzg = this.zze.zza(this.zzb.zze, zzv.zzb, (zzs) pair.first, (zzs) pair.second, false, new zzyv(handler), new zzyw(this, zzam));
            throw null;
        }
        zzs zzs3 = zzs.zza;
        pair = Pair.create(zzs3, zzs3);
        try {
            this.zzh.add(0, zzyx.zza((float) i10));
            Handler handler2 = this.zzf;
            handler2.getClass();
            this.zzg = this.zze.zza(this.zzb.zze, zzv.zzb, (zzs) pair.first, (zzs) pair.second, false, new zzyv(handler2), new zzyw(this, zzam));
            throw null;
        } catch (Exception e10) {
            throw this.zzb.zzi(e10, zzam, false, 7000);
        }
    }
}

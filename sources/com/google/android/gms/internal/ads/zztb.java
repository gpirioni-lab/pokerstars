package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.HashMap;

public abstract class zztb extends zzst {
    private final HashMap zza = new HashMap();
    @Nullable
    private Handler zzb;
    @Nullable
    private zzhk zzc;

    protected zztb() {
    }

    /* access modifiers changed from: protected */
    public abstract void zzA(Object obj, zztu zztu, zzcw zzcw);

    /* access modifiers changed from: protected */
    public final void zzB(Object obj, zztu zztu) {
        zzdy.zzd(!this.zza.containsKey(obj));
        zzsy zzsy = new zzsy(this, obj);
        zzsz zzsz = new zzsz(this, obj);
        this.zza.put(obj, new zzta(zztu, zzsy, zzsz));
        Handler handler = this.zzb;
        handler.getClass();
        zztu.zzh(handler, zzsz);
        Handler handler2 = this.zzb;
        handler2.getClass();
        zztu.zzg(handler2, zzsz);
        zztu.zzm(zzsy, this.zzc, zzb());
        if (!zzu()) {
            zztu.zzi(zzsy);
        }
    }

    /* access modifiers changed from: protected */
    public final void zzj() {
        for (zzta zzta : this.zza.values()) {
            zzta.zza.zzi(zzta.zzb);
        }
    }

    /* access modifiers changed from: protected */
    public final void zzl() {
        for (zzta zzta : this.zza.values()) {
            zzta.zza.zzk(zzta.zzb);
        }
    }

    /* access modifiers changed from: protected */
    public void zzn(@Nullable zzhk zzhk) {
        this.zzc = zzhk;
        this.zzb = zzfk.zzu((Handler.Callback) null);
    }

    /* access modifiers changed from: protected */
    public void zzq() {
        for (zzta zzta : this.zza.values()) {
            zzta.zza.zzp(zzta.zzb);
            zzta.zza.zzs(zzta.zzc);
            zzta.zza.zzr(zzta.zzc);
        }
        this.zza.clear();
    }

    /* access modifiers changed from: protected */
    public int zzw(Object obj, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public long zzx(Object obj, long j10) {
        return j10;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public zzts zzy(Object obj, zzts zzts) {
        throw null;
    }

    public void zzz() throws IOException {
        for (zzta zzta : this.zza.values()) {
            zzta.zza.zzz();
        }
    }
}

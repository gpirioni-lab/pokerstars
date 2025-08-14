package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class zzub {
    public final int zza;
    @Nullable
    public final zzts zzb;
    private final CopyOnWriteArrayList zzc;

    public zzub() {
        this(new CopyOnWriteArrayList(), 0, (zzts) null);
    }

    private zzub(CopyOnWriteArrayList copyOnWriteArrayList, int i10, @Nullable zzts zzts) {
        this.zzc = copyOnWriteArrayList;
        this.zza = 0;
        this.zzb = zzts;
    }

    public final zzub zza(int i10, @Nullable zzts zzts) {
        return new zzub(this.zzc, 0, zzts);
    }

    public final void zzb(Handler handler, zzuc zzuc) {
        this.zzc.add(new zzua(handler, zzuc));
    }

    public final void zzc(zzto zzto) {
        Iterator it = this.zzc.iterator();
        while (it.hasNext()) {
            zzua zzua = (zzua) it.next();
            zzfk.zzG(zzua.zza, new zztv(this, zzua.zzb, zzto));
        }
    }

    public final void zzd(zztj zztj, zzto zzto) {
        Iterator it = this.zzc.iterator();
        while (it.hasNext()) {
            zzua zzua = (zzua) it.next();
            zzfk.zzG(zzua.zza, new zztw(this, zzua.zzb, zztj, zzto));
        }
    }

    public final void zze(zztj zztj, zzto zzto) {
        Iterator it = this.zzc.iterator();
        while (it.hasNext()) {
            zzua zzua = (zzua) it.next();
            zzfk.zzG(zzua.zza, new zztz(this, zzua.zzb, zztj, zzto));
        }
    }

    public final void zzf(zztj zztj, zzto zzto, IOException iOException, boolean z10) {
        Iterator it = this.zzc.iterator();
        while (it.hasNext()) {
            zzua zzua = (zzua) it.next();
            zzfk.zzG(zzua.zza, new zztx(this, zzua.zzb, zztj, zzto, iOException, z10));
        }
    }

    public final void zzg(zztj zztj, zzto zzto) {
        Iterator it = this.zzc.iterator();
        while (it.hasNext()) {
            zzua zzua = (zzua) it.next();
            zzfk.zzG(zzua.zza, new zzty(this, zzua.zzb, zztj, zzto));
        }
    }

    public final void zzh(zzuc zzuc) {
        Iterator it = this.zzc.iterator();
        while (it.hasNext()) {
            zzua zzua = (zzua) it.next();
            if (zzua.zzb == zzuc) {
                this.zzc.remove(zzua);
            }
        }
    }
}

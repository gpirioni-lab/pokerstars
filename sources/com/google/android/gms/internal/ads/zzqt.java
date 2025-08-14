package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class zzqt {
    public final int zza;
    @Nullable
    public final zzts zzb;
    private final CopyOnWriteArrayList zzc;

    public zzqt() {
        this(new CopyOnWriteArrayList(), 0, (zzts) null);
    }

    private zzqt(CopyOnWriteArrayList copyOnWriteArrayList, int i10, @Nullable zzts zzts) {
        this.zzc = copyOnWriteArrayList;
        this.zza = 0;
        this.zzb = zzts;
    }

    public final zzqt zza(int i10, @Nullable zzts zzts) {
        return new zzqt(this.zzc, 0, zzts);
    }

    public final void zzb(Handler handler, zzqu zzqu) {
        this.zzc.add(new zzqs(handler, zzqu));
    }

    public final void zzc(zzqu zzqu) {
        Iterator it = this.zzc.iterator();
        while (it.hasNext()) {
            zzqs zzqs = (zzqs) it.next();
            if (zzqs.zzb == zzqu) {
                this.zzc.remove(zzqs);
            }
        }
    }
}

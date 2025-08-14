package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import java.lang.reflect.InvocationTargetException;

public final class zzata extends zzatm {
    public zzata(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11) {
        super(zzary, "zmLnsak1Fo/LHy30EeWswBCxcOoFKuH08l3DkSTUgzb476o6nI+C8ZUC+d8tLJwZ", "sK9i540XcONymgaiZVMKYXr1VbNcwMhjwo2LFhhSCFg=", zzanv, i10, 3);
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        boolean booleanValue = ((Boolean) zzba.zzc().zzb(zzbbr.zzcw)).booleanValue();
        zzare zzare = new zzare((String) this.zzf.invoke((Object) null, new Object[]{this.zzb.zzb(), Boolean.valueOf(booleanValue)}));
        synchronized (this.zze) {
            this.zze.zzj(zzare.zza);
            this.zze.zzC(zzare.zzb);
        }
    }
}

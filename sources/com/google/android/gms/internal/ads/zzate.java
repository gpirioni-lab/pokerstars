package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzate extends zzatm {
    private final StackTraceElement[] zzi;

    public zzate(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11, StackTraceElement[] stackTraceElementArr) {
        super(zzary, "fxU2A2MjpZ4aJWGzXeMNURilSCaKosw3oXImrqnhSVmXB+tMi32JakdNlHCV3t0c", "+EF+l1eHEjuR445L5ETgD58eDQCcfhCypNm97kN1L/4=", zzanv, i10, 45);
        this.zzi = stackTraceElementArr;
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        Object obj = this.zzi;
        if (obj != null) {
            int i10 = 1;
            zzarp zzarp = new zzarp((String) this.zzf.invoke((Object) null, new Object[]{obj}));
            synchronized (this.zze) {
                this.zze.zzF(zzarp.zza.longValue());
                if (zzarp.zzb.booleanValue()) {
                    zzanv zzanv = this.zze;
                    if (true != zzarp.zzc.booleanValue()) {
                        i10 = 2;
                    }
                    zzanv.zzac(i10);
                } else {
                    this.zze.zzac(3);
                }
            }
        }
    }
}

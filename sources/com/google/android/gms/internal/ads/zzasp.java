package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzasp extends zzatm {
    private final long zzi;

    public zzasp(zzary zzary, String str, String str2, zzanv zzanv, long j10, int i10, int i11) {
        super(zzary, "MbAcGuLi+XGl3MsgqAiQYLikemL120ZFxn+dIhaD+rHWJuTeO/M8+1c58cczHjCs", "Eg2eC3eNesWzbAUINzxj1mXRcYgmzS654CxZFoVQbAM=", zzanv, i10, 25);
        this.zzi = j10;
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        long longValue = ((Long) this.zzf.invoke((Object) null, new Object[0])).longValue();
        synchronized (this.zze) {
            this.zze.zzt(longValue);
            long j10 = this.zzi;
            if (j10 != 0) {
                this.zze.zzT(longValue - j10);
                this.zze.zzU(this.zzi);
            }
        }
    }
}

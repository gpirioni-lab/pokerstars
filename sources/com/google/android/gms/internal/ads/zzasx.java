package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzasx extends zzatm {
    private final zzarb zzi;
    private final long zzj;
    private final long zzk;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzasx(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11, zzarb zzarb, long j10, long j11) {
        super(zzary, "KHu8Xbxzr2mu9S25CNgKE5zXBf18Zj2waiAPYoFRjyhOXCyg+mYLv2x/JjCH7GjX", "NOrE2caDXO4nkFR2Fjy7NgGPKtPlIg1WAorknI/US68=", zzanv, i10, 11);
        this.zzi = zzarb;
        this.zzj = j10;
        this.zzk = j11;
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzarb zzarb = this.zzi;
        if (zzarb != null) {
            zzaqz zzaqz = new zzaqz((String) this.zzf.invoke((Object) null, new Object[]{zzarb.zzb(), Long.valueOf(this.zzj), Long.valueOf(this.zzk)}));
            synchronized (this.zze) {
                this.zze.zzz(zzaqz.zza.longValue());
                if (zzaqz.zzb.longValue() >= 0) {
                    this.zze.zzQ(zzaqz.zzb.longValue());
                }
                if (zzaqz.zzc.longValue() >= 0) {
                    this.zze.zzf(zzaqz.zzc.longValue());
                }
            }
        }
    }
}

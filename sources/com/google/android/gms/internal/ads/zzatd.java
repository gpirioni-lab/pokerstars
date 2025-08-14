package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzatd extends zzatm {
    private final boolean zzi;

    public zzatd(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11) {
        super(zzary, "geU/I/uTOXqxXXxxH3B6ynfHIlx2RWpE/VU5AsRbtoXFRkvhLNXNLZCaFDUfdv6y", "1ZhioNexfONxLbr8oNixHPTbX/qv3RsJiyYoeeb0m+g=", zzanv, i10, 61);
        this.zzi = zzary.zzs();
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        long longValue = ((Long) this.zzf.invoke((Object) null, new Object[]{this.zzb.zzb(), Boolean.valueOf(this.zzi)})).longValue();
        synchronized (this.zze) {
            this.zze.zzE(longValue);
        }
    }
}

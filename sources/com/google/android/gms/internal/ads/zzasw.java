package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzasw extends zzatm {
    private final zzarq zzi;

    public zzasw(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11, zzarq zzarq) {
        super(zzary, "tfuuP59pzWN+H8zv1geT3jADiBKBGMQRjmCPoIvL5f45Lvl5qgJ0PgBqZF4WPnQj", "MIrDuKB7N0O22daoYjLtFOJg5TtVRHK1+0ktwmGNtdU=", zzanv, i10, 94);
        this.zzi = zzarq;
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        int intValue = ((Integer) this.zzf.invoke((Object) null, new Object[]{this.zzi.zza()})).intValue();
        synchronized (this.zze) {
            this.zze.zzae(zzaoj.zza(intValue));
        }
    }
}

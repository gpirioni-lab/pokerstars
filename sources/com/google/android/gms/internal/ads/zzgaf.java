package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class zzgaf {
    private static final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public static zzgae zza(String str) throws GeneralSecurityException {
        Iterator it = zza.iterator();
        while (it.hasNext()) {
            zzgae zzgae = (zzgae) it.next();
            if (zzgae.zza()) {
                return zzgae;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}

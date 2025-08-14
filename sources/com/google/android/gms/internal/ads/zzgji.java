package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

final class zzgji implements zzgap {
    /* access modifiers changed from: private */
    public static final Logger zza = Logger.getLogger(zzgji.class.getName());
    /* access modifiers changed from: private */
    public static final byte[] zzb = {0};
    private static final zzgji zzc = new zzgji();

    zzgji() {
    }

    public static void zze() throws GeneralSecurityException {
        zzgar.zzf(zzc);
    }

    public final Class zza() {
        return zzgag.class;
    }

    public final Class zzb() {
        return zzgag.class;
    }

    public final /* bridge */ /* synthetic */ Object zzc(zzgao zzgao) throws GeneralSecurityException {
        for (List it : zzgao.zzd()) {
            Iterator it2 = it.iterator();
            while (true) {
                if (it2.hasNext()) {
                    zzgak zzgak = (zzgak) it2.next();
                    if (zzgak.zzb() instanceof zzgje) {
                        zzgje zzgje = (zzgje) zzgak.zzb();
                        zzgpo zzb2 = zzgpo.zzb(zzgak.zzg());
                        if (!zzb2.equals(zzgje.zzc())) {
                            String valueOf = String.valueOf(zzgje.zzb());
                            String obj = zzgje.zzc().toString();
                            String obj2 = zzb2.toString();
                            throw new GeneralSecurityException("Mac Key with parameters " + valueOf + " has wrong output prefix (" + obj + ") instead of (" + obj2 + ")");
                        }
                    }
                }
            }
        }
        return new zzgjh(zzgao, (zzgjg) null);
    }
}

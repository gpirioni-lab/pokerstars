package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class zzgad {
    private final zzgnd zza;
    private final List zzb;
    private final zzgjt zzc;

    private zzgad(zzgnd zzgnd, List list) {
        this.zza = zzgnd;
        this.zzb = list;
        this.zzc = zzgjt.zza;
    }

    private zzgad(zzgnd zzgnd, List list, zzgjt zzgjt) {
        this.zza = zzgnd;
        this.zzb = list;
        this.zzc = zzgjt;
    }

    static final zzgad zza(zzgnd zzgnd) throws GeneralSecurityException {
        zzi(zzgnd);
        return new zzgad(zzgnd, zzh(zzgnd));
    }

    static final zzgad zzb(zzgnd zzgnd, zzgjt zzgjt) throws GeneralSecurityException {
        zzi(zzgnd);
        return new zzgad(zzgnd, zzh(zzgnd), zzgjt);
    }

    public static final zzgad zzc(zzgah zzgah) throws GeneralSecurityException {
        zzgaa zzgaa = new zzgaa();
        zzfzy zzfzy = new zzfzy(zzgah, (zzfzx) null);
        zzfzy.zze();
        zzfzy.zzd();
        zzgaa.zza(zzfzy);
        return zzgaa.zzb();
    }

    private static zzghc zzf(zzgnc zzgnc) {
        Integer num;
        int zza2 = zzgnc.zza();
        if (zzgnc.zzf() == zzgnw.RAW) {
            num = null;
        } else {
            num = Integer.valueOf(zza2);
        }
        try {
            return zzghc.zza(zzgnc.zzc().zzg(), zzgnc.zzc().zzf(), zzgnc.zzc().zzc(), zzgnc.zzf(), num);
        } catch (GeneralSecurityException e10) {
            throw new zzghp("Creating a protokey serialization failed", e10);
        }
    }

    private static Object zzg(zzgfl zzgfl, zzgnc zzgnc, Class cls) throws GeneralSecurityException {
        try {
            zzgmq zzc2 = zzgnc.zzc();
            int i10 = zzgar.zza;
            return zzgar.zzc(zzc2.zzg(), zzc2.zzf(), cls);
        } catch (GeneralSecurityException e10) {
            if (e10.getMessage().contains("No key manager found for key type ") || e10.getMessage().contains(" not supported by key manager of type ")) {
                return null;
            }
            throw e10;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    private static List zzh(zzgnd zzgnd) {
        zzfzu zzfzu;
        boolean z10;
        ArrayList arrayList = new ArrayList(zzgnd.zza());
        for (zzgnc zzgnc : zzgnd.zzh()) {
            int zza2 = zzgnc.zza();
            try {
                zzfzp zza3 = zzggi.zzc().zza(zzf(zzgnc), zzgas.zza());
                int zzk = zzgnc.zzk() - 2;
                if (zzk == 1) {
                    zzfzu = zzfzu.zza;
                } else if (zzk == 2) {
                    zzfzu = zzfzu.zzb;
                } else if (zzk == 3) {
                    zzfzu = zzfzu.zzc;
                } else {
                    throw new GeneralSecurityException("Unknown key status");
                }
                zzfzu zzfzu2 = zzfzu;
                if (zza2 == zzgnd.zzc()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                arrayList.add(new zzgac(zza3, zzfzu2, zza2, z10, (zzgab) null));
            } catch (GeneralSecurityException unused) {
                arrayList.add((Object) null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static void zzi(zzgnd zzgnd) throws GeneralSecurityException {
        if (zzgnd == null || zzgnd.zza() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    private static final Object zzj(zzgfl zzgfl, zzfzp zzfzp, Class cls) throws GeneralSecurityException {
        try {
            return zzggg.zza().zzc(zzfzp, cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    public final String toString() {
        zzgnd zzgnd = this.zza;
        Charset charset = zzgat.zza;
        zzgnf zza2 = zzgni.zza();
        zza2.zzb(zzgnd.zzc());
        for (zzgnc zzgnc : zzgnd.zzh()) {
            zzgng zza3 = zzgnh.zza();
            zza3.zzc(zzgnc.zzc().zzg());
            zza3.zzd(zzgnc.zzk());
            zza3.zzb(zzgnc.zzf());
            zza3.zza(zzgnc.zza());
            zza2.zza((zzgnh) zza3.zzal());
        }
        return ((zzgni) zza2.zzal()).toString();
    }

    /* access modifiers changed from: package-private */
    public final zzgnd zzd() {
        return this.zza;
    }

    public final Object zze(zzfzm zzfzm, Class cls) throws GeneralSecurityException {
        Object obj;
        boolean z10;
        Class zzb2 = zzgar.zzb(cls);
        if (zzb2 != null) {
            zzgnd zzgnd = this.zza;
            Charset charset = zzgat.zza;
            int zzc2 = zzgnd.zzc();
            int i10 = 0;
            boolean z11 = false;
            boolean z12 = true;
            for (zzgnc zzgnc : zzgnd.zzh()) {
                if (zzgnc.zzk() == 3) {
                    if (!zzgnc.zzj()) {
                        throw new GeneralSecurityException(String.format("key %d has no key data", new Object[]{Integer.valueOf(zzgnc.zza())}));
                    } else if (zzgnc.zzf() == zzgnw.UNKNOWN_PREFIX) {
                        throw new GeneralSecurityException(String.format("key %d has unknown prefix", new Object[]{Integer.valueOf(zzgnc.zza())}));
                    } else if (zzgnc.zzk() != 2) {
                        if (zzgnc.zza() == zzc2) {
                            if (!z11) {
                                z11 = true;
                            } else {
                                throw new GeneralSecurityException("keyset contains multiple primary keys");
                            }
                        }
                        if (zzgnc.zzc().zzc() != zzgmp.ASYMMETRIC_PUBLIC) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        z12 &= z10;
                        i10++;
                    } else {
                        throw new GeneralSecurityException(String.format("key %d has unknown status", new Object[]{Integer.valueOf(zzgnc.zza())}));
                    }
                }
            }
            if (i10 == 0) {
                throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
            } else if (z11 || z12) {
                zzgaj zzgaj = new zzgaj(zzb2, (zzgai) null);
                zzgaj.zzc(this.zzc);
                for (int i11 = 0; i11 < this.zza.zza(); i11++) {
                    zzgnc zze = this.zza.zze(i11);
                    if (zze.zzk() == 3) {
                        zzgfl zzgfl = (zzgfl) zzfzm;
                        Object zzg = zzg(zzgfl, zze, zzb2);
                        if (this.zzb.get(i11) != null) {
                            obj = zzj(zzgfl, ((zzgac) this.zzb.get(i11)).zza(), zzb2);
                        } else {
                            obj = null;
                        }
                        if (obj == null && zzg == null) {
                            throw new GeneralSecurityException("Unable to get primitive " + zzb2.toString() + " for key of type " + zze.zzc().zzg());
                        } else if (zze.zza() == this.zza.zzc()) {
                            zzgaj.zzb(obj, zzg, zze);
                        } else {
                            zzgaj.zza(obj, zzg, zze);
                        }
                    }
                }
                return zzggg.zza().zzd(zzgaj.zzd(), cls);
            } else {
                throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
            }
        } else {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
        }
    }
}

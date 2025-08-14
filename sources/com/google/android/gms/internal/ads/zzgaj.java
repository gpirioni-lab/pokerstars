package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class zzgaj {
    private final Class zza;
    private ConcurrentMap zzb = new ConcurrentHashMap();
    private final List zzc = new ArrayList();
    private zzgak zzd;
    private zzgjt zze;

    /* synthetic */ zzgaj(Class cls, zzgai zzgai) {
        this.zza = cls;
        this.zze = zzgjt.zza;
    }

    private final zzgaj zze(Object obj, Object obj2, zzgnc zzgnc, boolean z10) throws GeneralSecurityException {
        byte[] bArr;
        if (this.zzb == null) {
            throw new IllegalStateException("addPrimitive cannot be called after build");
        } else if (obj == null && obj2 == null) {
            throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
        } else if (zzgnc.zzk() == 3) {
            Integer valueOf = Integer.valueOf(zzgnc.zza());
            if (zzgnc.zzf() == zzgnw.RAW) {
                valueOf = null;
            }
            zzfzp zza2 = zzggi.zzc().zza(zzghc.zza(zzgnc.zzc().zzg(), zzgnc.zzc().zzf(), zzgnc.zzc().zzc(), zzgnc.zzf(), valueOf), zzgas.zza());
            int ordinal = zzgnc.zzf().ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        bArr = zzfzn.zza;
                    } else if (ordinal != 4) {
                        throw new GeneralSecurityException("unknown output prefix type");
                    }
                }
                bArr = ByteBuffer.allocate(5).put((byte) 0).putInt(zzgnc.zza()).array();
            } else {
                bArr = ByteBuffer.allocate(5).put((byte) 1).putInt(zzgnc.zza()).array();
            }
            zzgak zzgak = new zzgak(obj, obj2, bArr, zzgnc.zzk(), zzgnc.zzf(), zzgnc.zza(), zzgnc.zzc().zzg(), zza2);
            ConcurrentMap concurrentMap = this.zzb;
            List list = this.zzc;
            ArrayList arrayList = new ArrayList();
            arrayList.add(zzgak);
            zzgam zzgam = new zzgam(zzgak.zzg(), (zzgal) null);
            List list2 = (List) concurrentMap.put(zzgam, Collections.unmodifiableList(arrayList));
            if (list2 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(list2);
                arrayList2.add(zzgak);
                concurrentMap.put(zzgam, Collections.unmodifiableList(arrayList2));
            }
            list.add(zzgak);
            if (z10) {
                if (this.zzd == null) {
                    this.zzd = zzgak;
                } else {
                    throw new IllegalStateException("you cannot set two primary primitives");
                }
            }
            return this;
        } else {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
    }

    public final zzgaj zza(Object obj, Object obj2, zzgnc zzgnc) throws GeneralSecurityException {
        zze(obj, obj2, zzgnc, false);
        return this;
    }

    public final zzgaj zzb(Object obj, Object obj2, zzgnc zzgnc) throws GeneralSecurityException {
        zze(obj, obj2, zzgnc, true);
        return this;
    }

    public final zzgaj zzc(zzgjt zzgjt) {
        if (this.zzb != null) {
            this.zze = zzgjt;
            return this;
        }
        throw new IllegalStateException("setAnnotations cannot be called after build");
    }

    public final zzgao zzd() throws GeneralSecurityException {
        ConcurrentMap concurrentMap = this.zzb;
        if (concurrentMap != null) {
            zzgao zzgao = new zzgao(concurrentMap, this.zzc, this.zzd, this.zze, this.zza, (zzgan) null);
            this.zzb = null;
            return zzgao;
        }
        throw new IllegalStateException("build cannot be called twice");
    }
}

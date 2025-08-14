package com.google.android.gms.tagmanager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzan;
import com.google.android.gms.internal.gtm.zzaq;
import com.google.android.gms.internal.gtm.zzat;
import com.google.android.gms.internal.gtm.zzb;
import com.google.android.gms.internal.gtm.zzrr;
import com.google.android.gms.internal.gtm.zzrv;
import com.google.android.gms.internal.gtm.zzrz;
import com.google.android.gms.internal.gtm.zzsd;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

@VisibleForTesting
final class zzet {
    private static final zzdr zza = new zzdr(zzfu.zza(), true);
    private final zzrv zzb;
    private final Map zzc;
    private final Map zzd;
    private final Map zze;
    private final Set zzf;
    private final DataLayer zzg;
    private final Map zzh;
    private volatile String zzi;
    private int zzj;
    private final zzdk zzk;
    private final zzda zzl = zzr.zza(1048576, new zzem(this));
    private final zzda zzm = zzr.zza(1048576, new zzen(this));

    public zzet(Context context, zzrv zzrv, DataLayer dataLayer, zzap zzap, zzap zzap2, zzdk zzdk) {
        this.zzb = zzrv;
        HashSet<zzrz> hashSet = new HashSet<>(zzrv.zzc());
        this.zzf = hashSet;
        this.zzg = dataLayer;
        this.zzk = zzdk;
        HashMap hashMap = new HashMap();
        this.zzc = hashMap;
        zzj(hashMap, new zzo(context));
        zzj(hashMap, new zzaq(zzap2));
        zzj(hashMap, new zzbe(dataLayer));
        zzj(hashMap, new zzfv(context, dataLayer));
        HashMap hashMap2 = new HashMap();
        this.zzd = hashMap2;
        zzj(hashMap2, new zzan());
        zzj(hashMap2, new zzbq());
        zzj(hashMap2, new zzbr());
        zzj(hashMap2, new zzbv());
        zzj(hashMap2, new zzbw());
        zzj(hashMap2, new zzdc());
        zzj(hashMap2, new zzdd());
        zzj(hashMap2, new zzed());
        zzj(hashMap2, new zzfj());
        HashMap hashMap3 = new HashMap();
        this.zze = hashMap3;
        zzj(hashMap3, new zze(zzd.zzb(context)));
        zzj(hashMap3, new zzf(zzd.zzb(context)));
        zzj(hashMap3, new zzh(context));
        zzj(hashMap3, new zzi(context));
        zzj(hashMap3, new zzj(context));
        zzj(hashMap3, new zzk(context));
        zzj(hashMap3, new zzl(context));
        zzj(hashMap3, new zzs());
        zzj(hashMap3, new zzam(zzrv.zzb()));
        zzj(hashMap3, new zzaq(zzap));
        zzj(hashMap3, new zzax(dataLayer));
        zzj(hashMap3, new zzbh(context));
        zzj(hashMap3, new zzbi());
        zzj(hashMap3, new zzbp());
        zzj(hashMap3, new zzbs(this));
        zzj(hashMap3, new zzbx());
        zzj(hashMap3, new zzby());
        zzj(hashMap3, new zzcv(context));
        zzj(hashMap3, new zzcx());
        zzj(hashMap3, new zzdb());
        zzj(hashMap3, new zzdh());
        zzj(hashMap3, new zzdi(context));
        zzj(hashMap3, new zzds());
        zzj(hashMap3, new zzdw());
        zzj(hashMap3, new zzea());
        zzj(hashMap3, new zzec());
        zzj(hashMap3, new zzee(context));
        zzj(hashMap3, new zzeu());
        zzj(hashMap3, new zzev());
        zzj(hashMap3, new zzfp());
        zzj(hashMap3, new zzfw());
        this.zzh = new HashMap();
        for (zzrz zzrz : hashSet) {
            for (int i10 = 0; i10 < zzrz.zza().size(); i10++) {
                zzrr zzrr = (zzrr) zzrz.zza().get(i10);
                zzes zzg2 = zzg(this.zzh, zzh(zzrr));
                zzg2.zzk(zzrz);
                zzg2.zzg(zzrz, zzrr);
                zzg2.zzh(zzrz, mpsrvConstants.PYRStatusUnknown);
            }
            for (int i11 = 0; i11 < zzrz.zzf().size(); i11++) {
                zzrr zzrr2 = (zzrr) zzrz.zzf().get(i11);
                zzes zzg3 = zzg(this.zzh, zzh(zzrr2));
                zzg3.zzk(zzrz);
                zzg3.zzi(zzrz, zzrr2);
                zzg3.zzj(zzrz, mpsrvConstants.PYRStatusUnknown);
            }
        }
        for (Map.Entry entry : this.zzb.zzd().entrySet()) {
            for (zzrr zzrr3 : (List) entry.getValue()) {
                if (!zzfu.zzf(zzfu.zzk((zzam) zzrr3.zzc().get(zzb.NOT_DEFAULT_MACRO.toString()))).booleanValue()) {
                    zzg(this.zzh, (String) entry.getKey()).zzl(zzrr3);
                }
            }
        }
    }

    private static zzes zzg(Map map, String str) {
        zzes zzes = (zzes) map.get(str);
        if (zzes != null) {
            return zzes;
        }
        zzes zzes2 = new zzes();
        map.put(str, zzes2);
        return zzes2;
    }

    private static String zzh(zzrr zzrr) {
        return zzfu.zzm(zzfu.zzk((zzam) zzrr.zzc().get(zzb.INSTANCE_NAME.toString())));
    }

    private final String zzi() {
        if (this.zzj <= 1) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toString(this.zzj));
        for (int i10 = 2; i10 < this.zzj; i10++) {
            sb2.append(' ');
        }
        sb2.append(": ");
        return sb2.toString();
    }

    private static void zzj(Map map, zzbt zzbt) {
        if (!map.containsKey(zzbt.zze())) {
            map.put(zzbt.zze(), zzbt);
            return;
        }
        throw new IllegalArgumentException("Duplicate function type name: ".concat(String.valueOf(zzbt.zze())));
    }

    private final void zzk(zzam zzam, Set set) {
        zzdr zzo;
        if (zzam != null && (zzo = zzo(zzam, set, new zzdp())) != zza) {
            Object zzk2 = zzfu.zzk((zzam) zzo.zza());
            if (zzk2 instanceof Map) {
                this.zzg.push((Map) zzk2);
            } else if (zzk2 instanceof List) {
                for (Object next : (List) zzk2) {
                    if (next instanceof Map) {
                        this.zzg.push((Map) next);
                    } else {
                        Log.w("GoogleTagManager", "pushAfterEvaluate: value not a Map");
                    }
                }
            } else {
                Log.w("GoogleTagManager", "pushAfterEvaluate: value not a Map or List");
            }
        }
    }

    private final zzdr zzl(Set set, Set set2, zzeq zzeq, zzdo zzdo) {
        boolean z10;
        zzdr zzdr;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator it = set.iterator();
        while (true) {
            boolean z11 = true;
            while (true) {
                if (it.hasNext()) {
                    zzrz zzrz = (zzrz) it.next();
                    zzdn zzdn = new zzdn();
                    Iterator it2 = zzrz.zzd().iterator();
                    while (true) {
                        boolean z12 = true;
                        while (true) {
                            if (!it2.hasNext()) {
                                Iterator it3 = zzrz.zze().iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        Boolean bool = Boolean.TRUE;
                                        zzfu.zzb(bool);
                                        zzdr = new zzdr(bool, z10);
                                        break;
                                    }
                                    zzdr zzf2 = zzf((zzrr) it3.next(), set2, new zzdm());
                                    if (!((Boolean) zzf2.zza()).booleanValue()) {
                                        Boolean bool2 = Boolean.FALSE;
                                        zzfu.zzb(bool2);
                                        zzdr = new zzdr(bool2, zzf2.zzb());
                                        break;
                                    } else if (!z10 || !zzf2.zzb()) {
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                }
                            } else {
                                zzdr zzf3 = zzf((zzrr) it2.next(), set2, new zzdm());
                                if (((Boolean) zzf3.zza()).booleanValue()) {
                                    Boolean bool3 = Boolean.FALSE;
                                    zzfu.zzb(bool3);
                                    zzdr = new zzdr(bool3, zzf3.zzb());
                                    break;
                                } else if (!z10 || !zzf3.zzb()) {
                                    z12 = false;
                                }
                            }
                        }
                    }
                    if (((Boolean) zzdr.zza()).booleanValue()) {
                        zzeq.zza(zzrz, hashSet, hashSet2, zzdn);
                    }
                    if (!z11 || !zzdr.zzb()) {
                        z11 = false;
                    }
                } else {
                    hashSet.removeAll(hashSet2);
                    return new zzdr(hashSet, z11);
                }
            }
        }
    }

    private final zzdr zzm(String str, Set set, zzdl zzdl) {
        zzrr zzrr;
        boolean z10 = true;
        this.zzj++;
        zzer zzer = (zzer) this.zzm.zza(str);
        if (zzer == null) {
            zzes zzes = (zzes) this.zzh.get(str);
            if (zzes == null) {
                Log.e("GoogleTagManager", zzi() + "Invalid macro: " + str);
                this.zzj = this.zzj + -1;
                return zza;
            }
            zzdr zzl2 = zzl(zzes.zzf(), set, new zzeo(this, zzes.zzc(), zzes.zzb(), zzes.zze(), zzes.zzd()), new zzdo());
            if (((Set) zzl2.zza()).isEmpty()) {
                zzrr = zzes.zza();
            } else {
                if (((Set) zzl2.zza()).size() > 1) {
                    Log.w("GoogleTagManager", zzi() + "Multiple macros active for macroName " + str);
                }
                zzrr = (zzrr) ((Set) zzl2.zza()).iterator().next();
            }
            if (zzrr == null) {
                this.zzj--;
                return zza;
            }
            zzdr zzn = zzn(this.zze, zzrr, set, new zzdm());
            if (!zzl2.zzb() || !zzn.zzb()) {
                z10 = false;
            }
            zzdr zzdr = zza;
            if (zzn != zzdr) {
                zzdr = new zzdr((zzam) zzn.zza(), z10);
            }
            zzam zza2 = zzrr.zza();
            if (zzdr.zzb()) {
                this.zzm.zzb(str, new zzer(zzdr, zza2));
            }
            zzk(zza2, set);
            this.zzj--;
            return zzdr;
        }
        zzk(zzer.zzb(), set);
        this.zzj--;
        return zzer.zzc();
    }

    private final zzdr zzn(Map map, zzrr zzrr, Set set, zzdm zzdm) {
        zzam zzam = (zzam) zzrr.zzc().get(zzb.FUNCTION.toString());
        if (zzam == null) {
            Log.e("GoogleTagManager", "No function id in properties");
            return zza;
        }
        String zzo = zzam.zzo();
        zzbt zzbt = (zzbt) map.get(zzo);
        if (zzbt == null) {
            Log.e("GoogleTagManager", String.valueOf(zzo).concat(" has no backing implementation."));
            return zza;
        }
        zzdr zzdr = (zzdr) this.zzl.zza(zzrr);
        if (zzdr != null) {
            return zzdr;
        }
        HashMap hashMap = new HashMap();
        boolean z10 = true;
        boolean z11 = true;
        for (Map.Entry entry : zzrr.zzc().entrySet()) {
            String str = (String) entry.getKey();
            zzam zzam2 = (zzam) entry.getValue();
            zzdr zzo2 = zzo((zzam) entry.getValue(), set, new zzdp());
            zzdr zzdr2 = zza;
            if (zzo2 == zzdr2) {
                return zzdr2;
            }
            if (zzo2.zzb()) {
                zzrr.zzd((String) entry.getKey(), (zzam) zzo2.zza());
            } else {
                z11 = false;
            }
            hashMap.put((String) entry.getKey(), (zzam) zzo2.zza());
        }
        if (!zzbt.zzg(hashMap.keySet())) {
            String obj = zzbt.zzf().toString();
            String valueOf = String.valueOf(hashMap.keySet());
            Log.e("GoogleTagManager", "Incorrect keys for function " + zzo + " required " + obj + " had " + valueOf);
            return zza;
        }
        if (!z11 || !zzbt.zzb()) {
            z10 = false;
        }
        zzdr zzdr3 = new zzdr(zzbt.zza(hashMap), z10);
        if (z10) {
            this.zzl.zzb(zzrr, zzdr3);
        }
        zzam zzam3 = (zzam) zzdr3.zza();
        return zzdr3;
    }

    private final zzdr zzo(zzam zzam, Set set, zzdp zzdp) {
        if (!zzam.zzP()) {
            return new zzdr(zzam, true);
        }
        zzat zzat = zzat.STRING;
        int ordinal = zzam.zzh().ordinal();
        if (ordinal == 1) {
            zzan zzan = (zzan) zzsd.zza(zzam).zzZ();
            zzan.zzj();
            for (int i10 = 0; i10 < zzam.zza(); i10++) {
                zzdr zzo = zzo(zzam.zzk(i10), set, new zzdp());
                zzdr zzdr = zza;
                if (zzo == zzdr) {
                    return zzdr;
                }
                zzan.zze((zzam) zzo.zza());
            }
            return new zzdr((zzam) zzan.zzD(), false);
        } else if (ordinal == 2) {
            zzan zzan2 = (zzan) zzsd.zza(zzam).zzZ();
            if (zzam.zzc() != zzam.zzd()) {
                Log.e("GoogleTagManager", "Invalid serving value: ".concat(zzam.toString()));
                return zza;
            }
            zzan2.zzk();
            zzan2.zzl();
            for (int i11 = 0; i11 < zzam.zzc(); i11++) {
                zzdr zzo2 = zzo(zzam.zzl(i11), set, new zzdp());
                zzdr zzo3 = zzo(zzam.zzm(i11), set, new zzdp());
                zzdr zzdr2 = zza;
                if (zzo2 == zzdr2 || zzo3 == zzdr2) {
                    return zzdr2;
                }
                zzan2.zzf((zzam) zzo2.zza());
                zzan2.zzg((zzam) zzo3.zza());
            }
            return new zzdr((zzam) zzan2.zzD(), false);
        } else if (ordinal != 3) {
            if (ordinal != 6) {
                Log.e("GoogleTagManager", "Unknown type: ".concat(String.valueOf(zzam.zzh())));
                return zza;
            }
            zzan zzan3 = (zzan) zzsd.zza(zzam).zzZ();
            zzan3.zzm();
            for (int i12 = 0; i12 < zzam.zze(); i12++) {
                zzdr zzo4 = zzo(zzam.zzn(i12), set, new zzdp());
                zzdr zzdr3 = zza;
                if (zzo4 == zzdr3) {
                    return zzdr3;
                }
                zzan3.zzh((zzam) zzo4.zza());
            }
            return new zzdr((zzam) zzan3.zzD(), false);
        } else if (set.contains(zzam.zzp())) {
            Log.e("GoogleTagManager", "Macro cycle detected.  Current macro reference: " + zzam.zzp() + ".  Previous macro references: " + set.toString() + ".");
            return zza;
        } else {
            set.add(zzam.zzp());
            zzdr zzm2 = zzm(zzam.zzp(), set, new zzdl());
            for (zzaq zzaq : (zzaq[]) zzam.zzr().toArray(new zzaq[0])) {
                if (!(zzfu.zzk((zzam) zzm2.zza()) instanceof String)) {
                    Log.e("GoogleTagManager", "Escaping can only be applied to strings.");
                } else {
                    zzaq zzaq2 = zzaq.ESCAPE_HTML;
                    if (zzaq.ordinal() == 11) {
                        try {
                            zzm2 = new zzdr(zzfu.zzb(zzfx.zza(zzfu.zzm(zzfu.zzk((zzam) zzm2.zza())))), zzm2.zzb());
                        } catch (UnsupportedEncodingException e10) {
                            Log.e("GoogleTagManager", "Escape URI: unsupported encoding", e10);
                        }
                    }
                }
            }
            set.remove(zzam.zzp());
            return zzm2;
        }
    }

    public final zzdr zza(String str) {
        this.zzj = 0;
        return zzm(str, new HashSet(), new zzdl());
    }

    /* access modifiers changed from: package-private */
    public final synchronized String zzb() {
        return this.zzi;
    }

    public final synchronized void zzc(String str) {
        zzd(str);
        for (zzrr zzn : (Set) zzl(this.zzf, new HashSet(), new zzep(this), new zzdo()).zza()) {
            zzn(this.zzc, zzn, new HashSet(), new zzdm());
        }
        zzd((String) null);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final synchronized void zzd(String str) {
        this.zzi = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.util.Map} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zze(java.util.List r14) {
        /*
            r13 = this;
            monitor-enter(r13)
            java.util.Iterator r14 = r14.iterator()     // Catch:{ all -> 0x0198 }
        L_0x0005:
            boolean r0 = r14.hasNext()     // Catch:{ all -> 0x0198 }
            if (r0 == 0) goto L_0x0196
            java.lang.Object r0 = r14.next()     // Catch:{ all -> 0x0198 }
            com.google.android.gms.internal.gtm.zzai r0 = (com.google.android.gms.internal.gtm.zzai) r0     // Catch:{ all -> 0x0198 }
            boolean r1 = r0.zzf()     // Catch:{ all -> 0x0198 }
            if (r1 == 0) goto L_0x0185
            java.lang.String r1 = r0.zzd()     // Catch:{ all -> 0x0198 }
            java.lang.String r2 = "gaExperiment:"
            boolean r1 = r1.startsWith(r2)     // Catch:{ all -> 0x0198 }
            if (r1 != 0) goto L_0x0025
            goto L_0x0185
        L_0x0025:
            com.google.android.gms.tagmanager.DataLayer r1 = r13.zzg     // Catch:{ all -> 0x0198 }
            boolean r2 = r0.zze()     // Catch:{ all -> 0x0198 }
            if (r2 != 0) goto L_0x0035
            java.lang.String r0 = "GoogleTagManager"
            java.lang.String r1 = "supplemental missing experimentSupplemental"
            android.util.Log.w(r0, r1)     // Catch:{ all -> 0x0198 }
            goto L_0x0005
        L_0x0035:
            com.google.android.gms.internal.gtm.zzy r2 = r0.zza()     // Catch:{ all -> 0x0198 }
            java.util.List r2 = r2.zze()     // Catch:{ all -> 0x0198 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0198 }
        L_0x0041:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x0198 }
            if (r3 == 0) goto L_0x0059
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x0198 }
            com.google.android.gms.internal.gtm.zzam r3 = (com.google.android.gms.internal.gtm.zzam) r3     // Catch:{ all -> 0x0198 }
            java.lang.Object r3 = com.google.android.gms.tagmanager.zzfu.zzk(r3)     // Catch:{ all -> 0x0198 }
            java.lang.String r3 = com.google.android.gms.tagmanager.zzfu.zzm(r3)     // Catch:{ all -> 0x0198 }
            r1.zzd(r3)     // Catch:{ all -> 0x0198 }
            goto L_0x0041
        L_0x0059:
            com.google.android.gms.internal.gtm.zzy r2 = r0.zza()     // Catch:{ all -> 0x0198 }
            java.util.List r2 = r2.zzf()     // Catch:{ all -> 0x0198 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0198 }
        L_0x0065:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x0198 }
            r4 = 0
            if (r3 == 0) goto L_0x00a3
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x0198 }
            com.google.android.gms.internal.gtm.zzam r3 = (com.google.android.gms.internal.gtm.zzam) r3     // Catch:{ all -> 0x0198 }
            java.lang.Object r3 = com.google.android.gms.tagmanager.zzfu.zzk(r3)     // Catch:{ all -> 0x0198 }
            boolean r5 = r3 instanceof java.util.Map     // Catch:{ all -> 0x0198 }
            if (r5 != 0) goto L_0x009a
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x0198 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0198 }
            r5.<init>()     // Catch:{ all -> 0x0198 }
            java.lang.String r6 = "value: "
            r5.append(r6)     // Catch:{ all -> 0x0198 }
            r5.append(r3)     // Catch:{ all -> 0x0198 }
            java.lang.String r3 = " is not a map value, ignored."
            r5.append(r3)     // Catch:{ all -> 0x0198 }
            java.lang.String r3 = r5.toString()     // Catch:{ all -> 0x0198 }
            java.lang.String r5 = "GoogleTagManager"
            android.util.Log.w(r5, r3)     // Catch:{ all -> 0x0198 }
            goto L_0x009d
        L_0x009a:
            r4 = r3
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ all -> 0x0198 }
        L_0x009d:
            if (r4 == 0) goto L_0x0065
            r1.push(r4)     // Catch:{ all -> 0x0198 }
            goto L_0x0065
        L_0x00a3:
            com.google.android.gms.internal.gtm.zzy r0 = r0.zza()     // Catch:{ all -> 0x0198 }
            java.util.List r0 = r0.zzd()     // Catch:{ all -> 0x0198 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0198 }
        L_0x00af:
            boolean r2 = r0.hasNext()     // Catch:{ all -> 0x0198 }
            if (r2 == 0) goto L_0x0005
            java.lang.Object r2 = r0.next()     // Catch:{ all -> 0x0198 }
            com.google.android.gms.internal.gtm.zzw r2 = (com.google.android.gms.internal.gtm.zzw) r2     // Catch:{ all -> 0x0198 }
            boolean r3 = r2.zzh()     // Catch:{ all -> 0x0198 }
            if (r3 != 0) goto L_0x00c9
            java.lang.String r2 = "GoogleTagManager"
            java.lang.String r3 = "GaExperimentRandom: No key"
            android.util.Log.w(r2, r3)     // Catch:{ all -> 0x0198 }
            goto L_0x00af
        L_0x00c9:
            java.lang.String r3 = r2.zzf()     // Catch:{ all -> 0x0198 }
            java.lang.Object r3 = r1.get(r3)     // Catch:{ all -> 0x0198 }
            boolean r5 = r3 instanceof java.lang.Number     // Catch:{ all -> 0x0198 }
            if (r5 != 0) goto L_0x00d7
            r5 = r4
            goto L_0x00e2
        L_0x00d7:
            r5 = r3
            java.lang.Number r5 = (java.lang.Number) r5     // Catch:{ all -> 0x0198 }
            long r5 = r5.longValue()     // Catch:{ all -> 0x0198 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0198 }
        L_0x00e2:
            long r6 = r2.zzd()     // Catch:{ all -> 0x0198 }
            long r8 = r2.zzc()     // Catch:{ all -> 0x0198 }
            boolean r10 = r2.zzg()     // Catch:{ all -> 0x0198 }
            if (r10 == 0) goto L_0x0102
            if (r5 == 0) goto L_0x0102
            long r10 = r5.longValue()     // Catch:{ all -> 0x0198 }
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 < 0) goto L_0x0102
            long r10 = r5.longValue()     // Catch:{ all -> 0x0198 }
            int r5 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r5 <= 0) goto L_0x0118
        L_0x0102:
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 > 0) goto L_0x017c
            long r8 = r8 - r6
            double r10 = java.lang.Math.random()     // Catch:{ all -> 0x0198 }
            double r8 = (double) r8     // Catch:{ all -> 0x0198 }
            double r10 = r10 * r8
            double r5 = (double) r6     // Catch:{ all -> 0x0198 }
            double r10 = r10 + r5
            long r5 = java.lang.Math.round(r10)     // Catch:{ all -> 0x0198 }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0198 }
        L_0x0118:
            java.lang.String r5 = r2.zzf()     // Catch:{ all -> 0x0198 }
            r1.zzd(r5)     // Catch:{ all -> 0x0198 }
            java.lang.String r5 = r2.zzf()     // Catch:{ all -> 0x0198 }
            java.util.Map r3 = r1.zza(r5, r3)     // Catch:{ all -> 0x0198 }
            long r5 = r2.zza()     // Catch:{ all -> 0x0198 }
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 <= 0) goto L_0x0177
            java.lang.String r5 = "gtm"
            boolean r5 = r3.containsKey(r5)     // Catch:{ all -> 0x0198 }
            if (r5 != 0) goto L_0x0156
            java.lang.String r5 = "lifetime"
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch:{ all -> 0x0198 }
            r7 = 0
            r6[r7] = r5     // Catch:{ all -> 0x0198 }
            r5 = 1
            long r7 = r2.zza()     // Catch:{ all -> 0x0198 }
            java.lang.Long r2 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0198 }
            r6[r5] = r2     // Catch:{ all -> 0x0198 }
            java.util.Map r2 = com.google.android.gms.tagmanager.DataLayer.mapOf(r6)     // Catch:{ all -> 0x0198 }
            java.lang.String r5 = "gtm"
            r3.put(r5, r2)     // Catch:{ all -> 0x0198 }
            goto L_0x0177
        L_0x0156:
            java.lang.String r5 = "gtm"
            java.lang.Object r5 = r3.get(r5)     // Catch:{ all -> 0x0198 }
            boolean r6 = r5 instanceof java.util.Map     // Catch:{ all -> 0x0198 }
            if (r6 == 0) goto L_0x0170
            java.util.Map r5 = (java.util.Map) r5     // Catch:{ all -> 0x0198 }
            long r6 = r2.zza()     // Catch:{ all -> 0x0198 }
            java.lang.Long r2 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x0198 }
            java.lang.String r6 = "lifetime"
            r5.put(r6, r2)     // Catch:{ all -> 0x0198 }
            goto L_0x0177
        L_0x0170:
            java.lang.String r2 = "GoogleTagManager"
            java.lang.String r5 = "GaExperimentRandom: gtm not a map"
            android.util.Log.w(r2, r5)     // Catch:{ all -> 0x0198 }
        L_0x0177:
            r1.push(r3)     // Catch:{ all -> 0x0198 }
            goto L_0x00af
        L_0x017c:
            java.lang.String r2 = "GoogleTagManager"
            java.lang.String r3 = "GaExperimentRandom: random range invalid"
            android.util.Log.w(r2, r3)     // Catch:{ all -> 0x0198 }
            goto L_0x00af
        L_0x0185:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x0198 }
            java.lang.String r1 = "Ignored supplemental: "
            com.google.android.gms.tagmanager.zzbf r2 = com.google.android.gms.tagmanager.zzdg.zzb     // Catch:{ all -> 0x0198 }
            java.lang.String r0 = r1.concat(r0)     // Catch:{ all -> 0x0198 }
            r2.zzd(r0)     // Catch:{ all -> 0x0198 }
            goto L_0x0005
        L_0x0196:
            monitor-exit(r13)
            return
        L_0x0198:
            r14 = move-exception
            monitor-exit(r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzet.zze(java.util.List):void");
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final zzdr zzf(zzrr zzrr, Set set, zzdm zzdm) {
        zzdr zzn = zzn(this.zzd, zzrr, set, zzdm);
        Boolean zzf2 = zzfu.zzf(zzfu.zzk((zzam) zzn.zza()));
        zzfu.zzb(zzf2);
        return new zzdr(zzf2, zzn.zzb());
    }
}

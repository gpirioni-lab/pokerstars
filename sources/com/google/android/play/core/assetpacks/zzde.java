package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.play.core.assetpacks.model.AssetPackStatus;
import com.google.android.play.core.assetpacks.model.zzb;
import com.google.android.play.core.internal.zzag;
import com.google.android.play.core.internal.zzco;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

final class zzde {
    private static final zzag zza = new zzag("ExtractorSessionStoreView");
    private final zzbh zzb;
    private final zzco zzc;
    private final zzco zzd;
    private final zzco zze;
    private final Map zzf = new HashMap();
    private final ReentrantLock zzg = new ReentrantLock();

    zzde(zzbh zzbh, zzco zzco, zzco zzco2, zzco zzco3) {
        this.zzb = zzbh;
        this.zzc = zzco;
        this.zzd = zzco2;
        this.zze = zzco3;
    }

    private final zzdb zzq(int i10) {
        Map map = this.zzf;
        Integer valueOf = Integer.valueOf(i10);
        zzdb zzdb = (zzdb) map.get(valueOf);
        if (zzdb != null) {
            return zzdb;
        }
        throw new zzck(String.format("Could not find session %d while trying to get it", new Object[]{valueOf}), i10);
    }

    private final Object zzr(zzdd zzdd) {
        try {
            this.zzg.lock();
            return zzdd.zza();
        } finally {
            this.zzg.unlock();
        }
    }

    private static String zzs(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        if (stringArrayList != null && !stringArrayList.isEmpty()) {
            return stringArrayList.get(0);
        }
        throw new zzck("Session without pack received.");
    }

    private static List zzt(List list) {
        return list == null ? Collections.emptyList() : list;
    }

    private final Map zzu(List list) {
        return (Map) zzr(new zzcx(this, list));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Boolean zza(Bundle bundle) {
        int i10 = bundle.getInt("session_id");
        if (i10 == 0) {
            return Boolean.TRUE;
        }
        Map map = this.zzf;
        Integer valueOf = Integer.valueOf(i10);
        if (!map.containsKey(valueOf)) {
            return Boolean.TRUE;
        }
        zzdb zzdb = (zzdb) this.zzf.get(valueOf);
        if (zzdb.zzc.zzd == 6) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!zzbg.zzc(zzdb.zzc.zzd, bundle.getInt(zzb.zza("status", zzs(bundle)))));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Boolean zzb(Bundle bundle) {
        zzdc zzdc;
        Bundle bundle2 = bundle;
        int i10 = bundle2.getInt("session_id");
        if (i10 == 0) {
            return Boolean.FALSE;
        }
        Map map = this.zzf;
        Integer valueOf = Integer.valueOf(i10);
        boolean z10 = true;
        if (map.containsKey(valueOf)) {
            zzdb zzq = zzq(i10);
            int i11 = bundle2.getInt(zzb.zza("status", zzq.zzc.zza));
            zzda zzda = zzq.zzc;
            int i12 = zzda.zzd;
            if (zzbg.zzc(i12, i11)) {
                zza.zza("Found stale update for session %s with status %d.", valueOf, Integer.valueOf(i12));
                zzda zzda2 = zzq.zzc;
                String str = zzda2.zza;
                int i13 = zzda2.zzd;
                if (i13 == 4) {
                    ((zzy) this.zzc.zza()).zzh(i10, str);
                } else if (i13 == 5) {
                    ((zzy) this.zzc.zza()).zzi(i10);
                } else if (i13 == 6) {
                    ((zzy) this.zzc.zza()).zze(Arrays.asList(new String[]{str}));
                }
            } else {
                zzda.zzd = i11;
                if (zzbg.zzd(i11)) {
                    zzn(i10);
                    this.zzd.zzc(zzq.zzc.zza);
                } else {
                    for (zzdc zzdc2 : zzda.zzf) {
                        ArrayList parcelableArrayList = bundle2.getParcelableArrayList(zzb.zzb("chunk_intents", zzq.zzc.zza, zzdc2.zza));
                        if (parcelableArrayList != null) {
                            for (int i14 = 0; i14 < parcelableArrayList.size(); i14++) {
                                if (!(parcelableArrayList.get(i14) == null || ((Intent) parcelableArrayList.get(i14)).getData() == null)) {
                                    ((zzcz) zzdc2.zzd.get(i14)).zza = true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            String zzs = zzs(bundle);
            long j10 = bundle2.getLong(zzb.zza("pack_version", zzs));
            String string = bundle2.getString(zzb.zza("pack_version_tag", zzs), "");
            int i15 = bundle2.getInt(zzb.zza("status", zzs));
            long j11 = bundle2.getLong(zzb.zza("total_bytes_to_download", zzs));
            ArrayList<String> stringArrayList = bundle2.getStringArrayList(zzb.zza("slice_ids", zzs));
            ArrayList arrayList = new ArrayList();
            for (String str2 : zzt(stringArrayList)) {
                ArrayList parcelableArrayList2 = bundle2.getParcelableArrayList(zzb.zzb("chunk_intents", zzs, str2));
                ArrayList arrayList2 = new ArrayList();
                for (Intent intent : zzt(parcelableArrayList2)) {
                    if (intent == null) {
                        z10 = false;
                    }
                    arrayList2.add(new zzcz(z10));
                    z10 = true;
                }
                String string2 = bundle2.getString(zzb.zzb("uncompressed_hash_sha256", zzs, str2));
                long j12 = bundle2.getLong(zzb.zzb("uncompressed_size", zzs, str2));
                int i16 = bundle2.getInt(zzb.zzb("patch_format", zzs, str2), 0);
                if (i16 != 0) {
                    zzdc = new zzdc(str2, string2, j12, arrayList2, 0, i16);
                } else {
                    zzdc = new zzdc(str2, string2, j12, arrayList2, bundle2.getInt(zzb.zzb("compression_format", zzs, str2), 0), 0);
                }
                arrayList.add(zzdc);
                z10 = true;
            }
            this.zzf.put(Integer.valueOf(i10), new zzdb(i10, bundle2.getInt("app_version_code"), new zzda(zzs, j10, i15, j11, arrayList, string)));
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object zzc(String str, int i10, long j10) {
        zzdb zzdb = (zzdb) zzu(Arrays.asList(new String[]{str})).get(str);
        if (zzdb == null || zzbg.zzd(zzdb.zzc.zzd)) {
            zza.zzb(String.format("Could not find pack %s while trying to complete it", new Object[]{str}), new Object[0]);
        }
        this.zzb.zzE(str, i10, j10);
        zzdb.zzc.zzd = 4;
        return null;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object zzd(int i10, int i11) {
        zzq(i10).zzc.zzd = 5;
        return null;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object zze(int i10) {
        zzdb zzq = zzq(i10);
        zzda zzda = zzq.zzc;
        if (zzbg.zzd(zzda.zzd)) {
            this.zzb.zzE(zzda.zza, zzq.zzb, zzda.zzb);
            zzda zzda2 = zzq.zzc;
            int i11 = zzda2.zzd;
            if (i11 != 5 && i11 != 6) {
                return null;
            }
            this.zzb.zzF(zzda2.zza, zzq.zzb, zzda2.zzb);
            return null;
        }
        throw new zzck(String.format("Could not safely delete session %d because it is not in a terminal state.", new Object[]{Integer.valueOf(i10)}), i10);
    }

    /* access modifiers changed from: package-private */
    public final Map zzf(List list) {
        return (Map) zzr(new zzcw(this, list));
    }

    /* access modifiers changed from: package-private */
    public final Map zzg() {
        return this.zzf;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Map zzh(List list) {
        Map zzu = zzu(list);
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            zzdb zzdb = (zzdb) zzu.get(str);
            if (zzdb == null) {
                hashMap.put(str, 8);
            } else {
                zzda zzda = zzdb.zzc;
                if (zzbg.zza(zzda.zzd)) {
                    try {
                        zzda.zzd = 6;
                        ((Executor) this.zze.zza()).execute(new zzcy(this, zzdb));
                        this.zzd.zzc(str);
                    } catch (zzck unused) {
                        zza.zzd("Session %d with pack %s does not exist, no need to cancel.", Integer.valueOf(zzdb.zza), str);
                    }
                }
                hashMap.put(str, Integer.valueOf(zzdb.zzc.zzd));
            }
        }
        return hashMap;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Map zzi(List list) {
        int i10;
        HashMap hashMap = new HashMap();
        for (zzdb zzdb : this.zzf.values()) {
            String str = zzdb.zzc.zza;
            if (list.contains(str)) {
                zzdb zzdb2 = (zzdb) hashMap.get(str);
                if (zzdb2 == null) {
                    i10 = -1;
                } else {
                    i10 = zzdb2.zza;
                }
                if (i10 < zzdb.zza) {
                    hashMap.put(str, zzdb);
                }
            }
        }
        return hashMap;
    }

    /* access modifiers changed from: package-private */
    public final void zzj() {
        this.zzg.lock();
    }

    /* access modifiers changed from: package-private */
    public final void zzk(String str, int i10, long j10) {
        zzr(new zzcv(this, str, i10, j10));
    }

    /* access modifiers changed from: package-private */
    public final void zzl() {
        this.zzg.unlock();
    }

    /* access modifiers changed from: package-private */
    public final void zzm(int i10, @AssetPackStatus int i11) {
        zzr(new zzcs(this, i10, 5));
    }

    /* access modifiers changed from: package-private */
    public final void zzn(int i10) {
        zzr(new zzcr(this, i10));
    }

    /* access modifiers changed from: package-private */
    public final boolean zzo(Bundle bundle) {
        return ((Boolean) zzr(new zzct(this, bundle))).booleanValue();
    }

    /* access modifiers changed from: package-private */
    public final boolean zzp(Bundle bundle) {
        return ((Boolean) zzr(new zzcu(this, bundle))).booleanValue();
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Iterator;
import org.json.JSONObject;

public final class zzdzo extends zzbty {
    private final Context zza;
    private final zzfyo zzb;
    private final zzeag zzc;
    private final zzcmp zzd;
    private final ArrayDeque zze;
    private final zzfhu zzf;
    private final zzbuz zzg;
    private final zzead zzh;

    public zzdzo(Context context, zzfyo zzfyo, zzbuz zzbuz, zzcmp zzcmp, zzeag zzeag, ArrayDeque arrayDeque, zzead zzead, zzfhu zzfhu) {
        zzbbr.zza(context);
        this.zza = context;
        this.zzb = zzfyo;
        this.zzg = zzbuz;
        this.zzc = zzeag;
        this.zzd = zzcmp;
        this.zze = arrayDeque;
        this.zzh = zzead;
        this.zzf = zzfhu;
    }

    @Nullable
    private final synchronized zzdzl zzk(String str) {
        Iterator it = this.zze.iterator();
        while (it.hasNext()) {
            zzdzl zzdzl = (zzdzl) it.next();
            if (zzdzl.zzc.equals(str)) {
                it.remove();
                return zzdzl;
            }
        }
        return null;
    }

    private static ListenableFuture zzl(ListenableFuture listenableFuture, zzfge zzfge, zzbni zzbni, zzfhr zzfhr, zzfhg zzfhg) {
        zzbmy zza2 = zzbni.zza("AFMA_getAdDictionary", zzbnf.zza, zzdzf.zza);
        zzfhq.zzd(listenableFuture, zzfhg);
        zzffj zza3 = zzfge.zzb(zzffy.BUILD_URL, listenableFuture).zzf(zza2).zza();
        zzfhq.zzc(zza3, zzfhr, zzfhg);
        return zza3;
    }

    private static ListenableFuture zzm(zzbun zzbun, zzfge zzfge, zzeth zzeth) {
        zzdyz zzdyz = new zzdyz(zzeth);
        return zzfge.zzb(zzffy.GMS_SIGNALS, zzfye.zzh(zzbun.zza)).zzf(zzdyz).zze(zzdza.zza).zza();
    }

    private final synchronized void zzn(zzdzl zzdzl) {
        zzo();
        this.zze.addLast(zzdzl);
    }

    private final synchronized void zzo() {
        int intValue = ((Long) zzbdq.zzc.zze()).intValue();
        while (this.zze.size() >= intValue) {
            this.zze.removeFirst();
        }
    }

    private final void zzp(ListenableFuture listenableFuture, zzbuj zzbuj) {
        zzfye.zzr(zzfye.zzn(listenableFuture, new zzdzi(this), zzcan.zza), new zzdzk(this, zzbuj), zzcan.zzf);
    }

    public final ListenableFuture zzb(zzbun zzbun, int i10) {
        if (!((Boolean) zzbdq.zza.zze()).booleanValue()) {
            return zzfye.zzg(new Exception("Split request is disabled."));
        }
        zzfdu zzfdu = zzbun.zzi;
        if (zzfdu == null) {
            return zzfye.zzg(new Exception("Pool configuration missing from request."));
        }
        if (zzfdu.zzc == 0 || zzfdu.zzd == 0) {
            return zzfye.zzg(new Exception("Caching is disabled."));
        }
        zzbni zzb2 = zzt.zzf().zzb(this.zza, zzcag.zza(), this.zzf);
        zzeth zzq = this.zzd.zzq(zzbun, i10);
        zzfge zzc2 = zzq.zzc();
        ListenableFuture zzm = zzm(zzbun, zzc2, zzq);
        zzfhr zzd2 = zzq.zzd();
        zzfhg zza2 = zzfhf.zza(this.zza, 9);
        ListenableFuture zzl = zzl(zzm, zzc2, zzb2, zzd2, zza2);
        return zzc2.zza(zzffy.GET_URL_AND_CACHE_KEY, zzm, zzl).zza(new zzdze(this, zzl, zzm, zzbun, zza2)).zza();
    }

    public final ListenableFuture zzc(zzbun zzbun, int i10) {
        zzfhg zzfhg;
        zzffj zzffj;
        zzbni zzb2 = zzt.zzf().zzb(this.zza, zzcag.zza(), this.zzf);
        zzeth zzq = this.zzd.zzq(zzbun, i10);
        zzbmy zza2 = zzb2.zza("google.afma.response.normalize", zzdzn.zza, zzbnf.zzb);
        zzdzl zzdzl = null;
        if (!((Boolean) zzbdq.zza.zze()).booleanValue()) {
            String str = zzbun.zzj;
            if (str != null && !str.isEmpty()) {
                zze.zza("Request contained a PoolKey but split request is disabled.");
            }
        } else {
            zzdzl = zzk(zzbun.zzh);
            if (zzdzl == null) {
                zze.zza("Request contained a PoolKey but no matching parameters were found.");
            }
        }
        if (zzdzl == null) {
            zzfhg = zzfhf.zza(this.zza, 9);
        } else {
            zzfhg = zzdzl.zze;
        }
        zzfhr zzd2 = zzq.zzd();
        zzd2.zzd(zzbun.zza.getStringArrayList("ad_types"));
        zzeaf zzeaf = new zzeaf(zzbun.zzg, zzd2, zzfhg);
        zzeac zzeac = new zzeac(this.zza, zzbun.zzb.zza, this.zzg, i10);
        zzfge zzc2 = zzq.zzc();
        zzfhg zza3 = zzfhf.zza(this.zza, 11);
        if (zzdzl == null) {
            ListenableFuture zzm = zzm(zzbun, zzc2, zzq);
            ListenableFuture zzl = zzl(zzm, zzc2, zzb2, zzd2, zzfhg);
            zzfhg zza4 = zzfhf.zza(this.zza, 10);
            zzffj zza5 = zzc2.zza(zzffy.HTTP, zzl, zzm).zza(new zzdzc(zzm, zzl)).zze(zzeaf).zze(new zzfhm(zza4)).zze(zzeac).zza();
            zzfhq.zza(zza5, zzd2, zza4);
            zzfhq.zzd(zza5, zza3);
            zzffj = zzc2.zza(zzffy.PRE_PROCESS, zzm, zzl, zza5).zza(new zzdzd(zza5, zzm, zzl)).zzf(zza2).zza();
        } else {
            zzeae zzeae = new zzeae(zzdzl.zzb, zzdzl.zza);
            zzfhg zza6 = zzfhf.zza(this.zza, 10);
            zzffj zza7 = zzc2.zzb(zzffy.HTTP, zzfye.zzh(zzeae)).zze(zzeaf).zze(new zzfhm(zza6)).zze(zzeac).zza();
            zzfhq.zza(zza7, zzd2, zza6);
            ListenableFuture zzh2 = zzfye.zzh(zzdzl);
            zzfhq.zzd(zza7, zza3);
            zzffj = zzc2.zza(zzffy.PRE_PROCESS, zza7, zzh2).zza(new zzdzh(zza7, zzh2)).zzf(zza2).zza();
        }
        zzfhq.zza(zzffj, zzd2, zza3);
        return zzffj;
    }

    public final ListenableFuture zzd(zzbun zzbun, int i10) {
        zzbni zzb2 = zzt.zzf().zzb(this.zza, zzcag.zza(), this.zzf);
        if (!((Boolean) zzbdv.zza.zze()).booleanValue()) {
            return zzfye.zzg(new Exception("Signal collection disabled."));
        }
        zzeth zzq = this.zzd.zzq(zzbun, i10);
        zzesm zza2 = zzq.zza();
        zzbmy zza3 = zzb2.zza("google.afma.request.getSignals", zzbnf.zza, zzbnf.zzb);
        zzfhg zza4 = zzfhf.zza(this.zza, 22);
        zzffj zza5 = zzq.zzc().zzb(zzffy.GET_SIGNALS, zzfye.zzh(zzbun.zza)).zze(new zzfhm(zza4)).zzf(new zzdzg(zza2)).zzb(zzffy.JS_SIGNALS).zzf(zza3).zza();
        zzfhr zzd2 = zzq.zzd();
        zzd2.zzd(zzbun.zza.getStringArrayList("ad_types"));
        zzfhq.zzb(zza5, zzd2, zza4);
        if (((Boolean) zzbdk.zze.zze()).booleanValue()) {
            zzeag zzeag = this.zzc;
            zzeag.getClass();
            zza5.addListener(new zzdzb(zzeag), this.zzb);
        }
        return zza5;
    }

    public final void zze(zzbun zzbun, zzbuj zzbuj) {
        zzp(zzb(zzbun, Binder.getCallingUid()), zzbuj);
    }

    public final void zzf(zzbun zzbun, zzbuj zzbuj) {
        zzp(zzd(zzbun, Binder.getCallingUid()), zzbuj);
    }

    public final void zzg(zzbun zzbun, zzbuj zzbuj) {
        ListenableFuture zzc2 = zzc(zzbun, Binder.getCallingUid());
        zzp(zzc2, zzbuj);
        if (((Boolean) zzbdk.zzc.zze()).booleanValue()) {
            zzeag zzeag = this.zzc;
            zzeag.getClass();
            zzc2.addListener(new zzdzb(zzeag), this.zzb);
        }
    }

    public final void zzh(String str, zzbuj zzbuj) {
        zzp(zzi(str), zzbuj);
    }

    public final ListenableFuture zzi(String str) {
        if (!((Boolean) zzbdq.zza.zze()).booleanValue()) {
            return zzfye.zzg(new Exception("Split request is disabled."));
        }
        zzdzj zzdzj = new zzdzj(this);
        if (zzk(str) == null) {
            return zzfye.zzg(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str))));
        }
        return zzfye.zzh(zzdzj);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ InputStream zzj(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, zzbun zzbun, zzfhg zzfhg) throws Exception {
        String zzc2 = ((zzbuq) listenableFuture.get()).zzc();
        String str = zzbun.zzh;
        zzn(new zzdzl((zzbuq) listenableFuture.get(), (JSONObject) listenableFuture2.get(), str, zzc2, zzfhg));
        return new ByteArrayInputStream(zzc2.getBytes(zzfqu.zzc));
    }
}

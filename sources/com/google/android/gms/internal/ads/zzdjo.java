package com.google.android.gms.internal.ads;

import android.view.View;
import com.google.android.gms.ads.internal.client.zzq;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

public final class zzdjo {
    private final zzdom zza;
    private final zzdnb zzb;
    private final zzcpi zzc;
    private final zzdik zzd;

    public zzdjo(zzdom zzdom, zzdnb zzdnb, zzcpi zzcpi, zzdik zzdik) {
        this.zza = zzdom;
        this.zzb = zzdnb;
        this.zzc = zzcpi;
        this.zzd = zzdik;
    }

    public final View zza() throws zzcft {
        zzcfi zza2 = this.zza.zza(zzq.zzc(), (zzfbe) null, (zzfbi) null);
        ((View) zza2).setVisibility(8);
        zza2.zzad("/sendMessageToSdk", new zzdji(this));
        zza2.zzad("/adMuted", new zzdjj(this));
        this.zzb.zzj(new WeakReference(zza2), "/loadHtml", new zzdjk(this));
        this.zzb.zzj(new WeakReference(zza2), "/showOverlay", new zzdjl(this));
        this.zzb.zzj(new WeakReference(zza2), "/hideOverlay", new zzdjm(this));
        return (View) zza2;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(zzcfi zzcfi, Map map) {
        this.zzb.zzg("sendMessageToNativeJs", map);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzcfi zzcfi, Map map) {
        this.zzd.zzg();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzd(Map map, boolean z10, int i10, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("messageType", "htmlLoaded");
        hashMap.put(TtmlNode.ATTR_ID, (String) map.get(TtmlNode.ATTR_ID));
        this.zzb.zzg("sendMessageToNativeJs", hashMap);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zze(zzcfi zzcfi, Map map) {
        zzcaa.zzi("Showing native ads overlay.");
        zzcfi.zzF().setVisibility(0);
        this.zzc.zze(true);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzf(zzcfi zzcfi, Map map) {
        zzcaa.zzi("Hiding native ads overlay.");
        zzcfi.zzF().setVisibility(8);
        this.zzc.zze(false);
    }
}

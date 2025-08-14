package com.google.android.gms.internal.gtm;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.gms.analytics.CampaignTrackingReceiver;
import com.google.android.gms.analytics.zza;
import com.google.android.gms.analytics.zzh;
import com.google.android.gms.analytics.zzr;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class zzcm extends zzbu {
    private boolean zza;
    private final zzcg zzb;
    private final zzfg zzc;
    private final zzfe zzd;
    private final zzce zze;
    private long zzf = Long.MIN_VALUE;
    private final zzcy zzg;
    private final zzcy zzh;
    private final zzfq zzi;
    private long zzj;
    private boolean zzk;

    protected zzcm(zzbx zzbx, zzby zzby) {
        super(zzbx);
        Preconditions.checkNotNull(zzby);
        this.zzd = new zzfe(zzbx);
        this.zzb = new zzcg(zzbx);
        this.zzc = new zzfg(zzbx);
        this.zze = new zzce(zzbx);
        this.zzi = new zzfq(zzC());
        this.zzg = new zzci(this, zzbx);
        this.zzh = new zzcj(this, zzbx);
    }

    private final void zzaf() {
        zzda zzy = zzy();
        if (zzy.zze()) {
            zzy.zza();
        }
    }

    private final void zzag() {
        if (this.zzg.zzh()) {
            zzN("All hits dispatched or no network/service. Going to power save mode");
        }
        this.zzg.zzf();
    }

    private final void zzah() {
        long j10;
        zzda zzy = zzy();
        if (zzy.zzc() && !zzy.zze()) {
            zzr.zzh();
            zzV();
            try {
                j10 = this.zzb.zzc();
            } catch (SQLiteException e10) {
                zzJ("Failed to get min/max hit times from local store", e10);
                j10 = 0;
            }
            if (j10 != 0) {
                long abs = Math.abs(zzC().currentTimeMillis() - j10);
                zzw();
                if (abs <= ((Long) zzew.zzn.zzb()).longValue()) {
                    zzw();
                    zzO("Dispatch alarm scheduled (ms)", Long.valueOf(zzcv.zzd()));
                    zzy.zzb();
                }
            }
        }
    }

    private final void zzai(zzbz zzbz, zzay zzay) {
        Preconditions.checkNotNull(zzbz);
        Preconditions.checkNotNull(zzay);
        zza zza2 = new zza(zzt());
        zza2.zzc(zzbz.zzc());
        zza2.zzd(zzbz.zzf());
        zzh zza3 = zza2.zza();
        zzbg zzbg = (zzbg) zza3.zzb(zzbg.class);
        zzbg.zzk("data");
        zzbg.zzl(true);
        zza3.zzg(zzay);
        zzbb zzbb = (zzbb) zza3.zzb(zzbb.class);
        zzax zzax = (zzax) zza3.zzb(zzax.class);
        for (Map.Entry entry : zzbz.zzd().entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if ("an".equals(str)) {
                zzax.zzk(str2);
            } else if (CmcdHeadersFactory.OBJECT_TYPE_MUXED_AUDIO_AND_VIDEO.equals(str)) {
                zzax.zzl(str2);
            } else if ("aid".equals(str)) {
                zzax.zzi(str2);
            } else if ("aiid".equals(str)) {
                zzax.zzj(str2);
            } else if ("uid".equals(str)) {
                zzbg.zzm(str2);
            } else {
                zzbb.zze(str, str2);
            }
        }
        zzG("Sending installation campaign to", zzbz.zzc(), zzay);
        zza3.zzj(zzA().zza());
        zza3.zzk();
    }

    private final boolean zzaj(String str) {
        return Wrappers.packageManager(zzo()).checkCallingOrSelfPermission(str) == 0;
    }

    static /* bridge */ /* synthetic */ void zzc(zzcm zzcm) {
        try {
            zzcm.zzb.zza();
            zzcm.zzad();
        } catch (SQLiteException e10) {
            zzcm.zzR("Failed to delete stale hits", e10);
        }
        zzcy zzcy = zzcm.zzh;
        zzcm.zzw();
        zzcy.zzg(86400000);
    }

    public final void zzY(long j10) {
        zzr.zzh();
        zzV();
        if (j10 < 0) {
            j10 = 0;
        }
        this.zzf = j10;
        zzad();
    }

    /* access modifiers changed from: package-private */
    public final void zzZ() {
        zzV();
        Preconditions.checkState(!this.zza, "Analytics backend already started");
        this.zza = true;
        zzq().zzi(new zzck(this));
    }

    public final long zza() {
        long j10 = this.zzf;
        if (j10 != Long.MIN_VALUE) {
            return j10;
        }
        zzw();
        long longValue = ((Long) zzew.zzi.zzb()).longValue();
        zzfv zzB = zzB();
        zzB.zzV();
        if (!zzB.zzc) {
            return longValue;
        }
        zzfv zzB2 = zzB();
        zzB2.zzV();
        return ((long) zzB2.zzd) * 1000;
    }

    /* access modifiers changed from: protected */
    public final void zzaa() {
        zzV();
        zzw();
        zzr.zzh();
        Context zza2 = zzt().zza();
        if (!zzfk.zza(zza2)) {
            zzQ("AnalyticsReceiver is not registered or is disabled. Register the receiver for reliable dispatching on non-Google Play devices. See http://goo.gl/8Rd3yj for instructions.");
        } else if (!zzfp.zzh(zza2)) {
            zzI("AnalyticsService is not registered or is disabled. Analytics service at risk of not starting. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!CampaignTrackingReceiver.zzb(zza2)) {
            zzQ("CampaignTrackingReceiver is not registered, not exported or is disabled. Installation campaign tracking is not possible. See http://goo.gl/8Rd3yj for instructions.");
        }
        zzA().zza();
        if (!zzaj("android.permission.ACCESS_NETWORK_STATE")) {
            zzI("Missing required android.permission.ACCESS_NETWORK_STATE. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzac();
        }
        if (!zzaj("android.permission.INTERNET")) {
            zzI("Missing required android.permission.INTERNET. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzac();
        }
        if (zzfp.zzh(zzo())) {
            zzN("AnalyticsService registered in the app manifest and enabled");
        } else {
            zzw();
            zzQ("AnalyticsService not registered in the app manifest. Hits might not be delivered reliably. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!this.zzk) {
            zzw();
            if (!this.zzb.zzab()) {
                zzi();
            }
        }
        zzad();
    }

    public final void zzab() {
        zzr.zzh();
        zzV();
        zzE("Sync dispatching local hits");
        long j10 = this.zzj;
        zzw();
        zzi();
        try {
            zzae();
            zzA().zzi();
            zzad();
            if (this.zzj != j10) {
                this.zzd.zzb();
            }
        } catch (Exception e10) {
            zzJ("Sync local dispatch failed", e10);
            zzad();
        }
    }

    public final void zzac() {
        zzV();
        zzr.zzh();
        this.zzk = true;
        this.zze.zzc();
        zzad();
    }

    public final void zzad() {
        long j10;
        zzr.zzh();
        zzV();
        if (!this.zzk) {
            zzw();
            if (zza() > 0) {
                if (this.zzb.zzab()) {
                    this.zzd.zzc();
                    zzag();
                    zzaf();
                    return;
                }
                if (!((Boolean) zzew.zzJ.zzb()).booleanValue()) {
                    this.zzd.zza();
                    if (!this.zzd.zzd()) {
                        zzag();
                        zzaf();
                        zzah();
                        return;
                    }
                }
                zzah();
                long zza2 = zza();
                long zzb2 = zzA().zzb();
                if (zzb2 != 0) {
                    j10 = zza2 - Math.abs(zzC().currentTimeMillis() - zzb2);
                    if (j10 <= 0) {
                        zzw();
                        j10 = Math.min(zzcv.zze(), zza2);
                    }
                } else {
                    zzw();
                    j10 = Math.min(zzcv.zze(), zza2);
                }
                zzO("Dispatch scheduled (ms)", Long.valueOf(j10));
                if (this.zzg.zzh()) {
                    this.zzg.zze(Math.max(1, j10 + this.zzg.zzb()));
                    return;
                }
                this.zzg.zzg(j10);
                return;
            }
        }
        this.zzd.zzc();
        zzag();
        zzaf();
    }

    /* access modifiers changed from: protected */
    public final boolean zzae() {
        boolean z10;
        zzr.zzh();
        zzV();
        zzN("Dispatching a batch of local hits");
        if (!this.zze.zzg()) {
            zzw();
            z10 = true;
        } else {
            z10 = false;
        }
        boolean zze2 = true ^ this.zzc.zze();
        if (!z10 || !zze2) {
            zzw();
            int zzh2 = zzcv.zzh();
            zzw();
            long max = (long) Math.max(zzh2, zzcv.zzg());
            ArrayList arrayList = new ArrayList();
            long j10 = 0;
            while (true) {
                try {
                    this.zzb.zzm();
                    arrayList.clear();
                    try {
                        List<zzez> zzj2 = this.zzb.zzj(max);
                        if (zzj2.isEmpty()) {
                            zzN("Store is empty, nothing to dispatch");
                            zzag();
                            zzaf();
                            try {
                                this.zzb.zzaa();
                                this.zzb.zzZ();
                                return false;
                            } catch (SQLiteException e10) {
                                zzJ("Failed to commit local dispatch transaction", e10);
                                zzag();
                                zzaf();
                                return false;
                            }
                        } else {
                            zzO("Hits loaded from store. count", Integer.valueOf(zzj2.size()));
                            for (zzez zzb2 : zzj2) {
                                if (zzb2.zzb() == j10) {
                                    zzK("Database contains successfully uploaded hit", Long.valueOf(j10), Integer.valueOf(zzj2.size()));
                                    zzag();
                                    zzaf();
                                    try {
                                        this.zzb.zzaa();
                                        this.zzb.zzZ();
                                        return false;
                                    } catch (SQLiteException e11) {
                                        zzJ("Failed to commit local dispatch transaction", e11);
                                        zzag();
                                        zzaf();
                                        return false;
                                    }
                                }
                            }
                            if (this.zze.zzg()) {
                                zzw();
                                zzN("Service connected, sending hits to the service");
                                while (true) {
                                    if (!zzj2.isEmpty()) {
                                        zzez zzez = (zzez) zzj2.get(0);
                                        if (!this.zze.zzh(zzez)) {
                                            break;
                                        }
                                        j10 = Math.max(j10, zzez.zzb());
                                        zzj2.remove(zzez);
                                        zzF("Hit sent do device AnalyticsService for delivery", zzez);
                                        this.zzb.zzn(zzez.zzb());
                                        arrayList.add(Long.valueOf(zzez.zzb()));
                                    }
                                }
                            }
                            if (this.zzc.zze()) {
                                List<Long> zzc2 = this.zzc.zzc(zzj2);
                                for (Long longValue : zzc2) {
                                    j10 = Math.max(j10, longValue.longValue());
                                }
                                try {
                                    this.zzb.zzY(zzc2);
                                    arrayList.addAll(zzc2);
                                } catch (SQLiteException e12) {
                                    zzJ("Failed to remove successfully uploaded hits", e12);
                                    zzag();
                                    zzaf();
                                    try {
                                        this.zzb.zzaa();
                                        this.zzb.zzZ();
                                        return false;
                                    } catch (SQLiteException e13) {
                                        zzJ("Failed to commit local dispatch transaction", e13);
                                        zzag();
                                        zzaf();
                                        return false;
                                    }
                                }
                            }
                            if (arrayList.isEmpty()) {
                                try {
                                    this.zzb.zzaa();
                                    this.zzb.zzZ();
                                    return false;
                                } catch (SQLiteException e14) {
                                    zzJ("Failed to commit local dispatch transaction", e14);
                                    zzag();
                                    zzaf();
                                    return false;
                                }
                            } else {
                                try {
                                    this.zzb.zzaa();
                                    this.zzb.zzZ();
                                } catch (SQLiteException e15) {
                                    zzJ("Failed to commit local dispatch transaction", e15);
                                    zzag();
                                    zzaf();
                                    return false;
                                }
                            }
                        }
                    } catch (SQLiteException e16) {
                        zzR("Failed to read hits from persisted store", e16);
                        zzag();
                        zzaf();
                        try {
                            this.zzb.zzaa();
                            this.zzb.zzZ();
                            return false;
                        } catch (SQLiteException e17) {
                            zzJ("Failed to commit local dispatch transaction", e17);
                            zzag();
                            zzaf();
                            return false;
                        }
                    }
                } catch (SQLiteException e18) {
                    zzJ("Failed to remove hit that was send for delivery", e18);
                    zzag();
                    zzaf();
                    try {
                        this.zzb.zzaa();
                        this.zzb.zzZ();
                        return false;
                    } catch (SQLiteException e19) {
                        zzJ("Failed to commit local dispatch transaction", e19);
                        zzag();
                        zzaf();
                        return false;
                    }
                } catch (Throwable th2) {
                    try {
                        this.zzb.zzaa();
                        this.zzb.zzZ();
                        throw th2;
                    } catch (SQLiteException e20) {
                        zzJ("Failed to commit local dispatch transaction", e20);
                        zzag();
                        zzaf();
                        return false;
                    }
                }
            }
        } else {
            zzN("No network or service available. Will retry later");
            return false;
        }
    }

    public final long zzb(zzbz zzbz, boolean z10) {
        Preconditions.checkNotNull(zzbz);
        zzV();
        zzr.zzh();
        try {
            this.zzb.zzm();
            zzcg zzcg = this.zzb;
            String zzb2 = zzbz.zzb();
            Preconditions.checkNotEmpty(zzb2);
            zzcg.zzV();
            zzr.zzh();
            int delete = zzcg.zzf().delete("properties", "app_uid=? AND cid<>?", new String[]{SessionDescription.SUPPORTED_SDP_VERSION, zzb2});
            if (delete > 0) {
                zzcg.zzO("Deleted property records", Integer.valueOf(delete));
            }
            long zze2 = this.zzb.zze(0, zzbz.zzb(), zzbz.zzc());
            zzbz.zze(1 + zze2);
            zzcg zzcg2 = this.zzb;
            Preconditions.checkNotNull(zzbz);
            zzcg2.zzV();
            zzr.zzh();
            SQLiteDatabase zzf2 = zzcg2.zzf();
            Map zzd2 = zzbz.zzd();
            Preconditions.checkNotNull(zzd2);
            Uri.Builder builder = new Uri.Builder();
            for (Map.Entry entry : zzd2.entrySet()) {
                builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            String encodedQuery = builder.build().getEncodedQuery();
            if (encodedQuery == null) {
                encodedQuery = "";
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_uid", 0L);
            contentValues.put(CmcdConfiguration.KEY_CONTENT_ID, zzbz.zzb());
            contentValues.put("tid", zzbz.zzc());
            contentValues.put("adid", Integer.valueOf(zzbz.zzf() ? 1 : 0));
            contentValues.put("hits_count", Long.valueOf(zzbz.zza()));
            contentValues.put("params", encodedQuery);
            try {
                if (zzf2.insertWithOnConflict("properties", (String) null, contentValues, 5) == -1) {
                    zzcg2.zzI("Failed to insert/update a property (got -1)");
                }
            } catch (SQLiteException e10) {
                zzcg2.zzJ("Error storing a property", e10);
            }
            this.zzb.zzaa();
            try {
                this.zzb.zzZ();
            } catch (SQLiteException e11) {
                zzJ("Failed to end transaction", e11);
            }
            return zze2;
        } catch (SQLiteException e12) {
            zzJ("Failed to update Analytics property", e12);
            try {
                this.zzb.zzZ();
            } catch (SQLiteException e13) {
                zzJ("Failed to end transaction", e13);
            }
            return -1;
        } catch (Throwable th2) {
            try {
                this.zzb.zzZ();
            } catch (SQLiteException e14) {
                zzJ("Failed to end transaction", e14);
            }
            throw th2;
        }
    }

    /* access modifiers changed from: protected */
    public final void zzd() {
        this.zzb.zzW();
        this.zzc.zzW();
        this.zze.zzW();
    }

    public final void zzf(zzdb zzdb) {
        zzg(zzdb, this.zzj);
    }

    public final void zzg(zzdb zzdb, long j10) {
        long j11;
        zzr.zzh();
        zzV();
        long zzb2 = zzA().zzb();
        if (zzb2 != 0) {
            j11 = Math.abs(zzC().currentTimeMillis() - zzb2);
        } else {
            j11 = -1;
        }
        zzF("Dispatching local hits. Elapsed time since last dispatch (ms)", Long.valueOf(j11));
        zzw();
        zzi();
        try {
            zzae();
            zzA().zzi();
            zzad();
            if (zzdb != null) {
                zzdb.zza((Throwable) null);
            }
            if (this.zzj != j10) {
                this.zzd.zzb();
            }
        } catch (Exception e10) {
            zzJ("Local dispatch failed", e10);
            zzA().zzi();
            zzad();
            if (zzdb != null) {
                zzdb.zza(e10);
            }
        }
    }

    public final void zzh() {
        zzr.zzh();
        zzV();
        zzw();
        zzN("Delete all hits from local store");
        try {
            zzcg zzcg = this.zzb;
            zzr.zzh();
            zzcg.zzV();
            zzcg.zzf().delete("hits2", (String) null, (String[]) null);
            zzcg zzcg2 = this.zzb;
            zzr.zzh();
            zzcg2.zzV();
            zzcg2.zzf().delete("properties", (String) null, (String[]) null);
            zzad();
        } catch (SQLiteException e10) {
            zzR("Failed to delete hits from store", e10);
        }
        zzi();
        if (this.zze.zze()) {
            zzN("Device service unavailable. Can't clear hits stored on the device service.");
        }
    }

    /* access modifiers changed from: protected */
    public final void zzi() {
        if (!this.zzk) {
            zzw();
            if (zzcv.zzl() && !this.zze.zzg()) {
                zzw();
                if (this.zzi.zzc(((Long) zzew.zzO.zzb()).longValue())) {
                    this.zzi.zzb();
                    zzN("Connecting to service");
                    if (this.zze.zzf()) {
                        zzN("Connected to service");
                        this.zzi.zza();
                        zzm();
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x016c, code lost:
        if (r2 != null) goto L_0x015c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0185 A[Catch:{ SQLiteException -> 0x01f2 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzj(com.google.android.gms.internal.gtm.zzez r21) {
        /*
            r20 = this;
            r1 = r20
            r0 = r21
            java.lang.String r2 = "hit_id"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r21)
            com.google.android.gms.analytics.zzr.zzh()
            r20.zzV()
            boolean r3 = r1.zzk
            if (r3 == 0) goto L_0x0019
            java.lang.String r3 = "Hit delivery not possible. Missing network permissions. See http://goo.gl/8Rd3yj for instructions"
            r1.zzE(r3)
            goto L_0x001e
        L_0x0019:
            java.lang.String r3 = "Delivering hit"
            r1.zzO(r3, r0)
        L_0x001e:
            java.lang.String r3 = r21.zzf()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L_0x0064
            com.google.android.gms.internal.gtm.zzfj r3 = r20.zzA()
            com.google.android.gms.internal.gtm.zzfi r3 = r3.zze()
            android.util.Pair r3 = r3.zza()
            if (r3 == 0) goto L_0x0064
            java.lang.Object r4 = r3.second
            java.lang.Long r4 = (java.lang.Long) r4
            java.lang.Object r3 = r3.first
            java.lang.String r3 = (java.lang.String) r3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r4 = ":"
            r5.append(r4)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.util.HashMap r4 = new java.util.HashMap
            java.util.Map r5 = r21.zzg()
            r4.<init>(r5)
            java.lang.String r5 = "_m"
            r4.put(r5, r3)
            com.google.android.gms.internal.gtm.zzez r0 = com.google.android.gms.internal.gtm.zzez.zze(r1, r0, r4)
        L_0x0064:
            r3 = r0
            r20.zzi()
            com.google.android.gms.internal.gtm.zzce r0 = r1.zze
            boolean r0 = r0.zzh(r3)
            if (r0 == 0) goto L_0x0076
            java.lang.String r0 = "Hit sent to the device AnalyticsService for delivery"
            r1.zzE(r0)
            return
        L_0x0076:
            r20.zzw()
            com.google.android.gms.internal.gtm.zzcg r4 = r1.zzb     // Catch:{ SQLiteException -> 0x01f2 }
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)     // Catch:{ SQLiteException -> 0x01f2 }
            com.google.android.gms.analytics.zzr.zzh()     // Catch:{ SQLiteException -> 0x01f2 }
            r4.zzV()     // Catch:{ SQLiteException -> 0x01f2 }
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)     // Catch:{ SQLiteException -> 0x01f2 }
            android.net.Uri$Builder r0 = new android.net.Uri$Builder     // Catch:{ SQLiteException -> 0x01f2 }
            r0.<init>()     // Catch:{ SQLiteException -> 0x01f2 }
            java.util.Map r5 = r3.zzg()     // Catch:{ SQLiteException -> 0x01f2 }
            java.util.Set r5 = r5.entrySet()     // Catch:{ SQLiteException -> 0x01f2 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ SQLiteException -> 0x01f2 }
        L_0x0098:
            boolean r6 = r5.hasNext()     // Catch:{ SQLiteException -> 0x01f2 }
            if (r6 == 0) goto L_0x00cc
            java.lang.Object r6 = r5.next()     // Catch:{ SQLiteException -> 0x01f2 }
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.Object r7 = r6.getKey()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r8 = "ht"
            boolean r8 = r8.equals(r7)     // Catch:{ SQLiteException -> 0x01f2 }
            if (r8 != 0) goto L_0x0098
            java.lang.String r8 = "qt"
            boolean r8 = r8.equals(r7)     // Catch:{ SQLiteException -> 0x01f2 }
            if (r8 != 0) goto L_0x0098
            java.lang.String r8 = "AppUID"
            boolean r8 = r8.equals(r7)     // Catch:{ SQLiteException -> 0x01f2 }
            if (r8 != 0) goto L_0x0098
            java.lang.Object r6 = r6.getValue()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ SQLiteException -> 0x01f2 }
            r0.appendQueryParameter(r7, r6)     // Catch:{ SQLiteException -> 0x01f2 }
            goto L_0x0098
        L_0x00cc:
            android.net.Uri r0 = r0.build()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r0 = r0.getEncodedQuery()     // Catch:{ SQLiteException -> 0x01f2 }
            if (r0 != 0) goto L_0x00d8
            java.lang.String r0 = ""
        L_0x00d8:
            r5 = r0
            int r0 = r5.length()     // Catch:{ SQLiteException -> 0x01f2 }
            r6 = 8192(0x2000, float:1.14794E-41)
            if (r0 <= r6) goto L_0x00ec
            com.google.android.gms.internal.gtm.zzfd r0 = r4.zzz()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r2 = "Hit length exceeds the maximum allowed size"
            r0.zzb(r3, r2)     // Catch:{ SQLiteException -> 0x01f2 }
            goto L_0x01ee
        L_0x00ec:
            r4.zzw()     // Catch:{ SQLiteException -> 0x01f2 }
            com.google.android.gms.internal.gtm.zzev r0 = com.google.android.gms.internal.gtm.zzew.zzf     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.Object r0 = r0.zzb()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ SQLiteException -> 0x01f2 }
            int r0 = r0.intValue()     // Catch:{ SQLiteException -> 0x01f2 }
            long r6 = r4.zzb()     // Catch:{ SQLiteException -> 0x01f2 }
            int r8 = r0 + -1
            long r8 = (long) r8     // Catch:{ SQLiteException -> 0x01f2 }
            int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r11 <= 0) goto L_0x0189
            long r8 = (long) r0     // Catch:{ SQLiteException -> 0x01f2 }
            long r6 = r6 - r8
            com.google.android.gms.analytics.zzr.zzh()     // Catch:{ SQLiteException -> 0x01f2 }
            r4.zzV()     // Catch:{ SQLiteException -> 0x01f2 }
            r8 = 1
            long r6 = r6 + r8
            r8 = 0
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 > 0) goto L_0x011c
            java.util.List r0 = java.util.Collections.emptyList()     // Catch:{ SQLiteException -> 0x01f2 }
            goto L_0x0170
        L_0x011c:
            android.database.sqlite.SQLiteDatabase r11 = r4.zzf()     // Catch:{ SQLiteException -> 0x01f2 }
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ SQLiteException -> 0x01f2 }
            r8.<init>()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r12 = "hits2"
            java.lang.String[] r13 = new java.lang.String[]{r2}     // Catch:{ SQLiteException -> 0x0165, all -> 0x0162 }
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            java.lang.String r0 = "%s ASC"
            r9 = 1
            java.lang.Object[] r9 = new java.lang.Object[r9]     // Catch:{ SQLiteException -> 0x0165, all -> 0x0162 }
            r10 = 0
            r9[r10] = r2     // Catch:{ SQLiteException -> 0x0165, all -> 0x0162 }
            java.lang.String r18 = java.lang.String.format(r0, r9)     // Catch:{ SQLiteException -> 0x0165, all -> 0x0162 }
            java.lang.String r19 = java.lang.Long.toString(r6)     // Catch:{ SQLiteException -> 0x0165, all -> 0x0162 }
            android.database.Cursor r2 = r11.query(r12, r13, r14, r15, r16, r17, r18, r19)     // Catch:{ SQLiteException -> 0x0165, all -> 0x0162 }
            boolean r0 = r2.moveToFirst()     // Catch:{ SQLiteException -> 0x0160 }
            if (r0 == 0) goto L_0x015c
        L_0x014b:
            long r6 = r2.getLong(r10)     // Catch:{ SQLiteException -> 0x0160 }
            java.lang.Long r0 = java.lang.Long.valueOf(r6)     // Catch:{ SQLiteException -> 0x0160 }
            r8.add(r0)     // Catch:{ SQLiteException -> 0x0160 }
            boolean r0 = r2.moveToNext()     // Catch:{ SQLiteException -> 0x0160 }
            if (r0 != 0) goto L_0x014b
        L_0x015c:
            r2.close()     // Catch:{ SQLiteException -> 0x01f2 }
            goto L_0x016f
        L_0x0160:
            r0 = move-exception
            goto L_0x0167
        L_0x0162:
            r0 = move-exception
            r10 = 0
            goto L_0x0183
        L_0x0165:
            r0 = move-exception
            r2 = 0
        L_0x0167:
            java.lang.String r6 = "Error selecting hit ids"
            r4.zzR(r6, r0)     // Catch:{ all -> 0x0181 }
            if (r2 == 0) goto L_0x016f
            goto L_0x015c
        L_0x016f:
            r0 = r8
        L_0x0170:
            int r2 = r0.size()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r6 = "Store full, deleting hits to make room, count"
            r4.zzR(r6, r2)     // Catch:{ SQLiteException -> 0x01f2 }
            r4.zzY(r0)     // Catch:{ SQLiteException -> 0x01f2 }
            goto L_0x0189
        L_0x0181:
            r0 = move-exception
            r10 = r2
        L_0x0183:
            if (r10 == 0) goto L_0x0188
            r10.close()     // Catch:{ SQLiteException -> 0x01f2 }
        L_0x0188:
            throw r0     // Catch:{ SQLiteException -> 0x01f2 }
        L_0x0189:
            android.database.sqlite.SQLiteDatabase r0 = r4.zzf()     // Catch:{ SQLiteException -> 0x01f2 }
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x01f2 }
            r2.<init>()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r6 = "hit_string"
            r2.put(r6, r5)     // Catch:{ SQLiteException -> 0x01f2 }
            long r5 = r3.zzd()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r6 = "hit_time"
            r2.put(r6, r5)     // Catch:{ SQLiteException -> 0x01f2 }
            int r5 = r3.zza()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r6 = "hit_app_id"
            r2.put(r6, r5)     // Catch:{ SQLiteException -> 0x01f2 }
            boolean r5 = r3.zzh()     // Catch:{ SQLiteException -> 0x01f2 }
            if (r5 == 0) goto L_0x01bf
            r4.zzw()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r5 = com.google.android.gms.internal.gtm.zzcv.zzi()     // Catch:{ SQLiteException -> 0x01f2 }
            goto L_0x01c6
        L_0x01bf:
            r4.zzw()     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r5 = com.google.android.gms.internal.gtm.zzcv.zzk()     // Catch:{ SQLiteException -> 0x01f2 }
        L_0x01c6:
            java.lang.String r6 = "hit_url"
            r2.put(r6, r5)     // Catch:{ SQLiteException -> 0x01f2 }
            java.lang.String r5 = "hits2"
            r6 = 0
            long r5 = r0.insert(r5, r6, r2)     // Catch:{ SQLiteException -> 0x01e8 }
            r7 = -1
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 != 0) goto L_0x01de
            java.lang.String r0 = "Failed to insert a hit (got -1)"
            r4.zzI(r0)     // Catch:{ SQLiteException -> 0x01e8 }
            goto L_0x01ee
        L_0x01de:
            java.lang.String r0 = "Hit saved to database. db-id, hit"
            java.lang.Long r2 = java.lang.Long.valueOf(r5)     // Catch:{ SQLiteException -> 0x01e8 }
            r4.zzG(r0, r2, r3)     // Catch:{ SQLiteException -> 0x01e8 }
            goto L_0x01ee
        L_0x01e8:
            r0 = move-exception
            java.lang.String r2 = "Error storing a hit"
            r4.zzJ(r2, r0)     // Catch:{ SQLiteException -> 0x01f2 }
        L_0x01ee:
            r20.zzad()     // Catch:{ SQLiteException -> 0x01f2 }
            return
        L_0x01f2:
            r0 = move-exception
            java.lang.String r2 = "Delivery failed to save hit to a database"
            r1.zzJ(r2, r0)
            com.google.android.gms.internal.gtm.zzfd r0 = r20.zzz()
            java.lang.String r2 = "deliver: failed to insert hit to database"
            r0.zzb(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcm.zzj(com.google.android.gms.internal.gtm.zzez):void");
    }

    /* access modifiers changed from: protected */
    public final void zzk(zzbz zzbz) {
        zzr.zzh();
        zzF("Sending first hit to property", zzbz.zzc());
        zzfq zzf2 = zzA().zzf();
        zzw();
        if (!zzf2.zzc(zzcv.zzc())) {
            String zzg2 = zzA().zzg();
            if (!TextUtils.isEmpty(zzg2)) {
                zzay zzb2 = zzfu.zzb(zzz(), zzg2);
                zzF("Found relevant installation campaign", zzb2);
                zzai(zzbz, zzb2);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzl() {
        zzr.zzh();
        this.zzj = zzC().currentTimeMillis();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004d A[LOOP:1: B:14:0x004d->B:22:?, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0080 A[SYNTHETIC, Splitter:B:26:0x0080] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzm() {
        /*
            r5 = this;
            com.google.android.gms.analytics.zzr.zzh()
            r5.zzw()
            com.google.android.gms.analytics.zzr.zzh()
            r5.zzV()
            r5.zzw()
            r5.zzw()
            boolean r0 = com.google.android.gms.internal.gtm.zzcv.zzl()
            if (r0 != 0) goto L_0x001d
            java.lang.String r0 = "Service client disabled. Can't dispatch local hits to device AnalyticsService"
            r5.zzQ(r0)
        L_0x001d:
            com.google.android.gms.internal.gtm.zzce r0 = r5.zze
            boolean r0 = r0.zzg()
            if (r0 != 0) goto L_0x002b
            java.lang.String r0 = "Service not connected"
            r5.zzN(r0)
            return
        L_0x002b:
            com.google.android.gms.internal.gtm.zzcg r0 = r5.zzb
            boolean r0 = r0.zzab()
            if (r0 == 0) goto L_0x0034
            return
        L_0x0034:
            java.lang.String r0 = "Dispatching local hits to device AnalyticsService"
            r5.zzN(r0)
        L_0x0039:
            com.google.android.gms.internal.gtm.zzcg r0 = r5.zzb     // Catch:{ SQLiteException -> 0x0084 }
            r5.zzw()     // Catch:{ SQLiteException -> 0x0084 }
            int r1 = com.google.android.gms.internal.gtm.zzcv.zzh()     // Catch:{ SQLiteException -> 0x0084 }
            long r1 = (long) r1     // Catch:{ SQLiteException -> 0x0084 }
            java.util.List r0 = r0.zzj(r1)     // Catch:{ SQLiteException -> 0x0084 }
            boolean r1 = r0.isEmpty()     // Catch:{ SQLiteException -> 0x0084 }
            if (r1 != 0) goto L_0x0080
        L_0x004d:
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0039
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            com.google.android.gms.internal.gtm.zzez r1 = (com.google.android.gms.internal.gtm.zzez) r1
            com.google.android.gms.internal.gtm.zzce r2 = r5.zze
            boolean r2 = r2.zzh(r1)
            if (r2 != 0) goto L_0x0066
            r5.zzad()
            return
        L_0x0066:
            r0.remove(r1)
            com.google.android.gms.internal.gtm.zzcg r2 = r5.zzb     // Catch:{ SQLiteException -> 0x0073 }
            long r3 = r1.zzb()     // Catch:{ SQLiteException -> 0x0073 }
            r2.zzn(r3)     // Catch:{ SQLiteException -> 0x0073 }
            goto L_0x004d
        L_0x0073:
            r0 = move-exception
            java.lang.String r1 = "Failed to remove hit that was send for delivery"
            r5.zzJ(r1, r0)
            r5.zzag()
            r5.zzaf()
            return
        L_0x0080:
            r5.zzad()     // Catch:{ SQLiteException -> 0x0084 }
            return
        L_0x0084:
            r0 = move-exception
            java.lang.String r1 = "Failed to read hits from store"
            r5.zzJ(r1, r0)
            r5.zzag()
            r5.zzaf()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcm.zzm():void");
    }

    public final void zzn(String str) {
        boolean z10;
        String str2 = str;
        Preconditions.checkNotEmpty(str);
        zzr.zzh();
        zzw();
        zzay zzb2 = zzfu.zzb(zzz(), str2);
        if (zzb2 == null) {
            zzR("Parsing failed. Ignoring invalid campaign data", str2);
            return;
        }
        String zzg2 = zzA().zzg();
        if (str2.equals(zzg2)) {
            zzQ("Ignoring duplicate install campaign");
        } else if (!TextUtils.isEmpty(zzg2)) {
            zzK("Ignoring multiple install campaigns. original, new", zzg2, str2);
        } else {
            zzA().zzh(str2);
            zzfq zzf2 = zzA().zzf();
            zzw();
            if (zzf2.zzc(zzcv.zzc())) {
                zzR("Campaign received too late, ignoring", zzb2);
                return;
            }
            zzF("Received installation campaign", zzb2);
            zzcg zzcg = this.zzb;
            zzcg.zzV();
            zzr.zzh();
            SQLiteDatabase zzf3 = zzcg.zzf();
            Cursor cursor = null;
            try {
                String[] strArr = {CmcdConfiguration.KEY_CONTENT_ID, "tid", "adid", "hits_count", "params"};
                zzcg.zzw();
                int intValue = ((Integer) zzew.zzh.zzb()).intValue();
                Cursor query = zzf3.query("properties", strArr, "app_uid=?", new String[]{SessionDescription.SUPPORTED_SDP_VERSION}, (String) null, (String) null, (String) null, String.valueOf(intValue));
                ArrayList<zzbz> arrayList = new ArrayList<>();
                if (query.moveToFirst()) {
                    do {
                        String string = query.getString(0);
                        String string2 = query.getString(1);
                        if (query.getInt(2) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        long j10 = (long) query.getInt(3);
                        Map zzl = zzcg.zzl(query.getString(4));
                        if (!TextUtils.isEmpty(string)) {
                            if (!TextUtils.isEmpty(string2)) {
                                arrayList.add(new zzbz(0, string, string2, z10, j10, zzl));
                            }
                        }
                        zzcg.zzS("Read property with empty client id or tracker id", string, string2);
                    } while (query.moveToNext());
                }
                if (arrayList.size() >= intValue) {
                    zzcg.zzQ("Sending hits to too many properties. Campaign report might be incorrect");
                }
                query.close();
                for (zzbz zzai : arrayList) {
                    zzai(zzai, zzb2);
                }
            } catch (SQLiteException e10) {
                zzcg.zzJ("Error loading hits from the database", e10);
                throw e10;
            } catch (Throwable th2) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th2;
            }
        }
    }
}

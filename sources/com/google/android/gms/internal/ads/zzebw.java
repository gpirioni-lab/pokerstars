package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.ads.internal.zzt;
import java.util.ArrayList;

public final class zzebw {
    private final zzaxe zza;
    private final Context zzb;
    private final zzeba zzc;
    private final zzcag zzd;
    private final String zze;
    private final zzfgo zzf;
    private final zzg zzg = zzt.zzo().zzh();

    public zzebw(Context context, zzcag zzcag, zzaxe zzaxe, zzeba zzeba, String str, zzfgo zzfgo) {
        this.zzb = context;
        this.zzd = zzcag;
        this.zza = zzaxe;
        this.zzc = zzeba;
        this.zze = str;
        this.zzf = zzfgo;
    }

    private static final void zzc(SQLiteDatabase sQLiteDatabase, ArrayList arrayList) {
        int size = arrayList.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            zzazn zzazn = (zzazn) arrayList.get(i10);
            if (zzazn.zzw() == 2 && zzazn.zze() > j10) {
                j10 = zzazn.zze();
            }
        }
        if (j10 != 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", Long.valueOf(j10));
            sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", (String[]) null);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Void zza(boolean z10, SQLiteDatabase sQLiteDatabase) throws Exception {
        String str;
        String str2;
        String str3;
        if (z10) {
            this.zzb.deleteDatabase("OfflineUpload.db");
            return null;
        }
        int i10 = 2;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzil)).booleanValue()) {
            zzfgn zzb2 = zzfgn.zzb("oa_upload");
            zzb2.zza("oa_failed_reqs", String.valueOf(zzebp.zza(sQLiteDatabase, 0)));
            zzb2.zza("oa_total_reqs", String.valueOf(zzebp.zza(sQLiteDatabase, 1)));
            zzb2.zza("oa_upload_time", String.valueOf(zzt.zzB().currentTimeMillis()));
            zzb2.zza("oa_last_successful_time", String.valueOf(zzebp.zzb(sQLiteDatabase, 2)));
            if (this.zzg.zzQ()) {
                str = "";
            } else {
                str = this.zze;
            }
            zzb2.zza("oa_session_id", str);
            this.zzf.zzb(zzb2);
            ArrayList zzc2 = zzebp.zzc(sQLiteDatabase);
            zzc(sQLiteDatabase, zzc2);
            int size = zzc2.size();
            for (int i11 = 0; i11 < size; i11++) {
                zzazn zzazn = (zzazn) zzc2.get(i11);
                zzfgn zzb3 = zzfgn.zzb("oa_signals");
                if (this.zzg.zzQ()) {
                    str2 = "";
                } else {
                    str2 = this.zze;
                }
                zzb3.zza("oa_session_id", str2);
                zzazi zzf2 = zzazn.zzf();
                if (zzf2.zzf()) {
                    str3 = String.valueOf(zzf2.zzh() - 1);
                } else {
                    str3 = "-1";
                }
                String obj = zzfur.zzb(zzazn.zzk(), zzebv.zza).toString();
                zzb3.zza("oa_sig_ts", String.valueOf(zzazn.zze()));
                zzb3.zza("oa_sig_status", String.valueOf(zzazn.zzw() - 1));
                zzb3.zza("oa_sig_resp_lat", String.valueOf(zzazn.zzd()));
                zzb3.zza("oa_sig_render_lat", String.valueOf(zzazn.zzc()));
                zzb3.zza("oa_sig_formats", obj);
                zzb3.zza("oa_sig_nw_type", str3);
                zzb3.zza("oa_sig_wifi", String.valueOf(zzazn.zzx() - 1));
                zzb3.zza("oa_sig_airplane", String.valueOf(zzazn.zzt() - 1));
                zzb3.zza("oa_sig_data", String.valueOf(zzazn.zzu() - 1));
                zzb3.zza("oa_sig_nw_resp", String.valueOf(zzazn.zza()));
                zzb3.zza("oa_sig_offline", String.valueOf(zzazn.zzv() - 1));
                zzb3.zza("oa_sig_nw_state", String.valueOf(zzazn.zzj().zza()));
                if (zzf2.zze() && zzf2.zzf() && zzf2.zzh() == 2) {
                    zzb3.zza("oa_sig_cell_type", String.valueOf(zzf2.zzg() - 1));
                }
                this.zzf.zzb(zzb3);
            }
        } else {
            ArrayList zzc3 = zzebp.zzc(sQLiteDatabase);
            zzazo zza2 = zzazs.zza();
            zza2.zzb(this.zzb.getPackageName());
            zza2.zzd(Build.MODEL);
            zza2.zze(zzebp.zza(sQLiteDatabase, 0));
            zza2.zza(zzc3);
            zza2.zzg(zzebp.zza(sQLiteDatabase, 1));
            zza2.zzc(zzebp.zza(sQLiteDatabase, 3));
            zza2.zzh(zzt.zzB().currentTimeMillis());
            zza2.zzf(zzebp.zzb(sQLiteDatabase, 2));
            zzc(sQLiteDatabase, zzc3);
            this.zza.zzb(new zzebt((zzazs) zza2.zzal()));
            zzbad zza3 = zzbae.zza();
            zza3.zza(this.zzd.zzb);
            zza3.zzc(this.zzd.zzc);
            if (true == this.zzd.zzd) {
                i10 = 0;
            }
            zza3.zzb(i10);
            this.zza.zzb(new zzebu((zzbae) zza3.zzal()));
            this.zza.zzc(10004);
        }
        zzebp.zzf(sQLiteDatabase);
        return null;
    }

    public final void zzb(boolean z10) {
        try {
            this.zzc.zza(new zzebs(this, z10));
        } catch (Exception e10) {
            zzcaa.zzg("Error in offline signals database startup: ".concat(String.valueOf(e10.getMessage())));
        }
    }
}

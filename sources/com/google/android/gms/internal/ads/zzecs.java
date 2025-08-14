package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.a0;
import androidx.core.app.e1;
import com.google.android.exoplayer2.C;
import com.google.android.gms.ads.AdService;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.overlay.zzl;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;

public final class zzecs extends zzbru {
    private final Context zza;
    private final zzdrh zzb;
    private final zzcaf zzc;
    private final zzech zzd;
    private final zzfgo zze;
    private String zzf;
    private String zzg;

    @VisibleForTesting
    public zzecs(Context context, zzech zzech, zzcaf zzcaf, zzdrh zzdrh, zzfgo zzfgo) {
        this.zza = context;
        this.zzb = zzdrh;
        this.zzc = zzcaf;
        this.zzd = zzech;
        this.zze = zzfgo;
    }

    public static void zzc(Context context, zzdrh zzdrh, zzfgo zzfgo, zzech zzech, String str, String str2, Map map) {
        String str3;
        String str4;
        if (true != zzt.zzo().zzx(context)) {
            str3 = "offline";
        } else {
            str3 = "online";
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzil)).booleanValue() || zzdrh == null) {
            zzfgn zzb2 = zzfgn.zzb(str2);
            zzb2.zza("gqi", str);
            zzb2.zza("device_connectivity", str3);
            zzb2.zza("event_timestamp", String.valueOf(zzt.zzB().currentTimeMillis()));
            for (Map.Entry entry : map.entrySet()) {
                zzb2.zza((String) entry.getKey(), (String) entry.getValue());
            }
            str4 = zzfgo.zza(zzb2);
        } else {
            zzdrg zza2 = zzdrh.zza();
            zza2.zzb("gqi", str);
            zza2.zzb("action", str2);
            zza2.zzb("device_connectivity", str3);
            zza2.zzb("event_timestamp", String.valueOf(zzt.zzB().currentTimeMillis()));
            for (Map.Entry entry2 : map.entrySet()) {
                zza2.zzb((String) entry2.getKey(), (String) entry2.getValue());
            }
            str4 = zza2.zzf();
        }
        zzech.zzd(new zzecj(zzt.zzB().currentTimeMillis(), str, str4, 2));
    }

    private static String zzo(int i10, String str) {
        Resources zzd2 = zzt.zzo().zzd();
        if (zzd2 == null) {
            return str;
        }
        return zzd2.getString(i10);
    }

    private final void zzp(String str, String str2, Map map) {
        zzc(this.zza, this.zzb, this.zze, this.zzd, str, str2, map);
    }

    private final void zzq() {
        try {
            zzt.zzp();
            if (zzs.zzw(this.zza).zzf(ObjectWrapper.wrap(this.zza), this.zzg, this.zzf)) {
                return;
            }
        } catch (RemoteException e10) {
            zzcaa.zzh("Failed to schedule offline notification poster.", e10);
        }
        this.zzd.zzc(this.zzf);
        zzp(this.zzf, "offline_notification_worker_not_scheduled", zzfug.zzd());
    }

    private final void zzr(Activity activity, @Nullable zzl zzl) {
        zzt.zzp();
        if (e1.d(activity).a()) {
            zzq();
            zzs(activity, zzl);
        } else if (Build.VERSION.SDK_INT < 33) {
            zzt.zzp();
            AlertDialog.Builder zzH = zzs.zzH(activity);
            zzH.setTitle(zzo(R.string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(zzo(R.string.notifications_permission_confirm, "Allow"), new zzeck(this, activity, zzl)).setNegativeButton(zzo(R.string.notifications_permission_decline, "Don't allow"), new zzecl(this, zzl)).setOnCancelListener(new zzecm(this, zzl));
            zzH.create().show();
            zzp(this.zzf, "rtsdi", zzfug.zzd());
        } else {
            activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
            zzp(this.zzf, "asnpdi", zzfug.zzd());
        }
    }

    private final void zzs(Activity activity, @Nullable zzl zzl) {
        String zzo = zzo(R.string.offline_opt_in_confirmation, "You'll get a notification with the link when you're back online");
        zzt.zzp();
        AlertDialog.Builder zzH = zzs.zzH(activity);
        zzH.setMessage(zzo).setOnCancelListener(new zzecn(zzl));
        AlertDialog create = zzH.create();
        create.show();
        Timer timer = new Timer();
        timer.schedule(new zzecr(this, create, timer, zzl), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    private static final PendingIntent zzt(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setClassName(context, AdService.CLASS_NAME);
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        return zzfon.zza(context, 0, intent, zzfon.zza | 1073741824, 0);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzd(Activity activity, zzl zzl, DialogInterface dialogInterface, int i10) {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_action", "confirm");
        zzp(this.zzf, "rtsdc", hashMap);
        activity.startActivity(zzt.zzq().zzg(activity));
        zzq();
        if (zzl != null) {
            zzl.zzb();
        }
    }

    public final void zze(Intent intent) {
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
            String stringExtra2 = intent.getStringExtra("gws_query_id");
            String stringExtra3 = intent.getStringExtra("uri");
            boolean zzx = zzt.zzo().zzx(this.zza);
            HashMap hashMap = new HashMap();
            char c10 = 2;
            if (stringExtra.equals("offline_notification_clicked")) {
                hashMap.put("offline_notification_action", "offline_notification_clicked");
                if (true == zzx) {
                    c10 = 1;
                }
                hashMap.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                hashMap.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                try {
                    Intent launchIntentForPackage = this.zza.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                    if (launchIntentForPackage == null) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW");
                        launchIntentForPackage.setData(Uri.parse(stringExtra3));
                    }
                    launchIntentForPackage.addFlags(268435456);
                    this.zza.startActivity(launchIntentForPackage);
                    hashMap.put("olaa", "olas");
                } catch (ActivityNotFoundException unused) {
                    hashMap.put("olaa", "olaf");
                }
            } else {
                hashMap.put("offline_notification_action", "offline_notification_dismissed");
            }
            zzp(stringExtra2, "offline_notification_action", hashMap);
            try {
                SQLiteDatabase writableDatabase = this.zzd.getWritableDatabase();
                if (c10 == 1) {
                    this.zzd.zzg(writableDatabase, this.zzc, stringExtra2);
                } else {
                    zzech.zzi(writableDatabase, stringExtra2);
                }
            } catch (SQLiteException e10) {
                zzcaa.zzg("Failed to get writable offline buffering database: ".concat(e10.toString()));
            }
        }
    }

    public final void zzf(String[] strArr, int[] iArr, IObjectWrapper iObjectWrapper) {
        int i10 = 0;
        while (i10 < strArr.length) {
            if (!strArr[i10].equals("android.permission.POST_NOTIFICATIONS")) {
                i10++;
            } else {
                zzecu zzecu = (zzecu) ObjectWrapper.unwrap(iObjectWrapper);
                Activity zza2 = zzecu.zza();
                zzl zzb2 = zzecu.zzb();
                HashMap hashMap = new HashMap();
                if (iArr[i10] == 0) {
                    hashMap.put("dialog_action", "confirm");
                    zzq();
                    zzs(zza2, zzb2);
                } else {
                    hashMap.put("dialog_action", "dismiss");
                    if (zzb2 != null) {
                        zzb2.zzb();
                    }
                }
                zzp(this.zzf, "asnpdc", hashMap);
                return;
            }
        }
    }

    public final void zzg(IObjectWrapper iObjectWrapper) {
        zzecu zzecu = (zzecu) ObjectWrapper.unwrap(iObjectWrapper);
        Activity zza2 = zzecu.zza();
        zzl zzb2 = zzecu.zzb();
        this.zzf = zzecu.zzc();
        this.zzg = zzecu.zzd();
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzie)).booleanValue()) {
            zzp(this.zzf, "dialog_impression", zzfug.zzd());
            zzt.zzp();
            AlertDialog.Builder zzH = zzs.zzH(zza2);
            zzH.setTitle(zzo(R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(zzo(R.string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(zzo(R.string.offline_opt_in_confirm, "OK"), new zzeco(this, zza2, zzb2)).setNegativeButton(zzo(R.string.offline_opt_in_decline, "No thanks"), new zzecp(this, zzb2)).setOnCancelListener(new zzecq(this, zzb2));
            zzH.create().show();
            return;
        }
        zzr(zza2, zzb2);
    }

    public final void zzh() {
        this.zzd.zze(new zzecd(this.zzc));
    }

    public final void zzi(IObjectWrapper iObjectWrapper, String str, String str2) {
        String str3;
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzt.zzq().zzh(context, "offline_notification_channel", "AdMob Offline Notifications");
        a0.e G = new a0.e(context, "offline_notification_channel").p(zzo(R.string.offline_notification_title, "View the ad you saved when you were offline")).o(zzo(R.string.offline_notification_text, "Tap to open ad")).h(true).s(zzt(context, "offline_notification_dismissed", str2, str)).n(zzt(context, "offline_notification_clicked", str2, str)).G(context.getApplicationInfo().icon);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        HashMap hashMap = new HashMap();
        try {
            notificationManager.notify(str2, 54321, G.c());
            str3 = "offline_notification_impression";
        } catch (IllegalArgumentException e10) {
            hashMap.put("notification_not_shown_reason", e10.getMessage());
            str3 = "offline_notification_failed";
        }
        zzp(str2, str3, hashMap);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzj(zzl zzl, DialogInterface dialogInterface, int i10) {
        this.zzd.zzc(this.zzf);
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_action", "dismiss");
        zzp(this.zzf, "rtsdc", hashMap);
        if (zzl != null) {
            zzl.zzb();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzk(zzl zzl, DialogInterface dialogInterface) {
        this.zzd.zzc(this.zzf);
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_action", "dismiss");
        zzp(this.zzf, "rtsdc", hashMap);
        if (zzl != null) {
            zzl.zzb();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzl(Activity activity, zzl zzl, DialogInterface dialogInterface, int i10) {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_action", "confirm");
        zzp(this.zzf, "dialog_click", hashMap);
        zzr(activity, zzl);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzm(zzl zzl, DialogInterface dialogInterface, int i10) {
        this.zzd.zzc(this.zzf);
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_action", "dismiss");
        zzp(this.zzf, "dialog_click", hashMap);
        if (zzl != null) {
            zzl.zzb();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzn(zzl zzl, DialogInterface dialogInterface) {
        this.zzd.zzc(this.zzf);
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_action", "dismiss");
        zzp(this.zzf, "dialog_click", hashMap);
        if (zzl != null) {
            zzl.zzb();
        }
    }
}

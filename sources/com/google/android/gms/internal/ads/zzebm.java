package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.ads.internal.zzt;
import com.sumsub.sentry.Device;
import java.util.ArrayList;

public final class zzebm extends zzebn {
    private static final SparseArray zzb;
    private final Context zzc;
    private final zzcvm zzd;
    private final TelephonyManager zze;
    /* access modifiers changed from: private */
    public final zzebe zzf;
    private int zzg;

    static {
        SparseArray sparseArray = new SparseArray();
        zzb = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), zzazr.CONNECTED);
        int ordinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        zzazr zzazr = zzazr.CONNECTING;
        sparseArray.put(ordinal, zzazr);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), zzazr);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), zzazr);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), zzazr.DISCONNECTING);
        int ordinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        zzazr zzazr2 = zzazr.DISCONNECTED;
        sparseArray.put(ordinal2, zzazr2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), zzazr2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), zzazr2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), zzazr2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), zzazr2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), zzazr.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), zzazr);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), zzazr);
    }

    zzebm(Context context, zzcvm zzcvm, zzebe zzebe, zzeba zzeba, zzg zzg2) {
        super(zzeba, zzg2);
        this.zzc = context;
        this.zzd = zzcvm;
        this.zzf = zzebe;
        this.zze = (TelephonyManager) context.getSystemService("phone");
    }

    static /* bridge */ /* synthetic */ zzazi zza(zzebm zzebm, Bundle bundle) {
        zzazb zza = zzazi.zza();
        int i10 = bundle.getInt("cnt", -2);
        int i11 = bundle.getInt("gnt", 0);
        int i12 = 2;
        if (i10 == -1) {
            zzebm.zzg = 2;
        } else {
            zzebm.zzg = 1;
            if (i10 == 0) {
                zza.zzb(2);
            } else if (i10 != 1) {
                zza.zzb(1);
            } else {
                zza.zzb(3);
            }
            switch (i11) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    i12 = 3;
                    break;
                case 13:
                    i12 = 5;
                    break;
                default:
                    i12 = 1;
                    break;
            }
            zza.zza(i12);
        }
        return (zzazi) zza.zzal();
    }

    static /* bridge */ /* synthetic */ zzazr zzb(zzebm zzebm, Bundle bundle) {
        return (zzazr) zzb.get(zzfcm.zza(zzfcm.zza(bundle, Device.F), "network").getInt("active_network_state", -1), zzazr.UNSPECIFIED);
    }

    static /* bridge */ /* synthetic */ byte[] zze(zzebm zzebm, boolean z10, ArrayList arrayList, zzazi zzazi, zzazr zzazr) {
        boolean z11;
        zzazm zzg2 = zzazn.zzg();
        zzg2.zza(arrayList);
        boolean z12 = false;
        if (Settings.Global.getInt(zzebm.zzc.getContentResolver(), "airplane_mode_on", 0) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        zzg2.zzi(zzg(z11));
        zzg2.zzj(zzt.zzq().zzj(zzebm.zzc, zzebm.zze));
        zzg2.zzf(zzebm.zzf.zze());
        zzg2.zze(zzebm.zzf.zzb());
        zzg2.zzb(zzebm.zzf.zza());
        zzg2.zzc(zzazr);
        zzg2.zzd(zzazi);
        zzg2.zzk(zzebm.zzg);
        zzg2.zzl(zzg(z10));
        zzg2.zzh(zzebm.zzf.zzd());
        zzg2.zzg(zzt.zzB().currentTimeMillis());
        if (Settings.Global.getInt(zzebm.zzc.getContentResolver(), "wifi_on", 0) != 0) {
            z12 = true;
        }
        zzg2.zzm(zzg(z12));
        return ((zzazn) zzg2.zzal()).zzax();
    }

    private static final int zzg(boolean z10) {
        return z10 ? 2 : 1;
    }

    public final void zzd(boolean z10) {
        zzfye.zzr(this.zzd.zzb(), new zzebl(this, z10), zzcan.zzf);
    }
}

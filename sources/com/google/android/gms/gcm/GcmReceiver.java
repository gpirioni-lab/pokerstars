package com.google.android.gms.gcm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.iid.zzk;
import com.google.android.gms.wallet.WalletConstants;
import com.google.firebase.messaging.Constants;
import m2.a;

@Deprecated
public class GcmReceiver extends a {
    private static boolean zzr = false;
    private static zzk zzs;
    private static zzk zzt;

    private final int zzd(Context context, Intent intent) {
        if (Log.isLoggable("GcmReceiver", 3)) {
            Log.d("GcmReceiver", "Binding to service");
        }
        if (isOrderedBroadcast()) {
            setResultCode(-1);
        }
        zzd(context, intent.getAction()).zzd(intent, goAsync());
        return -1;
    }

    private static int zze(Context context, Intent intent) {
        ComponentName componentName;
        ServiceInfo serviceInfo;
        String str;
        String str2;
        if (Log.isLoggable("GcmReceiver", 3)) {
            Log.d("GcmReceiver", "Starting service");
        }
        ResolveInfo resolveService = context.getPackageManager().resolveService(intent, 0);
        if (resolveService == null || (serviceInfo = resolveService.serviceInfo) == null) {
            Log.e("GcmReceiver", "Failed to resolve target intent service, skipping classname enforcement");
        } else if (!context.getPackageName().equals(serviceInfo.packageName) || (str = serviceInfo.name) == null) {
            String str3 = serviceInfo.packageName;
            String str4 = serviceInfo.name;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 94 + String.valueOf(str4).length());
            sb2.append("Error resolving target intent service, skipping classname enforcement. Resolved service was: ");
            sb2.append(str3);
            sb2.append("/");
            sb2.append(str4);
            Log.e("GcmReceiver", sb2.toString());
        } else {
            if (str.startsWith(".")) {
                String valueOf = String.valueOf(context.getPackageName());
                if (str.length() != 0) {
                    str = valueOf.concat(str);
                } else {
                    str = new String(valueOf);
                }
            }
            if (Log.isLoggable("GcmReceiver", 3)) {
                String valueOf2 = String.valueOf(str);
                if (valueOf2.length() != 0) {
                    str2 = "Restricting intent to a specific service: ".concat(valueOf2);
                } else {
                    str2 = new String("Restricting intent to a specific service: ");
                }
                Log.d("GcmReceiver", str2);
            }
            intent.setClassName(context.getPackageName(), str);
        }
        try {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                componentName = a.startWakefulService(context, intent);
            } else {
                componentName = context.startService(intent);
                Log.d("GcmReceiver", "Missing wake lock permission, service start may be delayed");
            }
            if (componentName != null) {
                return -1;
            }
            Log.e("GcmReceiver", "Error while delivering the message: ServiceIntent not found.");
            return WalletConstants.ERROR_CODE_INVALID_PARAMETERS;
        } catch (SecurityException e10) {
            Log.e("GcmReceiver", "Error while delivering the message to the serviceIntent", e10);
            return 401;
        } catch (IllegalStateException e11) {
            String valueOf3 = String.valueOf(e11);
            StringBuilder sb3 = new StringBuilder(valueOf3.length() + 45);
            sb3.append("Failed to start service while in background: ");
            sb3.append(valueOf3);
            Log.e("GcmReceiver", sb3.toString());
            return WalletConstants.ERROR_CODE_SERVICE_UNAVAILABLE;
        }
    }

    public void onReceive(Context context, Intent intent) {
        boolean z10;
        int i10;
        int i11;
        if (Log.isLoggable("GcmReceiver", 3)) {
            Log.d("GcmReceiver", "received new intent");
        }
        intent.setComponent((ComponentName) null);
        intent.setPackage(context.getPackageName());
        if ("google.com/iid".equals(intent.getStringExtra(Constants.MessagePayloadKeys.FROM))) {
            intent.setAction("com.google.android.gms.iid.InstanceID");
        }
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z11 = false;
        if (stringExtra != null) {
            intent.putExtra(Constants.MessagePayloadKeys.RAW_DATA, Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        if (isOrderedBroadcast()) {
            setResultCode(500);
        }
        if (!PlatformVersion.isAtLeastO() || context.getApplicationInfo().targetSdkVersion < 26) {
            z10 = false;
        } else {
            z10 = true;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z11 = true;
        }
        if (!z10 || z11) {
            if ("com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction())) {
                i11 = zze(context, intent);
            } else {
                i11 = zze(context, intent);
            }
            if (!PlatformVersion.isAtLeastO() || i11 != 402) {
                i10 = i11;
            } else {
                zzd(context, intent);
                i10 = 403;
            }
        } else {
            i10 = zzd(context, intent);
        }
        if (isOrderedBroadcast()) {
            setResultCode(i10);
        }
    }

    private final synchronized zzk zzd(Context context, String str) {
        if ("com.google.android.c2dm.intent.RECEIVE".equals(str)) {
            if (zzt == null) {
                zzt = new zzk(context, str);
            }
            return zzt;
        }
        if (zzs == null) {
            zzs = new zzk(context, str);
        }
        return zzs;
    }
}

package com.google.android.gms.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

@Deprecated
public class InstanceIDListenerService extends zze {
    static void zzd(Context context, zzak zzak) {
        zzak.zzz();
        Intent intent = new Intent("com.google.android.gms.iid.InstanceID");
        intent.putExtra("CMD", "RST");
        intent.setClassName(context, "com.google.android.gms.gcm.GcmReceiver");
        context.sendBroadcast(intent);
    }

    public void handleIntent(Intent intent) {
        String str;
        String str2;
        if ("com.google.android.gms.iid.InstanceID".equals(intent.getAction())) {
            Bundle bundle = null;
            String stringExtra = intent.getStringExtra("subtype");
            if (stringExtra != null) {
                bundle = new Bundle();
                bundle.putString("subtype", stringExtra);
            }
            InstanceID instance = InstanceID.getInstance(this, bundle);
            String stringExtra2 = intent.getStringExtra("CMD");
            if (Log.isLoggable("InstanceID", 3)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(stringExtra).length() + 34 + String.valueOf(stringExtra2).length());
                sb2.append("Service command. subtype:");
                sb2.append(stringExtra);
                sb2.append(" command:");
                sb2.append(stringExtra2);
                Log.d("InstanceID", sb2.toString());
            }
            if ("RST".equals(stringExtra2)) {
                instance.zzo();
                onTokenRefresh();
            } else if ("RST_FULL".equals(stringExtra2)) {
                if (!InstanceID.zzp().isEmpty()) {
                    InstanceID.zzp().zzz();
                    onTokenRefresh();
                }
            } else if ("SYNC".equals(stringExtra2)) {
                zzak zzp = InstanceID.zzp();
                String valueOf = String.valueOf(stringExtra);
                if ("|T|".length() != 0) {
                    str = valueOf.concat("|T|");
                } else {
                    str = new String(valueOf);
                }
                zzp.zzi(str);
                String valueOf2 = String.valueOf(stringExtra);
                if ("|T-timestamp|".length() != 0) {
                    str2 = valueOf2.concat("|T-timestamp|");
                } else {
                    str2 = new String(valueOf2);
                }
                zzp.zzi(str2);
                onTokenRefresh();
            }
        }
    }

    public void onTokenRefresh() {
    }
}

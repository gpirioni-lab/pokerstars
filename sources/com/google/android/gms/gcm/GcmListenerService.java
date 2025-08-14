package com.google.android.gms.gcm;

import android.os.Bundle;
import com.google.android.gms.iid.zze;
import com.google.android.gms.internal.gcm.zzl;
import com.google.android.gms.internal.gcm.zzm;
import com.google.firebase.messaging.Constants;
import java.util.Iterator;

@Deprecated
public class GcmListenerService extends zze {
    private zzl zzg = zzm.zzdk;

    static void zzd(Bundle bundle) {
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next != null && next.startsWith(Constants.MessagePayloadKeys.RESERVED_CLIENT_LIB_PREFIX)) {
                it.remove();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0105, code lost:
        if (r3.importance == 100) goto L_0x0109;
     */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0113  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void handleIntent(android.content.Intent r9) {
        /*
            r8 = this;
            java.lang.String r0 = r9.getAction()
            java.lang.String r1 = "com.google.android.c2dm.intent.RECEIVE"
            boolean r0 = r1.equals(r0)
            java.lang.String r1 = "GcmListenerService"
            if (r0 != 0) goto L_0x002c
            java.lang.String r0 = "Unknown intent action: "
            java.lang.String r9 = r9.getAction()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            int r2 = r9.length()
            if (r2 == 0) goto L_0x0023
            java.lang.String r9 = r0.concat(r9)
            goto L_0x0028
        L_0x0023:
            java.lang.String r9 = new java.lang.String
            r9.<init>(r0)
        L_0x0028:
            android.util.Log.w(r1, r9)
            return
        L_0x002c:
            java.lang.String r0 = "message_type"
            java.lang.String r2 = r9.getStringExtra(r0)
            java.lang.String r3 = "gcm"
            if (r2 != 0) goto L_0x0037
            r2 = r3
        L_0x0037:
            r4 = -1
            int r5 = r2.hashCode()
            r6 = 1
            r7 = 0
            switch(r5) {
                case -2062414158: goto L_0x0061;
                case 102161: goto L_0x0058;
                case 814694033: goto L_0x004d;
                case 814800675: goto L_0x0042;
                default: goto L_0x0041;
            }
        L_0x0041:
            goto L_0x006b
        L_0x0042:
            java.lang.String r3 = "send_event"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x004b
            goto L_0x006b
        L_0x004b:
            r4 = 3
            goto L_0x006b
        L_0x004d:
            java.lang.String r3 = "send_error"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x0056
            goto L_0x006b
        L_0x0056:
            r4 = 2
            goto L_0x006b
        L_0x0058:
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x005f
            goto L_0x006b
        L_0x005f:
            r4 = 1
            goto L_0x006b
        L_0x0061:
            java.lang.String r3 = "deleted_messages"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x006a
            goto L_0x006b
        L_0x006a:
            r4 = 0
        L_0x006b:
            java.lang.String r3 = "google.message_id"
            switch(r4) {
                case 0: goto L_0x018c;
                case 1: goto L_0x00a5;
                case 2: goto L_0x008f;
                case 3: goto L_0x0087;
                default: goto L_0x0070;
            }
        L_0x0070:
            java.lang.String r9 = "Received message with unknown type: "
            int r0 = r2.length()
            if (r0 == 0) goto L_0x007d
            java.lang.String r9 = r9.concat(r2)
            goto L_0x0083
        L_0x007d:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r9)
            r9 = r0
        L_0x0083:
            android.util.Log.w(r1, r9)
            return
        L_0x0087:
            java.lang.String r9 = r9.getStringExtra(r3)
            r8.onMessageSent(r9)
            return
        L_0x008f:
            java.lang.String r0 = r9.getStringExtra(r3)
            if (r0 != 0) goto L_0x009b
            java.lang.String r0 = "message_id"
            java.lang.String r0 = r9.getStringExtra(r0)
        L_0x009b:
            java.lang.String r1 = "error"
            java.lang.String r9 = r9.getStringExtra(r1)
            r8.onSendError(r0, r9)
            return
        L_0x00a5:
            android.os.Bundle r9 = r9.getExtras()
            r9.remove(r0)
            java.lang.String r0 = "androidx.contentpager.content.wakelockid"
            r9.remove(r0)
            java.lang.String r0 = "gcm.n.e"
            java.lang.String r1 = com.google.android.gms.gcm.zzd.zzd(r9, r0)
            java.lang.String r2 = "1"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x00ca
            java.lang.String r1 = "gcm.n.icon"
            java.lang.String r1 = com.google.android.gms.gcm.zzd.zzd(r9, r1)
            if (r1 == 0) goto L_0x00c8
            goto L_0x00ca
        L_0x00c8:
            r1 = 0
            goto L_0x00cb
        L_0x00ca:
            r1 = 1
        L_0x00cb:
            if (r1 == 0) goto L_0x0171
            java.lang.String r1 = "keyguard"
            java.lang.Object r1 = r8.getSystemService(r1)
            android.app.KeyguardManager r1 = (android.app.KeyguardManager) r1
            boolean r1 = r1.inKeyguardRestrictedInputMode()
            if (r1 != 0) goto L_0x0108
            int r1 = android.os.Process.myPid()
            java.lang.String r2 = "activity"
            java.lang.Object r2 = r8.getSystemService(r2)
            android.app.ActivityManager r2 = (android.app.ActivityManager) r2
            java.util.List r2 = r2.getRunningAppProcesses()
            if (r2 == 0) goto L_0x0108
            java.util.Iterator r2 = r2.iterator()
        L_0x00f1:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0108
            java.lang.Object r3 = r2.next()
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3
            int r4 = r3.pid
            if (r4 != r1) goto L_0x00f1
            int r1 = r3.importance
            r2 = 100
            if (r1 != r2) goto L_0x0108
            goto L_0x0109
        L_0x0108:
            r6 = 0
        L_0x0109:
            if (r6 != 0) goto L_0x0113
            com.google.android.gms.gcm.zzd r0 = com.google.android.gms.gcm.zzd.zzd(r8)
            r0.zze(r9)
            return
        L_0x0113:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.util.Set r2 = r9.keySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0120:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0156
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = r9.getString(r3)
            java.lang.String r5 = "gcm.notification."
            boolean r6 = r3.startsWith(r5)
            java.lang.String r7 = "gcm.n."
            if (r6 == 0) goto L_0x013e
            java.lang.String r3 = r3.replace(r5, r7)
        L_0x013e:
            boolean r5 = r3.startsWith(r7)
            if (r5 == 0) goto L_0x0120
            boolean r5 = r0.equals(r3)
            if (r5 != 0) goto L_0x0152
            r5 = 6
            java.lang.String r3 = r3.substring(r5)
            r1.putString(r3, r4)
        L_0x0152:
            r2.remove()
            goto L_0x0120
        L_0x0156:
            java.lang.String r0 = "sound2"
            java.lang.String r2 = r1.getString(r0)
            if (r2 == 0) goto L_0x0166
            r1.remove(r0)
            java.lang.String r0 = "sound"
            r1.putString(r0, r2)
        L_0x0166:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L_0x0171
            java.lang.String r0 = "notification"
            r9.putBundle(r0, r1)
        L_0x0171:
            java.lang.String r0 = "from"
            java.lang.String r1 = r9.getString(r0)
            r9.remove(r0)
            zzd(r9)
            com.google.android.gms.internal.gcm.zzl r0 = r8.zzg
            java.lang.String r2 = "onMessageReceived"
            r0.zzl(r2)
            r8.onMessageReceived(r1, r9)     // Catch:{ all -> 0x0188 }
            return
        L_0x0188:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x018a }
        L_0x018a:
            r9 = move-exception
            throw r9
        L_0x018c:
            r8.onDeletedMessages()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.gcm.GcmListenerService.handleIntent(android.content.Intent):void");
    }

    public void onCreate() {
        super.onCreate();
        zzm.zzab();
        this.zzg = zzm.zzdk;
    }

    public void onDeletedMessages() {
    }

    public void onMessageReceived(String str, Bundle bundle) {
    }

    public void onMessageSent(String str) {
    }

    public void onSendError(String str, String str2) {
    }
}

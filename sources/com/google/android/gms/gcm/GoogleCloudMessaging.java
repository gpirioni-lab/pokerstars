package com.google.android.gms.gcm;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import androidx.collection.a;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.iid.InstanceID;
import com.google.android.gms.iid.zzaf;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Deprecated
public class GoogleCloudMessaging {
    public static final String ERROR_MAIN_THREAD = "MAIN_THREAD";
    public static final String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    public static final String INSTANCE_ID_SCOPE = "GCM";
    @Deprecated
    public static final String MESSAGE_TYPE_DELETED = "deleted_messages";
    @Deprecated
    public static final String MESSAGE_TYPE_MESSAGE = "gcm";
    @Deprecated
    public static final String MESSAGE_TYPE_SEND_ERROR = "send_error";
    @Deprecated
    public static final String MESSAGE_TYPE_SEND_EVENT = "send_event";
    private static GoogleCloudMessaging zzae;
    private static final AtomicInteger zzah = new AtomicInteger(1);
    private PendingIntent zzaf;
    private final Map<String, Handler> zzag = Collections.synchronizedMap(new a());
    /* access modifiers changed from: private */
    public final BlockingQueue<Intent> zzai = new LinkedBlockingQueue();
    private final Messenger zzaj = new Messenger(new zzf(this, Looper.getMainLooper()));
    /* access modifiers changed from: private */
    public Context zzl;

    @Deprecated
    public static synchronized GoogleCloudMessaging getInstance(Context context) {
        GoogleCloudMessaging googleCloudMessaging;
        synchronized (GoogleCloudMessaging.class) {
            if (zzae == null) {
                zze(context);
                GoogleCloudMessaging googleCloudMessaging2 = new GoogleCloudMessaging();
                zzae = googleCloudMessaging2;
                googleCloudMessaging2.zzl = context.getApplicationContext();
            }
            googleCloudMessaging = zzae;
        }
        return googleCloudMessaging;
    }

    /* access modifiers changed from: private */
    public final boolean zzd(Intent intent) {
        Handler remove;
        String stringExtra = intent.getStringExtra("In-Reply-To");
        if (stringExtra == null && intent.hasExtra(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
            stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MSGID);
        }
        if (stringExtra == null || (remove = this.zzag.remove(stringExtra)) == null) {
            return false;
        }
        Message obtain = Message.obtain();
        obtain.obj = intent;
        return remove.sendMessage(obtain);
    }

    static void zze(Context context) {
        String packageName = context.getPackageName();
        StringBuilder sb2 = new StringBuilder(String.valueOf(packageName).length() + 48);
        sb2.append("GCM SDK is deprecated, ");
        sb2.append(packageName);
        sb2.append(" should update to use FCM");
        Log.w("GCM", sb2.toString());
    }

    public static int zzf(Context context) {
        String zzl2 = zzaf.zzl(context);
        if (zzl2 == null) {
            return -1;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(zzl2, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return -1;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    private final synchronized void zzh() {
        PendingIntent pendingIntent = this.zzaf;
        if (pendingIntent != null) {
            pendingIntent.cancel();
            this.zzaf = null;
        }
    }

    @Deprecated
    public void close() {
        zzae = null;
        zzd.zzk = null;
        zzh();
    }

    @Deprecated
    public String getMessageType(Intent intent) {
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction())) {
            return null;
        }
        String stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MESSAGE_TYPE);
        if (stringExtra != null) {
            return stringExtra;
        }
        return "gcm";
    }

    @Deprecated
    public synchronized String register(String... strArr) throws IOException {
        return zzd(zzaf.zzk(this.zzl), strArr);
    }

    @Deprecated
    public void send(String str, String str2, Bundle bundle) throws IOException {
        send(str, str2, -1, bundle);
    }

    @Deprecated
    public synchronized void unregister() throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            InstanceID.getInstance(this.zzl).deleteInstanceID();
        } else {
            throw new IOException("MAIN_THREAD");
        }
    }

    @Deprecated
    public void send(String str, String str2, long j10, Bundle bundle) throws IOException {
        if (str != null) {
            String zzl2 = zzaf.zzl(this.zzl);
            if (zzl2 != null) {
                Intent intent = new Intent("com.google.android.gcm.intent.SEND");
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                zze(intent);
                intent.setPackage(zzl2);
                intent.putExtra(Constants.MessagePayloadKeys.TO, str);
                intent.putExtra(Constants.MessagePayloadKeys.MSGID, str2);
                intent.putExtra(Constants.MessagePayloadKeys.TTL, Long.toString(j10));
                int indexOf = str.indexOf(64);
                String substring = indexOf > 0 ? str.substring(0, indexOf) : str;
                InstanceID.getInstance(this.zzl);
                intent.putExtra("google.from", InstanceID.zzp().zzf("", substring, "GCM"));
                if (zzl2.contains(".gsf")) {
                    Bundle bundle2 = new Bundle();
                    for (String next : bundle.keySet()) {
                        Object obj = bundle.get(next);
                        if (obj instanceof String) {
                            String valueOf = String.valueOf(next);
                            bundle2.putString(valueOf.length() != 0 ? Constants.MessageNotificationKeys.RESERVED_PREFIX.concat(valueOf) : new String(Constants.MessageNotificationKeys.RESERVED_PREFIX), (String) obj);
                        }
                    }
                    bundle2.putString(Constants.MessagePayloadKeys.TO, str);
                    bundle2.putString(Constants.MessagePayloadKeys.MSGID, str2);
                    InstanceID.getInstance(this.zzl).zze("GCM", "upstream", bundle2);
                    return;
                }
                this.zzl.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
                return;
            }
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        throw new IllegalArgumentException("Missing 'to'");
    }

    private final synchronized void zze(Intent intent) {
        if (this.zzaf == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            this.zzaf = PendingIntent.getBroadcast(this.zzl, 0, intent2, 0);
        }
        intent.putExtra(com.sumsub.sentry.a.f32726h, this.zzaf);
    }

    @ShowFirstParty
    @Deprecated
    @VisibleForTesting
    private final synchronized String zzd(boolean z10, String... strArr) throws IOException {
        String zzl2 = zzaf.zzl(this.zzl);
        if (zzl2 == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("No senderIds");
        } else {
            StringBuilder sb2 = new StringBuilder(strArr[0]);
            for (int i10 = 1; i10 < strArr.length; i10++) {
                sb2.append(',');
                sb2.append(strArr[i10]);
            }
            String sb3 = sb2.toString();
            Bundle bundle = new Bundle();
            if (zzl2.contains(".gsf")) {
                bundle.putString("legacy.sender", sb3);
                return InstanceID.getInstance(this.zzl).getToken(sb3, "GCM", bundle);
            }
            bundle.putString("sender", sb3);
            Intent zzd = zzd(bundle, z10);
            if (zzd != null) {
                String stringExtra = zzd.getStringExtra("registration_id");
                if (stringExtra != null) {
                    return stringExtra;
                }
                String stringExtra2 = zzd.getStringExtra(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                if (stringExtra2 != null) {
                    throw new IOException(stringExtra2);
                }
                throw new IOException("SERVICE_NOT_AVAILABLE");
            }
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
    }

    @Deprecated
    private final Intent zzd(Bundle bundle, boolean z10) throws IOException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        } else if (zzf(this.zzl) >= 0) {
            Intent intent = new Intent(z10 ? "com.google.iid.TOKEN_REQUEST" : "com.google.android.c2dm.intent.REGISTER");
            intent.setPackage(zzaf.zzl(this.zzl));
            zze(intent);
            int andIncrement = zzah.getAndIncrement();
            StringBuilder sb2 = new StringBuilder(21);
            sb2.append("google.rpc");
            sb2.append(andIncrement);
            intent.putExtra(Constants.MessagePayloadKeys.MSGID, sb2.toString());
            intent.putExtras(bundle);
            intent.putExtra("google.messenger", this.zzaj);
            if (z10) {
                this.zzl.sendBroadcast(intent);
            } else {
                this.zzl.startService(intent);
            }
            try {
                return this.zzai.poll(30000, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e10) {
                throw new IOException(e10.getMessage());
            }
        } else {
            throw new IOException("Google Play Services missing");
        }
    }
}

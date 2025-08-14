package com.google.android.gms.gcm;

import android.annotation.TargetApi;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gcm.zzg;
import com.google.android.gms.internal.gcm.zzj;
import com.google.android.gms.internal.gcm.zzl;
import com.google.android.gms.internal.gcm.zzm;
import com.google.android.gms.internal.gcm.zzq;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

public abstract class GcmTaskService extends Service {
    public static final String SERVICE_ACTION_EXECUTE_TASK = "com.google.android.gms.gcm.ACTION_TASK_READY";
    public static final String SERVICE_ACTION_INITIALIZE = "com.google.android.gms.gcm.SERVICE_ACTION_INITIALIZE";
    public static final String SERVICE_PERMISSION = "com.google.android.gms.permission.BIND_NETWORK_TASK_SERVICE";
    /* access modifiers changed from: private */
    public ComponentName componentName;
    /* access modifiers changed from: private */
    public final Object lock = new Object();
    /* access modifiers changed from: private */
    public zzl zzg;
    /* access modifiers changed from: private */
    public int zzu;
    private ExecutorService zzv;
    private Messenger zzw;
    /* access modifiers changed from: private */
    public GcmNetworkManager zzx;

    @TargetApi(21)
    @VisibleForTesting
    class zzd extends zzj {
        zzd(Looper looper) {
            super(looper);
        }

        public final void handleMessage(Message message) {
            Messenger messenger;
            if (!UidVerifier.uidHasPackageName(GcmTaskService.this, message.sendingUid, "com.google.android.gms")) {
                Log.e("GcmTaskService", "unable to verify presence of Google Play Services");
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                Bundle data = message.getData();
                if (!data.isEmpty() && (messenger = message.replyTo) != null) {
                    String string = data.getString("tag");
                    ArrayList parcelableArrayList = data.getParcelableArrayList("triggered_uris");
                    long j10 = data.getLong("max_exec_duration", 180);
                    if (!GcmTaskService.this.zzg(string)) {
                        GcmTaskService.this.zzd(new zze(string, messenger, data.getBundle("extras"), j10, (List<Uri>) parcelableArrayList));
                    }
                }
            } else if (i10 != 2) {
                if (i10 != 4) {
                    String valueOf = String.valueOf(message);
                    StringBuilder sb2 = new StringBuilder(valueOf.length() + 31);
                    sb2.append("Unrecognized message received: ");
                    sb2.append(valueOf);
                    Log.e("GcmTaskService", sb2.toString());
                    return;
                }
                GcmTaskService.this.onInitializeTasks();
            } else if (Log.isLoggable("GcmTaskService", 3)) {
                String valueOf2 = String.valueOf(message);
                StringBuilder sb3 = new StringBuilder(valueOf2.length() + 45);
                sb3.append("ignoring unimplemented stop message for now: ");
                sb3.append(valueOf2);
                Log.d("GcmTaskService", sb3.toString());
            }
        }
    }

    class zze implements Runnable {
        private final Bundle extras;
        private final String tag;
        private final List<Uri> zzaa;
        private final long zzab;
        @Nullable
        private final zzg zzac;
        @Nullable
        private final Messenger zzad;

        zze(String str, @NonNull IBinder iBinder, Bundle bundle, long j10, List<Uri> list) {
            zzg zzg;
            this.tag = str;
            if (iBinder == null) {
                zzg = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gcm.INetworkTaskCallback");
                if (queryLocalInterface instanceof zzg) {
                    zzg = (zzg) queryLocalInterface;
                } else {
                    zzg = new zzh(iBinder);
                }
            }
            this.zzac = zzg;
            this.extras = bundle;
            this.zzab = j10;
            this.zzaa = list;
            this.zzad = null;
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x005a, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void zze(int r6) {
            /*
                r5 = this;
                com.google.android.gms.gcm.GcmTaskService r0 = com.google.android.gms.gcm.GcmTaskService.this
                java.lang.Object r0 = r0.lock
                monitor-enter(r0)
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ RemoteException -> 0x00cc }
                com.google.android.gms.gcm.GcmNetworkManager r1 = r1.zzx     // Catch:{ RemoteException -> 0x00cc }
                java.lang.String r2 = r5.tag     // Catch:{ RemoteException -> 0x00cc }
                com.google.android.gms.gcm.GcmTaskService r3 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ RemoteException -> 0x00cc }
                android.content.ComponentName r3 = r3.componentName     // Catch:{ RemoteException -> 0x00cc }
                java.lang.String r3 = r3.getClassName()     // Catch:{ RemoteException -> 0x00cc }
                boolean r1 = r1.zzf(r2, r3)     // Catch:{ RemoteException -> 0x00cc }
                if (r1 == 0) goto L_0x005b
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x0161 }
                java.lang.String r1 = r5.tag     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                android.content.ComponentName r2 = r2.componentName     // Catch:{ all -> 0x0161 }
                java.lang.String r2 = r2.getClassName()     // Catch:{ all -> 0x0161 }
                r6.zze(r1, r2)     // Catch:{ all -> 0x0161 }
                boolean r6 = r5.zzg()     // Catch:{ all -> 0x0161 }
                if (r6 != 0) goto L_0x0059
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                android.content.ComponentName r1 = r1.componentName     // Catch:{ all -> 0x0161 }
                java.lang.String r1 = r1.getClassName()     // Catch:{ all -> 0x0161 }
                boolean r6 = r6.zzf(r1)     // Catch:{ all -> 0x0161 }
                if (r6 != 0) goto L_0x0059
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                int r1 = r6.zzu     // Catch:{ all -> 0x0161 }
                r6.stopSelf(r1)     // Catch:{ all -> 0x0161 }
            L_0x0059:
                monitor-exit(r0)     // Catch:{ all -> 0x0161 }
                return
            L_0x005b:
                boolean r1 = r5.zzg()     // Catch:{ RemoteException -> 0x00cc }
                if (r1 == 0) goto L_0x008a
                android.os.Messenger r1 = r5.zzad     // Catch:{ RemoteException -> 0x00cc }
                android.os.Message r2 = android.os.Message.obtain()     // Catch:{ RemoteException -> 0x00cc }
                r3 = 3
                r2.what = r3     // Catch:{ RemoteException -> 0x00cc }
                r2.arg1 = r6     // Catch:{ RemoteException -> 0x00cc }
                android.os.Bundle r6 = new android.os.Bundle     // Catch:{ RemoteException -> 0x00cc }
                r6.<init>()     // Catch:{ RemoteException -> 0x00cc }
                java.lang.String r3 = "component"
                com.google.android.gms.gcm.GcmTaskService r4 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ RemoteException -> 0x00cc }
                android.content.ComponentName r4 = r4.componentName     // Catch:{ RemoteException -> 0x00cc }
                r6.putParcelable(r3, r4)     // Catch:{ RemoteException -> 0x00cc }
                java.lang.String r3 = "tag"
                java.lang.String r4 = r5.tag     // Catch:{ RemoteException -> 0x00cc }
                r6.putString(r3, r4)     // Catch:{ RemoteException -> 0x00cc }
                r2.setData(r6)     // Catch:{ RemoteException -> 0x00cc }
                r1.send(r2)     // Catch:{ RemoteException -> 0x00cc }
                goto L_0x008f
            L_0x008a:
                com.google.android.gms.gcm.zzg r1 = r5.zzac     // Catch:{ RemoteException -> 0x00cc }
                r1.zzf(r6)     // Catch:{ RemoteException -> 0x00cc }
            L_0x008f:
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x0161 }
                java.lang.String r1 = r5.tag     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                android.content.ComponentName r2 = r2.componentName     // Catch:{ all -> 0x0161 }
                java.lang.String r2 = r2.getClassName()     // Catch:{ all -> 0x0161 }
                r6.zze(r1, r2)     // Catch:{ all -> 0x0161 }
                boolean r6 = r5.zzg()     // Catch:{ all -> 0x0161 }
                if (r6 != 0) goto L_0x0124
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                android.content.ComponentName r1 = r1.componentName     // Catch:{ all -> 0x0161 }
                java.lang.String r1 = r1.getClassName()     // Catch:{ all -> 0x0161 }
                boolean r6 = r6.zzf(r1)     // Catch:{ all -> 0x0161 }
                if (r6 != 0) goto L_0x0124
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                int r1 = r6.zzu     // Catch:{ all -> 0x0161 }
                r6.stopSelf(r1)     // Catch:{ all -> 0x0161 }
                goto L_0x0124
            L_0x00ca:
                r6 = move-exception
                goto L_0x0126
            L_0x00cc:
                java.lang.String r6 = "GcmTaskService"
                java.lang.String r1 = "Error reporting result of operation to scheduler for "
                java.lang.String r2 = r5.tag     // Catch:{ all -> 0x00ca }
                java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ all -> 0x00ca }
                int r3 = r2.length()     // Catch:{ all -> 0x00ca }
                if (r3 == 0) goto L_0x00e1
                java.lang.String r1 = r1.concat(r2)     // Catch:{ all -> 0x00ca }
                goto L_0x00e7
            L_0x00e1:
                java.lang.String r2 = new java.lang.String     // Catch:{ all -> 0x00ca }
                r2.<init>(r1)     // Catch:{ all -> 0x00ca }
                r1 = r2
            L_0x00e7:
                android.util.Log.e(r6, r1)     // Catch:{ all -> 0x00ca }
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x0161 }
                java.lang.String r1 = r5.tag     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                android.content.ComponentName r2 = r2.componentName     // Catch:{ all -> 0x0161 }
                java.lang.String r2 = r2.getClassName()     // Catch:{ all -> 0x0161 }
                r6.zze(r1, r2)     // Catch:{ all -> 0x0161 }
                boolean r6 = r5.zzg()     // Catch:{ all -> 0x0161 }
                if (r6 != 0) goto L_0x0124
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmNetworkManager r6 = r6.zzx     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                android.content.ComponentName r1 = r1.componentName     // Catch:{ all -> 0x0161 }
                java.lang.String r1 = r1.getClassName()     // Catch:{ all -> 0x0161 }
                boolean r6 = r6.zzf(r1)     // Catch:{ all -> 0x0161 }
                if (r6 != 0) goto L_0x0124
                com.google.android.gms.gcm.GcmTaskService r6 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                int r1 = r6.zzu     // Catch:{ all -> 0x0161 }
                r6.stopSelf(r1)     // Catch:{ all -> 0x0161 }
            L_0x0124:
                monitor-exit(r0)     // Catch:{ all -> 0x0161 }
                return
            L_0x0126:
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmNetworkManager r1 = r1.zzx     // Catch:{ all -> 0x0161 }
                java.lang.String r2 = r5.tag     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmTaskService r3 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                android.content.ComponentName r3 = r3.componentName     // Catch:{ all -> 0x0161 }
                java.lang.String r3 = r3.getClassName()     // Catch:{ all -> 0x0161 }
                r1.zze(r2, r3)     // Catch:{ all -> 0x0161 }
                boolean r1 = r5.zzg()     // Catch:{ all -> 0x0161 }
                if (r1 != 0) goto L_0x0160
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmNetworkManager r1 = r1.zzx     // Catch:{ all -> 0x0161 }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                android.content.ComponentName r2 = r2.componentName     // Catch:{ all -> 0x0161 }
                java.lang.String r2 = r2.getClassName()     // Catch:{ all -> 0x0161 }
                boolean r1 = r1.zzf(r2)     // Catch:{ all -> 0x0161 }
                if (r1 != 0) goto L_0x0160
                com.google.android.gms.gcm.GcmTaskService r1 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0161 }
                int r2 = r1.zzu     // Catch:{ all -> 0x0161 }
                r1.stopSelf(r2)     // Catch:{ all -> 0x0161 }
            L_0x0160:
                throw r6     // Catch:{ all -> 0x0161 }
            L_0x0161:
                r6 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0161 }
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.gcm.GcmTaskService.zze.zze(int):void");
        }

        private final boolean zzg() {
            return this.zzad != null;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:22:0x004d, code lost:
            r2 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x004e, code lost:
            zzd(r1, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0051, code lost:
            throw r2;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
                r8 = this;
                com.google.android.gms.gcm.zzp r0 = new com.google.android.gms.gcm.zzp
                java.lang.String r1 = "nts:client:onRunTask:"
                java.lang.String r2 = r8.tag
                java.lang.String r2 = java.lang.String.valueOf(r2)
                int r3 = r2.length()
                if (r3 == 0) goto L_0x0015
                java.lang.String r1 = r1.concat(r2)
                goto L_0x001b
            L_0x0015:
                java.lang.String r2 = new java.lang.String
                r2.<init>(r1)
                r1 = r2
            L_0x001b:
                r0.<init>(r1)
                com.google.android.gms.gcm.TaskParams r1 = new com.google.android.gms.gcm.TaskParams     // Catch:{ all -> 0x004b }
                java.lang.String r3 = r8.tag     // Catch:{ all -> 0x004b }
                android.os.Bundle r4 = r8.extras     // Catch:{ all -> 0x004b }
                long r5 = r8.zzab     // Catch:{ all -> 0x004b }
                java.util.List<android.net.Uri> r7 = r8.zzaa     // Catch:{ all -> 0x004b }
                r2 = r1
                r2.<init>(r3, r4, r5, r7)     // Catch:{ all -> 0x004b }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x004b }
                com.google.android.gms.internal.gcm.zzl r2 = r2.zzg     // Catch:{ all -> 0x004b }
                java.lang.String r3 = "onRunTask"
                int r4 = com.google.android.gms.internal.gcm.zzp.zzdo     // Catch:{ all -> 0x004b }
                r2.zzd(r3, r4)     // Catch:{ all -> 0x004b }
                com.google.android.gms.gcm.GcmTaskService r2 = com.google.android.gms.gcm.GcmTaskService.this     // Catch:{ all -> 0x0047 }
                int r1 = r2.onRunTask(r1)     // Catch:{ all -> 0x0047 }
                r8.zze(r1)     // Catch:{ all -> 0x004b }
                r1 = 0
                zzd((java.lang.Throwable) r1, (com.google.android.gms.gcm.zzp) r0)
                return
            L_0x0047:
                r1 = move-exception
                throw r1     // Catch:{ all -> 0x0049 }
            L_0x0049:
                r1 = move-exception
                throw r1     // Catch:{ all -> 0x004b }
            L_0x004b:
                r1 = move-exception
                throw r1     // Catch:{ all -> 0x004d }
            L_0x004d:
                r2 = move-exception
                zzd((java.lang.Throwable) r1, (com.google.android.gms.gcm.zzp) r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.gcm.GcmTaskService.zze.run():void");
        }

        private static /* synthetic */ void zzd(Throwable th2, zzp zzp) {
            if (th2 != null) {
                try {
                    zzp.close();
                } catch (Throwable th3) {
                    zzq.zzd(th2, th3);
                }
            } else {
                zzp.close();
            }
        }

        zze(String str, @NonNull Messenger messenger, Bundle bundle, long j10, List<Uri> list) {
            this.tag = str;
            this.zzad = messenger;
            this.extras = bundle;
            this.zzab = j10;
            this.zzaa = list;
            this.zzac = null;
        }
    }

    private final void zzd(int i10) {
        synchronized (this.lock) {
            this.zzu = i10;
            if (!this.zzx.zzf(this.componentName.getClassName())) {
                stopSelf(this.zzu);
            }
        }
    }

    /* access modifiers changed from: private */
    public final boolean zzg(String str) {
        boolean z10;
        synchronized (this.lock) {
            z10 = !this.zzx.zzd(str, this.componentName.getClassName());
            if (z10) {
                String packageName = getPackageName();
                StringBuilder sb2 = new StringBuilder(String.valueOf(packageName).length() + 44 + String.valueOf(str).length());
                sb2.append(packageName);
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                sb2.append(str);
                sb2.append(": Task already running, won't start another");
                Log.w("GcmTaskService", sb2.toString());
            }
        }
        return z10;
    }

    public IBinder onBind(Intent intent) {
        if (intent == null || !PlatformVersion.isAtLeastLollipop() || !SERVICE_ACTION_EXECUTE_TASK.equals(intent.getAction())) {
            return null;
        }
        return this.zzw.getBinder();
    }

    public void onCreate() {
        super.onCreate();
        this.zzx = GcmNetworkManager.getInstance(this);
        this.zzv = zzg.zzaa().zzd(10, new zze(this), 10);
        this.zzw = new Messenger(new zzd(Looper.getMainLooper()));
        this.componentName = new ComponentName(this, getClass());
        zzm.zzab();
        this.zzg = zzm.zzdk;
    }

    public void onDestroy() {
        super.onDestroy();
        List<Runnable> shutdownNow = this.zzv.shutdownNow();
        if (!shutdownNow.isEmpty()) {
            int size = shutdownNow.size();
            StringBuilder sb2 = new StringBuilder(79);
            sb2.append("Shutting down, but not all tasks are finished executing. Remaining: ");
            sb2.append(size);
            Log.e("GcmTaskService", sb2.toString());
        }
    }

    public void onInitializeTasks() {
    }

    public abstract int onRunTask(TaskParams taskParams);

    public int onStartCommand(Intent intent, int i10, int i11) {
        if (intent == null) {
            zzd(i11);
            return 2;
        }
        try {
            intent.setExtrasClassLoader(PendingCallback.class.getClassLoader());
            String action = intent.getAction();
            if (SERVICE_ACTION_EXECUTE_TASK.equals(action)) {
                String stringExtra = intent.getStringExtra("tag");
                Parcelable parcelableExtra = intent.getParcelableExtra("callback");
                Bundle bundleExtra = intent.getBundleExtra("extras");
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("triggered_uris");
                long longExtra = intent.getLongExtra("max_exec_duration", 180);
                if (!(parcelableExtra instanceof PendingCallback)) {
                    String packageName = getPackageName();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(packageName).length() + 47 + String.valueOf(stringExtra).length());
                    sb2.append(packageName);
                    sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                    sb2.append(stringExtra);
                    sb2.append(": Could not process request, invalid callback.");
                    Log.e("GcmTaskService", sb2.toString());
                    return 2;
                } else if (zzg(stringExtra)) {
                    zzd(i11);
                    return 2;
                } else {
                    zzd(new zze(stringExtra, ((PendingCallback) parcelableExtra).zzan, bundleExtra, longExtra, (List<Uri>) parcelableArrayListExtra));
                }
            } else if (SERVICE_ACTION_INITIALIZE.equals(action)) {
                onInitializeTasks();
            } else {
                StringBuilder sb3 = new StringBuilder(String.valueOf(action).length() + 37);
                sb3.append("Unknown action received ");
                sb3.append(action);
                sb3.append(", terminating");
                Log.e("GcmTaskService", sb3.toString());
            }
            zzd(i11);
            return 2;
        } finally {
            zzd(i11);
        }
    }

    /* access modifiers changed from: private */
    public final void zzd(zze zze2) {
        try {
            this.zzv.execute(zze2);
        } catch (RejectedExecutionException e10) {
            Log.e("GcmTaskService", "Executor is shutdown. onDestroy was called but main looper had an unprocessed start task message. The task will be retried with backoff delay.", e10);
            zze2.zze(1);
        }
    }
}

package com.google.android.gms.iid;

final /* synthetic */ class zzw implements Runnable {
    private final zzt zzcm;

    zzw(zzt zzt) {
        this.zzcm = zzt;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0040, code lost:
        if (android.util.Log.isLoggable("MessengerIpcClient", 3) == false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0042, code lost:
        r4 = java.lang.String.valueOf(r1);
        r6 = new java.lang.StringBuilder(r4.length() + 8);
        r6.append("Sending ");
        r6.append(r4);
        android.util.Log.d("MessengerIpcClient", r6.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0062, code lost:
        r3 = r0.zzcl.zzl;
        r4 = r0.zzch;
        r5 = android.os.Message.obtain();
        r5.what = r1.what;
        r5.arg1 = r1.zzcp;
        r5.replyTo = r4;
        r4 = new android.os.Bundle();
        r4.putBoolean("oneWay", r1.zzw());
        r4.putString("pkg", r3.getPackageName());
        r4.putBundle("data", r1.zzcr);
        r5.setData(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        r1 = r0.zzci;
        r3 = r1.zzad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x009d, code lost:
        if (r3 == null) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x009f, code lost:
        r3.send(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a4, code lost:
        r1 = r1.zzco;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00a6, code lost:
        if (r1 == null) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00a8, code lost:
        r1.send(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00b4, code lost:
        throw new java.lang.IllegalStateException("Both messengers are null");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b5, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00b6, code lost:
        r0.zzd(2, r1.getMessage());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r8 = this;
            com.google.android.gms.iid.zzt r0 = r8.zzcm
        L_0x0002:
            monitor-enter(r0)
            int r1 = r0.state     // Catch:{ all -> 0x00bf }
            r2 = 2
            if (r1 == r2) goto L_0x000a
            monitor-exit(r0)     // Catch:{ all -> 0x00bf }
            return
        L_0x000a:
            java.util.Queue<com.google.android.gms.iid.zzz<?>> r1 = r0.zzcj     // Catch:{ all -> 0x00bf }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x00bf }
            if (r1 == 0) goto L_0x0017
            r0.zzu()     // Catch:{ all -> 0x00bf }
            monitor-exit(r0)     // Catch:{ all -> 0x00bf }
            return
        L_0x0017:
            java.util.Queue<com.google.android.gms.iid.zzz<?>> r1 = r0.zzcj     // Catch:{ all -> 0x00bf }
            java.lang.Object r1 = r1.poll()     // Catch:{ all -> 0x00bf }
            com.google.android.gms.iid.zzz r1 = (com.google.android.gms.iid.zzz) r1     // Catch:{ all -> 0x00bf }
            android.util.SparseArray<com.google.android.gms.iid.zzz<?>> r3 = r0.zzck     // Catch:{ all -> 0x00bf }
            int r4 = r1.zzcp     // Catch:{ all -> 0x00bf }
            r3.put(r4, r1)     // Catch:{ all -> 0x00bf }
            com.google.android.gms.iid.zzr r3 = r0.zzcl     // Catch:{ all -> 0x00bf }
            java.util.concurrent.ScheduledExecutorService r3 = r3.zzce     // Catch:{ all -> 0x00bf }
            com.google.android.gms.iid.zzx r4 = new com.google.android.gms.iid.zzx     // Catch:{ all -> 0x00bf }
            r4.<init>(r0, r1)     // Catch:{ all -> 0x00bf }
            r5 = 30
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x00bf }
            r3.schedule(r4, r5, r7)     // Catch:{ all -> 0x00bf }
            monitor-exit(r0)     // Catch:{ all -> 0x00bf }
            java.lang.String r3 = "MessengerIpcClient"
            r4 = 3
            boolean r3 = android.util.Log.isLoggable(r3, r4)
            if (r3 == 0) goto L_0x0062
            java.lang.String r3 = "MessengerIpcClient"
            java.lang.String r4 = java.lang.String.valueOf(r1)
            int r5 = r4.length()
            int r5 = r5 + 8
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            java.lang.String r5 = "Sending "
            r6.append(r5)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            android.util.Log.d(r3, r4)
        L_0x0062:
            com.google.android.gms.iid.zzr r3 = r0.zzcl
            android.content.Context r3 = r3.zzl
            android.os.Messenger r4 = r0.zzch
            android.os.Message r5 = android.os.Message.obtain()
            int r6 = r1.what
            r5.what = r6
            int r6 = r1.zzcp
            r5.arg1 = r6
            r5.replyTo = r4
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r6 = "oneWay"
            boolean r7 = r1.zzw()
            r4.putBoolean(r6, r7)
            java.lang.String r6 = "pkg"
            java.lang.String r3 = r3.getPackageName()
            r4.putString(r6, r3)
            java.lang.String r3 = "data"
            android.os.Bundle r1 = r1.zzcr
            r4.putBundle(r3, r1)
            r5.setData(r4)
            com.google.android.gms.iid.zzy r1 = r0.zzci     // Catch:{ RemoteException -> 0x00b5 }
            android.os.Messenger r3 = r1.zzad     // Catch:{ RemoteException -> 0x00b5 }
            if (r3 == 0) goto L_0x00a4
            r3.send(r5)     // Catch:{ RemoteException -> 0x00b5 }
            goto L_0x0002
        L_0x00a4:
            com.google.android.gms.iid.MessengerCompat r1 = r1.zzco     // Catch:{ RemoteException -> 0x00b5 }
            if (r1 == 0) goto L_0x00ad
            r1.send(r5)     // Catch:{ RemoteException -> 0x00b5 }
            goto L_0x0002
        L_0x00ad:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ RemoteException -> 0x00b5 }
            java.lang.String r3 = "Both messengers are null"
            r1.<init>(r3)     // Catch:{ RemoteException -> 0x00b5 }
            throw r1     // Catch:{ RemoteException -> 0x00b5 }
        L_0x00b5:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            r0.zzd(r2, r1)
            goto L_0x0002
        L_0x00bf:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00bf }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.iid.zzw.run():void");
    }
}

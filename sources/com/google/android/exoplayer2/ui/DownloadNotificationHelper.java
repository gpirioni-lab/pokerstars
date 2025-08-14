package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.a0;
import com.google.android.exoplayer2.core.R;
import com.google.android.exoplayer2.offline.Download;
import com.google.android.exoplayer2.util.Util;
import java.util.List;

@Deprecated
public final class DownloadNotificationHelper {
    private static final int NULL_STRING_ID = 0;
    private final a0.e notificationBuilder;

    @RequiresApi
    private static final class Api31 {
        private Api31() {
        }

        @SuppressLint({"WrongConstant"})
        public static void setForegroundServiceBehavior(a0.e eVar) {
            eVar.u(1);
        }
    }

    public DownloadNotificationHelper(Context context, String str) {
        this.notificationBuilder = new a0.e(context.getApplicationContext(), str);
    }

    private Notification buildEndStateNotification(Context context, int i10, @Nullable PendingIntent pendingIntent, @Nullable String str, int i11) {
        return buildNotification(context, i10, pendingIntent, str, i11, 0, 0, false, false, true);
    }

    private Notification buildNotification(Context context, int i10, @Nullable PendingIntent pendingIntent, @Nullable String str, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12) {
        String str2;
        this.notificationBuilder.G(i10);
        a0.e eVar = this.notificationBuilder;
        a0.c cVar = null;
        if (i11 == 0) {
            str2 = null;
        } else {
            str2 = context.getResources().getString(i11);
        }
        eVar.p(str2);
        this.notificationBuilder.n(pendingIntent);
        a0.e eVar2 = this.notificationBuilder;
        if (str != null) {
            cVar = new a0.c().h(str);
        }
        eVar2.I(cVar);
        this.notificationBuilder.D(i12, i13, z10);
        this.notificationBuilder.A(z11);
        this.notificationBuilder.F(z12);
        if (Util.SDK_INT >= 31) {
            Api31.setForegroundServiceBehavior(this.notificationBuilder);
        }
        return this.notificationBuilder.c();
    }

    public Notification buildDownloadCompletedNotification(Context context, int i10, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        return buildEndStateNotification(context, i10, pendingIntent, str, R.string.exo_download_completed);
    }

    public Notification buildDownloadFailedNotification(Context context, int i10, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        return buildEndStateNotification(context, i10, pendingIntent, str, R.string.exo_download_failed);
    }

    @Deprecated
    public Notification buildProgressNotification(Context context, int i10, @Nullable PendingIntent pendingIntent, @Nullable String str, List<Download> list) {
        return buildProgressNotification(context, i10, pendingIntent, str, list, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.app.Notification buildProgressNotification(android.content.Context r22, int r23, @androidx.annotation.Nullable android.app.PendingIntent r24, @androidx.annotation.Nullable java.lang.String r25, java.util.List<com.google.android.exoplayer2.offline.Download> r26, int r27) {
        /*
            r21 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 1
        L_0x000a:
            int r10 = r26.size()
            if (r3 >= r10) goto L_0x004a
            r10 = r26
            java.lang.Object r11 = r10.get(r3)
            com.google.android.exoplayer2.offline.Download r11 = (com.google.android.exoplayer2.offline.Download) r11
            int r12 = r11.state
            if (r12 == 0) goto L_0x0046
            r13 = 2
            if (r12 == r13) goto L_0x0028
            r13 = 5
            if (r12 == r13) goto L_0x0026
            r13 = 7
            if (r12 == r13) goto L_0x0028
            goto L_0x0047
        L_0x0026:
            r7 = 1
            goto L_0x0047
        L_0x0028:
            float r4 = r11.getPercentDownloaded()
            r12 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r12 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r12 == 0) goto L_0x0034
            float r2 = r2 + r4
            r9 = 0
        L_0x0034:
            long r11 = r11.getBytesDownloaded()
            r13 = 0
            int r4 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r4 <= 0) goto L_0x0040
            r4 = 1
            goto L_0x0041
        L_0x0040:
            r4 = 0
        L_0x0041:
            r6 = r6 | r4
            int r8 = r8 + 1
            r4 = 1
            goto L_0x0047
        L_0x0046:
            r5 = 1
        L_0x0047:
            int r3 = r3 + 1
            goto L_0x000a
        L_0x004a:
            if (r4 == 0) goto L_0x0051
            int r3 = com.google.android.exoplayer2.core.R.string.exo_download_downloading
        L_0x004e:
            r15 = r3
            r3 = 1
            goto L_0x006f
        L_0x0051:
            if (r5 == 0) goto L_0x0068
            if (r27 == 0) goto L_0x0068
            r3 = r27 & 2
            if (r3 == 0) goto L_0x005e
            int r3 = com.google.android.exoplayer2.core.R.string.exo_download_paused_for_wifi
        L_0x005b:
            r15 = r3
            r3 = 0
            goto L_0x006f
        L_0x005e:
            r3 = r27 & 1
            if (r3 == 0) goto L_0x0065
            int r3 = com.google.android.exoplayer2.core.R.string.exo_download_paused_for_network
            goto L_0x005b
        L_0x0065:
            int r3 = com.google.android.exoplayer2.core.R.string.exo_download_paused
            goto L_0x005b
        L_0x0068:
            if (r7 == 0) goto L_0x006d
            int r3 = com.google.android.exoplayer2.core.R.string.exo_download_removing
            goto L_0x004e
        L_0x006d:
            r3 = 1
            r15 = 0
        L_0x006f:
            if (r3 == 0) goto L_0x008c
            r3 = 100
            if (r4 == 0) goto L_0x0085
            float r4 = (float) r8
            float r2 = r2 / r4
            int r2 = (int) r2
            if (r9 == 0) goto L_0x007d
            if (r6 == 0) goto L_0x007d
            goto L_0x007e
        L_0x007d:
            r0 = 0
        L_0x007e:
            r18 = r0
            r17 = r2
            r16 = 100
            goto L_0x0092
        L_0x0085:
            r16 = 100
            r17 = 0
            r18 = 1
            goto L_0x0092
        L_0x008c:
            r16 = 0
            r17 = 0
            r18 = 0
        L_0x0092:
            r19 = 1
            r20 = 0
            r10 = r21
            r11 = r22
            r12 = r23
            r13 = r24
            r14 = r25
            android.app.Notification r0 = r10.buildNotification(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DownloadNotificationHelper.buildProgressNotification(android.content.Context, int, android.app.PendingIntent, java.lang.String, java.util.List, int):android.app.Notification");
    }
}

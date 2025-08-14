package com.geocomply.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Bundle;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.geocomply.client.getCode;

public final class WarmingUpLocationProvidersService$22845$1 extends BroadcastReceiver {
    private static int BuildConfig = 0;
    private static long CancelReason = 7498165177130425315L;
    private static int valueOf = 1;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getCode(java.lang.String r7, int r8, java.lang.Object[] r9) {
        /*
            if (r7 == 0) goto L_0x0006
            char[] r7 = r7.toCharArray()
        L_0x0006:
            char[] r7 = (char[]) r7
            java.lang.Object r0 = com.geocomply.internal.setInitialDelay.BuildConfig
            monitor-enter(r0)
            com.geocomply.internal.setInitialDelay.getCode = r8     // Catch:{ all -> 0x0037 }
            int r8 = r7.length     // Catch:{ all -> 0x0037 }
            char[] r8 = new char[r8]     // Catch:{ all -> 0x0037 }
            r1 = 0
            com.geocomply.internal.setInitialDelay.values = r1     // Catch:{ all -> 0x0037 }
        L_0x0013:
            int r2 = com.geocomply.internal.setInitialDelay.values     // Catch:{ all -> 0x0037 }
            int r3 = r7.length     // Catch:{ all -> 0x0037 }
            if (r2 >= r3) goto L_0x002e
            char r3 = r7[r2]     // Catch:{ all -> 0x0037 }
            int r4 = com.geocomply.internal.setInitialDelay.getCode     // Catch:{ all -> 0x0037 }
            int r4 = r4 * r2
            r3 = r3 ^ r4
            long r3 = (long) r3     // Catch:{ all -> 0x0037 }
            long r5 = CancelReason     // Catch:{ all -> 0x0037 }
            long r3 = r3 ^ r5
            int r4 = (int) r3     // Catch:{ all -> 0x0037 }
            char r3 = (char) r4     // Catch:{ all -> 0x0037 }
            r8[r2] = r3     // Catch:{ all -> 0x0037 }
            int r2 = com.geocomply.internal.setInitialDelay.values     // Catch:{ all -> 0x0037 }
            int r2 = r2 + 1
            com.geocomply.internal.setInitialDelay.values = r2     // Catch:{ all -> 0x0037 }
            goto L_0x0013
        L_0x002e:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x0037 }
            r7.<init>(r8)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x0037 }
            r9[r1] = r7
            return
        L_0x0037:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.WarmingUpLocationProvidersService$22845$1.getCode(java.lang.String, int, java.lang.Object[]):void");
    }

    public final void onReceive(Context context, Intent intent) {
        char c10;
        int i10 = valueOf + 23;
        int i11 = i10 % 128;
        BuildConfig = i11;
        if (i10 % 2 != 0) {
            c10 = '`';
        } else {
            c10 = '\"';
        }
        if (c10 == '\"') {
            if (intent != null) {
                int i12 = i11 + 107;
                valueOf = i12 % 128;
                int i13 = i12 % 2;
                if (intent.getExtras() != null) {
                    boolean z10 = true;
                    if (!((Class) getCode.CancelReason((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 42, 11138 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (61396 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))))).getField("valueOf").getBoolean((Object) null)) {
                        Bundle extras = intent.getExtras();
                        Object[] objArr = new Object[1];
                        getCode("ᮀ䢙붧埒蓩帕茯", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 21269, objArr);
                        if (!extras.getBoolean(((String) objArr[0]).intern())) {
                            z10 = false;
                            ((Class) getCode.CancelReason(42 - (ViewConfiguration.getJumpTapTimeout() >> 16), 11138 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (Color.blue(0) + 61397))).getField("valueOf").setBoolean((Object) null, z10);
                            context.unregisterReceiver(this);
                            return;
                        }
                    }
                    int i14 = valueOf + 19;
                    BuildConfig = i14 % 128;
                    int i15 = i14 % 2;
                    ((Class) getCode.CancelReason(42 - (ViewConfiguration.getJumpTapTimeout() >> 16), 11138 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (Color.blue(0) + 61397))).getField("valueOf").setBoolean((Object) null, z10);
                    try {
                        context.unregisterReceiver(this);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
            int i16 = BuildConfig + 27;
            valueOf = i16 % 128;
            int i17 = i16 % 2;
            return;
        }
        throw null;
    }
}

package com.google.android.exoplayer2;

import android.os.SystemClock;
import com.google.android.exoplayer2.SimpleBasePlayer;

public final /* synthetic */ class t5 {
    static {
        SimpleBasePlayer.PositionSupplier positionSupplier = SimpleBasePlayer.PositionSupplier.ZERO;
    }

    public static SimpleBasePlayer.PositionSupplier a(long j10) {
        return new s5(j10);
    }

    public static SimpleBasePlayer.PositionSupplier b(long j10, float f10) {
        return new r5(j10, SystemClock.elapsedRealtime(), f10);
    }

    public static /* synthetic */ long c(long j10) {
        return j10;
    }

    public static /* synthetic */ long d(long j10, long j11, float f10) {
        return j10 + ((long) (((float) (SystemClock.elapsedRealtime() - j11)) * f10));
    }
}

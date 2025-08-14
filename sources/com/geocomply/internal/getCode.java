package com.geocomply.internal;

public final class getCode {
    private long valueOf = 0;

    public final synchronized void BuildConfig(long j10) {
        this.valueOf = j10;
    }

    public final void CancelReason(long j10) {
        if (j10 == this.valueOf) {
            BuildConfig(0);
        }
    }

    public final synchronized long valueOf() {
        return this.valueOf;
    }

    public final boolean values() {
        return this.valueOf > 0;
    }
}

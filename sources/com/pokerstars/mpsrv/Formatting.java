package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class Formatting {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Formatting(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static String formatPlayMoney(long j10) {
        return mpsrvJNI.Formatting_formatPlayMoney(j10);
    }

    public static String formatPlayMoneyShort(long j10) {
        return mpsrvJNI.Formatting_formatPlayMoneyShort(j10);
    }

    public static String formatRealMoney(long j10, @NonNull String str) {
        return mpsrvJNI.Formatting_formatRealMoney(j10, str);
    }

    public static String formatRealMoneyShort(long j10, @NonNull String str) {
        return mpsrvJNI.Formatting_formatRealMoneyShort__SWIG_0(j10, str);
    }

    public static String formatTimeDate(long j10, boolean z10, boolean z11, boolean z12) {
        return mpsrvJNI.Formatting_formatTimeDate(j10, z10, z11, z12);
    }

    protected static long getCPtr(Formatting formatting) {
        if (formatting == null) {
            return 0;
        }
        return formatting.swigCPtr;
    }

    protected static long swigRelease(Formatting formatting) {
        if (formatting == null) {
            return 0;
        }
        if (formatting.swigCMemOwn) {
            long j10 = formatting.swigCPtr;
            formatting.swigCMemOwn = false;
            formatting.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Formatting(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static String formatRealMoneyShort(@NonNull String str, @NonNull String str2) {
        return mpsrvJNI.Formatting_formatRealMoneyShort__SWIG_1(str, str2);
    }

    public Formatting() {
        this(mpsrvJNI.new_Formatting(), true);
    }
}

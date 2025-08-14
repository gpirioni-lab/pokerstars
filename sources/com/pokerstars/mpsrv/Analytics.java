package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class Analytics {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Analytics(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(Analytics analytics) {
        if (analytics == null) {
            return 0;
        }
        return analytics.swigCPtr;
    }

    public static void reportInstallation(@NonNull ReportInstallationData reportInstallationData) {
        mpsrvJNI.Analytics_reportInstallation(ReportInstallationData.getCPtr(reportInstallationData), reportInstallationData);
    }

    public static void setGACID(@NonNull String str) {
        mpsrvJNI.Analytics_setGACID(str);
    }

    protected static long swigRelease(Analytics analytics) {
        if (analytics == null) {
            return 0;
        }
        if (analytics.swigCMemOwn) {
            long j10 = analytics.swigCPtr;
            analytics.swigCMemOwn = false;
            analytics.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Analytics(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public Analytics() {
        this(mpsrvJNI.new_Analytics(), true);
    }
}

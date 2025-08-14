package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class ReportInstallationData {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected ReportInstallationData(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(ReportInstallationData reportInstallationData) {
        if (reportInstallationData == null) {
            return 0;
        }
        return reportInstallationData.swigCPtr;
    }

    protected static long swigRelease(ReportInstallationData reportInstallationData) {
        if (reportInstallationData == null) {
            return 0;
        }
        if (reportInstallationData.swigCMemOwn) {
            long j10 = reportInstallationData.swigCPtr;
            reportInstallationData.swigCMemOwn = false;
            reportInstallationData.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_ReportInstallationData(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getAmsMid() {
        return mpsrvJNI.ReportInstallationData_amsMid_get(this.swigCPtr, this);
    }

    @NonNull
    public String getAppPackageName() {
        return mpsrvJNI.ReportInstallationData_appPackageName_get(this.swigCPtr, this);
    }

    @NonNull
    public String getAppsFlyerDeviceID() {
        return mpsrvJNI.ReportInstallationData_appsFlyerDeviceID_get(this.swigCPtr, this);
    }

    @NonNull
    public String getClickTime() {
        return mpsrvJNI.ReportInstallationData_clickTime_get(this.swigCPtr, this);
    }

    @NonNull
    public String getGoogleClickID() {
        return mpsrvJNI.ReportInstallationData_googleClickID_get(this.swigCPtr, this);
    }

    @NonNull
    public String getSignalID() {
        return mpsrvJNI.ReportInstallationData_signalID_get(this.swigCPtr, this);
    }

    public void setAmsMid(@NonNull String str) {
        mpsrvJNI.ReportInstallationData_amsMid_set(this.swigCPtr, this, str);
    }

    public void setAppPackageName(@NonNull String str) {
        mpsrvJNI.ReportInstallationData_appPackageName_set(this.swigCPtr, this, str);
    }

    public void setAppsFlyerDeviceID(@NonNull String str) {
        mpsrvJNI.ReportInstallationData_appsFlyerDeviceID_set(this.swigCPtr, this, str);
    }

    public void setClickTime(@NonNull String str) {
        mpsrvJNI.ReportInstallationData_clickTime_set(this.swigCPtr, this, str);
    }

    public void setGoogleClickID(@NonNull String str) {
        mpsrvJNI.ReportInstallationData_googleClickID_set(this.swigCPtr, this, str);
    }

    public void setSignalID(@NonNull String str) {
        mpsrvJNI.ReportInstallationData_signalID_set(this.swigCPtr, this, str);
    }

    public ReportInstallationData() {
        this(mpsrvJNI.new_ReportInstallationData(), true);
    }
}

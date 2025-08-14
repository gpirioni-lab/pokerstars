package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class LicenseMismatchInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected LicenseMismatchInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(LicenseMismatchInfo licenseMismatchInfo) {
        if (licenseMismatchInfo == null) {
            return 0;
        }
        return licenseMismatchInfo.swigCPtr;
    }

    protected static long swigRelease(LicenseMismatchInfo licenseMismatchInfo) {
        if (licenseMismatchInfo == null) {
            return 0;
        }
        if (licenseMismatchInfo.swigCMemOwn) {
            long j10 = licenseMismatchInfo.swigCPtr;
            licenseMismatchInfo.swigCMemOwn = false;
            licenseMismatchInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_LicenseMismatchInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getCountryCode() {
        return mpsrvJNI.LicenseMismatchInfo_countryCode_get(this.swigCPtr, this);
    }

    @NonNull
    public PYRLicense getLicenseId() {
        return PYRLicense.swigToEnum(mpsrvJNI.LicenseMismatchInfo_licenseId_get(this.swigCPtr, this));
    }

    @NonNull
    public String getStateCode() {
        return mpsrvJNI.LicenseMismatchInfo_stateCode_get(this.swigCPtr, this);
    }

    public void setCountryCode(@NonNull String str) {
        mpsrvJNI.LicenseMismatchInfo_countryCode_set(this.swigCPtr, this, str);
    }

    public void setLicenseId(@NonNull PYRLicense pYRLicense) {
        mpsrvJNI.LicenseMismatchInfo_licenseId_set(this.swigCPtr, this, pYRLicense.swigValue());
    }

    public void setStateCode(@NonNull String str) {
        mpsrvJNI.LicenseMismatchInfo_stateCode_set(this.swigCPtr, this, str);
    }

    public LicenseMismatchInfo() {
        this(mpsrvJNI.new_LicenseMismatchInfo(), true);
    }
}

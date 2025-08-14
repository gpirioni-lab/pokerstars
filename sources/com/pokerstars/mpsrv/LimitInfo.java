package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class LimitInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected LimitInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(LimitInfo limitInfo) {
        if (limitInfo == null) {
            return 0;
        }
        return limitInfo.swigCPtr;
    }

    protected static long swigRelease(LimitInfo limitInfo) {
        if (limitInfo == null) {
            return 0;
        }
        if (limitInfo.swigCMemOwn) {
            long j10 = limitInfo.swigCPtr;
            limitInfo.swigCMemOwn = false;
            limitInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_LimitInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getAmount() {
        return mpsrvJNI.LimitInfo_amount_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCurrency() {
        return mpsrvJNI.LimitInfo_currency_get(this.swigCPtr, this);
    }

    public long getEnforceLimitDate() {
        return mpsrvJNI.LimitInfo_enforceLimitDate_get(this.swigCPtr, this);
    }

    public long getMaxLimit() {
        return mpsrvJNI.LimitInfo_maxLimit_get(this.swigCPtr, this);
    }

    public long getMinLimit() {
        return mpsrvJNI.LimitInfo_minLimit_get(this.swigCPtr, this);
    }

    public PYRLimitType getType() {
        return PYRLimitType.swigToEnum(mpsrvJNI.LimitInfo_type_get(this.swigCPtr, this));
    }

    public void setAmount(long j10) {
        mpsrvJNI.LimitInfo_amount_set(this.swigCPtr, this, j10);
    }

    public void setCurrency(@NonNull String str) {
        mpsrvJNI.LimitInfo_currency_set(this.swigCPtr, this, str);
    }

    public void setEnforceLimitDate(long j10) {
        mpsrvJNI.LimitInfo_enforceLimitDate_set(this.swigCPtr, this, j10);
    }

    public void setMaxLimit(long j10) {
        mpsrvJNI.LimitInfo_maxLimit_set(this.swigCPtr, this, j10);
    }

    public void setMinLimit(long j10) {
        mpsrvJNI.LimitInfo_minLimit_set(this.swigCPtr, this, j10);
    }

    public void setType(PYRLimitType pYRLimitType) {
        mpsrvJNI.LimitInfo_type_set(this.swigCPtr, this, pYRLimitType.swigValue());
    }

    public LimitInfo() {
        this(mpsrvJNI.new_LimitInfo__SWIG_0(), true);
    }

    public LimitInfo(PYRLimitType pYRLimitType, long j10, String str) {
        this(mpsrvJNI.new_LimitInfo__SWIG_1(pYRLimitType.swigValue(), j10, str), true);
    }
}

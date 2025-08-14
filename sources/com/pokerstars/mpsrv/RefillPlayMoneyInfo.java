package com.pokerstars.mpsrv;

public class RefillPlayMoneyInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected RefillPlayMoneyInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(RefillPlayMoneyInfo refillPlayMoneyInfo) {
        if (refillPlayMoneyInfo == null) {
            return 0;
        }
        return refillPlayMoneyInfo.swigCPtr;
    }

    protected static long swigRelease(RefillPlayMoneyInfo refillPlayMoneyInfo) {
        if (refillPlayMoneyInfo == null) {
            return 0;
        }
        if (refillPlayMoneyInfo.swigCMemOwn) {
            long j10 = refillPlayMoneyInfo.swigCPtr;
            refillPlayMoneyInfo.swigCMemOwn = false;
            refillPlayMoneyInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_RefillPlayMoneyInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getAllowedForPeriod() {
        return mpsrvJNI.RefillPlayMoneyInfo_allowedForPeriod_get(this.swigCPtr, this);
    }

    public long getCurrentAllowed() {
        return mpsrvJNI.RefillPlayMoneyInfo_currentAllowed_get(this.swigCPtr, this);
    }

    public long getNextRefillTimeStamp() {
        return mpsrvJNI.RefillPlayMoneyInfo_nextRefillTimeStamp_get(this.swigCPtr, this);
    }

    public int getPeriodSec() {
        return mpsrvJNI.RefillPlayMoneyInfo_periodSec_get(this.swigCPtr, this);
    }

    public long getTargetRefillAmnt() {
        return mpsrvJNI.RefillPlayMoneyInfo_targetRefillAmnt_get(this.swigCPtr, this);
    }

    public void setAllowedForPeriod(long j10) {
        mpsrvJNI.RefillPlayMoneyInfo_allowedForPeriod_set(this.swigCPtr, this, j10);
    }

    public void setCurrentAllowed(long j10) {
        mpsrvJNI.RefillPlayMoneyInfo_currentAllowed_set(this.swigCPtr, this, j10);
    }

    public void setNextRefillTimeStamp(long j10) {
        mpsrvJNI.RefillPlayMoneyInfo_nextRefillTimeStamp_set(this.swigCPtr, this, j10);
    }

    public void setPeriodSec(int i10) {
        mpsrvJNI.RefillPlayMoneyInfo_periodSec_set(this.swigCPtr, this, i10);
    }

    public void setTargetRefillAmnt(long j10) {
        mpsrvJNI.RefillPlayMoneyInfo_targetRefillAmnt_set(this.swigCPtr, this, j10);
    }

    public RefillPlayMoneyInfo() {
        this(mpsrvJNI.new_RefillPlayMoneyInfo(), true);
    }
}

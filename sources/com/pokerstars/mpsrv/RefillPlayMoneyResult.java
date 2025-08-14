package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class RefillPlayMoneyResult extends RefillPlayMoneyInfo {
    private transient long swigCPtr;

    protected RefillPlayMoneyResult(long j10, boolean z10) {
        super(mpsrvJNI.RefillPlayMoneyResult_SWIGUpcast(j10), z10);
        this.swigCPtr = j10;
    }

    protected static long getCPtr(RefillPlayMoneyResult refillPlayMoneyResult) {
        if (refillPlayMoneyResult == null) {
            return 0;
        }
        return refillPlayMoneyResult.swigCPtr;
    }

    protected static long swigRelease(RefillPlayMoneyResult refillPlayMoneyResult) {
        if (refillPlayMoneyResult == null) {
            return 0;
        }
        if (refillPlayMoneyResult.swigCMemOwn) {
            long j10 = refillPlayMoneyResult.swigCPtr;
            refillPlayMoneyResult.swigCMemOwn = false;
            refillPlayMoneyResult.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_RefillPlayMoneyResult(j10);
            }
            this.swigCPtr = 0;
        }
        super.delete();
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getRefillAmount() {
        return mpsrvJNI.RefillPlayMoneyResult_refillAmount_get(this.swigCPtr, this);
    }

    @NonNull
    public PYRPlayMoneyRefillStatus getStatus() {
        return PYRPlayMoneyRefillStatus.swigToEnum(mpsrvJNI.RefillPlayMoneyResult_status_get(this.swigCPtr, this));
    }

    public long getUpdatedBalance() {
        return mpsrvJNI.RefillPlayMoneyResult_updatedBalance_get(this.swigCPtr, this);
    }

    public void setRefillAmount(long j10) {
        mpsrvJNI.RefillPlayMoneyResult_refillAmount_set(this.swigCPtr, this, j10);
    }

    public void setStatus(@NonNull PYRPlayMoneyRefillStatus pYRPlayMoneyRefillStatus) {
        mpsrvJNI.RefillPlayMoneyResult_status_set(this.swigCPtr, this, pYRPlayMoneyRefillStatus.swigValue());
    }

    public void setUpdatedBalance(long j10) {
        mpsrvJNI.RefillPlayMoneyResult_updatedBalance_set(this.swigCPtr, this, j10);
    }

    public RefillPlayMoneyResult() {
        this(mpsrvJNI.new_RefillPlayMoneyResult(), true);
    }
}

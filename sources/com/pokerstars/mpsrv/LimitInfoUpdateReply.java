package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class LimitInfoUpdateReply {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected LimitInfoUpdateReply(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(LimitInfoUpdateReply limitInfoUpdateReply) {
        if (limitInfoUpdateReply == null) {
            return 0;
        }
        return limitInfoUpdateReply.swigCPtr;
    }

    protected static long swigRelease(LimitInfoUpdateReply limitInfoUpdateReply) {
        if (limitInfoUpdateReply == null) {
            return 0;
        }
        if (limitInfoUpdateReply.swigCMemOwn) {
            long j10 = limitInfoUpdateReply.swigCPtr;
            limitInfoUpdateReply.swigCMemOwn = false;
            limitInfoUpdateReply.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_LimitInfoUpdateReply(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getAmount() {
        return mpsrvJNI.LimitInfoUpdateReply_amount_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCurrency() {
        return mpsrvJNI.LimitInfoUpdateReply_currency_get(this.swigCPtr, this);
    }

    public long getCurrentAmount() {
        return mpsrvJNI.LimitInfoUpdateReply_currentAmount_get(this.swigCPtr, this);
    }

    public long getEnforceLimitDate() {
        return mpsrvJNI.LimitInfoUpdateReply_enforceLimitDate_get(this.swigCPtr, this);
    }

    public Error getError() {
        long LimitInfoUpdateReply_error_get = mpsrvJNI.LimitInfoUpdateReply_error_get(this.swigCPtr, this);
        if (LimitInfoUpdateReply_error_get == 0) {
            return null;
        }
        return new Error(LimitInfoUpdateReply_error_get, false);
    }

    @NonNull
    public String getInfo() {
        return mpsrvJNI.LimitInfoUpdateReply_info_get(this.swigCPtr, this);
    }

    public PYRLimitType getType() {
        return PYRLimitType.swigToEnum(mpsrvJNI.LimitInfoUpdateReply_type_get(this.swigCPtr, this));
    }

    public void setAmount(long j10) {
        mpsrvJNI.LimitInfoUpdateReply_amount_set(this.swigCPtr, this, j10);
    }

    public void setCurrency(@NonNull String str) {
        mpsrvJNI.LimitInfoUpdateReply_currency_set(this.swigCPtr, this, str);
    }

    public void setCurrentAmount(long j10) {
        mpsrvJNI.LimitInfoUpdateReply_currentAmount_set(this.swigCPtr, this, j10);
    }

    public void setEnforceLimitDate(long j10) {
        mpsrvJNI.LimitInfoUpdateReply_enforceLimitDate_set(this.swigCPtr, this, j10);
    }

    public void setError(Error error) {
        mpsrvJNI.LimitInfoUpdateReply_error_set(this.swigCPtr, this, Error.getCPtr(error), error);
    }

    public void setInfo(@NonNull String str) {
        mpsrvJNI.LimitInfoUpdateReply_info_set(this.swigCPtr, this, str);
    }

    public void setType(PYRLimitType pYRLimitType) {
        mpsrvJNI.LimitInfoUpdateReply_type_set(this.swigCPtr, this, pYRLimitType.swigValue());
    }

    public LimitInfoUpdateReply() {
        this(mpsrvJNI.new_LimitInfoUpdateReply(), true);
    }
}

package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class SessionStatus {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected SessionStatus(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(SessionStatus sessionStatus) {
        if (sessionStatus == null) {
            return 0;
        }
        return sessionStatus.swigCPtr;
    }

    protected static long swigRelease(SessionStatus sessionStatus) {
        if (sessionStatus == null) {
            return 0;
        }
        if (sessionStatus.swigCMemOwn) {
            long j10 = sessionStatus.swigCPtr;
            sessionStatus.swigCMemOwn = false;
            sessionStatus.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_SessionStatus(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getBalance() {
        return mpsrvJNI.SessionStatus_balance_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCurrency() {
        return mpsrvJNI.SessionStatus_currency_get(this.swigCPtr, this);
    }

    public VectorLimitInfo getLimits() {
        long SessionStatus_limits_get = mpsrvJNI.SessionStatus_limits_get(this.swigCPtr, this);
        if (SessionStatus_limits_get == 0) {
            return null;
        }
        return new VectorLimitInfo(SessionStatus_limits_get, false);
    }

    public long getLoss() {
        return mpsrvJNI.SessionStatus_loss_get(this.swigCPtr, this);
    }

    public boolean getSessionStatusBalancesAvailable() {
        return mpsrvJNI.SessionStatus_sessionStatusBalancesAvailable_get(this.swigCPtr, this);
    }

    public long getWager() {
        return mpsrvJNI.SessionStatus_wager_get(this.swigCPtr, this);
    }

    public long getWin() {
        return mpsrvJNI.SessionStatus_win_get(this.swigCPtr, this);
    }

    public void setBalance(long j10) {
        mpsrvJNI.SessionStatus_balance_set(this.swigCPtr, this, j10);
    }

    public void setCurrency(@NonNull String str) {
        mpsrvJNI.SessionStatus_currency_set(this.swigCPtr, this, str);
    }

    public void setLimits(VectorLimitInfo vectorLimitInfo) {
        mpsrvJNI.SessionStatus_limits_set(this.swigCPtr, this, VectorLimitInfo.getCPtr(vectorLimitInfo), vectorLimitInfo);
    }

    public void setLoss(long j10) {
        mpsrvJNI.SessionStatus_loss_set(this.swigCPtr, this, j10);
    }

    public void setSessionStatusBalancesAvailable(boolean z10) {
        mpsrvJNI.SessionStatus_sessionStatusBalancesAvailable_set(this.swigCPtr, this, z10);
    }

    public void setWager(long j10) {
        mpsrvJNI.SessionStatus_wager_set(this.swigCPtr, this, j10);
    }

    public void setWin(long j10) {
        mpsrvJNI.SessionStatus_win_set(this.swigCPtr, this, j10);
    }

    public SessionStatus() {
        this(mpsrvJNI.new_SessionStatus(), true);
    }
}

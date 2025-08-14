package com.pokerstars.mpsrv;

public class BalanceInfoEx extends BalanceInfo {
    private transient long swigCPtr;

    protected BalanceInfoEx(long j10, boolean z10) {
        super(mpsrvJNI.BalanceInfoEx_SWIGUpcast(j10), z10);
        this.swigCPtr = j10;
    }

    protected static long getCPtr(BalanceInfoEx balanceInfoEx) {
        if (balanceInfoEx == null) {
            return 0;
        }
        return balanceInfoEx.swigCPtr;
    }

    protected static long swigRelease(BalanceInfoEx balanceInfoEx) {
        if (balanceInfoEx == null) {
            return 0;
        }
        if (balanceInfoEx.swigCMemOwn) {
            long j10 = balanceInfoEx.swigCPtr;
            balanceInfoEx.swigCMemOwn = false;
            balanceInfoEx.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_BalanceInfoEx(j10);
            }
            this.swigCPtr = 0;
        }
        super.delete();
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public int getBonusCashCounter() {
        return mpsrvJNI.BalanceInfoEx_bonusCashCounter_get(this.swigCPtr, this);
    }

    public int getFreeBetsTotal() {
        return mpsrvJNI.BalanceInfoEx_freeBetsTotal_get(this.swigCPtr, this);
    }

    public int getFreeCardCounter() {
        return mpsrvJNI.BalanceInfoEx_freeCardCounter_get(this.swigCPtr, this);
    }

    public int getFreeSpinsTotal() {
        return mpsrvJNI.BalanceInfoEx_freeSpinsTotal_get(this.swigCPtr, this);
    }

    public boolean getHasDepositedViaExternal() {
        return mpsrvJNI.BalanceInfoEx_hasDepositedViaExternal_get(this.swigCPtr, this);
    }

    public int getInstantBonusCounter() {
        return mpsrvJNI.BalanceInfoEx_instantBonusCounter_get(this.swigCPtr, this);
    }

    public int getInstantBonusTotal() {
        return mpsrvJNI.BalanceInfoEx_instantBonusTotal_get(this.swigCPtr, this);
    }

    public int getIspFreeBetsCounter() {
        return mpsrvJNI.BalanceInfoEx_ispFreeBetsCounter_get(this.swigCPtr, this);
    }

    public long getPlayMoneyAllocated() {
        return mpsrvJNI.BalanceInfoEx_playMoneyAllocated_get(this.swigCPtr, this);
    }

    public int getPrizeGamesTotal() {
        return mpsrvJNI.BalanceInfoEx_prizeGamesTotal_get(this.swigCPtr, this);
    }

    public long getRealMoneyAllocated() {
        return mpsrvJNI.BalanceInfoEx_realMoneyAllocated_get(this.swigCPtr, this);
    }

    public int getReleaseBonusCounter() {
        return mpsrvJNI.BalanceInfoEx_releaseBonusCounter_get(this.swigCPtr, this);
    }

    public void setBonusCashCounter(int i10) {
        mpsrvJNI.BalanceInfoEx_bonusCashCounter_set(this.swigCPtr, this, i10);
    }

    public void setFreeBetsTotal(int i10) {
        mpsrvJNI.BalanceInfoEx_freeBetsTotal_set(this.swigCPtr, this, i10);
    }

    public void setFreeCardCounter(int i10) {
        mpsrvJNI.BalanceInfoEx_freeCardCounter_set(this.swigCPtr, this, i10);
    }

    public void setFreeSpinsTotal(int i10) {
        mpsrvJNI.BalanceInfoEx_freeSpinsTotal_set(this.swigCPtr, this, i10);
    }

    public void setHasDepositedViaExternal(boolean z10) {
        mpsrvJNI.BalanceInfoEx_hasDepositedViaExternal_set(this.swigCPtr, this, z10);
    }

    public void setInstantBonusCounter(int i10) {
        mpsrvJNI.BalanceInfoEx_instantBonusCounter_set(this.swigCPtr, this, i10);
    }

    public void setInstantBonusTotal(int i10) {
        mpsrvJNI.BalanceInfoEx_instantBonusTotal_set(this.swigCPtr, this, i10);
    }

    public void setIspFreeBetsCounter(int i10) {
        mpsrvJNI.BalanceInfoEx_ispFreeBetsCounter_set(this.swigCPtr, this, i10);
    }

    public void setPlayMoneyAllocated(long j10) {
        mpsrvJNI.BalanceInfoEx_playMoneyAllocated_set(this.swigCPtr, this, j10);
    }

    public void setPrizeGamesTotal(int i10) {
        mpsrvJNI.BalanceInfoEx_prizeGamesTotal_set(this.swigCPtr, this, i10);
    }

    public void setRealMoneyAllocated(long j10) {
        mpsrvJNI.BalanceInfoEx_realMoneyAllocated_set(this.swigCPtr, this, j10);
    }

    public void setReleaseBonusCounter(int i10) {
        mpsrvJNI.BalanceInfoEx_releaseBonusCounter_set(this.swigCPtr, this, i10);
    }

    public BalanceInfoEx() {
        this(mpsrvJNI.new_BalanceInfoEx(), true);
    }
}

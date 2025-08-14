package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class BalanceInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected BalanceInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(BalanceInfo balanceInfo) {
        if (balanceInfo == null) {
            return 0;
        }
        return balanceInfo.swigCPtr;
    }

    protected static long swigRelease(BalanceInfo balanceInfo) {
        if (balanceInfo == null) {
            return 0;
        }
        if (balanceInfo.swigCMemOwn) {
            long j10 = balanceInfo.swigCPtr;
            balanceInfo.swigCMemOwn = false;
            balanceInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_BalanceInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getDefaultCurrency() {
        return mpsrvJNI.BalanceInfo_defaultCurrency_get(this.swigCPtr, this);
    }

    public long getFppBalance() {
        return mpsrvJNI.BalanceInfo_fppBalance_get(this.swigCPtr, this);
    }

    public long getPlayMoneyBalance() {
        return mpsrvJNI.BalanceInfo_playMoneyBalance_get(this.swigCPtr, this);
    }

    public long getRealMoneyBalance() {
        return mpsrvJNI.BalanceInfo_realMoneyBalance_get(this.swigCPtr, this);
    }

    public long getTournMoneyBalance() {
        return mpsrvJNI.BalanceInfo_tournMoneyBalance_get(this.swigCPtr, this);
    }

    @NonNull
    public String getTournMoneyCurrency() {
        return mpsrvJNI.BalanceInfo_tournMoneyCurrency_get(this.swigCPtr, this);
    }

    public VectorWalletBalance getWalletBalances() {
        long BalanceInfo_walletBalances_get = mpsrvJNI.BalanceInfo_walletBalances_get(this.swigCPtr, this);
        if (BalanceInfo_walletBalances_get == 0) {
            return null;
        }
        return new VectorWalletBalance(BalanceInfo_walletBalances_get, false);
    }

    public void setDefaultCurrency(@NonNull String str) {
        mpsrvJNI.BalanceInfo_defaultCurrency_set(this.swigCPtr, this, str);
    }

    public void setFppBalance(long j10) {
        mpsrvJNI.BalanceInfo_fppBalance_set(this.swigCPtr, this, j10);
    }

    public void setPlayMoneyBalance(long j10) {
        mpsrvJNI.BalanceInfo_playMoneyBalance_set(this.swigCPtr, this, j10);
    }

    public void setRealMoneyBalance(long j10) {
        mpsrvJNI.BalanceInfo_realMoneyBalance_set(this.swigCPtr, this, j10);
    }

    public void setTournMoneyBalance(long j10) {
        mpsrvJNI.BalanceInfo_tournMoneyBalance_set(this.swigCPtr, this, j10);
    }

    public void setTournMoneyCurrency(@NonNull String str) {
        mpsrvJNI.BalanceInfo_tournMoneyCurrency_set(this.swigCPtr, this, str);
    }

    public void setWalletBalances(VectorWalletBalance vectorWalletBalance) {
        mpsrvJNI.BalanceInfo_walletBalances_set(this.swigCPtr, this, VectorWalletBalance.getCPtr(vectorWalletBalance), vectorWalletBalance);
    }

    public BalanceInfo() {
        this(mpsrvJNI.new_BalanceInfo(), true);
    }
}

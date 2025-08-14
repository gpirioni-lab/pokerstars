package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class WalletBalance {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected WalletBalance(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(WalletBalance walletBalance) {
        if (walletBalance == null) {
            return 0;
        }
        return walletBalance.swigCPtr;
    }

    protected static long swigRelease(WalletBalance walletBalance) {
        if (walletBalance == null) {
            return 0;
        }
        if (walletBalance.swigCMemOwn) {
            long j10 = walletBalance.swigCPtr;
            walletBalance.swigCMemOwn = false;
            walletBalance.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_WalletBalance(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getBalance() {
        return mpsrvJNI.WalletBalance_balance_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCurrency() {
        return mpsrvJNI.WalletBalance_currency_get(this.swigCPtr, this);
    }

    public void setBalance(long j10) {
        mpsrvJNI.WalletBalance_balance_set(this.swigCPtr, this, j10);
    }

    public void setCurrency(@NonNull String str) {
        mpsrvJNI.WalletBalance_currency_set(this.swigCPtr, this, str);
    }

    public WalletBalance() {
        this(mpsrvJNI.new_WalletBalance(), true);
    }
}

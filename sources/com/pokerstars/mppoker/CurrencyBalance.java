package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class CurrencyBalance {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected CurrencyBalance(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(CurrencyBalance currencyBalance) {
        if (currencyBalance == null) {
            return 0;
        }
        return currencyBalance.swigCPtr;
    }

    protected static long swigRelease(CurrencyBalance currencyBalance) {
        if (currencyBalance == null) {
            return 0;
        }
        if (currencyBalance.swigCMemOwn) {
            long j10 = currencyBalance.swigCPtr;
            currencyBalance.swigCMemOwn = false;
            currencyBalance.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_CurrencyBalance(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getChips() {
        return mppokerJNI.CurrencyBalance_chips_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCurrency() {
        return mppokerJNI.CurrencyBalance_currency_get(this.swigCPtr, this);
    }

    public void setChips(long j10) {
        mppokerJNI.CurrencyBalance_chips_set(this.swigCPtr, this, j10);
    }

    public void setCurrency(@NonNull String str) {
        mppokerJNI.CurrencyBalance_currency_set(this.swigCPtr, this, str);
    }

    public CurrencyBalance() {
        this(mppokerJNI.new_CurrencyBalance(), true);
    }
}

package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class TournAward {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected TournAward(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(TournAward tournAward) {
        if (tournAward == null) {
            return 0;
        }
        return tournAward.swigCPtr;
    }

    protected static long swigRelease(TournAward tournAward) {
        if (tournAward == null) {
            return 0;
        }
        if (tournAward.swigCMemOwn) {
            long j10 = tournAward.swigCPtr;
            tournAward.swigCMemOwn = false;
            tournAward.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_TournAward(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getAmount() {
        return mppokerJNI.TournAward_amount_get(this.swigCPtr, this);
    }

    @NonNull
    public String getCustomPrize() {
        return mppokerJNI.TournAward_customPrize_get(this.swigCPtr, this);
    }

    public boolean getTargetTournEntry() {
        return mppokerJNI.TournAward_targetTournEntry_get(this.swigCPtr, this);
    }

    @NonNull
    public String getTicketName() {
        return mppokerJNI.TournAward_ticketName_get(this.swigCPtr, this);
    }

    public boolean isEqual(TournAward tournAward) {
        return mppokerJNI.TournAward_isEqual(this.swigCPtr, this, getCPtr(tournAward), tournAward);
    }

    public void setAmount(long j10) {
        mppokerJNI.TournAward_amount_set(this.swigCPtr, this, j10);
    }

    public void setCustomPrize(@NonNull String str) {
        mppokerJNI.TournAward_customPrize_set(this.swigCPtr, this, str);
    }

    public void setTargetTournEntry(boolean z10) {
        mppokerJNI.TournAward_targetTournEntry_set(this.swigCPtr, this, z10);
    }

    public void setTicketName(@NonNull String str) {
        mppokerJNI.TournAward_ticketName_set(this.swigCPtr, this, str);
    }

    public TournAward() {
        this(mppokerJNI.new_TournAward(), true);
    }
}

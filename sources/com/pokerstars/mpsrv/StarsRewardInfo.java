package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class StarsRewardInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected StarsRewardInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(StarsRewardInfo starsRewardInfo) {
        if (starsRewardInfo == null) {
            return 0;
        }
        return starsRewardInfo.swigCPtr;
    }

    protected static long swigRelease(StarsRewardInfo starsRewardInfo) {
        if (starsRewardInfo == null) {
            return 0;
        }
        if (starsRewardInfo.swigCMemOwn) {
            long j10 = starsRewardInfo.swigCPtr;
            starsRewardInfo.swigCMemOwn = false;
            starsRewardInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_StarsRewardInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getBarProgress() {
        return mpsrvJNI.StarsRewardInfo_barProgress_get(this.swigCPtr, this);
    }

    public long getBarTarget() {
        return mpsrvJNI.StarsRewardInfo_barTarget_get(this.swigCPtr, this);
    }

    public long getStarsRewardCount() {
        return mpsrvJNI.StarsRewardInfo_starsRewardCount_get(this.swigCPtr, this);
    }

    @NonNull
    public PYRStarsRewardStatus getStarsRewardStatus() {
        return PYRStarsRewardStatus.swigToEnum(mpsrvJNI.StarsRewardInfo_starsRewardStatus_get(this.swigCPtr, this));
    }

    public void setBarProgress(long j10) {
        mpsrvJNI.StarsRewardInfo_barProgress_set(this.swigCPtr, this, j10);
    }

    public void setBarTarget(long j10) {
        mpsrvJNI.StarsRewardInfo_barTarget_set(this.swigCPtr, this, j10);
    }

    public void setStarsRewardCount(long j10) {
        mpsrvJNI.StarsRewardInfo_starsRewardCount_set(this.swigCPtr, this, j10);
    }

    public void setStarsRewardStatus(@NonNull PYRStarsRewardStatus pYRStarsRewardStatus) {
        mpsrvJNI.StarsRewardInfo_starsRewardStatus_set(this.swigCPtr, this, pYRStarsRewardStatus.swigValue());
    }

    public StarsRewardInfo() {
        this(mpsrvJNI.new_StarsRewardInfo(), true);
    }
}

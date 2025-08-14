package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class MiniGameInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected MiniGameInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(MiniGameInfo miniGameInfo) {
        if (miniGameInfo == null) {
            return 0;
        }
        return miniGameInfo.swigCPtr;
    }

    protected static long swigRelease(MiniGameInfo miniGameInfo) {
        if (miniGameInfo == null) {
            return 0;
        }
        if (miniGameInfo.swigCMemOwn) {
            long j10 = miniGameInfo.swigCPtr;
            miniGameInfo.swigCMemOwn = false;
            miniGameInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_MiniGameInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public PYRMiniGameType getMiniGameType() {
        return PYRMiniGameType.swigToEnum(mpsrvJNI.MiniGameInfo_miniGameType_get(this.swigCPtr, this));
    }

    @NonNull
    public String getTag() {
        return mpsrvJNI.MiniGameInfo_tag_get(this.swigCPtr, this);
    }

    public void setMiniGameType(PYRMiniGameType pYRMiniGameType) {
        mpsrvJNI.MiniGameInfo_miniGameType_set(this.swigCPtr, this, pYRMiniGameType.swigValue());
    }

    public void setTag(@NonNull String str) {
        mpsrvJNI.MiniGameInfo_tag_set(this.swigCPtr, this, str);
    }

    public MiniGameInfo() {
        this(mpsrvJNI.new_MiniGameInfo(), true);
    }
}

package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class ProgressivePlusInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected ProgressivePlusInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(ProgressivePlusInfo progressivePlusInfo) {
        if (progressivePlusInfo == null) {
            return 0;
        }
        return progressivePlusInfo.swigCPtr;
    }

    protected static long swigRelease(ProgressivePlusInfo progressivePlusInfo) {
        if (progressivePlusInfo == null) {
            return 0;
        }
        if (progressivePlusInfo.swigCMemOwn) {
            long j10 = progressivePlusInfo.swigCPtr;
            progressivePlusInfo.swigCMemOwn = false;
            progressivePlusInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_ProgressivePlusInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getCurrency() {
        return mppokerJNI.ProgressivePlusInfo_currency_get(this.swigCPtr, this);
    }

    @NonNull
    public String getDisplayName() {
        return mppokerJNI.ProgressivePlusInfo_displayName_get(this.swigCPtr, this);
    }

    @NonNull
    public String getGameName() {
        return mppokerJNI.ProgressivePlusInfo_gameName_get(this.swigCPtr, this);
    }

    public PKRGameType getGameType() {
        return PKRGameType.swigToEnum(mppokerJNI.ProgressivePlusInfo_gameType_get(this.swigCPtr, this));
    }

    @NonNull
    public PKRHandType getHandType() {
        return PKRHandType.swigToEnum(mppokerJNI.ProgressivePlusInfo_handType_get(this.swigCPtr, this));
    }

    public boolean getIsHiLo() {
        return mppokerJNI.ProgressivePlusInfo_isHiLo_get(this.swigCPtr, this);
    }

    public boolean getIsPaused() {
        return mppokerJNI.ProgressivePlusInfo_isPaused_get(this.swigCPtr, this);
    }

    public boolean getIsPlayMoney() {
        return mppokerJNI.ProgressivePlusInfo_isPlayMoney_get(this.swigCPtr, this);
    }

    public int getMaxEntriesPerPlayer() {
        return mppokerJNI.ProgressivePlusInfo_maxEntriesPerPlayer_get(this.swigCPtr, this);
    }

    @NonNull
    public PKRPotStructure getPotStructure() {
        return PKRPotStructure.swigToEnum(mppokerJNI.ProgressivePlusInfo_potStructure_get(this.swigCPtr, this));
    }

    public long getPppId() {
        return mppokerJNI.ProgressivePlusInfo_pppId_get(this.swigCPtr, this);
    }

    public boolean getRegOpen() {
        return mppokerJNI.ProgressivePlusInfo_regOpen_get(this.swigCPtr, this);
    }

    public long getSeqId() {
        return mppokerJNI.ProgressivePlusInfo_seqId_get(this.swigCPtr, this);
    }

    public long getWinnerCashoutThreshold() {
        return mppokerJNI.ProgressivePlusInfo_winnerCashoutThreshold_get(this.swigCPtr, this);
    }

    public void setCurrency(@NonNull String str) {
        mppokerJNI.ProgressivePlusInfo_currency_set(this.swigCPtr, this, str);
    }

    public void setDisplayName(@NonNull String str) {
        mppokerJNI.ProgressivePlusInfo_displayName_set(this.swigCPtr, this, str);
    }

    public void setGameName(@NonNull String str) {
        mppokerJNI.ProgressivePlusInfo_gameName_set(this.swigCPtr, this, str);
    }

    public void setGameType(PKRGameType pKRGameType) {
        mppokerJNI.ProgressivePlusInfo_gameType_set(this.swigCPtr, this, pKRGameType.swigValue());
    }

    public void setHandType(@NonNull PKRHandType pKRHandType) {
        mppokerJNI.ProgressivePlusInfo_handType_set(this.swigCPtr, this, pKRHandType.swigValue());
    }

    public void setIsHiLo(boolean z10) {
        mppokerJNI.ProgressivePlusInfo_isHiLo_set(this.swigCPtr, this, z10);
    }

    public void setIsPaused(boolean z10) {
        mppokerJNI.ProgressivePlusInfo_isPaused_set(this.swigCPtr, this, z10);
    }

    public void setIsPlayMoney(boolean z10) {
        mppokerJNI.ProgressivePlusInfo_isPlayMoney_set(this.swigCPtr, this, z10);
    }

    public void setMaxEntriesPerPlayer(int i10) {
        mppokerJNI.ProgressivePlusInfo_maxEntriesPerPlayer_set(this.swigCPtr, this, i10);
    }

    public void setPotStructure(@NonNull PKRPotStructure pKRPotStructure) {
        mppokerJNI.ProgressivePlusInfo_potStructure_set(this.swigCPtr, this, pKRPotStructure.swigValue());
    }

    public void setPppId(long j10) {
        mppokerJNI.ProgressivePlusInfo_pppId_set(this.swigCPtr, this, j10);
    }

    public void setRegOpen(boolean z10) {
        mppokerJNI.ProgressivePlusInfo_regOpen_set(this.swigCPtr, this, z10);
    }

    public void setSeqId(long j10) {
        mppokerJNI.ProgressivePlusInfo_seqId_set(this.swigCPtr, this, j10);
    }

    public void setWinnerCashoutThreshold(long j10) {
        mppokerJNI.ProgressivePlusInfo_winnerCashoutThreshold_set(this.swigCPtr, this, j10);
    }

    public ProgressivePlusInfo() {
        this(mppokerJNI.new_ProgressivePlusInfo(), true);
    }
}

package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class OfflineEvents {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected OfflineEvents(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(OfflineEvents offlineEvents) {
        if (offlineEvents == null) {
            return 0;
        }
        return offlineEvents.swigCPtr;
    }

    protected static long swigRelease(OfflineEvents offlineEvents) {
        if (offlineEvents == null) {
            return 0;
        }
        if (offlineEvents.swigCMemOwn) {
            long j10 = offlineEvents.swigCPtr;
            offlineEvents.swigCMemOwn = false;
            offlineEvents.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_OfflineEvents(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public VectorString getAccountUpdates() {
        long OfflineEvents_accountUpdates_get = mpsrvJNI.OfflineEvents_accountUpdates_get(this.swigCPtr, this);
        if (OfflineEvents_accountUpdates_get == 0) {
            return null;
        }
        return new VectorString(OfflineEvents_accountUpdates_get, false);
    }

    @NonNull
    public String getSubTitle() {
        return mpsrvJNI.OfflineEvents_subTitle_get(this.swigCPtr, this);
    }

    @NonNull
    public String getTitle() {
        return mpsrvJNI.OfflineEvents_title_get(this.swigCPtr, this);
    }

    public VectorString getTransactions() {
        long OfflineEvents_transactions_get = mpsrvJNI.OfflineEvents_transactions_get(this.swigCPtr, this);
        if (OfflineEvents_transactions_get == 0) {
            return null;
        }
        return new VectorString(OfflineEvents_transactions_get, false);
    }

    public void setAccountUpdates(VectorString vectorString) {
        mpsrvJNI.OfflineEvents_accountUpdates_set(this.swigCPtr, this, VectorString.getCPtr(vectorString), vectorString);
    }

    public void setSubTitle(@NonNull String str) {
        mpsrvJNI.OfflineEvents_subTitle_set(this.swigCPtr, this, str);
    }

    public void setTitle(@NonNull String str) {
        mpsrvJNI.OfflineEvents_title_set(this.swigCPtr, this, str);
    }

    public void setTransactions(VectorString vectorString) {
        mpsrvJNI.OfflineEvents_transactions_set(this.swigCPtr, this, VectorString.getCPtr(vectorString), vectorString);
    }

    public OfflineEvents() {
        this(mpsrvJNI.new_OfflineEvents(), true);
    }
}

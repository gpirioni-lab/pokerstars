package com.pokerstars.mpsrv;

public class BduaItem {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected BduaItem(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(BduaItem bduaItem) {
        if (bduaItem == null) {
            return 0;
        }
        return bduaItem.swigCPtr;
    }

    protected static long swigRelease(BduaItem bduaItem) {
        if (bduaItem == null) {
            return 0;
        }
        if (bduaItem.swigCMemOwn) {
            long j10 = bduaItem.swigCPtr;
            bduaItem.swigCMemOwn = false;
            bduaItem.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_BduaItem(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getType() {
        return mpsrvJNI.BduaItem_type_get(this.swigCPtr, this);
    }

    public long getValue() {
        return mpsrvJNI.BduaItem_value_get(this.swigCPtr, this);
    }

    public void setType(long j10) {
        mpsrvJNI.BduaItem_type_set(this.swigCPtr, this, j10);
    }

    public void setValue(long j10) {
        mpsrvJNI.BduaItem_value_set(this.swigCPtr, this, j10);
    }

    public BduaItem() {
        this(mpsrvJNI.new_BduaItem(), true);
    }
}

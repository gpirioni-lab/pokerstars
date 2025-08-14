package com.pokerstars.mpsrv;

public class Bdua {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Bdua(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(Bdua bdua) {
        if (bdua == null) {
            return 0;
        }
        return bdua.swigCPtr;
    }

    protected static long swigRelease(Bdua bdua) {
        if (bdua == null) {
            return 0;
        }
        if (bdua.swigCMemOwn) {
            long j10 = bdua.swigCPtr;
            bdua.swigCMemOwn = false;
            bdua.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Bdua(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public long getCvlTier() {
        return mpsrvJNI.Bdua_cvlTier_get(this.swigCPtr, this);
    }

    public VectorBduaItem getItems() {
        long Bdua_items_get = mpsrvJNI.Bdua_items_get(this.swigCPtr, this);
        if (Bdua_items_get == 0) {
            return null;
        }
        return new VectorBduaItem(Bdua_items_get, false);
    }

    public void setCvlTier(long j10) {
        mpsrvJNI.Bdua_cvlTier_set(this.swigCPtr, this, j10);
    }

    public void setItems(VectorBduaItem vectorBduaItem) {
        mpsrvJNI.Bdua_items_set(this.swigCPtr, this, VectorBduaItem.getCPtr(vectorBduaItem), vectorBduaItem);
    }

    public Bdua() {
        this(mpsrvJNI.new_Bdua(), true);
    }
}

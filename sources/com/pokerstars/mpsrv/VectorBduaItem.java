package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorBduaItem extends AbstractList<BduaItem> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorBduaItem(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(BduaItem bduaItem) {
        mpsrvJNI.VectorBduaItem_doAdd__SWIG_0(this.swigCPtr, this, BduaItem.getCPtr(bduaItem), bduaItem);
    }

    private BduaItem doGet(int i10) {
        return new BduaItem(mpsrvJNI.VectorBduaItem_doGet(this.swigCPtr, this, i10), false);
    }

    private BduaItem doRemove(int i10) {
        return new BduaItem(mpsrvJNI.VectorBduaItem_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorBduaItem_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private BduaItem doSet(int i10, BduaItem bduaItem) {
        return new BduaItem(mpsrvJNI.VectorBduaItem_doSet(this.swigCPtr, this, i10, BduaItem.getCPtr(bduaItem), bduaItem), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorBduaItem_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorBduaItem vectorBduaItem) {
        if (vectorBduaItem == null) {
            return 0;
        }
        return vectorBduaItem.swigCPtr;
    }

    protected static long swigRelease(VectorBduaItem vectorBduaItem) {
        if (vectorBduaItem == null) {
            return 0;
        }
        if (vectorBduaItem.swigCMemOwn) {
            long j10 = vectorBduaItem.swigCPtr;
            vectorBduaItem.swigCMemOwn = false;
            vectorBduaItem.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorBduaItem_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorBduaItem_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorBduaItem(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorBduaItem_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorBduaItem_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, BduaItem bduaItem) {
        mpsrvJNI.VectorBduaItem_doAdd__SWIG_1(this.swigCPtr, this, i10, BduaItem.getCPtr(bduaItem), bduaItem);
    }

    public BduaItem get(int i10) {
        return doGet(i10);
    }

    public BduaItem remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public BduaItem set(int i10, BduaItem bduaItem) {
        return doSet(i10, bduaItem);
    }

    public boolean add(BduaItem bduaItem) {
        this.modCount++;
        doAdd(bduaItem);
        return true;
    }

    public VectorBduaItem(BduaItem[] bduaItemArr) {
        this();
        reserve((long) bduaItemArr.length);
        for (BduaItem add : bduaItemArr) {
            add(add);
        }
    }

    public void add(int i10, BduaItem bduaItem) {
        this.modCount++;
        doAdd(i10, bduaItem);
    }

    public VectorBduaItem(Iterable<BduaItem> iterable) {
        this();
        for (BduaItem add : iterable) {
            add(add);
        }
    }

    public VectorBduaItem() {
        this(mpsrvJNI.new_VectorBduaItem__SWIG_0(), true);
    }

    public VectorBduaItem(VectorBduaItem vectorBduaItem) {
        this(mpsrvJNI.new_VectorBduaItem__SWIG_1(getCPtr(vectorBduaItem), vectorBduaItem), true);
    }

    public VectorBduaItem(int i10, BduaItem bduaItem) {
        this(mpsrvJNI.new_VectorBduaItem__SWIG_2(i10, BduaItem.getCPtr(bduaItem), bduaItem), true);
    }
}

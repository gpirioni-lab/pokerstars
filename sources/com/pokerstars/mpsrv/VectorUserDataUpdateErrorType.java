package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorUserDataUpdateErrorType extends AbstractList<PYRUserDataUpdateErrorType> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorUserDataUpdateErrorType(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(PYRUserDataUpdateErrorType pYRUserDataUpdateErrorType) {
        mpsrvJNI.VectorUserDataUpdateErrorType_doAdd__SWIG_0(this.swigCPtr, this, pYRUserDataUpdateErrorType.swigValue());
    }

    private PYRUserDataUpdateErrorType doGet(int i10) {
        return PYRUserDataUpdateErrorType.swigToEnum(mpsrvJNI.VectorUserDataUpdateErrorType_doGet(this.swigCPtr, this, i10));
    }

    private PYRUserDataUpdateErrorType doRemove(int i10) {
        return PYRUserDataUpdateErrorType.swigToEnum(mpsrvJNI.VectorUserDataUpdateErrorType_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorUserDataUpdateErrorType_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private PYRUserDataUpdateErrorType doSet(int i10, PYRUserDataUpdateErrorType pYRUserDataUpdateErrorType) {
        return PYRUserDataUpdateErrorType.swigToEnum(mpsrvJNI.VectorUserDataUpdateErrorType_doSet(this.swigCPtr, this, i10, pYRUserDataUpdateErrorType.swigValue()));
    }

    private int doSize() {
        return mpsrvJNI.VectorUserDataUpdateErrorType_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType) {
        if (vectorUserDataUpdateErrorType == null) {
            return 0;
        }
        return vectorUserDataUpdateErrorType.swigCPtr;
    }

    protected static long swigRelease(VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType) {
        if (vectorUserDataUpdateErrorType == null) {
            return 0;
        }
        if (vectorUserDataUpdateErrorType.swigCMemOwn) {
            long j10 = vectorUserDataUpdateErrorType.swigCPtr;
            vectorUserDataUpdateErrorType.swigCMemOwn = false;
            vectorUserDataUpdateErrorType.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorUserDataUpdateErrorType_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorUserDataUpdateErrorType_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorUserDataUpdateErrorType(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorUserDataUpdateErrorType_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorUserDataUpdateErrorType_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, PYRUserDataUpdateErrorType pYRUserDataUpdateErrorType) {
        mpsrvJNI.VectorUserDataUpdateErrorType_doAdd__SWIG_1(this.swigCPtr, this, i10, pYRUserDataUpdateErrorType.swigValue());
    }

    public PYRUserDataUpdateErrorType get(int i10) {
        return doGet(i10);
    }

    public PYRUserDataUpdateErrorType remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public PYRUserDataUpdateErrorType set(int i10, PYRUserDataUpdateErrorType pYRUserDataUpdateErrorType) {
        return doSet(i10, pYRUserDataUpdateErrorType);
    }

    public boolean add(PYRUserDataUpdateErrorType pYRUserDataUpdateErrorType) {
        this.modCount++;
        doAdd(pYRUserDataUpdateErrorType);
        return true;
    }

    public VectorUserDataUpdateErrorType(PYRUserDataUpdateErrorType[] pYRUserDataUpdateErrorTypeArr) {
        this();
        reserve((long) pYRUserDataUpdateErrorTypeArr.length);
        for (PYRUserDataUpdateErrorType add : pYRUserDataUpdateErrorTypeArr) {
            add(add);
        }
    }

    public void add(int i10, PYRUserDataUpdateErrorType pYRUserDataUpdateErrorType) {
        this.modCount++;
        doAdd(i10, pYRUserDataUpdateErrorType);
    }

    public VectorUserDataUpdateErrorType(Iterable<PYRUserDataUpdateErrorType> iterable) {
        this();
        for (PYRUserDataUpdateErrorType add : iterable) {
            add(add);
        }
    }

    public VectorUserDataUpdateErrorType() {
        this(mpsrvJNI.new_VectorUserDataUpdateErrorType__SWIG_0(), true);
    }

    public VectorUserDataUpdateErrorType(VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType) {
        this(mpsrvJNI.new_VectorUserDataUpdateErrorType__SWIG_1(getCPtr(vectorUserDataUpdateErrorType), vectorUserDataUpdateErrorType), true);
    }

    public VectorUserDataUpdateErrorType(int i10, PYRUserDataUpdateErrorType pYRUserDataUpdateErrorType) {
        this(mpsrvJNI.new_VectorUserDataUpdateErrorType__SWIG_2(i10, pYRUserDataUpdateErrorType.swigValue()), true);
    }
}

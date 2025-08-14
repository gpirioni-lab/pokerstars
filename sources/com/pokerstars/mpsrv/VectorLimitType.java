package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorLimitType extends AbstractList<PYRLimitType> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorLimitType(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(PYRLimitType pYRLimitType) {
        mpsrvJNI.VectorLimitType_doAdd__SWIG_0(this.swigCPtr, this, pYRLimitType.swigValue());
    }

    private PYRLimitType doGet(int i10) {
        return PYRLimitType.swigToEnum(mpsrvJNI.VectorLimitType_doGet(this.swigCPtr, this, i10));
    }

    private PYRLimitType doRemove(int i10) {
        return PYRLimitType.swigToEnum(mpsrvJNI.VectorLimitType_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorLimitType_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private PYRLimitType doSet(int i10, PYRLimitType pYRLimitType) {
        return PYRLimitType.swigToEnum(mpsrvJNI.VectorLimitType_doSet(this.swigCPtr, this, i10, pYRLimitType.swigValue()));
    }

    private int doSize() {
        return mpsrvJNI.VectorLimitType_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorLimitType vectorLimitType) {
        if (vectorLimitType == null) {
            return 0;
        }
        return vectorLimitType.swigCPtr;
    }

    protected static long swigRelease(VectorLimitType vectorLimitType) {
        if (vectorLimitType == null) {
            return 0;
        }
        if (vectorLimitType.swigCMemOwn) {
            long j10 = vectorLimitType.swigCPtr;
            vectorLimitType.swigCMemOwn = false;
            vectorLimitType.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorLimitType_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorLimitType_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorLimitType(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorLimitType_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorLimitType_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, PYRLimitType pYRLimitType) {
        mpsrvJNI.VectorLimitType_doAdd__SWIG_1(this.swigCPtr, this, i10, pYRLimitType.swigValue());
    }

    public PYRLimitType get(int i10) {
        return doGet(i10);
    }

    public PYRLimitType remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public PYRLimitType set(int i10, PYRLimitType pYRLimitType) {
        return doSet(i10, pYRLimitType);
    }

    public boolean add(PYRLimitType pYRLimitType) {
        this.modCount++;
        doAdd(pYRLimitType);
        return true;
    }

    public VectorLimitType(PYRLimitType[] pYRLimitTypeArr) {
        this();
        reserve((long) pYRLimitTypeArr.length);
        for (PYRLimitType add : pYRLimitTypeArr) {
            add(add);
        }
    }

    public void add(int i10, PYRLimitType pYRLimitType) {
        this.modCount++;
        doAdd(i10, pYRLimitType);
    }

    public VectorLimitType(Iterable<PYRLimitType> iterable) {
        this();
        for (PYRLimitType add : iterable) {
            add(add);
        }
    }

    public VectorLimitType() {
        this(mpsrvJNI.new_VectorLimitType__SWIG_0(), true);
    }

    public VectorLimitType(VectorLimitType vectorLimitType) {
        this(mpsrvJNI.new_VectorLimitType__SWIG_1(getCPtr(vectorLimitType), vectorLimitType), true);
    }

    public VectorLimitType(int i10, PYRLimitType pYRLimitType) {
        this(mpsrvJNI.new_VectorLimitType__SWIG_2(i10, pYRLimitType.swigValue()), true);
    }
}

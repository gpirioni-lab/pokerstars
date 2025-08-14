package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorGameCategoryType extends AbstractList<PKRGameCategoryType> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorGameCategoryType(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(PKRGameCategoryType pKRGameCategoryType) {
        mppokerJNI.VectorGameCategoryType_doAdd__SWIG_0(this.swigCPtr, this, pKRGameCategoryType.swigValue());
    }

    private PKRGameCategoryType doGet(int i10) {
        return PKRGameCategoryType.swigToEnum(mppokerJNI.VectorGameCategoryType_doGet(this.swigCPtr, this, i10));
    }

    private PKRGameCategoryType doRemove(int i10) {
        return PKRGameCategoryType.swigToEnum(mppokerJNI.VectorGameCategoryType_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorGameCategoryType_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private PKRGameCategoryType doSet(int i10, PKRGameCategoryType pKRGameCategoryType) {
        return PKRGameCategoryType.swigToEnum(mppokerJNI.VectorGameCategoryType_doSet(this.swigCPtr, this, i10, pKRGameCategoryType.swigValue()));
    }

    private int doSize() {
        return mppokerJNI.VectorGameCategoryType_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorGameCategoryType vectorGameCategoryType) {
        if (vectorGameCategoryType == null) {
            return 0;
        }
        return vectorGameCategoryType.swigCPtr;
    }

    protected static long swigRelease(VectorGameCategoryType vectorGameCategoryType) {
        if (vectorGameCategoryType == null) {
            return 0;
        }
        if (vectorGameCategoryType.swigCMemOwn) {
            long j10 = vectorGameCategoryType.swigCPtr;
            vectorGameCategoryType.swigCMemOwn = false;
            vectorGameCategoryType.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorGameCategoryType_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorGameCategoryType_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorGameCategoryType(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorGameCategoryType_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorGameCategoryType_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, PKRGameCategoryType pKRGameCategoryType) {
        mppokerJNI.VectorGameCategoryType_doAdd__SWIG_1(this.swigCPtr, this, i10, pKRGameCategoryType.swigValue());
    }

    public PKRGameCategoryType get(int i10) {
        return doGet(i10);
    }

    public PKRGameCategoryType remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public PKRGameCategoryType set(int i10, PKRGameCategoryType pKRGameCategoryType) {
        return doSet(i10, pKRGameCategoryType);
    }

    public boolean add(PKRGameCategoryType pKRGameCategoryType) {
        this.modCount++;
        doAdd(pKRGameCategoryType);
        return true;
    }

    public VectorGameCategoryType(PKRGameCategoryType[] pKRGameCategoryTypeArr) {
        this();
        reserve((long) pKRGameCategoryTypeArr.length);
        for (PKRGameCategoryType add : pKRGameCategoryTypeArr) {
            add(add);
        }
    }

    public void add(int i10, PKRGameCategoryType pKRGameCategoryType) {
        this.modCount++;
        doAdd(i10, pKRGameCategoryType);
    }

    public VectorGameCategoryType(Iterable<PKRGameCategoryType> iterable) {
        this();
        for (PKRGameCategoryType add : iterable) {
            add(add);
        }
    }

    public VectorGameCategoryType() {
        this(mppokerJNI.new_VectorGameCategoryType__SWIG_0(), true);
    }

    public VectorGameCategoryType(VectorGameCategoryType vectorGameCategoryType) {
        this(mppokerJNI.new_VectorGameCategoryType__SWIG_1(getCPtr(vectorGameCategoryType), vectorGameCategoryType), true);
    }

    public VectorGameCategoryType(int i10, PKRGameCategoryType pKRGameCategoryType) {
        this(mppokerJNI.new_VectorGameCategoryType__SWIG_2(i10, pKRGameCategoryType.swigValue()), true);
    }
}

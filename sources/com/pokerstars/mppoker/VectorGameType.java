package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorGameType extends AbstractList<PKRGameType> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorGameType(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(PKRGameType pKRGameType) {
        mppokerJNI.VectorGameType_doAdd__SWIG_0(this.swigCPtr, this, pKRGameType.swigValue());
    }

    private PKRGameType doGet(int i10) {
        return PKRGameType.swigToEnum(mppokerJNI.VectorGameType_doGet(this.swigCPtr, this, i10));
    }

    private PKRGameType doRemove(int i10) {
        return PKRGameType.swigToEnum(mppokerJNI.VectorGameType_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorGameType_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private PKRGameType doSet(int i10, PKRGameType pKRGameType) {
        return PKRGameType.swigToEnum(mppokerJNI.VectorGameType_doSet(this.swigCPtr, this, i10, pKRGameType.swigValue()));
    }

    private int doSize() {
        return mppokerJNI.VectorGameType_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorGameType vectorGameType) {
        if (vectorGameType == null) {
            return 0;
        }
        return vectorGameType.swigCPtr;
    }

    protected static long swigRelease(VectorGameType vectorGameType) {
        if (vectorGameType == null) {
            return 0;
        }
        if (vectorGameType.swigCMemOwn) {
            long j10 = vectorGameType.swigCPtr;
            vectorGameType.swigCMemOwn = false;
            vectorGameType.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorGameType_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorGameType_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorGameType(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorGameType_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorGameType_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, PKRGameType pKRGameType) {
        mppokerJNI.VectorGameType_doAdd__SWIG_1(this.swigCPtr, this, i10, pKRGameType.swigValue());
    }

    public PKRGameType get(int i10) {
        return doGet(i10);
    }

    public PKRGameType remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public PKRGameType set(int i10, PKRGameType pKRGameType) {
        return doSet(i10, pKRGameType);
    }

    public boolean add(PKRGameType pKRGameType) {
        this.modCount++;
        doAdd(pKRGameType);
        return true;
    }

    public VectorGameType(PKRGameType[] pKRGameTypeArr) {
        this();
        reserve((long) pKRGameTypeArr.length);
        for (PKRGameType add : pKRGameTypeArr) {
            add(add);
        }
    }

    public void add(int i10, PKRGameType pKRGameType) {
        this.modCount++;
        doAdd(i10, pKRGameType);
    }

    public VectorGameType(Iterable<PKRGameType> iterable) {
        this();
        for (PKRGameType add : iterable) {
            add(add);
        }
    }

    public VectorGameType() {
        this(mppokerJNI.new_VectorGameType__SWIG_0(), true);
    }

    public VectorGameType(VectorGameType vectorGameType) {
        this(mppokerJNI.new_VectorGameType__SWIG_1(getCPtr(vectorGameType), vectorGameType), true);
    }

    public VectorGameType(int i10, PKRGameType pKRGameType) {
        this(mppokerJNI.new_VectorGameType__SWIG_2(i10, pKRGameType.swigValue()), true);
    }
}

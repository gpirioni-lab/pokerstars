package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorMaxTableSizeType extends AbstractList<NGMaxTableSizeTypes> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorMaxTableSizeType(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(NGMaxTableSizeTypes nGMaxTableSizeTypes) {
        mppokerJNI.VectorMaxTableSizeType_doAdd__SWIG_0(this.swigCPtr, this, nGMaxTableSizeTypes.swigValue());
    }

    private NGMaxTableSizeTypes doGet(int i10) {
        return NGMaxTableSizeTypes.swigToEnum(mppokerJNI.VectorMaxTableSizeType_doGet(this.swigCPtr, this, i10));
    }

    private NGMaxTableSizeTypes doRemove(int i10) {
        return NGMaxTableSizeTypes.swigToEnum(mppokerJNI.VectorMaxTableSizeType_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorMaxTableSizeType_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private NGMaxTableSizeTypes doSet(int i10, NGMaxTableSizeTypes nGMaxTableSizeTypes) {
        return NGMaxTableSizeTypes.swigToEnum(mppokerJNI.VectorMaxTableSizeType_doSet(this.swigCPtr, this, i10, nGMaxTableSizeTypes.swigValue()));
    }

    private int doSize() {
        return mppokerJNI.VectorMaxTableSizeType_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorMaxTableSizeType vectorMaxTableSizeType) {
        if (vectorMaxTableSizeType == null) {
            return 0;
        }
        return vectorMaxTableSizeType.swigCPtr;
    }

    protected static long swigRelease(VectorMaxTableSizeType vectorMaxTableSizeType) {
        if (vectorMaxTableSizeType == null) {
            return 0;
        }
        if (vectorMaxTableSizeType.swigCMemOwn) {
            long j10 = vectorMaxTableSizeType.swigCPtr;
            vectorMaxTableSizeType.swigCMemOwn = false;
            vectorMaxTableSizeType.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorMaxTableSizeType_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorMaxTableSizeType_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorMaxTableSizeType(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorMaxTableSizeType_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorMaxTableSizeType_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, NGMaxTableSizeTypes nGMaxTableSizeTypes) {
        mppokerJNI.VectorMaxTableSizeType_doAdd__SWIG_1(this.swigCPtr, this, i10, nGMaxTableSizeTypes.swigValue());
    }

    public NGMaxTableSizeTypes get(int i10) {
        return doGet(i10);
    }

    public NGMaxTableSizeTypes remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public NGMaxTableSizeTypes set(int i10, NGMaxTableSizeTypes nGMaxTableSizeTypes) {
        return doSet(i10, nGMaxTableSizeTypes);
    }

    public boolean add(NGMaxTableSizeTypes nGMaxTableSizeTypes) {
        this.modCount++;
        doAdd(nGMaxTableSizeTypes);
        return true;
    }

    public VectorMaxTableSizeType(NGMaxTableSizeTypes[] nGMaxTableSizeTypesArr) {
        this();
        reserve((long) nGMaxTableSizeTypesArr.length);
        for (NGMaxTableSizeTypes add : nGMaxTableSizeTypesArr) {
            add(add);
        }
    }

    public void add(int i10, NGMaxTableSizeTypes nGMaxTableSizeTypes) {
        this.modCount++;
        doAdd(i10, nGMaxTableSizeTypes);
    }

    public VectorMaxTableSizeType(Iterable<NGMaxTableSizeTypes> iterable) {
        this();
        for (NGMaxTableSizeTypes add : iterable) {
            add(add);
        }
    }

    public VectorMaxTableSizeType() {
        this(mppokerJNI.new_VectorMaxTableSizeType__SWIG_0(), true);
    }

    public VectorMaxTableSizeType(VectorMaxTableSizeType vectorMaxTableSizeType) {
        this(mppokerJNI.new_VectorMaxTableSizeType__SWIG_1(getCPtr(vectorMaxTableSizeType), vectorMaxTableSizeType), true);
    }

    public VectorMaxTableSizeType(int i10, NGMaxTableSizeTypes nGMaxTableSizeTypes) {
        this(mppokerJNI.new_VectorMaxTableSizeType__SWIG_2(i10, nGMaxTableSizeTypes.swigValue()), true);
    }
}

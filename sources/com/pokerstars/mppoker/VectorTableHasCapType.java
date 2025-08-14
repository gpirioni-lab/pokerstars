package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTableHasCapType extends AbstractList<NGTableHasCapTypes> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTableHasCapType(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(NGTableHasCapTypes nGTableHasCapTypes) {
        mppokerJNI.VectorTableHasCapType_doAdd__SWIG_0(this.swigCPtr, this, nGTableHasCapTypes.swigValue());
    }

    private NGTableHasCapTypes doGet(int i10) {
        return NGTableHasCapTypes.swigToEnum(mppokerJNI.VectorTableHasCapType_doGet(this.swigCPtr, this, i10));
    }

    private NGTableHasCapTypes doRemove(int i10) {
        return NGTableHasCapTypes.swigToEnum(mppokerJNI.VectorTableHasCapType_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTableHasCapType_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private NGTableHasCapTypes doSet(int i10, NGTableHasCapTypes nGTableHasCapTypes) {
        return NGTableHasCapTypes.swigToEnum(mppokerJNI.VectorTableHasCapType_doSet(this.swigCPtr, this, i10, nGTableHasCapTypes.swigValue()));
    }

    private int doSize() {
        return mppokerJNI.VectorTableHasCapType_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTableHasCapType vectorTableHasCapType) {
        if (vectorTableHasCapType == null) {
            return 0;
        }
        return vectorTableHasCapType.swigCPtr;
    }

    protected static long swigRelease(VectorTableHasCapType vectorTableHasCapType) {
        if (vectorTableHasCapType == null) {
            return 0;
        }
        if (vectorTableHasCapType.swigCMemOwn) {
            long j10 = vectorTableHasCapType.swigCPtr;
            vectorTableHasCapType.swigCMemOwn = false;
            vectorTableHasCapType.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTableHasCapType_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTableHasCapType_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTableHasCapType(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTableHasCapType_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTableHasCapType_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, NGTableHasCapTypes nGTableHasCapTypes) {
        mppokerJNI.VectorTableHasCapType_doAdd__SWIG_1(this.swigCPtr, this, i10, nGTableHasCapTypes.swigValue());
    }

    public NGTableHasCapTypes get(int i10) {
        return doGet(i10);
    }

    public NGTableHasCapTypes remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public NGTableHasCapTypes set(int i10, NGTableHasCapTypes nGTableHasCapTypes) {
        return doSet(i10, nGTableHasCapTypes);
    }

    public boolean add(NGTableHasCapTypes nGTableHasCapTypes) {
        this.modCount++;
        doAdd(nGTableHasCapTypes);
        return true;
    }

    public VectorTableHasCapType(NGTableHasCapTypes[] nGTableHasCapTypesArr) {
        this();
        reserve((long) nGTableHasCapTypesArr.length);
        for (NGTableHasCapTypes add : nGTableHasCapTypesArr) {
            add(add);
        }
    }

    public void add(int i10, NGTableHasCapTypes nGTableHasCapTypes) {
        this.modCount++;
        doAdd(i10, nGTableHasCapTypes);
    }

    public VectorTableHasCapType(Iterable<NGTableHasCapTypes> iterable) {
        this();
        for (NGTableHasCapTypes add : iterable) {
            add(add);
        }
    }

    public VectorTableHasCapType() {
        this(mppokerJNI.new_VectorTableHasCapType__SWIG_0(), true);
    }

    public VectorTableHasCapType(VectorTableHasCapType vectorTableHasCapType) {
        this(mppokerJNI.new_VectorTableHasCapType__SWIG_1(getCPtr(vectorTableHasCapType), vectorTableHasCapType), true);
    }

    public VectorTableHasCapType(int i10, NGTableHasCapTypes nGTableHasCapTypes) {
        this(mppokerJNI.new_VectorTableHasCapType__SWIG_2(i10, nGTableHasCapTypes.swigValue()), true);
    }
}

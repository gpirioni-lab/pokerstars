package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTableHasAnteType extends AbstractList<NGTableHasAnteTypes> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTableHasAnteType(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(NGTableHasAnteTypes nGTableHasAnteTypes) {
        mppokerJNI.VectorTableHasAnteType_doAdd__SWIG_0(this.swigCPtr, this, nGTableHasAnteTypes.swigValue());
    }

    private NGTableHasAnteTypes doGet(int i10) {
        return NGTableHasAnteTypes.swigToEnum(mppokerJNI.VectorTableHasAnteType_doGet(this.swigCPtr, this, i10));
    }

    private NGTableHasAnteTypes doRemove(int i10) {
        return NGTableHasAnteTypes.swigToEnum(mppokerJNI.VectorTableHasAnteType_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTableHasAnteType_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private NGTableHasAnteTypes doSet(int i10, NGTableHasAnteTypes nGTableHasAnteTypes) {
        return NGTableHasAnteTypes.swigToEnum(mppokerJNI.VectorTableHasAnteType_doSet(this.swigCPtr, this, i10, nGTableHasAnteTypes.swigValue()));
    }

    private int doSize() {
        return mppokerJNI.VectorTableHasAnteType_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTableHasAnteType vectorTableHasAnteType) {
        if (vectorTableHasAnteType == null) {
            return 0;
        }
        return vectorTableHasAnteType.swigCPtr;
    }

    protected static long swigRelease(VectorTableHasAnteType vectorTableHasAnteType) {
        if (vectorTableHasAnteType == null) {
            return 0;
        }
        if (vectorTableHasAnteType.swigCMemOwn) {
            long j10 = vectorTableHasAnteType.swigCPtr;
            vectorTableHasAnteType.swigCMemOwn = false;
            vectorTableHasAnteType.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTableHasAnteType_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTableHasAnteType_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTableHasAnteType(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTableHasAnteType_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTableHasAnteType_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, NGTableHasAnteTypes nGTableHasAnteTypes) {
        mppokerJNI.VectorTableHasAnteType_doAdd__SWIG_1(this.swigCPtr, this, i10, nGTableHasAnteTypes.swigValue());
    }

    public NGTableHasAnteTypes get(int i10) {
        return doGet(i10);
    }

    public NGTableHasAnteTypes remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public NGTableHasAnteTypes set(int i10, NGTableHasAnteTypes nGTableHasAnteTypes) {
        return doSet(i10, nGTableHasAnteTypes);
    }

    public boolean add(NGTableHasAnteTypes nGTableHasAnteTypes) {
        this.modCount++;
        doAdd(nGTableHasAnteTypes);
        return true;
    }

    public VectorTableHasAnteType(NGTableHasAnteTypes[] nGTableHasAnteTypesArr) {
        this();
        reserve((long) nGTableHasAnteTypesArr.length);
        for (NGTableHasAnteTypes add : nGTableHasAnteTypesArr) {
            add(add);
        }
    }

    public void add(int i10, NGTableHasAnteTypes nGTableHasAnteTypes) {
        this.modCount++;
        doAdd(i10, nGTableHasAnteTypes);
    }

    public VectorTableHasAnteType(Iterable<NGTableHasAnteTypes> iterable) {
        this();
        for (NGTableHasAnteTypes add : iterable) {
            add(add);
        }
    }

    public VectorTableHasAnteType() {
        this(mppokerJNI.new_VectorTableHasAnteType__SWIG_0(), true);
    }

    public VectorTableHasAnteType(VectorTableHasAnteType vectorTableHasAnteType) {
        this(mppokerJNI.new_VectorTableHasAnteType__SWIG_1(getCPtr(vectorTableHasAnteType), vectorTableHasAnteType), true);
    }

    public VectorTableHasAnteType(int i10, NGTableHasAnteTypes nGTableHasAnteTypes) {
        this(mppokerJNI.new_VectorTableHasAnteType__SWIG_2(i10, nGTableHasAnteTypes.swigValue()), true);
    }
}

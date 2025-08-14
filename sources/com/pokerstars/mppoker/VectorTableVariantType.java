package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTableVariantType extends AbstractList<NGTableVariantTypes> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTableVariantType(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(NGTableVariantTypes nGTableVariantTypes) {
        mppokerJNI.VectorTableVariantType_doAdd__SWIG_0(this.swigCPtr, this, nGTableVariantTypes.swigValue());
    }

    private NGTableVariantTypes doGet(int i10) {
        return NGTableVariantTypes.swigToEnum(mppokerJNI.VectorTableVariantType_doGet(this.swigCPtr, this, i10));
    }

    private NGTableVariantTypes doRemove(int i10) {
        return NGTableVariantTypes.swigToEnum(mppokerJNI.VectorTableVariantType_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTableVariantType_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private NGTableVariantTypes doSet(int i10, NGTableVariantTypes nGTableVariantTypes) {
        return NGTableVariantTypes.swigToEnum(mppokerJNI.VectorTableVariantType_doSet(this.swigCPtr, this, i10, nGTableVariantTypes.swigValue()));
    }

    private int doSize() {
        return mppokerJNI.VectorTableVariantType_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTableVariantType vectorTableVariantType) {
        if (vectorTableVariantType == null) {
            return 0;
        }
        return vectorTableVariantType.swigCPtr;
    }

    protected static long swigRelease(VectorTableVariantType vectorTableVariantType) {
        if (vectorTableVariantType == null) {
            return 0;
        }
        if (vectorTableVariantType.swigCMemOwn) {
            long j10 = vectorTableVariantType.swigCPtr;
            vectorTableVariantType.swigCMemOwn = false;
            vectorTableVariantType.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTableVariantType_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTableVariantType_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTableVariantType(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTableVariantType_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTableVariantType_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, NGTableVariantTypes nGTableVariantTypes) {
        mppokerJNI.VectorTableVariantType_doAdd__SWIG_1(this.swigCPtr, this, i10, nGTableVariantTypes.swigValue());
    }

    public NGTableVariantTypes get(int i10) {
        return doGet(i10);
    }

    public NGTableVariantTypes remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public NGTableVariantTypes set(int i10, NGTableVariantTypes nGTableVariantTypes) {
        return doSet(i10, nGTableVariantTypes);
    }

    public boolean add(NGTableVariantTypes nGTableVariantTypes) {
        this.modCount++;
        doAdd(nGTableVariantTypes);
        return true;
    }

    public VectorTableVariantType(NGTableVariantTypes[] nGTableVariantTypesArr) {
        this();
        reserve((long) nGTableVariantTypesArr.length);
        for (NGTableVariantTypes add : nGTableVariantTypesArr) {
            add(add);
        }
    }

    public void add(int i10, NGTableVariantTypes nGTableVariantTypes) {
        this.modCount++;
        doAdd(i10, nGTableVariantTypes);
    }

    public VectorTableVariantType(Iterable<NGTableVariantTypes> iterable) {
        this();
        for (NGTableVariantTypes add : iterable) {
            add(add);
        }
    }

    public VectorTableVariantType() {
        this(mppokerJNI.new_VectorTableVariantType__SWIG_0(), true);
    }

    public VectorTableVariantType(VectorTableVariantType vectorTableVariantType) {
        this(mppokerJNI.new_VectorTableVariantType__SWIG_1(getCPtr(vectorTableVariantType), vectorTableVariantType), true);
    }

    public VectorTableVariantType(int i10, NGTableVariantTypes nGTableVariantTypes) {
        this(mppokerJNI.new_VectorTableVariantType__SWIG_2(i10, nGTableVariantTypes.swigValue()), true);
    }
}

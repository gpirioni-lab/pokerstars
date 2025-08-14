package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorVectorTileElement extends AbstractList<VectorTileElement> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorVectorTileElement(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(VectorTileElement vectorTileElement) {
        mppokerJNI.VectorVectorTileElement_doAdd__SWIG_0(this.swigCPtr, this, VectorTileElement.getCPtr(vectorTileElement), vectorTileElement);
    }

    private VectorTileElement doGet(int i10) {
        return new VectorTileElement(mppokerJNI.VectorVectorTileElement_doGet(this.swigCPtr, this, i10), false);
    }

    private VectorTileElement doRemove(int i10) {
        return new VectorTileElement(mppokerJNI.VectorVectorTileElement_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorVectorTileElement_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private VectorTileElement doSet(int i10, VectorTileElement vectorTileElement) {
        return new VectorTileElement(mppokerJNI.VectorVectorTileElement_doSet(this.swigCPtr, this, i10, VectorTileElement.getCPtr(vectorTileElement), vectorTileElement), true);
    }

    private int doSize() {
        return mppokerJNI.VectorVectorTileElement_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorVectorTileElement vectorVectorTileElement) {
        if (vectorVectorTileElement == null) {
            return 0;
        }
        return vectorVectorTileElement.swigCPtr;
    }

    protected static long swigRelease(VectorVectorTileElement vectorVectorTileElement) {
        if (vectorVectorTileElement == null) {
            return 0;
        }
        if (vectorVectorTileElement.swigCMemOwn) {
            long j10 = vectorVectorTileElement.swigCPtr;
            vectorVectorTileElement.swigCMemOwn = false;
            vectorVectorTileElement.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorVectorTileElement_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorVectorTileElement_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorVectorTileElement(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorVectorTileElement_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorVectorTileElement_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, VectorTileElement vectorTileElement) {
        mppokerJNI.VectorVectorTileElement_doAdd__SWIG_1(this.swigCPtr, this, i10, VectorTileElement.getCPtr(vectorTileElement), vectorTileElement);
    }

    public VectorTileElement get(int i10) {
        return doGet(i10);
    }

    public VectorTileElement remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public VectorTileElement set(int i10, VectorTileElement vectorTileElement) {
        return doSet(i10, vectorTileElement);
    }

    public boolean add(VectorTileElement vectorTileElement) {
        this.modCount++;
        doAdd(vectorTileElement);
        return true;
    }

    public VectorVectorTileElement(VectorTileElement[] vectorTileElementArr) {
        this();
        reserve((long) vectorTileElementArr.length);
        for (VectorTileElement add : vectorTileElementArr) {
            add(add);
        }
    }

    public void add(int i10, VectorTileElement vectorTileElement) {
        this.modCount++;
        doAdd(i10, vectorTileElement);
    }

    public VectorVectorTileElement(Iterable<VectorTileElement> iterable) {
        this();
        for (VectorTileElement add : iterable) {
            add(add);
        }
    }

    public VectorVectorTileElement() {
        this(mppokerJNI.new_VectorVectorTileElement__SWIG_0(), true);
    }

    public VectorVectorTileElement(VectorVectorTileElement vectorVectorTileElement) {
        this(mppokerJNI.new_VectorVectorTileElement__SWIG_1(getCPtr(vectorVectorTileElement), vectorVectorTileElement), true);
    }

    public VectorVectorTileElement(int i10, VectorTileElement vectorTileElement) {
        this(mppokerJNI.new_VectorVectorTileElement__SWIG_2(i10, VectorTileElement.getCPtr(vectorTileElement), vectorTileElement), true);
    }
}

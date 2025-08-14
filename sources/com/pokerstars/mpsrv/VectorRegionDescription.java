package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorRegionDescription extends AbstractList<RegionDescription> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorRegionDescription(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(RegionDescription regionDescription) {
        mpsrvJNI.VectorRegionDescription_doAdd__SWIG_0(this.swigCPtr, this, RegionDescription.getCPtr(regionDescription), regionDescription);
    }

    private RegionDescription doGet(int i10) {
        return new RegionDescription(mpsrvJNI.VectorRegionDescription_doGet(this.swigCPtr, this, i10), false);
    }

    private RegionDescription doRemove(int i10) {
        return new RegionDescription(mpsrvJNI.VectorRegionDescription_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorRegionDescription_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private RegionDescription doSet(int i10, RegionDescription regionDescription) {
        return new RegionDescription(mpsrvJNI.VectorRegionDescription_doSet(this.swigCPtr, this, i10, RegionDescription.getCPtr(regionDescription), regionDescription), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorRegionDescription_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorRegionDescription vectorRegionDescription) {
        if (vectorRegionDescription == null) {
            return 0;
        }
        return vectorRegionDescription.swigCPtr;
    }

    protected static long swigRelease(VectorRegionDescription vectorRegionDescription) {
        if (vectorRegionDescription == null) {
            return 0;
        }
        if (vectorRegionDescription.swigCMemOwn) {
            long j10 = vectorRegionDescription.swigCPtr;
            vectorRegionDescription.swigCMemOwn = false;
            vectorRegionDescription.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorRegionDescription_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorRegionDescription_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorRegionDescription(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorRegionDescription_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorRegionDescription_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, RegionDescription regionDescription) {
        mpsrvJNI.VectorRegionDescription_doAdd__SWIG_1(this.swigCPtr, this, i10, RegionDescription.getCPtr(regionDescription), regionDescription);
    }

    public RegionDescription get(int i10) {
        return doGet(i10);
    }

    public RegionDescription remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public RegionDescription set(int i10, RegionDescription regionDescription) {
        return doSet(i10, regionDescription);
    }

    public boolean add(RegionDescription regionDescription) {
        this.modCount++;
        doAdd(regionDescription);
        return true;
    }

    public VectorRegionDescription(RegionDescription[] regionDescriptionArr) {
        this();
        reserve((long) regionDescriptionArr.length);
        for (RegionDescription add : regionDescriptionArr) {
            add(add);
        }
    }

    public void add(int i10, RegionDescription regionDescription) {
        this.modCount++;
        doAdd(i10, regionDescription);
    }

    public VectorRegionDescription(Iterable<RegionDescription> iterable) {
        this();
        for (RegionDescription add : iterable) {
            add(add);
        }
    }

    public VectorRegionDescription() {
        this(mpsrvJNI.new_VectorRegionDescription__SWIG_0(), true);
    }

    public VectorRegionDescription(VectorRegionDescription vectorRegionDescription) {
        this(mpsrvJNI.new_VectorRegionDescription__SWIG_1(getCPtr(vectorRegionDescription), vectorRegionDescription), true);
    }

    public VectorRegionDescription(int i10, RegionDescription regionDescription) {
        this(mpsrvJNI.new_VectorRegionDescription__SWIG_2(i10, RegionDescription.getCPtr(regionDescription), regionDescription), true);
    }
}

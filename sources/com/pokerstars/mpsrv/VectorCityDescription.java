package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorCityDescription extends AbstractList<CityDescription> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorCityDescription(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(CityDescription cityDescription) {
        mpsrvJNI.VectorCityDescription_doAdd__SWIG_0(this.swigCPtr, this, CityDescription.getCPtr(cityDescription), cityDescription);
    }

    private CityDescription doGet(int i10) {
        return new CityDescription(mpsrvJNI.VectorCityDescription_doGet(this.swigCPtr, this, i10), false);
    }

    private CityDescription doRemove(int i10) {
        return new CityDescription(mpsrvJNI.VectorCityDescription_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorCityDescription_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private CityDescription doSet(int i10, CityDescription cityDescription) {
        return new CityDescription(mpsrvJNI.VectorCityDescription_doSet(this.swigCPtr, this, i10, CityDescription.getCPtr(cityDescription), cityDescription), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorCityDescription_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorCityDescription vectorCityDescription) {
        if (vectorCityDescription == null) {
            return 0;
        }
        return vectorCityDescription.swigCPtr;
    }

    protected static long swigRelease(VectorCityDescription vectorCityDescription) {
        if (vectorCityDescription == null) {
            return 0;
        }
        if (vectorCityDescription.swigCMemOwn) {
            long j10 = vectorCityDescription.swigCPtr;
            vectorCityDescription.swigCMemOwn = false;
            vectorCityDescription.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorCityDescription_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorCityDescription_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorCityDescription(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorCityDescription_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorCityDescription_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, CityDescription cityDescription) {
        mpsrvJNI.VectorCityDescription_doAdd__SWIG_1(this.swigCPtr, this, i10, CityDescription.getCPtr(cityDescription), cityDescription);
    }

    public CityDescription get(int i10) {
        return doGet(i10);
    }

    public CityDescription remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public CityDescription set(int i10, CityDescription cityDescription) {
        return doSet(i10, cityDescription);
    }

    public boolean add(CityDescription cityDescription) {
        this.modCount++;
        doAdd(cityDescription);
        return true;
    }

    public VectorCityDescription(CityDescription[] cityDescriptionArr) {
        this();
        reserve((long) cityDescriptionArr.length);
        for (CityDescription add : cityDescriptionArr) {
            add(add);
        }
    }

    public void add(int i10, CityDescription cityDescription) {
        this.modCount++;
        doAdd(i10, cityDescription);
    }

    public VectorCityDescription(Iterable<CityDescription> iterable) {
        this();
        for (CityDescription add : iterable) {
            add(add);
        }
    }

    public VectorCityDescription() {
        this(mpsrvJNI.new_VectorCityDescription__SWIG_0(), true);
    }

    public VectorCityDescription(VectorCityDescription vectorCityDescription) {
        this(mpsrvJNI.new_VectorCityDescription__SWIG_1(getCPtr(vectorCityDescription), vectorCityDescription), true);
    }

    public VectorCityDescription(int i10, CityDescription cityDescription) {
        this(mpsrvJNI.new_VectorCityDescription__SWIG_2(i10, CityDescription.getCPtr(cityDescription), cityDescription), true);
    }
}

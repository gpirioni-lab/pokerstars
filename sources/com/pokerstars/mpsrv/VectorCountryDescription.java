package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorCountryDescription extends AbstractList<CountryDescription> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorCountryDescription(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(CountryDescription countryDescription) {
        mpsrvJNI.VectorCountryDescription_doAdd__SWIG_0(this.swigCPtr, this, CountryDescription.getCPtr(countryDescription), countryDescription);
    }

    private CountryDescription doGet(int i10) {
        return new CountryDescription(mpsrvJNI.VectorCountryDescription_doGet(this.swigCPtr, this, i10), false);
    }

    private CountryDescription doRemove(int i10) {
        return new CountryDescription(mpsrvJNI.VectorCountryDescription_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorCountryDescription_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private CountryDescription doSet(int i10, CountryDescription countryDescription) {
        return new CountryDescription(mpsrvJNI.VectorCountryDescription_doSet(this.swigCPtr, this, i10, CountryDescription.getCPtr(countryDescription), countryDescription), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorCountryDescription_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorCountryDescription vectorCountryDescription) {
        if (vectorCountryDescription == null) {
            return 0;
        }
        return vectorCountryDescription.swigCPtr;
    }

    protected static long swigRelease(VectorCountryDescription vectorCountryDescription) {
        if (vectorCountryDescription == null) {
            return 0;
        }
        if (vectorCountryDescription.swigCMemOwn) {
            long j10 = vectorCountryDescription.swigCPtr;
            vectorCountryDescription.swigCMemOwn = false;
            vectorCountryDescription.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorCountryDescription_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorCountryDescription_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorCountryDescription(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorCountryDescription_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorCountryDescription_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, CountryDescription countryDescription) {
        mpsrvJNI.VectorCountryDescription_doAdd__SWIG_1(this.swigCPtr, this, i10, CountryDescription.getCPtr(countryDescription), countryDescription);
    }

    public CountryDescription get(int i10) {
        return doGet(i10);
    }

    public CountryDescription remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public CountryDescription set(int i10, CountryDescription countryDescription) {
        return doSet(i10, countryDescription);
    }

    public boolean add(CountryDescription countryDescription) {
        this.modCount++;
        doAdd(countryDescription);
        return true;
    }

    public VectorCountryDescription(CountryDescription[] countryDescriptionArr) {
        this();
        reserve((long) countryDescriptionArr.length);
        for (CountryDescription add : countryDescriptionArr) {
            add(add);
        }
    }

    public void add(int i10, CountryDescription countryDescription) {
        this.modCount++;
        doAdd(i10, countryDescription);
    }

    public VectorCountryDescription(Iterable<CountryDescription> iterable) {
        this();
        for (CountryDescription add : iterable) {
            add(add);
        }
    }

    public VectorCountryDescription() {
        this(mpsrvJNI.new_VectorCountryDescription__SWIG_0(), true);
    }

    public VectorCountryDescription(VectorCountryDescription vectorCountryDescription) {
        this(mpsrvJNI.new_VectorCountryDescription__SWIG_1(getCPtr(vectorCountryDescription), vectorCountryDescription), true);
    }

    public VectorCountryDescription(int i10, CountryDescription countryDescription) {
        this(mpsrvJNI.new_VectorCountryDescription__SWIG_2(i10, CountryDescription.getCPtr(countryDescription), countryDescription), true);
    }
}

package com.pokerstars.mppoker;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorWizardTableNumTypes extends AbstractList<NGTableNumTypes> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorWizardTableNumTypes(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(NGTableNumTypes nGTableNumTypes) {
        mppokerJNI.VectorWizardTableNumTypes_doAdd__SWIG_0(this.swigCPtr, this, nGTableNumTypes.swigValue());
    }

    private NGTableNumTypes doGet(int i10) {
        return NGTableNumTypes.swigToEnum(mppokerJNI.VectorWizardTableNumTypes_doGet(this.swigCPtr, this, i10));
    }

    private NGTableNumTypes doRemove(int i10) {
        return NGTableNumTypes.swigToEnum(mppokerJNI.VectorWizardTableNumTypes_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorWizardTableNumTypes_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private NGTableNumTypes doSet(int i10, NGTableNumTypes nGTableNumTypes) {
        return NGTableNumTypes.swigToEnum(mppokerJNI.VectorWizardTableNumTypes_doSet(this.swigCPtr, this, i10, nGTableNumTypes.swigValue()));
    }

    private int doSize() {
        return mppokerJNI.VectorWizardTableNumTypes_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorWizardTableNumTypes vectorWizardTableNumTypes) {
        if (vectorWizardTableNumTypes == null) {
            return 0;
        }
        return vectorWizardTableNumTypes.swigCPtr;
    }

    protected static long swigRelease(VectorWizardTableNumTypes vectorWizardTableNumTypes) {
        if (vectorWizardTableNumTypes == null) {
            return 0;
        }
        if (vectorWizardTableNumTypes.swigCMemOwn) {
            long j10 = vectorWizardTableNumTypes.swigCPtr;
            vectorWizardTableNumTypes.swigCMemOwn = false;
            vectorWizardTableNumTypes.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorWizardTableNumTypes_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorWizardTableNumTypes_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorWizardTableNumTypes(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorWizardTableNumTypes_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorWizardTableNumTypes_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, NGTableNumTypes nGTableNumTypes) {
        mppokerJNI.VectorWizardTableNumTypes_doAdd__SWIG_1(this.swigCPtr, this, i10, nGTableNumTypes.swigValue());
    }

    public NGTableNumTypes get(int i10) {
        return doGet(i10);
    }

    public NGTableNumTypes remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public NGTableNumTypes set(int i10, NGTableNumTypes nGTableNumTypes) {
        return doSet(i10, nGTableNumTypes);
    }

    public boolean add(NGTableNumTypes nGTableNumTypes) {
        this.modCount++;
        doAdd(nGTableNumTypes);
        return true;
    }

    public VectorWizardTableNumTypes(NGTableNumTypes[] nGTableNumTypesArr) {
        this();
        reserve((long) nGTableNumTypesArr.length);
        for (NGTableNumTypes add : nGTableNumTypesArr) {
            add(add);
        }
    }

    public void add(int i10, NGTableNumTypes nGTableNumTypes) {
        this.modCount++;
        doAdd(i10, nGTableNumTypes);
    }

    public VectorWizardTableNumTypes(Iterable<NGTableNumTypes> iterable) {
        this();
        for (NGTableNumTypes add : iterable) {
            add(add);
        }
    }

    public VectorWizardTableNumTypes() {
        this(mppokerJNI.new_VectorWizardTableNumTypes__SWIG_0(), true);
    }

    public VectorWizardTableNumTypes(VectorWizardTableNumTypes vectorWizardTableNumTypes) {
        this(mppokerJNI.new_VectorWizardTableNumTypes__SWIG_1(getCPtr(vectorWizardTableNumTypes), vectorWizardTableNumTypes), true);
    }

    public VectorWizardTableNumTypes(int i10, NGTableNumTypes nGTableNumTypes) {
        this(mppokerJNI.new_VectorWizardTableNumTypes__SWIG_2(i10, nGTableNumTypes.swigValue()), true);
    }
}

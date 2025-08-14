package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorRevalidationMethod extends AbstractList<PYRRevalidationMethod> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorRevalidationMethod(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(PYRRevalidationMethod pYRRevalidationMethod) {
        mpsrvJNI.VectorRevalidationMethod_doAdd__SWIG_0(this.swigCPtr, this, pYRRevalidationMethod.swigValue());
    }

    private PYRRevalidationMethod doGet(int i10) {
        return PYRRevalidationMethod.swigToEnum(mpsrvJNI.VectorRevalidationMethod_doGet(this.swigCPtr, this, i10));
    }

    private PYRRevalidationMethod doRemove(int i10) {
        return PYRRevalidationMethod.swigToEnum(mpsrvJNI.VectorRevalidationMethod_doRemove(this.swigCPtr, this, i10));
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorRevalidationMethod_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private PYRRevalidationMethod doSet(int i10, PYRRevalidationMethod pYRRevalidationMethod) {
        return PYRRevalidationMethod.swigToEnum(mpsrvJNI.VectorRevalidationMethod_doSet(this.swigCPtr, this, i10, pYRRevalidationMethod.swigValue()));
    }

    private int doSize() {
        return mpsrvJNI.VectorRevalidationMethod_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorRevalidationMethod vectorRevalidationMethod) {
        if (vectorRevalidationMethod == null) {
            return 0;
        }
        return vectorRevalidationMethod.swigCPtr;
    }

    protected static long swigRelease(VectorRevalidationMethod vectorRevalidationMethod) {
        if (vectorRevalidationMethod == null) {
            return 0;
        }
        if (vectorRevalidationMethod.swigCMemOwn) {
            long j10 = vectorRevalidationMethod.swigCPtr;
            vectorRevalidationMethod.swigCMemOwn = false;
            vectorRevalidationMethod.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorRevalidationMethod_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorRevalidationMethod_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorRevalidationMethod(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorRevalidationMethod_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorRevalidationMethod_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, PYRRevalidationMethod pYRRevalidationMethod) {
        mpsrvJNI.VectorRevalidationMethod_doAdd__SWIG_1(this.swigCPtr, this, i10, pYRRevalidationMethod.swigValue());
    }

    public PYRRevalidationMethod get(int i10) {
        return doGet(i10);
    }

    public PYRRevalidationMethod remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public PYRRevalidationMethod set(int i10, PYRRevalidationMethod pYRRevalidationMethod) {
        return doSet(i10, pYRRevalidationMethod);
    }

    public boolean add(PYRRevalidationMethod pYRRevalidationMethod) {
        this.modCount++;
        doAdd(pYRRevalidationMethod);
        return true;
    }

    public VectorRevalidationMethod(PYRRevalidationMethod[] pYRRevalidationMethodArr) {
        this();
        reserve((long) pYRRevalidationMethodArr.length);
        for (PYRRevalidationMethod add : pYRRevalidationMethodArr) {
            add(add);
        }
    }

    public void add(int i10, PYRRevalidationMethod pYRRevalidationMethod) {
        this.modCount++;
        doAdd(i10, pYRRevalidationMethod);
    }

    public VectorRevalidationMethod(Iterable<PYRRevalidationMethod> iterable) {
        this();
        for (PYRRevalidationMethod add : iterable) {
            add(add);
        }
    }

    public VectorRevalidationMethod() {
        this(mpsrvJNI.new_VectorRevalidationMethod__SWIG_0(), true);
    }

    public VectorRevalidationMethod(VectorRevalidationMethod vectorRevalidationMethod) {
        this(mpsrvJNI.new_VectorRevalidationMethod__SWIG_1(getCPtr(vectorRevalidationMethod), vectorRevalidationMethod), true);
    }

    public VectorRevalidationMethod(int i10, PYRRevalidationMethod pYRRevalidationMethod) {
        this(mpsrvJNI.new_VectorRevalidationMethod__SWIG_2(i10, pYRRevalidationMethod.swigValue()), true);
    }
}

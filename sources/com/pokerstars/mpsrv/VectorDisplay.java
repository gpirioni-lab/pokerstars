package com.pokerstars.mpsrv;

import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorDisplay extends AbstractList<Display> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorDisplay(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(Display display) {
        mpsrvJNI.VectorDisplay_doAdd__SWIG_0(this.swigCPtr, this, Display.getCPtr(display), display);
    }

    private Display doGet(int i10) {
        return new Display(mpsrvJNI.VectorDisplay_doGet(this.swigCPtr, this, i10), false);
    }

    private Display doRemove(int i10) {
        return new Display(mpsrvJNI.VectorDisplay_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mpsrvJNI.VectorDisplay_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private Display doSet(int i10, Display display) {
        return new Display(mpsrvJNI.VectorDisplay_doSet(this.swigCPtr, this, i10, Display.getCPtr(display), display), true);
    }

    private int doSize() {
        return mpsrvJNI.VectorDisplay_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorDisplay vectorDisplay) {
        if (vectorDisplay == null) {
            return 0;
        }
        return vectorDisplay.swigCPtr;
    }

    protected static long swigRelease(VectorDisplay vectorDisplay) {
        if (vectorDisplay == null) {
            return 0;
        }
        if (vectorDisplay.swigCMemOwn) {
            long j10 = vectorDisplay.swigCPtr;
            vectorDisplay.swigCMemOwn = false;
            vectorDisplay.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mpsrvJNI.VectorDisplay_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mpsrvJNI.VectorDisplay_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_VectorDisplay(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.VectorDisplay_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mpsrvJNI.VectorDisplay_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, Display display) {
        mpsrvJNI.VectorDisplay_doAdd__SWIG_1(this.swigCPtr, this, i10, Display.getCPtr(display), display);
    }

    public Display get(int i10) {
        return doGet(i10);
    }

    public Display remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public Display set(int i10, Display display) {
        return doSet(i10, display);
    }

    public boolean add(Display display) {
        this.modCount++;
        doAdd(display);
        return true;
    }

    public VectorDisplay(Display[] displayArr) {
        this();
        reserve((long) displayArr.length);
        for (Display add : displayArr) {
            add(add);
        }
    }

    public void add(int i10, Display display) {
        this.modCount++;
        doAdd(i10, display);
    }

    public VectorDisplay(Iterable<Display> iterable) {
        this();
        for (Display add : iterable) {
            add(add);
        }
    }

    public VectorDisplay() {
        this(mpsrvJNI.new_VectorDisplay__SWIG_0(), true);
    }

    public VectorDisplay(VectorDisplay vectorDisplay) {
        this(mpsrvJNI.new_VectorDisplay__SWIG_1(getCPtr(vectorDisplay), vectorDisplay), true);
    }

    public VectorDisplay(int i10, Display display) {
        this(mpsrvJNI.new_VectorDisplay__SWIG_2(i10, Display.getCPtr(display), display), true);
    }
}

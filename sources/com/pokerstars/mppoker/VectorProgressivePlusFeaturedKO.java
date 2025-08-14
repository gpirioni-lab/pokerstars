package com.pokerstars.mppoker;

import com.pokerstars.mppoker.ProgressivePlusProvider;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorProgressivePlusFeaturedKO extends AbstractList<ProgressivePlusProvider.FeaturedKO> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorProgressivePlusFeaturedKO(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(ProgressivePlusProvider.FeaturedKO featuredKO) {
        mppokerJNI.VectorProgressivePlusFeaturedKO_doAdd__SWIG_0(this.swigCPtr, this, ProgressivePlusProvider.FeaturedKO.getCPtr(featuredKO), featuredKO);
    }

    private ProgressivePlusProvider.FeaturedKO doGet(int i10) {
        return new ProgressivePlusProvider.FeaturedKO(mppokerJNI.VectorProgressivePlusFeaturedKO_doGet(this.swigCPtr, this, i10), false);
    }

    private ProgressivePlusProvider.FeaturedKO doRemove(int i10) {
        return new ProgressivePlusProvider.FeaturedKO(mppokerJNI.VectorProgressivePlusFeaturedKO_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorProgressivePlusFeaturedKO_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private ProgressivePlusProvider.FeaturedKO doSet(int i10, ProgressivePlusProvider.FeaturedKO featuredKO) {
        return new ProgressivePlusProvider.FeaturedKO(mppokerJNI.VectorProgressivePlusFeaturedKO_doSet(this.swigCPtr, this, i10, ProgressivePlusProvider.FeaturedKO.getCPtr(featuredKO), featuredKO), true);
    }

    private int doSize() {
        return mppokerJNI.VectorProgressivePlusFeaturedKO_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO) {
        if (vectorProgressivePlusFeaturedKO == null) {
            return 0;
        }
        return vectorProgressivePlusFeaturedKO.swigCPtr;
    }

    protected static long swigRelease(VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO) {
        if (vectorProgressivePlusFeaturedKO == null) {
            return 0;
        }
        if (vectorProgressivePlusFeaturedKO.swigCMemOwn) {
            long j10 = vectorProgressivePlusFeaturedKO.swigCPtr;
            vectorProgressivePlusFeaturedKO.swigCMemOwn = false;
            vectorProgressivePlusFeaturedKO.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorProgressivePlusFeaturedKO_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorProgressivePlusFeaturedKO_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorProgressivePlusFeaturedKO(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorProgressivePlusFeaturedKO_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorProgressivePlusFeaturedKO_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, ProgressivePlusProvider.FeaturedKO featuredKO) {
        mppokerJNI.VectorProgressivePlusFeaturedKO_doAdd__SWIG_1(this.swigCPtr, this, i10, ProgressivePlusProvider.FeaturedKO.getCPtr(featuredKO), featuredKO);
    }

    public ProgressivePlusProvider.FeaturedKO get(int i10) {
        return doGet(i10);
    }

    public ProgressivePlusProvider.FeaturedKO remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public ProgressivePlusProvider.FeaturedKO set(int i10, ProgressivePlusProvider.FeaturedKO featuredKO) {
        return doSet(i10, featuredKO);
    }

    public boolean add(ProgressivePlusProvider.FeaturedKO featuredKO) {
        this.modCount++;
        doAdd(featuredKO);
        return true;
    }

    public VectorProgressivePlusFeaturedKO(ProgressivePlusProvider.FeaturedKO[] featuredKOArr) {
        this();
        reserve((long) featuredKOArr.length);
        for (ProgressivePlusProvider.FeaturedKO add : featuredKOArr) {
            add(add);
        }
    }

    public void add(int i10, ProgressivePlusProvider.FeaturedKO featuredKO) {
        this.modCount++;
        doAdd(i10, featuredKO);
    }

    public VectorProgressivePlusFeaturedKO(Iterable<ProgressivePlusProvider.FeaturedKO> iterable) {
        this();
        for (ProgressivePlusProvider.FeaturedKO add : iterable) {
            add(add);
        }
    }

    public VectorProgressivePlusFeaturedKO() {
        this(mppokerJNI.new_VectorProgressivePlusFeaturedKO__SWIG_0(), true);
    }

    public VectorProgressivePlusFeaturedKO(VectorProgressivePlusFeaturedKO vectorProgressivePlusFeaturedKO) {
        this(mppokerJNI.new_VectorProgressivePlusFeaturedKO__SWIG_1(getCPtr(vectorProgressivePlusFeaturedKO), vectorProgressivePlusFeaturedKO), true);
    }

    public VectorProgressivePlusFeaturedKO(int i10, ProgressivePlusProvider.FeaturedKO featuredKO) {
        this(mppokerJNI.new_VectorProgressivePlusFeaturedKO__SWIG_2(i10, ProgressivePlusProvider.FeaturedKO.getCPtr(featuredKO), featuredKO), true);
    }
}

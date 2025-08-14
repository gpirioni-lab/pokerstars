package com.pokerstars.mppoker;

import com.pokerstars.mppoker.ProgressivePlusProvider;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorProgressivePlusFeaturedFinisher extends AbstractList<ProgressivePlusProvider.FeaturedFinisher> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorProgressivePlusFeaturedFinisher(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(ProgressivePlusProvider.FeaturedFinisher featuredFinisher) {
        mppokerJNI.VectorProgressivePlusFeaturedFinisher_doAdd__SWIG_0(this.swigCPtr, this, ProgressivePlusProvider.FeaturedFinisher.getCPtr(featuredFinisher), featuredFinisher);
    }

    private ProgressivePlusProvider.FeaturedFinisher doGet(int i10) {
        return new ProgressivePlusProvider.FeaturedFinisher(mppokerJNI.VectorProgressivePlusFeaturedFinisher_doGet(this.swigCPtr, this, i10), false);
    }

    private ProgressivePlusProvider.FeaturedFinisher doRemove(int i10) {
        return new ProgressivePlusProvider.FeaturedFinisher(mppokerJNI.VectorProgressivePlusFeaturedFinisher_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorProgressivePlusFeaturedFinisher_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private ProgressivePlusProvider.FeaturedFinisher doSet(int i10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher) {
        return new ProgressivePlusProvider.FeaturedFinisher(mppokerJNI.VectorProgressivePlusFeaturedFinisher_doSet(this.swigCPtr, this, i10, ProgressivePlusProvider.FeaturedFinisher.getCPtr(featuredFinisher), featuredFinisher), true);
    }

    private int doSize() {
        return mppokerJNI.VectorProgressivePlusFeaturedFinisher_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher) {
        if (vectorProgressivePlusFeaturedFinisher == null) {
            return 0;
        }
        return vectorProgressivePlusFeaturedFinisher.swigCPtr;
    }

    protected static long swigRelease(VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher) {
        if (vectorProgressivePlusFeaturedFinisher == null) {
            return 0;
        }
        if (vectorProgressivePlusFeaturedFinisher.swigCMemOwn) {
            long j10 = vectorProgressivePlusFeaturedFinisher.swigCPtr;
            vectorProgressivePlusFeaturedFinisher.swigCMemOwn = false;
            vectorProgressivePlusFeaturedFinisher.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorProgressivePlusFeaturedFinisher_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorProgressivePlusFeaturedFinisher_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorProgressivePlusFeaturedFinisher(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorProgressivePlusFeaturedFinisher_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorProgressivePlusFeaturedFinisher_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher) {
        mppokerJNI.VectorProgressivePlusFeaturedFinisher_doAdd__SWIG_1(this.swigCPtr, this, i10, ProgressivePlusProvider.FeaturedFinisher.getCPtr(featuredFinisher), featuredFinisher);
    }

    public ProgressivePlusProvider.FeaturedFinisher get(int i10) {
        return doGet(i10);
    }

    public ProgressivePlusProvider.FeaturedFinisher remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public ProgressivePlusProvider.FeaturedFinisher set(int i10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher) {
        return doSet(i10, featuredFinisher);
    }

    public boolean add(ProgressivePlusProvider.FeaturedFinisher featuredFinisher) {
        this.modCount++;
        doAdd(featuredFinisher);
        return true;
    }

    public VectorProgressivePlusFeaturedFinisher(ProgressivePlusProvider.FeaturedFinisher[] featuredFinisherArr) {
        this();
        reserve((long) featuredFinisherArr.length);
        for (ProgressivePlusProvider.FeaturedFinisher add : featuredFinisherArr) {
            add(add);
        }
    }

    public void add(int i10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher) {
        this.modCount++;
        doAdd(i10, featuredFinisher);
    }

    public VectorProgressivePlusFeaturedFinisher(Iterable<ProgressivePlusProvider.FeaturedFinisher> iterable) {
        this();
        for (ProgressivePlusProvider.FeaturedFinisher add : iterable) {
            add(add);
        }
    }

    public VectorProgressivePlusFeaturedFinisher() {
        this(mppokerJNI.new_VectorProgressivePlusFeaturedFinisher__SWIG_0(), true);
    }

    public VectorProgressivePlusFeaturedFinisher(VectorProgressivePlusFeaturedFinisher vectorProgressivePlusFeaturedFinisher) {
        this(mppokerJNI.new_VectorProgressivePlusFeaturedFinisher__SWIG_1(getCPtr(vectorProgressivePlusFeaturedFinisher), vectorProgressivePlusFeaturedFinisher), true);
    }

    public VectorProgressivePlusFeaturedFinisher(int i10, ProgressivePlusProvider.FeaturedFinisher featuredFinisher) {
        this(mppokerJNI.new_VectorProgressivePlusFeaturedFinisher__SWIG_2(i10, ProgressivePlusProvider.FeaturedFinisher.getCPtr(featuredFinisher), featuredFinisher), true);
    }
}

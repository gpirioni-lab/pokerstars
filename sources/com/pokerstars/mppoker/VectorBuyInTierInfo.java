package com.pokerstars.mppoker;

import com.pokerstars.mppoker.ProgressivePlusProvider;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorBuyInTierInfo extends AbstractList<ProgressivePlusProvider.BuyInTierInfo> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorBuyInTierInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(ProgressivePlusProvider.BuyInTierInfo buyInTierInfo) {
        mppokerJNI.VectorBuyInTierInfo_doAdd__SWIG_0(this.swigCPtr, this, ProgressivePlusProvider.BuyInTierInfo.getCPtr(buyInTierInfo), buyInTierInfo);
    }

    private ProgressivePlusProvider.BuyInTierInfo doGet(int i10) {
        return new ProgressivePlusProvider.BuyInTierInfo(mppokerJNI.VectorBuyInTierInfo_doGet(this.swigCPtr, this, i10), false);
    }

    private ProgressivePlusProvider.BuyInTierInfo doRemove(int i10) {
        return new ProgressivePlusProvider.BuyInTierInfo(mppokerJNI.VectorBuyInTierInfo_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorBuyInTierInfo_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private ProgressivePlusProvider.BuyInTierInfo doSet(int i10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo) {
        return new ProgressivePlusProvider.BuyInTierInfo(mppokerJNI.VectorBuyInTierInfo_doSet(this.swigCPtr, this, i10, ProgressivePlusProvider.BuyInTierInfo.getCPtr(buyInTierInfo), buyInTierInfo), true);
    }

    private int doSize() {
        return mppokerJNI.VectorBuyInTierInfo_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorBuyInTierInfo vectorBuyInTierInfo) {
        if (vectorBuyInTierInfo == null) {
            return 0;
        }
        return vectorBuyInTierInfo.swigCPtr;
    }

    protected static long swigRelease(VectorBuyInTierInfo vectorBuyInTierInfo) {
        if (vectorBuyInTierInfo == null) {
            return 0;
        }
        if (vectorBuyInTierInfo.swigCMemOwn) {
            long j10 = vectorBuyInTierInfo.swigCPtr;
            vectorBuyInTierInfo.swigCMemOwn = false;
            vectorBuyInTierInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorBuyInTierInfo_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorBuyInTierInfo_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorBuyInTierInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorBuyInTierInfo_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorBuyInTierInfo_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo) {
        mppokerJNI.VectorBuyInTierInfo_doAdd__SWIG_1(this.swigCPtr, this, i10, ProgressivePlusProvider.BuyInTierInfo.getCPtr(buyInTierInfo), buyInTierInfo);
    }

    public ProgressivePlusProvider.BuyInTierInfo get(int i10) {
        return doGet(i10);
    }

    public ProgressivePlusProvider.BuyInTierInfo remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public ProgressivePlusProvider.BuyInTierInfo set(int i10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo) {
        return doSet(i10, buyInTierInfo);
    }

    public boolean add(ProgressivePlusProvider.BuyInTierInfo buyInTierInfo) {
        this.modCount++;
        doAdd(buyInTierInfo);
        return true;
    }

    public VectorBuyInTierInfo(ProgressivePlusProvider.BuyInTierInfo[] buyInTierInfoArr) {
        this();
        reserve((long) buyInTierInfoArr.length);
        for (ProgressivePlusProvider.BuyInTierInfo add : buyInTierInfoArr) {
            add(add);
        }
    }

    public void add(int i10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo) {
        this.modCount++;
        doAdd(i10, buyInTierInfo);
    }

    public VectorBuyInTierInfo(Iterable<ProgressivePlusProvider.BuyInTierInfo> iterable) {
        this();
        for (ProgressivePlusProvider.BuyInTierInfo add : iterable) {
            add(add);
        }
    }

    public VectorBuyInTierInfo() {
        this(mppokerJNI.new_VectorBuyInTierInfo__SWIG_0(), true);
    }

    public VectorBuyInTierInfo(VectorBuyInTierInfo vectorBuyInTierInfo) {
        this(mppokerJNI.new_VectorBuyInTierInfo__SWIG_1(getCPtr(vectorBuyInTierInfo), vectorBuyInTierInfo), true);
    }

    public VectorBuyInTierInfo(int i10, ProgressivePlusProvider.BuyInTierInfo buyInTierInfo) {
        this(mppokerJNI.new_VectorBuyInTierInfo__SWIG_2(i10, ProgressivePlusProvider.BuyInTierInfo.getCPtr(buyInTierInfo), buyInTierInfo), true);
    }
}

package com.pokerstars.mppoker;

import com.pokerstars.mppoker.HomeGamesProvider;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorHomeGameClubInfo extends AbstractList<HomeGamesProvider.HgClubInfo> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorHomeGameClubInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(HomeGamesProvider.HgClubInfo hgClubInfo) {
        mppokerJNI.VectorHomeGameClubInfo_doAdd__SWIG_0(this.swigCPtr, this, HomeGamesProvider.HgClubInfo.getCPtr(hgClubInfo), hgClubInfo);
    }

    private HomeGamesProvider.HgClubInfo doGet(int i10) {
        return new HomeGamesProvider.HgClubInfo(mppokerJNI.VectorHomeGameClubInfo_doGet(this.swigCPtr, this, i10), false);
    }

    private HomeGamesProvider.HgClubInfo doRemove(int i10) {
        return new HomeGamesProvider.HgClubInfo(mppokerJNI.VectorHomeGameClubInfo_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorHomeGameClubInfo_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private HomeGamesProvider.HgClubInfo doSet(int i10, HomeGamesProvider.HgClubInfo hgClubInfo) {
        return new HomeGamesProvider.HgClubInfo(mppokerJNI.VectorHomeGameClubInfo_doSet(this.swigCPtr, this, i10, HomeGamesProvider.HgClubInfo.getCPtr(hgClubInfo), hgClubInfo), true);
    }

    private int doSize() {
        return mppokerJNI.VectorHomeGameClubInfo_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorHomeGameClubInfo vectorHomeGameClubInfo) {
        if (vectorHomeGameClubInfo == null) {
            return 0;
        }
        return vectorHomeGameClubInfo.swigCPtr;
    }

    protected static long swigRelease(VectorHomeGameClubInfo vectorHomeGameClubInfo) {
        if (vectorHomeGameClubInfo == null) {
            return 0;
        }
        if (vectorHomeGameClubInfo.swigCMemOwn) {
            long j10 = vectorHomeGameClubInfo.swigCPtr;
            vectorHomeGameClubInfo.swigCMemOwn = false;
            vectorHomeGameClubInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorHomeGameClubInfo_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorHomeGameClubInfo_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorHomeGameClubInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorHomeGameClubInfo_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorHomeGameClubInfo_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, HomeGamesProvider.HgClubInfo hgClubInfo) {
        mppokerJNI.VectorHomeGameClubInfo_doAdd__SWIG_1(this.swigCPtr, this, i10, HomeGamesProvider.HgClubInfo.getCPtr(hgClubInfo), hgClubInfo);
    }

    public HomeGamesProvider.HgClubInfo get(int i10) {
        return doGet(i10);
    }

    public HomeGamesProvider.HgClubInfo remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public HomeGamesProvider.HgClubInfo set(int i10, HomeGamesProvider.HgClubInfo hgClubInfo) {
        return doSet(i10, hgClubInfo);
    }

    public boolean add(HomeGamesProvider.HgClubInfo hgClubInfo) {
        this.modCount++;
        doAdd(hgClubInfo);
        return true;
    }

    public VectorHomeGameClubInfo(HomeGamesProvider.HgClubInfo[] hgClubInfoArr) {
        this();
        reserve((long) hgClubInfoArr.length);
        for (HomeGamesProvider.HgClubInfo add : hgClubInfoArr) {
            add(add);
        }
    }

    public void add(int i10, HomeGamesProvider.HgClubInfo hgClubInfo) {
        this.modCount++;
        doAdd(i10, hgClubInfo);
    }

    public VectorHomeGameClubInfo(Iterable<HomeGamesProvider.HgClubInfo> iterable) {
        this();
        for (HomeGamesProvider.HgClubInfo add : iterable) {
            add(add);
        }
    }

    public VectorHomeGameClubInfo() {
        this(mppokerJNI.new_VectorHomeGameClubInfo__SWIG_0(), true);
    }

    public VectorHomeGameClubInfo(VectorHomeGameClubInfo vectorHomeGameClubInfo) {
        this(mppokerJNI.new_VectorHomeGameClubInfo__SWIG_1(getCPtr(vectorHomeGameClubInfo), vectorHomeGameClubInfo), true);
    }

    public VectorHomeGameClubInfo(int i10, HomeGamesProvider.HgClubInfo hgClubInfo) {
        this(mppokerJNI.new_VectorHomeGameClubInfo__SWIG_2(i10, HomeGamesProvider.HgClubInfo.getCPtr(hgClubInfo), hgClubInfo), true);
    }
}

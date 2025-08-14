package com.pokerstars.mppoker;

import com.pokerstars.mppoker.TournamentProvider;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTournamentProviderLevel extends AbstractList<TournamentProvider.Level> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTournamentProviderLevel(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(TournamentProvider.Level level) {
        mppokerJNI.VectorTournamentProviderLevel_doAdd__SWIG_0(this.swigCPtr, this, TournamentProvider.Level.getCPtr(level), level);
    }

    private TournamentProvider.Level doGet(int i10) {
        return new TournamentProvider.Level(mppokerJNI.VectorTournamentProviderLevel_doGet(this.swigCPtr, this, i10), false);
    }

    private TournamentProvider.Level doRemove(int i10) {
        return new TournamentProvider.Level(mppokerJNI.VectorTournamentProviderLevel_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTournamentProviderLevel_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private TournamentProvider.Level doSet(int i10, TournamentProvider.Level level) {
        return new TournamentProvider.Level(mppokerJNI.VectorTournamentProviderLevel_doSet(this.swigCPtr, this, i10, TournamentProvider.Level.getCPtr(level), level), true);
    }

    private int doSize() {
        return mppokerJNI.VectorTournamentProviderLevel_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTournamentProviderLevel vectorTournamentProviderLevel) {
        if (vectorTournamentProviderLevel == null) {
            return 0;
        }
        return vectorTournamentProviderLevel.swigCPtr;
    }

    protected static long swigRelease(VectorTournamentProviderLevel vectorTournamentProviderLevel) {
        if (vectorTournamentProviderLevel == null) {
            return 0;
        }
        if (vectorTournamentProviderLevel.swigCMemOwn) {
            long j10 = vectorTournamentProviderLevel.swigCPtr;
            vectorTournamentProviderLevel.swigCMemOwn = false;
            vectorTournamentProviderLevel.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTournamentProviderLevel_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTournamentProviderLevel_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTournamentProviderLevel(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTournamentProviderLevel_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTournamentProviderLevel_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, TournamentProvider.Level level) {
        mppokerJNI.VectorTournamentProviderLevel_doAdd__SWIG_1(this.swigCPtr, this, i10, TournamentProvider.Level.getCPtr(level), level);
    }

    public TournamentProvider.Level get(int i10) {
        return doGet(i10);
    }

    public TournamentProvider.Level remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public TournamentProvider.Level set(int i10, TournamentProvider.Level level) {
        return doSet(i10, level);
    }

    public boolean add(TournamentProvider.Level level) {
        this.modCount++;
        doAdd(level);
        return true;
    }

    public VectorTournamentProviderLevel(TournamentProvider.Level[] levelArr) {
        this();
        reserve((long) levelArr.length);
        for (TournamentProvider.Level add : levelArr) {
            add(add);
        }
    }

    public void add(int i10, TournamentProvider.Level level) {
        this.modCount++;
        doAdd(i10, level);
    }

    public VectorTournamentProviderLevel(Iterable<TournamentProvider.Level> iterable) {
        this();
        for (TournamentProvider.Level add : iterable) {
            add(add);
        }
    }

    public VectorTournamentProviderLevel() {
        this(mppokerJNI.new_VectorTournamentProviderLevel__SWIG_0(), true);
    }

    public VectorTournamentProviderLevel(VectorTournamentProviderLevel vectorTournamentProviderLevel) {
        this(mppokerJNI.new_VectorTournamentProviderLevel__SWIG_1(getCPtr(vectorTournamentProviderLevel), vectorTournamentProviderLevel), true);
    }

    public VectorTournamentProviderLevel(int i10, TournamentProvider.Level level) {
        this(mppokerJNI.new_VectorTournamentProviderLevel__SWIG_2(i10, TournamentProvider.Level.getCPtr(level), level), true);
    }
}

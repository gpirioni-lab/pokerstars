package com.pokerstars.mppoker;

import com.pokerstars.mppoker.TournamentProvider;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTournamentEntry extends AbstractList<TournamentProvider.Entry> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTournamentEntry(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(TournamentProvider.Entry entry) {
        mppokerJNI.VectorTournamentEntry_doAdd__SWIG_0(this.swigCPtr, this, TournamentProvider.Entry.getCPtr(entry), entry);
    }

    private TournamentProvider.Entry doGet(int i10) {
        return new TournamentProvider.Entry(mppokerJNI.VectorTournamentEntry_doGet(this.swigCPtr, this, i10), false);
    }

    private TournamentProvider.Entry doRemove(int i10) {
        return new TournamentProvider.Entry(mppokerJNI.VectorTournamentEntry_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTournamentEntry_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private TournamentProvider.Entry doSet(int i10, TournamentProvider.Entry entry) {
        return new TournamentProvider.Entry(mppokerJNI.VectorTournamentEntry_doSet(this.swigCPtr, this, i10, TournamentProvider.Entry.getCPtr(entry), entry), true);
    }

    private int doSize() {
        return mppokerJNI.VectorTournamentEntry_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTournamentEntry vectorTournamentEntry) {
        if (vectorTournamentEntry == null) {
            return 0;
        }
        return vectorTournamentEntry.swigCPtr;
    }

    protected static long swigRelease(VectorTournamentEntry vectorTournamentEntry) {
        if (vectorTournamentEntry == null) {
            return 0;
        }
        if (vectorTournamentEntry.swigCMemOwn) {
            long j10 = vectorTournamentEntry.swigCPtr;
            vectorTournamentEntry.swigCMemOwn = false;
            vectorTournamentEntry.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTournamentEntry_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTournamentEntry_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTournamentEntry(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTournamentEntry_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTournamentEntry_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, TournamentProvider.Entry entry) {
        mppokerJNI.VectorTournamentEntry_doAdd__SWIG_1(this.swigCPtr, this, i10, TournamentProvider.Entry.getCPtr(entry), entry);
    }

    public TournamentProvider.Entry get(int i10) {
        return doGet(i10);
    }

    public TournamentProvider.Entry remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public TournamentProvider.Entry set(int i10, TournamentProvider.Entry entry) {
        return doSet(i10, entry);
    }

    public boolean add(TournamentProvider.Entry entry) {
        this.modCount++;
        doAdd(entry);
        return true;
    }

    public VectorTournamentEntry(TournamentProvider.Entry[] entryArr) {
        this();
        reserve((long) entryArr.length);
        for (TournamentProvider.Entry add : entryArr) {
            add(add);
        }
    }

    public void add(int i10, TournamentProvider.Entry entry) {
        this.modCount++;
        doAdd(i10, entry);
    }

    public VectorTournamentEntry(Iterable<TournamentProvider.Entry> iterable) {
        this();
        for (TournamentProvider.Entry add : iterable) {
            add(add);
        }
    }

    public VectorTournamentEntry() {
        this(mppokerJNI.new_VectorTournamentEntry__SWIG_0(), true);
    }

    public VectorTournamentEntry(VectorTournamentEntry vectorTournamentEntry) {
        this(mppokerJNI.new_VectorTournamentEntry__SWIG_1(getCPtr(vectorTournamentEntry), vectorTournamentEntry), true);
    }

    public VectorTournamentEntry(int i10, TournamentProvider.Entry entry) {
        this(mppokerJNI.new_VectorTournamentEntry__SWIG_2(i10, TournamentProvider.Entry.getCPtr(entry), entry), true);
    }
}

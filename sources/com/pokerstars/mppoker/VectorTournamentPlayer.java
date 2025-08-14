package com.pokerstars.mppoker;

import com.pokerstars.mppoker.TournamentProvider;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTournamentPlayer extends AbstractList<TournamentProvider.Player> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTournamentPlayer(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(TournamentProvider.Player player) {
        mppokerJNI.VectorTournamentPlayer_doAdd__SWIG_0(this.swigCPtr, this, TournamentProvider.Player.getCPtr(player), player);
    }

    private TournamentProvider.Player doGet(int i10) {
        return new TournamentProvider.Player(mppokerJNI.VectorTournamentPlayer_doGet(this.swigCPtr, this, i10), false);
    }

    private TournamentProvider.Player doRemove(int i10) {
        return new TournamentProvider.Player(mppokerJNI.VectorTournamentPlayer_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTournamentPlayer_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private TournamentProvider.Player doSet(int i10, TournamentProvider.Player player) {
        return new TournamentProvider.Player(mppokerJNI.VectorTournamentPlayer_doSet(this.swigCPtr, this, i10, TournamentProvider.Player.getCPtr(player), player), true);
    }

    private int doSize() {
        return mppokerJNI.VectorTournamentPlayer_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTournamentPlayer vectorTournamentPlayer) {
        if (vectorTournamentPlayer == null) {
            return 0;
        }
        return vectorTournamentPlayer.swigCPtr;
    }

    protected static long swigRelease(VectorTournamentPlayer vectorTournamentPlayer) {
        if (vectorTournamentPlayer == null) {
            return 0;
        }
        if (vectorTournamentPlayer.swigCMemOwn) {
            long j10 = vectorTournamentPlayer.swigCPtr;
            vectorTournamentPlayer.swigCMemOwn = false;
            vectorTournamentPlayer.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTournamentPlayer_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTournamentPlayer_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTournamentPlayer(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTournamentPlayer_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTournamentPlayer_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, TournamentProvider.Player player) {
        mppokerJNI.VectorTournamentPlayer_doAdd__SWIG_1(this.swigCPtr, this, i10, TournamentProvider.Player.getCPtr(player), player);
    }

    public TournamentProvider.Player get(int i10) {
        return doGet(i10);
    }

    public TournamentProvider.Player remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public TournamentProvider.Player set(int i10, TournamentProvider.Player player) {
        return doSet(i10, player);
    }

    public boolean add(TournamentProvider.Player player) {
        this.modCount++;
        doAdd(player);
        return true;
    }

    public VectorTournamentPlayer(TournamentProvider.Player[] playerArr) {
        this();
        reserve((long) playerArr.length);
        for (TournamentProvider.Player add : playerArr) {
            add(add);
        }
    }

    public void add(int i10, TournamentProvider.Player player) {
        this.modCount++;
        doAdd(i10, player);
    }

    public VectorTournamentPlayer(Iterable<TournamentProvider.Player> iterable) {
        this();
        for (TournamentProvider.Player add : iterable) {
            add(add);
        }
    }

    public VectorTournamentPlayer() {
        this(mppokerJNI.new_VectorTournamentPlayer__SWIG_0(), true);
    }

    public VectorTournamentPlayer(VectorTournamentPlayer vectorTournamentPlayer) {
        this(mppokerJNI.new_VectorTournamentPlayer__SWIG_1(getCPtr(vectorTournamentPlayer), vectorTournamentPlayer), true);
    }

    public VectorTournamentPlayer(int i10, TournamentProvider.Player player) {
        this(mppokerJNI.new_VectorTournamentPlayer__SWIG_2(i10, TournamentProvider.Player.getCPtr(player), player), true);
    }
}

package com.pokerstars.mppoker;

import com.pokerstars.mppoker.Lobby;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTournamentTicketInfo extends AbstractList<Lobby.TournamentTicketInfo> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTournamentTicketInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(Lobby.TournamentTicketInfo tournamentTicketInfo) {
        mppokerJNI.VectorTournamentTicketInfo_doAdd__SWIG_0(this.swigCPtr, this, Lobby.TournamentTicketInfo.getCPtr(tournamentTicketInfo), tournamentTicketInfo);
    }

    private Lobby.TournamentTicketInfo doGet(int i10) {
        return new Lobby.TournamentTicketInfo(mppokerJNI.VectorTournamentTicketInfo_doGet(this.swigCPtr, this, i10), false);
    }

    private Lobby.TournamentTicketInfo doRemove(int i10) {
        return new Lobby.TournamentTicketInfo(mppokerJNI.VectorTournamentTicketInfo_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTournamentTicketInfo_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private Lobby.TournamentTicketInfo doSet(int i10, Lobby.TournamentTicketInfo tournamentTicketInfo) {
        return new Lobby.TournamentTicketInfo(mppokerJNI.VectorTournamentTicketInfo_doSet(this.swigCPtr, this, i10, Lobby.TournamentTicketInfo.getCPtr(tournamentTicketInfo), tournamentTicketInfo), true);
    }

    private int doSize() {
        return mppokerJNI.VectorTournamentTicketInfo_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTournamentTicketInfo vectorTournamentTicketInfo) {
        if (vectorTournamentTicketInfo == null) {
            return 0;
        }
        return vectorTournamentTicketInfo.swigCPtr;
    }

    protected static long swigRelease(VectorTournamentTicketInfo vectorTournamentTicketInfo) {
        if (vectorTournamentTicketInfo == null) {
            return 0;
        }
        if (vectorTournamentTicketInfo.swigCMemOwn) {
            long j10 = vectorTournamentTicketInfo.swigCPtr;
            vectorTournamentTicketInfo.swigCMemOwn = false;
            vectorTournamentTicketInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTournamentTicketInfo_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTournamentTicketInfo_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTournamentTicketInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTournamentTicketInfo_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTournamentTicketInfo_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, Lobby.TournamentTicketInfo tournamentTicketInfo) {
        mppokerJNI.VectorTournamentTicketInfo_doAdd__SWIG_1(this.swigCPtr, this, i10, Lobby.TournamentTicketInfo.getCPtr(tournamentTicketInfo), tournamentTicketInfo);
    }

    public Lobby.TournamentTicketInfo get(int i10) {
        return doGet(i10);
    }

    public Lobby.TournamentTicketInfo remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public Lobby.TournamentTicketInfo set(int i10, Lobby.TournamentTicketInfo tournamentTicketInfo) {
        return doSet(i10, tournamentTicketInfo);
    }

    public boolean add(Lobby.TournamentTicketInfo tournamentTicketInfo) {
        this.modCount++;
        doAdd(tournamentTicketInfo);
        return true;
    }

    public VectorTournamentTicketInfo(Lobby.TournamentTicketInfo[] tournamentTicketInfoArr) {
        this();
        reserve((long) tournamentTicketInfoArr.length);
        for (Lobby.TournamentTicketInfo add : tournamentTicketInfoArr) {
            add(add);
        }
    }

    public void add(int i10, Lobby.TournamentTicketInfo tournamentTicketInfo) {
        this.modCount++;
        doAdd(i10, tournamentTicketInfo);
    }

    public VectorTournamentTicketInfo(Iterable<Lobby.TournamentTicketInfo> iterable) {
        this();
        for (Lobby.TournamentTicketInfo add : iterable) {
            add(add);
        }
    }

    public VectorTournamentTicketInfo() {
        this(mppokerJNI.new_VectorTournamentTicketInfo__SWIG_0(), true);
    }

    public VectorTournamentTicketInfo(VectorTournamentTicketInfo vectorTournamentTicketInfo) {
        this(mppokerJNI.new_VectorTournamentTicketInfo__SWIG_1(getCPtr(vectorTournamentTicketInfo), vectorTournamentTicketInfo), true);
    }

    public VectorTournamentTicketInfo(int i10, Lobby.TournamentTicketInfo tournamentTicketInfo) {
        this(mppokerJNI.new_VectorTournamentTicketInfo__SWIG_2(i10, Lobby.TournamentTicketInfo.getCPtr(tournamentTicketInfo), tournamentTicketInfo), true);
    }
}

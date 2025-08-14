package com.pokerstars.mppoker;

import com.pokerstars.mppoker.Lobby;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorLobbyListInfo extends AbstractList<Lobby.LobbyListInfo> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorLobbyListInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(Lobby.LobbyListInfo lobbyListInfo) {
        mppokerJNI.VectorLobbyListInfo_doAdd__SWIG_0(this.swigCPtr, this, Lobby.LobbyListInfo.getCPtr(lobbyListInfo), lobbyListInfo);
    }

    private Lobby.LobbyListInfo doGet(int i10) {
        return new Lobby.LobbyListInfo(mppokerJNI.VectorLobbyListInfo_doGet(this.swigCPtr, this, i10), false);
    }

    private Lobby.LobbyListInfo doRemove(int i10) {
        return new Lobby.LobbyListInfo(mppokerJNI.VectorLobbyListInfo_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorLobbyListInfo_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private Lobby.LobbyListInfo doSet(int i10, Lobby.LobbyListInfo lobbyListInfo) {
        return new Lobby.LobbyListInfo(mppokerJNI.VectorLobbyListInfo_doSet(this.swigCPtr, this, i10, Lobby.LobbyListInfo.getCPtr(lobbyListInfo), lobbyListInfo), true);
    }

    private int doSize() {
        return mppokerJNI.VectorLobbyListInfo_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorLobbyListInfo vectorLobbyListInfo) {
        if (vectorLobbyListInfo == null) {
            return 0;
        }
        return vectorLobbyListInfo.swigCPtr;
    }

    protected static long swigRelease(VectorLobbyListInfo vectorLobbyListInfo) {
        if (vectorLobbyListInfo == null) {
            return 0;
        }
        if (vectorLobbyListInfo.swigCMemOwn) {
            long j10 = vectorLobbyListInfo.swigCPtr;
            vectorLobbyListInfo.swigCMemOwn = false;
            vectorLobbyListInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorLobbyListInfo_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorLobbyListInfo_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorLobbyListInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorLobbyListInfo_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorLobbyListInfo_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, Lobby.LobbyListInfo lobbyListInfo) {
        mppokerJNI.VectorLobbyListInfo_doAdd__SWIG_1(this.swigCPtr, this, i10, Lobby.LobbyListInfo.getCPtr(lobbyListInfo), lobbyListInfo);
    }

    public Lobby.LobbyListInfo get(int i10) {
        return doGet(i10);
    }

    public Lobby.LobbyListInfo remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public Lobby.LobbyListInfo set(int i10, Lobby.LobbyListInfo lobbyListInfo) {
        return doSet(i10, lobbyListInfo);
    }

    public boolean add(Lobby.LobbyListInfo lobbyListInfo) {
        this.modCount++;
        doAdd(lobbyListInfo);
        return true;
    }

    public VectorLobbyListInfo(Lobby.LobbyListInfo[] lobbyListInfoArr) {
        this();
        reserve((long) lobbyListInfoArr.length);
        for (Lobby.LobbyListInfo add : lobbyListInfoArr) {
            add(add);
        }
    }

    public void add(int i10, Lobby.LobbyListInfo lobbyListInfo) {
        this.modCount++;
        doAdd(i10, lobbyListInfo);
    }

    public VectorLobbyListInfo(Iterable<Lobby.LobbyListInfo> iterable) {
        this();
        for (Lobby.LobbyListInfo add : iterable) {
            add(add);
        }
    }

    public VectorLobbyListInfo() {
        this(mppokerJNI.new_VectorLobbyListInfo__SWIG_0(), true);
    }

    public VectorLobbyListInfo(VectorLobbyListInfo vectorLobbyListInfo) {
        this(mppokerJNI.new_VectorLobbyListInfo__SWIG_1(getCPtr(vectorLobbyListInfo), vectorLobbyListInfo), true);
    }

    public VectorLobbyListInfo(int i10, Lobby.LobbyListInfo lobbyListInfo) {
        this(mppokerJNI.new_VectorLobbyListInfo__SWIG_2(i10, Lobby.LobbyListInfo.getCPtr(lobbyListInfo), lobbyListInfo), true);
    }
}

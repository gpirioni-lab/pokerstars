package com.pokerstars.mppoker;

import com.pokerstars.mppoker.GameManager;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorMessageAction extends AbstractList<GameManager.MessageAction> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorMessageAction(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(GameManager.MessageAction messageAction) {
        mppokerJNI.VectorMessageAction_doAdd__SWIG_0(this.swigCPtr, this, GameManager.MessageAction.getCPtr(messageAction), messageAction);
    }

    private GameManager.MessageAction doGet(int i10) {
        return new GameManager.MessageAction(mppokerJNI.VectorMessageAction_doGet(this.swigCPtr, this, i10), false);
    }

    private GameManager.MessageAction doRemove(int i10) {
        return new GameManager.MessageAction(mppokerJNI.VectorMessageAction_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorMessageAction_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private GameManager.MessageAction doSet(int i10, GameManager.MessageAction messageAction) {
        return new GameManager.MessageAction(mppokerJNI.VectorMessageAction_doSet(this.swigCPtr, this, i10, GameManager.MessageAction.getCPtr(messageAction), messageAction), true);
    }

    private int doSize() {
        return mppokerJNI.VectorMessageAction_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorMessageAction vectorMessageAction) {
        if (vectorMessageAction == null) {
            return 0;
        }
        return vectorMessageAction.swigCPtr;
    }

    protected static long swigRelease(VectorMessageAction vectorMessageAction) {
        if (vectorMessageAction == null) {
            return 0;
        }
        if (vectorMessageAction.swigCMemOwn) {
            long j10 = vectorMessageAction.swigCPtr;
            vectorMessageAction.swigCMemOwn = false;
            vectorMessageAction.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorMessageAction_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorMessageAction_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorMessageAction(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorMessageAction_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorMessageAction_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, GameManager.MessageAction messageAction) {
        mppokerJNI.VectorMessageAction_doAdd__SWIG_1(this.swigCPtr, this, i10, GameManager.MessageAction.getCPtr(messageAction), messageAction);
    }

    public GameManager.MessageAction get(int i10) {
        return doGet(i10);
    }

    public GameManager.MessageAction remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public GameManager.MessageAction set(int i10, GameManager.MessageAction messageAction) {
        return doSet(i10, messageAction);
    }

    public boolean add(GameManager.MessageAction messageAction) {
        this.modCount++;
        doAdd(messageAction);
        return true;
    }

    public VectorMessageAction(GameManager.MessageAction[] messageActionArr) {
        this();
        reserve((long) messageActionArr.length);
        for (GameManager.MessageAction add : messageActionArr) {
            add(add);
        }
    }

    public void add(int i10, GameManager.MessageAction messageAction) {
        this.modCount++;
        doAdd(i10, messageAction);
    }

    public VectorMessageAction(Iterable<GameManager.MessageAction> iterable) {
        this();
        for (GameManager.MessageAction add : iterable) {
            add(add);
        }
    }

    public VectorMessageAction() {
        this(mppokerJNI.new_VectorMessageAction__SWIG_0(), true);
    }

    public VectorMessageAction(VectorMessageAction vectorMessageAction) {
        this(mppokerJNI.new_VectorMessageAction__SWIG_1(getCPtr(vectorMessageAction), vectorMessageAction), true);
    }

    public VectorMessageAction(int i10, GameManager.MessageAction messageAction) {
        this(mppokerJNI.new_VectorMessageAction__SWIG_2(i10, GameManager.MessageAction.getCPtr(messageAction), messageAction), true);
    }
}

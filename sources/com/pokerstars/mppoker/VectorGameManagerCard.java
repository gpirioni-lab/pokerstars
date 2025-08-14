package com.pokerstars.mppoker;

import com.pokerstars.mppoker.GameManager;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorGameManagerCard extends AbstractList<GameManager.Card> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorGameManagerCard(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(GameManager.Card card) {
        mppokerJNI.VectorGameManagerCard_doAdd__SWIG_0(this.swigCPtr, this, GameManager.Card.getCPtr(card), card);
    }

    private GameManager.Card doGet(int i10) {
        return new GameManager.Card(mppokerJNI.VectorGameManagerCard_doGet(this.swigCPtr, this, i10), false);
    }

    private GameManager.Card doRemove(int i10) {
        return new GameManager.Card(mppokerJNI.VectorGameManagerCard_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorGameManagerCard_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private GameManager.Card doSet(int i10, GameManager.Card card) {
        return new GameManager.Card(mppokerJNI.VectorGameManagerCard_doSet(this.swigCPtr, this, i10, GameManager.Card.getCPtr(card), card), true);
    }

    private int doSize() {
        return mppokerJNI.VectorGameManagerCard_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorGameManagerCard vectorGameManagerCard) {
        if (vectorGameManagerCard == null) {
            return 0;
        }
        return vectorGameManagerCard.swigCPtr;
    }

    protected static long swigRelease(VectorGameManagerCard vectorGameManagerCard) {
        if (vectorGameManagerCard == null) {
            return 0;
        }
        if (vectorGameManagerCard.swigCMemOwn) {
            long j10 = vectorGameManagerCard.swigCPtr;
            vectorGameManagerCard.swigCMemOwn = false;
            vectorGameManagerCard.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorGameManagerCard_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorGameManagerCard_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorGameManagerCard(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorGameManagerCard_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorGameManagerCard_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, GameManager.Card card) {
        mppokerJNI.VectorGameManagerCard_doAdd__SWIG_1(this.swigCPtr, this, i10, GameManager.Card.getCPtr(card), card);
    }

    public GameManager.Card get(int i10) {
        return doGet(i10);
    }

    public GameManager.Card remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public GameManager.Card set(int i10, GameManager.Card card) {
        return doSet(i10, card);
    }

    public boolean add(GameManager.Card card) {
        this.modCount++;
        doAdd(card);
        return true;
    }

    public VectorGameManagerCard(GameManager.Card[] cardArr) {
        this();
        reserve((long) cardArr.length);
        for (GameManager.Card add : cardArr) {
            add(add);
        }
    }

    public void add(int i10, GameManager.Card card) {
        this.modCount++;
        doAdd(i10, card);
    }

    public VectorGameManagerCard(Iterable<GameManager.Card> iterable) {
        this();
        for (GameManager.Card add : iterable) {
            add(add);
        }
    }

    public VectorGameManagerCard() {
        this(mppokerJNI.new_VectorGameManagerCard__SWIG_0(), true);
    }

    public VectorGameManagerCard(VectorGameManagerCard vectorGameManagerCard) {
        this(mppokerJNI.new_VectorGameManagerCard__SWIG_1(getCPtr(vectorGameManagerCard), vectorGameManagerCard), true);
    }

    public VectorGameManagerCard(int i10, GameManager.Card card) {
        this(mppokerJNI.new_VectorGameManagerCard__SWIG_2(i10, GameManager.Card.getCPtr(card), card), true);
    }
}

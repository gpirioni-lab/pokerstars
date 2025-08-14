package com.pokerstars.mppoker;

import com.pokerstars.mppoker.Lobby;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorWizardItem extends AbstractList<Lobby.WizardItem> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorWizardItem(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(Lobby.WizardItem wizardItem) {
        mppokerJNI.VectorWizardItem_doAdd__SWIG_0(this.swigCPtr, this, Lobby.WizardItem.getCPtr(wizardItem), wizardItem);
    }

    private Lobby.WizardItem doGet(int i10) {
        return new Lobby.WizardItem(mppokerJNI.VectorWizardItem_doGet(this.swigCPtr, this, i10), false);
    }

    private Lobby.WizardItem doRemove(int i10) {
        return new Lobby.WizardItem(mppokerJNI.VectorWizardItem_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorWizardItem_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private Lobby.WizardItem doSet(int i10, Lobby.WizardItem wizardItem) {
        return new Lobby.WizardItem(mppokerJNI.VectorWizardItem_doSet(this.swigCPtr, this, i10, Lobby.WizardItem.getCPtr(wizardItem), wizardItem), true);
    }

    private int doSize() {
        return mppokerJNI.VectorWizardItem_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorWizardItem vectorWizardItem) {
        if (vectorWizardItem == null) {
            return 0;
        }
        return vectorWizardItem.swigCPtr;
    }

    protected static long swigRelease(VectorWizardItem vectorWizardItem) {
        if (vectorWizardItem == null) {
            return 0;
        }
        if (vectorWizardItem.swigCMemOwn) {
            long j10 = vectorWizardItem.swigCPtr;
            vectorWizardItem.swigCMemOwn = false;
            vectorWizardItem.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorWizardItem_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorWizardItem_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorWizardItem(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorWizardItem_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorWizardItem_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, Lobby.WizardItem wizardItem) {
        mppokerJNI.VectorWizardItem_doAdd__SWIG_1(this.swigCPtr, this, i10, Lobby.WizardItem.getCPtr(wizardItem), wizardItem);
    }

    public Lobby.WizardItem get(int i10) {
        return doGet(i10);
    }

    public Lobby.WizardItem remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public Lobby.WizardItem set(int i10, Lobby.WizardItem wizardItem) {
        return doSet(i10, wizardItem);
    }

    public boolean add(Lobby.WizardItem wizardItem) {
        this.modCount++;
        doAdd(wizardItem);
        return true;
    }

    public VectorWizardItem(Lobby.WizardItem[] wizardItemArr) {
        this();
        reserve((long) wizardItemArr.length);
        for (Lobby.WizardItem add : wizardItemArr) {
            add(add);
        }
    }

    public void add(int i10, Lobby.WizardItem wizardItem) {
        this.modCount++;
        doAdd(i10, wizardItem);
    }

    public VectorWizardItem(Iterable<Lobby.WizardItem> iterable) {
        this();
        for (Lobby.WizardItem add : iterable) {
            add(add);
        }
    }

    public VectorWizardItem() {
        this(mppokerJNI.new_VectorWizardItem__SWIG_0(), true);
    }

    public VectorWizardItem(VectorWizardItem vectorWizardItem) {
        this(mppokerJNI.new_VectorWizardItem__SWIG_1(getCPtr(vectorWizardItem), vectorWizardItem), true);
    }

    public VectorWizardItem(int i10, Lobby.WizardItem wizardItem) {
        this(mppokerJNI.new_VectorWizardItem__SWIG_2(i10, Lobby.WizardItem.getCPtr(wizardItem), wizardItem), true);
    }
}

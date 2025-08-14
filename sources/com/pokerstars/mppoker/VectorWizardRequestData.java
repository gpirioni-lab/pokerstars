package com.pokerstars.mppoker;

import com.pokerstars.mppoker.Lobby;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorWizardRequestData extends AbstractList<Lobby.WizardRequestData> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorWizardRequestData(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(Lobby.WizardRequestData wizardRequestData) {
        mppokerJNI.VectorWizardRequestData_doAdd__SWIG_0(this.swigCPtr, this, Lobby.WizardRequestData.getCPtr(wizardRequestData), wizardRequestData);
    }

    private Lobby.WizardRequestData doGet(int i10) {
        return new Lobby.WizardRequestData(mppokerJNI.VectorWizardRequestData_doGet(this.swigCPtr, this, i10), false);
    }

    private Lobby.WizardRequestData doRemove(int i10) {
        return new Lobby.WizardRequestData(mppokerJNI.VectorWizardRequestData_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorWizardRequestData_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private Lobby.WizardRequestData doSet(int i10, Lobby.WizardRequestData wizardRequestData) {
        return new Lobby.WizardRequestData(mppokerJNI.VectorWizardRequestData_doSet(this.swigCPtr, this, i10, Lobby.WizardRequestData.getCPtr(wizardRequestData), wizardRequestData), true);
    }

    private int doSize() {
        return mppokerJNI.VectorWizardRequestData_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorWizardRequestData vectorWizardRequestData) {
        if (vectorWizardRequestData == null) {
            return 0;
        }
        return vectorWizardRequestData.swigCPtr;
    }

    protected static long swigRelease(VectorWizardRequestData vectorWizardRequestData) {
        if (vectorWizardRequestData == null) {
            return 0;
        }
        if (vectorWizardRequestData.swigCMemOwn) {
            long j10 = vectorWizardRequestData.swigCPtr;
            vectorWizardRequestData.swigCMemOwn = false;
            vectorWizardRequestData.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorWizardRequestData_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorWizardRequestData_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorWizardRequestData(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorWizardRequestData_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorWizardRequestData_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, Lobby.WizardRequestData wizardRequestData) {
        mppokerJNI.VectorWizardRequestData_doAdd__SWIG_1(this.swigCPtr, this, i10, Lobby.WizardRequestData.getCPtr(wizardRequestData), wizardRequestData);
    }

    public Lobby.WizardRequestData get(int i10) {
        return doGet(i10);
    }

    public Lobby.WizardRequestData remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public Lobby.WizardRequestData set(int i10, Lobby.WizardRequestData wizardRequestData) {
        return doSet(i10, wizardRequestData);
    }

    public boolean add(Lobby.WizardRequestData wizardRequestData) {
        this.modCount++;
        doAdd(wizardRequestData);
        return true;
    }

    public VectorWizardRequestData(Lobby.WizardRequestData[] wizardRequestDataArr) {
        this();
        reserve((long) wizardRequestDataArr.length);
        for (Lobby.WizardRequestData add : wizardRequestDataArr) {
            add(add);
        }
    }

    public void add(int i10, Lobby.WizardRequestData wizardRequestData) {
        this.modCount++;
        doAdd(i10, wizardRequestData);
    }

    public VectorWizardRequestData(Iterable<Lobby.WizardRequestData> iterable) {
        this();
        for (Lobby.WizardRequestData add : iterable) {
            add(add);
        }
    }

    public VectorWizardRequestData() {
        this(mppokerJNI.new_VectorWizardRequestData__SWIG_0(), true);
    }

    public VectorWizardRequestData(VectorWizardRequestData vectorWizardRequestData) {
        this(mppokerJNI.new_VectorWizardRequestData__SWIG_1(getCPtr(vectorWizardRequestData), vectorWizardRequestData), true);
    }

    public VectorWizardRequestData(int i10, Lobby.WizardRequestData wizardRequestData) {
        this(mppokerJNI.new_VectorWizardRequestData__SWIG_2(i10, Lobby.WizardRequestData.getCPtr(wizardRequestData), wizardRequestData), true);
    }
}

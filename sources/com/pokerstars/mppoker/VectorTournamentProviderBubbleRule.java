package com.pokerstars.mppoker;

import com.pokerstars.mppoker.TournamentProvider;
import java.util.AbstractList;
import java.util.RandomAccess;

public class VectorTournamentProviderBubbleRule extends AbstractList<TournamentProvider.BubbleRule> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected VectorTournamentProviderBubbleRule(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private void doAdd(TournamentProvider.BubbleRule bubbleRule) {
        mppokerJNI.VectorTournamentProviderBubbleRule_doAdd__SWIG_0(this.swigCPtr, this, TournamentProvider.BubbleRule.getCPtr(bubbleRule), bubbleRule);
    }

    private TournamentProvider.BubbleRule doGet(int i10) {
        return new TournamentProvider.BubbleRule(mppokerJNI.VectorTournamentProviderBubbleRule_doGet(this.swigCPtr, this, i10), false);
    }

    private TournamentProvider.BubbleRule doRemove(int i10) {
        return new TournamentProvider.BubbleRule(mppokerJNI.VectorTournamentProviderBubbleRule_doRemove(this.swigCPtr, this, i10), true);
    }

    private void doRemoveRange(int i10, int i11) {
        mppokerJNI.VectorTournamentProviderBubbleRule_doRemoveRange(this.swigCPtr, this, i10, i11);
    }

    private TournamentProvider.BubbleRule doSet(int i10, TournamentProvider.BubbleRule bubbleRule) {
        return new TournamentProvider.BubbleRule(mppokerJNI.VectorTournamentProviderBubbleRule_doSet(this.swigCPtr, this, i10, TournamentProvider.BubbleRule.getCPtr(bubbleRule), bubbleRule), true);
    }

    private int doSize() {
        return mppokerJNI.VectorTournamentProviderBubbleRule_doSize(this.swigCPtr, this);
    }

    protected static long getCPtr(VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule) {
        if (vectorTournamentProviderBubbleRule == null) {
            return 0;
        }
        return vectorTournamentProviderBubbleRule.swigCPtr;
    }

    protected static long swigRelease(VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule) {
        if (vectorTournamentProviderBubbleRule == null) {
            return 0;
        }
        if (vectorTournamentProviderBubbleRule.swigCMemOwn) {
            long j10 = vectorTournamentProviderBubbleRule.swigCPtr;
            vectorTournamentProviderBubbleRule.swigCMemOwn = false;
            vectorTournamentProviderBubbleRule.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public long capacity() {
        return mppokerJNI.VectorTournamentProviderBubbleRule_capacity(this.swigCPtr, this);
    }

    public void clear() {
        mppokerJNI.VectorTournamentProviderBubbleRule_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_VectorTournamentProviderBubbleRule(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mppokerJNI.VectorTournamentProviderBubbleRule_isEmpty(this.swigCPtr, this);
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        this.modCount++;
        doRemoveRange(i10, i11);
    }

    public void reserve(long j10) {
        mppokerJNI.VectorTournamentProviderBubbleRule_reserve(this.swigCPtr, this, j10);
    }

    public int size() {
        return doSize();
    }

    private void doAdd(int i10, TournamentProvider.BubbleRule bubbleRule) {
        mppokerJNI.VectorTournamentProviderBubbleRule_doAdd__SWIG_1(this.swigCPtr, this, i10, TournamentProvider.BubbleRule.getCPtr(bubbleRule), bubbleRule);
    }

    public TournamentProvider.BubbleRule get(int i10) {
        return doGet(i10);
    }

    public TournamentProvider.BubbleRule remove(int i10) {
        this.modCount++;
        return doRemove(i10);
    }

    public TournamentProvider.BubbleRule set(int i10, TournamentProvider.BubbleRule bubbleRule) {
        return doSet(i10, bubbleRule);
    }

    public boolean add(TournamentProvider.BubbleRule bubbleRule) {
        this.modCount++;
        doAdd(bubbleRule);
        return true;
    }

    public VectorTournamentProviderBubbleRule(TournamentProvider.BubbleRule[] bubbleRuleArr) {
        this();
        reserve((long) bubbleRuleArr.length);
        for (TournamentProvider.BubbleRule add : bubbleRuleArr) {
            add(add);
        }
    }

    public void add(int i10, TournamentProvider.BubbleRule bubbleRule) {
        this.modCount++;
        doAdd(i10, bubbleRule);
    }

    public VectorTournamentProviderBubbleRule(Iterable<TournamentProvider.BubbleRule> iterable) {
        this();
        for (TournamentProvider.BubbleRule add : iterable) {
            add(add);
        }
    }

    public VectorTournamentProviderBubbleRule() {
        this(mppokerJNI.new_VectorTournamentProviderBubbleRule__SWIG_0(), true);
    }

    public VectorTournamentProviderBubbleRule(VectorTournamentProviderBubbleRule vectorTournamentProviderBubbleRule) {
        this(mppokerJNI.new_VectorTournamentProviderBubbleRule__SWIG_1(getCPtr(vectorTournamentProviderBubbleRule), vectorTournamentProviderBubbleRule), true);
    }

    public VectorTournamentProviderBubbleRule(int i10, TournamentProvider.BubbleRule bubbleRule) {
        this(mppokerJNI.new_VectorTournamentProviderBubbleRule__SWIG_2(i10, TournamentProvider.BubbleRule.getCPtr(bubbleRule), bubbleRule), true);
    }
}

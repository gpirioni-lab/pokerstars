package wf;

import java.util.LinkedList;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f40669a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LinkedList f40670b;

    public /* synthetic */ o(p pVar, LinkedList linkedList) {
        this.f40669a = pVar;
        this.f40670b = linkedList;
    }

    public final void run() {
        p.O(this.f40669a, this.f40670b);
    }
}

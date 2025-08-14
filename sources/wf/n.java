package wf;

import java.util.LinkedList;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f40663a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LinkedList f40664b;

    public /* synthetic */ n(p pVar, LinkedList linkedList) {
        this.f40663a = pVar;
        this.f40664b = linkedList;
    }

    public final void run() {
        p.N(this.f40663a, this.f40664b);
    }
}

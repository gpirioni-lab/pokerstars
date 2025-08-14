package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.ListenerSet;
import java.util.concurrent.CopyOnWriteArraySet;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CopyOnWriteArraySet f17034a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f17035b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ListenerSet.Event f17036c;

    public /* synthetic */ e(CopyOnWriteArraySet copyOnWriteArraySet, int i10, ListenerSet.Event event) {
        this.f17034a = copyOnWriteArraySet;
        this.f17035b = i10;
        this.f17036c = event;
    }

    public final void run() {
        ListenerSet.lambda$queueEvent$0(this.f17034a, this.f17035b, this.f17036c);
    }
}

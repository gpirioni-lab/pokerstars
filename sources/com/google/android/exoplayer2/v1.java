package com.google.android.exoplayer2;

import com.google.common.base.Supplier;
import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class v1 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f17052a;

    public /* synthetic */ v1(AtomicBoolean atomicBoolean) {
        this.f17052a = atomicBoolean;
    }

    public final Object get() {
        return Boolean.valueOf(this.f17052a.get());
    }
}

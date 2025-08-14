package com.google.android.exoplayer2.upstream;

import com.google.common.base.Supplier;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Executors;

public final /* synthetic */ class h implements Supplier {
    public final Object get() {
        return MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
    }
}

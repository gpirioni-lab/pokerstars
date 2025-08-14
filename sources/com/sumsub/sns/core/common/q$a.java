package com.sumsub.sns.core.common;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/sumsub/sns/core/common/q$a", "", "", "b", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class q$a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final q$a f33523a = new q$a();

    private q$a() {
    }

    private final void b() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException unused) {
            throw new AssertionError();
        }
    }

    public void a() {
        Runtime.getRuntime().gc();
        b();
        System.runFinalization();
    }
}

package com.sumsub.sentry.android;

import android.os.Looper;
import com.sumsub.sentry.k0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bR\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sentry/android/f;", "", "", "threadId", "", "a", "Ljava/lang/Thread;", "thread", "Lcom/sumsub/sentry/k0;", "sentryThread", "()Z", "isMainThread", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f f32764a = new f();

    private f() {
    }

    public final boolean a(@NotNull Thread thread) {
        return a(thread.getId());
    }

    public final boolean a() {
        return a(Thread.currentThread());
    }

    public final boolean a(@NotNull k0 k0Var) {
        Long g10 = k0Var.g();
        if (g10 == null) {
            return false;
        }
        return f32764a.a(g10.longValue());
    }

    private final boolean a(long j10) {
        return Looper.getMainLooper().getThread().getId() == j10;
    }
}

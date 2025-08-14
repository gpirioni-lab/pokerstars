package com.sumsub.log.logger;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0001J\u0006\u0010\u000f\u001a\u00020\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/sumsub/log/logger/e;", "Lcom/sumsub/log/logger/Logger;", "", "tag", "message", "", "throwable", "", "e", "w", "d", "i", "v", "logger", "a", "clear", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "_loggers", "", "()Ljava/util/List;", "loggers", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class e implements Logger {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final CopyOnWriteArrayList<Logger> f32497a = new CopyOnWriteArrayList<>();

    public final void a(@NotNull Logger logger) {
        this.f32497a.add(logger);
    }

    public final void clear() {
        this.f32497a.clear();
    }

    @NotNull
    public final List<Logger> d() {
        return this.f32497a;
    }

    public void e(@NotNull String str, @NotNull String str2, Throwable th2) {
        for (Logger e10 : this.f32497a) {
            e10.e(str, str2, th2);
        }
    }

    public void i(@NotNull String str, @NotNull String str2, Throwable th2) {
        for (Logger i10 : this.f32497a) {
            i10.i(str, str2, th2);
        }
    }

    public void v(@NotNull String str, @NotNull String str2, Throwable th2) {
        for (Logger v10 : this.f32497a) {
            v10.v(str, str2, th2);
        }
    }

    public void w(@NotNull String str, @NotNull String str2, Throwable th2) {
        for (Logger w10 : this.f32497a) {
            w10.w(str, str2, th2);
        }
    }

    public void d(@NotNull String str, @NotNull String str2, Throwable th2) {
        for (Logger d10 : this.f32497a) {
            d10.d(str, str2, th2);
        }
    }
}

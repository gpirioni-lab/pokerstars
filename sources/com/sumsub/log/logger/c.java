package com.sumsub.log.logger;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/sumsub/log/logger/c;", "Lcom/sumsub/log/logger/Logger;", "", "tag", "message", "", "throwable", "", "e", "w", "d", "i", "v", "", "a", "Ljava/util/List;", "loggers", "<init>", "(Ljava/util/List;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c implements Logger {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<Logger> f32495a;

    public c(@NotNull List<? extends Logger> list) {
        this.f32495a = list;
    }

    public void d(@NotNull String str, @NotNull String str2, Throwable th2) {
        for (Logger d10 : this.f32495a) {
            d10.d(str, str2, th2);
        }
    }

    public void e(@NotNull String str, @NotNull String str2, Throwable th2) {
        for (Logger e10 : this.f32495a) {
            e10.e(str, str2, th2);
        }
    }

    public void i(@NotNull String str, @NotNull String str2, Throwable th2) {
        for (Logger i10 : this.f32495a) {
            i10.i(str, str2, th2);
        }
    }

    public void v(@NotNull String str, @NotNull String str2, Throwable th2) {
        for (Logger v10 : this.f32495a) {
            v10.v(str, str2, th2);
        }
    }

    public void w(@NotNull String str, @NotNull String str2, Throwable th2) {
        for (Logger w10 : this.f32495a) {
            w10.w(str, str2, th2);
        }
    }
}

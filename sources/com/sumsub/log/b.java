package com.sumsub.log;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\u001a(\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u001a(\u0010\b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\"#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/sumsub/log/a;", "", "tag", "message", "", "throwable", "", "b", "c", "", "", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "SEVERITY_LETTER", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Map<Integer, String> f32461a = n0.l(y.a(6, "E"), y.a(5, "W"), y.a(3, "D"), y.a(4, "I"), y.a(2, "V"));

    @NotNull
    public static final Map<Integer, String> a() {
        return f32461a;
    }

    public static /* synthetic */ void b(a aVar, String str, String str2, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            th2 = null;
        }
        b(aVar, str, str2, th2);
    }

    public static /* synthetic */ void c(a aVar, String str, String str2, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            th2 = null;
        }
        c(aVar, str, str2, th2);
    }

    public static final void b(@NotNull a aVar, @NotNull String str, @NotNull String str2, Throwable th2) {
        aVar.a(LoggerType.KIBANA).e(str, str2, th2);
    }

    public static final void c(@NotNull a aVar, @NotNull String str, @NotNull String str2, Throwable th2) {
        aVar.a(LoggerType.KIBANA).i(str, str2, th2);
    }
}

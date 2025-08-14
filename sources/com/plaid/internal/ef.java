package com.plaid.internal;

import com.plaid.internal.core.crashreporting.internal.models.Crash;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import xo.a;
import xo.i;
import xo.o;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J=\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/plaid/internal/ef;", "", "", "apiKey", "xSentryToken", "Lcom/plaid/internal/core/crashreporting/internal/models/Crash;", "crash", "Lcom/plaid/internal/m9;", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/plaid/internal/core/crashreporting/internal/models/Crash;Lkotlin/coroutines/d;)Ljava/lang/Object;", "crash-reporting_release"}, k = 1, mv = {1, 6, 0})
public interface ef {
    @o("store/")
    Object a(@NotNull @i("X-Sentry-Auth") String str, @NotNull @i("X-Sentry-Token") String str2, @NotNull @a Crash crash, @NotNull d<? super m9<? extends Object, ? extends Object>> dVar);
}

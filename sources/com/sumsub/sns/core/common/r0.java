package com.sumsub.sns.core.common;

import androidx.lifecycle.n0;
import com.sumsub.sns.core.presentation.screen.base.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"T", "Landroidx/lifecycle/n0;", "", "key", "Lcom/sumsub/sns/core/presentation/screen/base/a;", "a", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class r0 {
    @NotNull
    public static final <T> a<T> a(@NotNull n0 n0Var, @NotNull String str) {
        Object e10 = n0Var.e(str);
        if (e10 != null) {
            return new a<>(n0Var, str, e10);
        }
        throw new IllegalStateException("Required value was null.".toString());
    }
}

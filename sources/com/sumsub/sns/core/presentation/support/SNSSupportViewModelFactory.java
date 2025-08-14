package com.sumsub.sns.core.presentation.support;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import com.sumsub.sns.core.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/presentation/support/SNSSupportViewModelFactory;", "Landroidx/lifecycle/x0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "Lcom/sumsub/sns/core/a;", "serviceLocator", "Lcom/sumsub/sns/core/a;", "<init>", "(Lcom/sumsub/sns/core/a;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSSupportViewModelFactory implements x0.b {
    @NotNull
    private final a serviceLocator;

    public SNSSupportViewModelFactory(@NotNull a aVar) {
        this.serviceLocator = aVar;
    }

    @NotNull
    public <T extends u0> T create(@NotNull Class<T> cls) {
        return new SNSSupportViewModel(this.serviceLocator.n(), this.serviceLocator.k(), this.serviceLocator.m());
    }

    public /* synthetic */ u0 create(Class cls, o2.a aVar) {
        return y0.b(this, cls, aVar);
    }
}

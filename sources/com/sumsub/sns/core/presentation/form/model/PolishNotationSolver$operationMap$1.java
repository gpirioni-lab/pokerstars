package com.sumsub.sns.core.presentation.form.model;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "x", "y", "invoke", "(ZZ)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class PolishNotationSolver$operationMap$1 extends t implements Function2<Boolean, Boolean, Boolean> {
    public static final PolishNotationSolver$operationMap$1 INSTANCE = new PolishNotationSolver$operationMap$1();

    PolishNotationSolver$operationMap$1() {
        super(2);
    }

    @NotNull
    public final Boolean invoke(boolean z10, boolean z11) {
        return Boolean.valueOf(z10 && z11);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
    }
}

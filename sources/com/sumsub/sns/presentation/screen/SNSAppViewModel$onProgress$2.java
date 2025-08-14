package com.sumsub.sns.presentation.screen;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "", "invoke", "(Lkotlin/Pair;)Ljava/lang/Long;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class SNSAppViewModel$onProgress$2 extends t implements Function1<Pair<? extends Boolean, ? extends Long>, Long> {
    public static final SNSAppViewModel$onProgress$2 INSTANCE = new SNSAppViewModel$onProgress$2();

    SNSAppViewModel$onProgress$2() {
        super(1);
    }

    @NotNull
    public final Long invoke(@NotNull Pair<Boolean, Long> pair) {
        return pair.d();
    }
}

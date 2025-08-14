package com.sumsub.sns.core.presentation.form;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/sumsub/sns/core/presentation/form/ItemValueCache;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class FormFragment$itemValueCache$2 extends t implements Function0<ItemValueCache> {
    final /* synthetic */ FormFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FormFragment$itemValueCache$2(FormFragment formFragment) {
        super(0);
        this.this$0 = formFragment;
    }

    @NotNull
    public final ItemValueCache invoke() {
        return new ItemValueCache(this.this$0.getClientTag());
    }
}

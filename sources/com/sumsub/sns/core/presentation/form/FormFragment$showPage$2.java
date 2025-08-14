package com.sumsub.sns.core.presentation.form;

import com.sumsub.sns.core.common.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "url", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class FormFragment$showPage$2 extends t implements Function1<String, Unit> {
    final /* synthetic */ FormFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FormFragment$showPage$2(FormFragment formFragment) {
        super(1);
        this.this$0 = formFragment;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.f39065a;
    }

    public final void invoke(@NotNull String str) {
        p.a(this.this$0, str);
    }
}

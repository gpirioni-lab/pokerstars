package com.sumsub.sns.core.widget.applicantData;

import com.sumsub.sns.core.data.model.h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$e$a$a;", "item", "", "invoke", "(Lcom/sumsub/sns/core/data/model/h$e$a$a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class SNSApplicantDataMutilselectFieldView$items$1$1$2$1 extends t implements Function1<h.e.a.C0552a, Boolean> {
    final /* synthetic */ String $tag;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSApplicantDataMutilselectFieldView$items$1$1$2$1(String str) {
        super(1);
        this.$tag = str;
    }

    @NotNull
    public final Boolean invoke(@NotNull h.e.a.C0552a aVar) {
        return Boolean.valueOf(Intrinsics.a(aVar.c(), this.$tag));
    }
}

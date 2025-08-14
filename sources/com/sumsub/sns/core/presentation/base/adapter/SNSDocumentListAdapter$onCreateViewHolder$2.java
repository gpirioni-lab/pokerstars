package com.sumsub.sns.core.presentation.base.adapter;

import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentListAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SNSDocumentListAdapter$onCreateViewHolder$2 extends p implements Function1<String, Unit> {
    SNSDocumentListAdapter$onCreateViewHolder$2(Object obj) {
        super(1, obj, SNSDocumentListAdapter.Callback.class, "onLinkClicked", "onLinkClicked(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.f39065a;
    }

    public final void invoke(String str) {
        ((SNSDocumentListAdapter.Callback) this.receiver).onLinkClicked(str);
    }
}

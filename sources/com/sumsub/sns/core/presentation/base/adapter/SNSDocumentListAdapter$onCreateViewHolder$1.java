package com.sumsub.sns.core.presentation.base.adapter;

import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentListAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SNSDocumentListAdapter$onCreateViewHolder$1 extends p implements Function1<Document, Unit> {
    SNSDocumentListAdapter$onCreateViewHolder$1(Object obj) {
        super(1, obj, SNSDocumentListAdapter.Callback.class, "onDocumentClicked", "onDocumentClicked(Lcom/sumsub/sns/core/data/model/Document;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Document) obj);
        return Unit.f39065a;
    }

    public final void invoke(Document document) {
        ((SNSDocumentListAdapter.Callback) this.receiver).onDocumentClicked(document);
    }
}

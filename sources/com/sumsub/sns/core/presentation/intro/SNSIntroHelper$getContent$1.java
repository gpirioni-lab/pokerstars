package com.sumsub.sns.core.presentation.intro;

import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentListAdapter;
import kotlin.Metadata;
import nh.a;

@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/sumsub/sns/core/presentation/intro/SNSIntroHelper$getContent$1", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentListAdapter$Callback;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSIntroHelper$getContent$1 implements SNSDocumentListAdapter.Callback {
    SNSIntroHelper$getContent$1() {
    }

    public /* synthetic */ void onDocumentClicked(Document document) {
        a.a(this, document);
    }

    public /* synthetic */ void onLinkClicked(String str) {
        a.b(this, str);
    }
}

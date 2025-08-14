package com.sumsub.sns.core.presentation.intro;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.presentation.intro.SNSIntroResource;
import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001c\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "stepInfo", "Lcom/sumsub/sns/core/presentation/intro/SNSIntroResource$Label;", "label", "", "getLabelResource", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class SNSIntroResourceKt {
    /* access modifiers changed from: private */
    public static final String getLabelResource(b.c cVar, SNSStepInfo sNSStepInfo, SNSIntroResource.Label label) {
        SNSIntroResource sNSIntroResource = SNSIntroResource.INSTANCE;
        String step = sNSStepInfo.getStep();
        String scene = sNSStepInfo.getScene();
        String documentType = sNSStepInfo.getDocumentType();
        if (documentType == null) {
            documentType = "";
        }
        return cVar.a(sNSIntroResource.formatResourceId$idensic_mobile_sdk_ui_release(step, scene, label, documentType), sNSIntroResource.formatResourceId$idensic_mobile_sdk_ui_release(sNSStepInfo.getStep(), sNSStepInfo.getScene(), label, ""), sNSIntroResource.formatResourceId$idensic_mobile_sdk_ui_release(RemoteConfigComponent.DEFAULTS_FILE_NAME, sNSStepInfo.getScene(), label, ""));
    }
}

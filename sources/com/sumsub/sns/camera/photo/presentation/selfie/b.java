package com.sumsub.sns.camera.photo.presentation.selfie;

import com.sumsub.sns.camera.c;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.source.extensions.a;
import com.sumsub.sns.core.presentation.helper.camera.SNSCameraHelperStateFactory;
import com.sumsub.sns.core.presentation.helper.camera.SNSHelperViewState;
import com.sumsub.sns.core.presentation.intro.SNSStepInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/camera/photo/presentation/selfie/b;", "Lcom/sumsub/sns/camera/c;", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "stepInfo", "", "countryCode", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "a", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/model/DocumentType;", "type", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/data/model/DocumentType;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends c {
    public b(@NotNull a aVar, @NotNull DocumentType documentType, @NotNull com.sumsub.sns.core.data.source.common.a aVar2, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar) {
        super(aVar, documentType, (String) null, (IdentitySide) null, aVar2, bVar, 12, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public SNSHelperViewState a(@NotNull g gVar, @NotNull SNSStepInfo sNSStepInfo, String str) {
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Selfie With Document Picker", (Throwable) null, 4, (Object) null);
        return SNSCameraHelperStateFactory.prepareBriefDetails$default(SNSCameraHelperStateFactory.INSTANCE, getStrings(), e(), gVar.a(e()), sNSStepInfo, str, (List) null, (IdentitySide) null, 96, (Object) null);
    }
}

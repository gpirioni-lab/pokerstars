package com.sumsub.sns.presentation.screen.preview.photo.common;

import android.graphics.Bitmap;
import androidx.lifecycle.n0;
import com.sumsub.ml.core.c;
import com.sumsub.sns.core.common.l0;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.source.common.a;
import com.sumsub.sns.domain.m;
import com.sumsub.sns.presentation.screen.preview.photo.SNSPreviewPhotoDocumentViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/photo/common/b;", "Lcom/sumsub/sns/presentation/screen/preview/photo/SNSPreviewPhotoDocumentViewModel;", "", "onPrepared", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Landroidx/lifecycle/n0;", "savedStateHandle", "Lcom/sumsub/sns/domain/m;", "uploadDocumentImagesUseCase", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensions", "Lcom/sumsub/sns/core/common/l0;", "rotationDetector", "Lcom/sumsub/ml/core/c;", "Landroid/graphics/Bitmap;", "Lcom/sumsub/ml/badphotos/models/a;", "badPhotoDetector", "Lcom/sumsub/sns/core/domain/a;", "countriesUseCase", "<init>", "(Lcom/sumsub/sns/core/data/model/Document;Landroidx/lifecycle/n0;Lcom/sumsub/sns/domain/m;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/common/l0;Lcom/sumsub/ml/core/c;Lcom/sumsub/sns/core/domain/a;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends SNSPreviewPhotoDocumentViewModel {
    public b(@NotNull Document document, @NotNull n0 n0Var, @NotNull m mVar, @NotNull a aVar, @NotNull com.sumsub.sns.core.data.source.dynamic.b bVar, @NotNull com.sumsub.sns.core.data.source.extensions.a aVar2, @NotNull l0 l0Var, @NotNull c<Bitmap, com.sumsub.ml.badphotos.models.a> cVar, @NotNull com.sumsub.sns.core.domain.a aVar3) {
        super(document, n0Var, aVar, bVar, aVar2, mVar, l0Var, cVar, aVar3);
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Preview Common Document is created", (Throwable) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        super.onPrepared();
        onLoad();
    }
}

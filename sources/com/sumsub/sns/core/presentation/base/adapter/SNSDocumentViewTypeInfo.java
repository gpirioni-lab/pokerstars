package com.sumsub.sns.core.presentation.base.adapter;

import com.sumsub.sns.core.data.model.Document;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewTypeInfo;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewTypeInfo$Type;", "type", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewTypeInfo$Type;", "getType", "()Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewTypeInfo$Type;", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Lcom/sumsub/sns/core/data/model/Document;", "getDocument", "()Lcom/sumsub/sns/core/data/model/Document;", "<init>", "(Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewTypeInfo$Type;Lcom/sumsub/sns/core/data/model/Document;)V", "Type", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSDocumentViewTypeInfo {
    @NotNull
    private final Document document;
    @NotNull
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewTypeInfo$Type;", "", "(Ljava/lang/String;I)V", "DOCUMENT", "VIDEO_IDENTIFICATION", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Type {
        DOCUMENT,
        VIDEO_IDENTIFICATION
    }

    public SNSDocumentViewTypeInfo(@NotNull Type type2, @NotNull Document document2) {
        this.type = type2;
        this.document = document2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SNSDocumentViewTypeInfo)) {
            return false;
        }
        SNSDocumentViewTypeInfo sNSDocumentViewTypeInfo = (SNSDocumentViewTypeInfo) obj;
        return this.type == sNSDocumentViewTypeInfo.type && Intrinsics.a(this.document, sNSDocumentViewTypeInfo.document);
    }

    @NotNull
    public final Document getDocument() {
        return this.document;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.document.hashCode();
    }

    @NotNull
    public String toString() {
        return "SNSDocumentViewTypeInfo(type=" + this.type + ", document=" + this.document + ')';
    }
}

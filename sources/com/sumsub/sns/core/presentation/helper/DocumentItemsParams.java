package com.sumsub.sns.core.presentation.helper;

import com.sumsub.sns.core.data.model.ApplicantStatus;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/sumsub/sns/core/presentation/helper/DocumentItemsParams;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/ApplicantStatus;", "status", "Lcom/sumsub/sns/core/data/model/ApplicantStatus;", "getStatus", "()Lcom/sumsub/sns/core/data/model/ApplicantStatus;", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/g;", "getApplicant", "()Lcom/sumsub/sns/core/data/model/g;", "", "Lcom/sumsub/sns/core/data/model/Document;", "documents", "Ljava/util/List;", "getDocuments", "()Ljava/util/List;", "<init>", "(Lcom/sumsub/sns/core/data/model/ApplicantStatus;Lcom/sumsub/sns/core/data/model/g;Ljava/util/List;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class DocumentItemsParams {
    @NotNull
    private final g applicant;
    @NotNull
    private final List<Document> documents;
    @NotNull
    private final ApplicantStatus status;

    public DocumentItemsParams(@NotNull ApplicantStatus applicantStatus, @NotNull g gVar, @NotNull List<Document> list) {
        this.status = applicantStatus;
        this.applicant = gVar;
        this.documents = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DocumentItemsParams)) {
            return false;
        }
        DocumentItemsParams documentItemsParams = (DocumentItemsParams) obj;
        return this.status == documentItemsParams.status && Intrinsics.a(this.applicant, documentItemsParams.applicant) && Intrinsics.a(this.documents, documentItemsParams.documents);
    }

    @NotNull
    public final g getApplicant() {
        return this.applicant;
    }

    @NotNull
    public final List<Document> getDocuments() {
        return this.documents;
    }

    @NotNull
    public final ApplicantStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((this.status.hashCode() * 31) + this.applicant.hashCode()) * 31) + this.documents.hashCode();
    }

    @NotNull
    public String toString() {
        return "DocumentItemsParams(status=" + this.status + ", applicant=" + this.applicant + ", documents=" + this.documents + ')';
    }
}

package com.sumsub.sns.core.presentation.base.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentsModeratorCommentViewItem;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "moderatorComment", "Ljava/lang/CharSequence;", "getModeratorComment", "()Ljava/lang/CharSequence;", "<init>", "(Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSDocumentsModeratorCommentViewItem extends SNSDocumentItem {
    private final CharSequence moderatorComment;

    public SNSDocumentsModeratorCommentViewItem() {
        this((CharSequence) null, 1, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSDocumentsModeratorCommentViewItem(CharSequence charSequence, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : charSequence);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SNSDocumentsModeratorCommentViewItem) && Intrinsics.a(this.moderatorComment, ((SNSDocumentsModeratorCommentViewItem) obj).moderatorComment);
    }

    public final CharSequence getModeratorComment() {
        return this.moderatorComment;
    }

    public int hashCode() {
        CharSequence charSequence = this.moderatorComment;
        if (charSequence == null) {
            return 0;
        }
        return charSequence.hashCode();
    }

    @NotNull
    public String toString() {
        return "SNSDocumentsModeratorCommentViewItem(moderatorComment=" + this.moderatorComment + ')';
    }

    public SNSDocumentsModeratorCommentViewItem(CharSequence charSequence) {
        super(6);
        this.moderatorComment = charSequence;
    }
}

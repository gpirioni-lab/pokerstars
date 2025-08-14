package com.sumsub.sns.core.presentation.base.adapter;

import com.sumsub.sns.core.widget.SNSStepState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/SNSModeratorCommentViewItem;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "moderationTitle", "Ljava/lang/CharSequence;", "getModerationTitle", "()Ljava/lang/CharSequence;", "moderationComment", "getModerationComment", "Lcom/sumsub/sns/core/widget/SNSStepState;", "state", "Lcom/sumsub/sns/core/widget/SNSStepState;", "getState", "()Lcom/sumsub/sns/core/widget/SNSStepState;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/sumsub/sns/core/widget/SNSStepState;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSModeratorCommentViewItem extends SNSDocumentItem {
    private final CharSequence moderationComment;
    private final CharSequence moderationTitle;
    private final SNSStepState state;

    public SNSModeratorCommentViewItem() {
        this((CharSequence) null, (CharSequence) null, (SNSStepState) null, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSModeratorCommentViewItem(CharSequence charSequence, CharSequence charSequence2, SNSStepState sNSStepState, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : charSequence, (i10 & 2) != 0 ? null : charSequence2, (i10 & 4) != 0 ? null : sNSStepState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SNSModeratorCommentViewItem)) {
            return false;
        }
        SNSModeratorCommentViewItem sNSModeratorCommentViewItem = (SNSModeratorCommentViewItem) obj;
        return Intrinsics.a(this.moderationTitle, sNSModeratorCommentViewItem.moderationTitle) && Intrinsics.a(this.moderationComment, sNSModeratorCommentViewItem.moderationComment) && this.state == sNSModeratorCommentViewItem.state;
    }

    public final CharSequence getModerationComment() {
        return this.moderationComment;
    }

    public final CharSequence getModerationTitle() {
        return this.moderationTitle;
    }

    public final SNSStepState getState() {
        return this.state;
    }

    public int hashCode() {
        CharSequence charSequence = this.moderationTitle;
        int i10 = 0;
        int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.moderationComment;
        int hashCode2 = (hashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        SNSStepState sNSStepState = this.state;
        if (sNSStepState != null) {
            i10 = sNSStepState.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "SNSModeratorCommentViewItem(moderationTitle=" + this.moderationTitle + ", moderationComment=" + this.moderationComment + ", state=" + this.state + ')';
    }

    public SNSModeratorCommentViewItem(CharSequence charSequence, CharSequence charSequence2, SNSStepState sNSStepState) {
        super(2);
        this.moderationTitle = charSequence;
        this.moderationComment = charSequence2;
        this.state = sNSStepState;
    }
}

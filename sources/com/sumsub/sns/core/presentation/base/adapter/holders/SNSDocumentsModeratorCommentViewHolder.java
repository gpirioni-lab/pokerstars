package com.sumsub.sns.core.presentation.base.adapter.holders;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.sumsub.sns.core.R$layout;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.presentation.base.adapter.SNSBaseRecyclerViewHolder;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentItem;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentsModeratorCommentViewItem;
import com.sumsub.sns.core.widget.SNSModeratorCommentView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/holders/SNSDocumentsModeratorCommentViewHolder;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSBaseRecyclerViewHolder;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "bind", "", "item", "itemCount", "", "Companion", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSDocumentsModeratorCommentViewHolder extends SNSBaseRecyclerViewHolder<SNSDocumentItem> {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/holders/SNSDocumentsModeratorCommentViewHolder$Companion;", "", "()V", "create", "Lcom/sumsub/sns/core/presentation/base/adapter/holders/SNSDocumentsModeratorCommentViewHolder;", "root", "Landroid/view/ViewGroup;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SNSDocumentsModeratorCommentViewHolder create(@NotNull ViewGroup viewGroup) {
            return new SNSDocumentsModeratorCommentViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.sns_layout_status_documents_moderator_comment_item, viewGroup, false));
        }
    }

    public SNSDocumentsModeratorCommentViewHolder(@NotNull View view) {
        super(view);
    }

    public void bind(@NotNull SNSDocumentItem sNSDocumentItem, int i10) {
        View view = this.itemView;
        if ((sNSDocumentItem instanceof SNSDocumentsModeratorCommentViewItem) && (view instanceof SNSModeratorCommentView)) {
            SNSModeratorCommentView sNSModeratorCommentView = (SNSModeratorCommentView) view;
            CharSequence moderatorComment = ((SNSDocumentsModeratorCommentViewItem) sNSDocumentItem).getModeratorComment();
            sNSModeratorCommentView.setSubtitle(moderatorComment != null ? h.a(moderatorComment, sNSModeratorCommentView.getContext()) : null);
            sNSModeratorCommentView.setIconStart(b0.f33428a.getIconHandler().onResolveIcon(sNSModeratorCommentView.getContext(), SNSIconHandler.SNSCommonIcons.NOTIFY.getImageName()));
        }
    }
}

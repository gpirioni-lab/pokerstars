package com.sumsub.sns.core.presentation.base.adapter;

import android.view.ViewGroup;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.presentation.base.adapter.holders.SNSDocumentViewHolder;
import com.sumsub.sns.core.presentation.base.adapter.holders.SNSDocumentsModeratorCommentViewHolder;
import com.sumsub.sns.core.presentation.base.adapter.holders.SNSIconViewHolder;
import com.sumsub.sns.core.presentation.base.adapter.holders.SNSModeratorCommentViewHolder;
import com.sumsub.sns.core.presentation.base.adapter.holders.SNSTextViewHolder;
import com.sumsub.sns.core.presentation.base.adapter.holders.SNSTitleViewHolder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00020\u0003j\u0002`\u00040\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\"\u0010\u000b\u001a\u00020\f2\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00020\u00020\u0003j\u0002`\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentListAdapter;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSBaseRecyclerAdapter;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSBaseRecyclerViewHolder;", "Lcom/sumsub/sns/core/presentation/base/adapter/Holder;", "callback", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentListAdapter$Callback;", "(Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentListAdapter$Callback;)V", "getItemViewType", "", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "Callback", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSDocumentListAdapter extends SNSBaseRecyclerAdapter<SNSDocumentItem, SNSBaseRecyclerViewHolder<SNSDocumentItem>> {
    @NotNull
    private final Callback callback;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentListAdapter$Callback;", "", "onDocumentClicked", "", "document", "Lcom/sumsub/sns/core/data/model/Document;", "onLinkClicked", "url", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface Callback {
        void onDocumentClicked(Document document);

        void onLinkClicked(String str);
    }

    public SNSDocumentListAdapter(@NotNull Callback callback2) {
        this.callback = callback2;
    }

    public int getItemViewType(int i10) {
        SNSDocumentItem sNSDocumentItem = (SNSDocumentItem) getItem(i10);
        if (sNSDocumentItem != null) {
            return sNSDocumentItem.getViewType();
        }
        return 0;
    }

    public void onBindViewHolder(@NotNull SNSBaseRecyclerViewHolder<SNSDocumentItem> sNSBaseRecyclerViewHolder, int i10) {
        SNSDocumentItem sNSDocumentItem = (SNSDocumentItem) getItem(i10);
        if (sNSDocumentItem != null) {
            sNSBaseRecyclerViewHolder.bind(sNSDocumentItem, getItemCount());
        }
    }

    @NotNull
    public SNSBaseRecyclerViewHolder<SNSDocumentItem> onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        switch (i10) {
            case 1:
                return SNSDocumentViewHolder.Companion.create(viewGroup, new SNSDocumentListAdapter$onCreateViewHolder$1(this.callback));
            case 2:
                return SNSModeratorCommentViewHolder.Companion.create(viewGroup, new SNSDocumentListAdapter$onCreateViewHolder$2(this.callback));
            case 3:
                return SNSIconViewHolder.Companion.create(viewGroup);
            case 4:
                return SNSTitleViewHolder.Companion.create(viewGroup);
            case 5:
                return SNSTextViewHolder.Companion.create(viewGroup);
            case 6:
                return SNSDocumentsModeratorCommentViewHolder.Companion.create(viewGroup);
            default:
                throw new IllegalStateException("Cannot create view holder for SNSDocumentListAdapter");
        }
    }
}

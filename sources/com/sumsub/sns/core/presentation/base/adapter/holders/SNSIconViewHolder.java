package com.sumsub.sns.core.presentation.base.adapter.holders;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.sumsub.sns.core.R$layout;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.presentation.base.adapter.SNSBaseRecyclerViewHolder;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentItem;
import com.sumsub.sns.core.presentation.base.adapter.SNSHugeIconViewItem;
import com.sumsub.sns.core.widget.SNSImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/holders/SNSIconViewHolder;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSBaseRecyclerViewHolder;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "image", "Lcom/sumsub/sns/core/widget/SNSImageView;", "bind", "", "item", "itemCount", "", "Companion", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSIconViewHolder extends SNSBaseRecyclerViewHolder<SNSDocumentItem> {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final SNSImageView image;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/holders/SNSIconViewHolder$Companion;", "", "()V", "create", "Lcom/sumsub/sns/core/presentation/base/adapter/holders/SNSIconViewHolder;", "root", "Landroid/view/ViewGroup;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SNSIconViewHolder create(@NotNull ViewGroup viewGroup) {
            return new SNSIconViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.sns_layout_status_image_item, viewGroup, false));
        }
    }

    public SNSIconViewHolder(@NotNull View view) {
        super(view);
        this.image = (SNSImageView) view;
    }

    public void bind(@NotNull SNSDocumentItem sNSDocumentItem, int i10) {
        if (sNSDocumentItem instanceof SNSHugeIconViewItem) {
            this.image.setImageDrawable(b0.f33428a.getIconHandler().onResolveIcon(this.itemView.getContext(), ((SNSHugeIconViewItem) sNSDocumentItem).getIconKey()));
        }
    }
}

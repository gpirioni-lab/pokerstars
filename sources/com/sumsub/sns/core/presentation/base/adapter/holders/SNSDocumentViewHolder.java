package com.sumsub.sns.core.presentation.base.adapter.holders;

import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.sumsub.sns.core.R$layout;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.presentation.base.adapter.SNSBaseRecyclerViewHolder;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentItem;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import com.sumsub.sns.core.widget.SNSStepView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import oh.a;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B'\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\"\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/holders/SNSDocumentViewHolder;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSBaseRecyclerViewHolder;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "item", "", "itemCount", "", "bind", "Lkotlin/Function1;", "Lcom/sumsub/sns/core/data/model/Document;", "callback", "Lkotlin/jvm/functions/Function1;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Companion", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSDocumentViewHolder extends SNSBaseRecyclerViewHolder<SNSDocumentItem> {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private final Function1<Document, Unit> callback;

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/holders/SNSDocumentViewHolder$Companion;", "", "Landroid/view/ViewGroup;", "root", "Lkotlin/Function1;", "Lcom/sumsub/sns/core/data/model/Document;", "", "callback", "Lcom/sumsub/sns/core/presentation/base/adapter/holders/SNSDocumentViewHolder;", "create", "<init>", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SNSDocumentViewHolder create(@NotNull ViewGroup viewGroup, Function1<? super Document, Unit> function1) {
            return new SNSDocumentViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.sns_layout_status_document_item, viewGroup, false), function1);
        }
    }

    public SNSDocumentViewHolder(@NotNull View view, Function1<? super Document, Unit> function1) {
        super(view);
        this.callback = function1;
    }

    /* access modifiers changed from: private */
    /* renamed from: bind$lambda-1$lambda-0  reason: not valid java name */
    public static final void m20bind$lambda1$lambda0(SNSDocumentViewHolder sNSDocumentViewHolder, SNSDocumentItem sNSDocumentItem, View view) {
        Function1<Document, Unit> function1 = sNSDocumentViewHolder.callback;
        if (function1 != null) {
            function1.invoke(((SNSDocumentViewItem) sNSDocumentItem).getTypeInfo().getDocument());
        }
    }

    public void bind(@NotNull SNSDocumentItem sNSDocumentItem, int i10) {
        if (sNSDocumentItem instanceof SNSDocumentViewItem) {
            View view = this.itemView;
            SNSStepView sNSStepView = view instanceof SNSStepView ? (SNSStepView) view : null;
            if (sNSStepView != null) {
                SNSDocumentViewItem sNSDocumentViewItem = (SNSDocumentViewItem) sNSDocumentItem;
                Spanned a10 = h.a(sNSDocumentViewItem.getTitle(), sNSStepView.getContext());
                sNSStepView.setTitle(a10);
                if (a10.length() == 0) {
                    sNSStepView.setTitle("   ");
                }
                CharSequence subtitle = sNSDocumentViewItem.getSubtitle();
                sNSStepView.setSubtitle(subtitle != null ? h.a(subtitle, sNSStepView.getContext()) : null);
                sNSStepView.setIconStart(sNSDocumentViewItem.resolveIcon(sNSStepView.getContext()));
                SNSStepStateKt.setSnsStepState(sNSStepView, sNSDocumentViewItem.getState());
                sNSStepView.setIconEnd((Drawable) null);
                if (sNSDocumentViewItem.isClickable()) {
                    this.itemView.setOnClickListener(new a(this, sNSDocumentItem));
                    sNSStepView.setIconEnd(b0.f33428a.getIconHandler().onResolveIcon(sNSStepView.getContext(), SNSIconHandler.SNSCommonIcons.MORE.getImageName()));
                }
            }
        }
    }
}

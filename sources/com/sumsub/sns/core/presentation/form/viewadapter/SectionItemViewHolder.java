package com.sumsub.sns.core.presentation.form.viewadapter;

import android.content.Context;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.data.source.applicant.remote.g;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSectionView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0014¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/viewadapter/SectionItemViewHolder;", "Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemViewHolder;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataSectionView;", "itemView", "(Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataSectionView;)V", "onBind", "", "view", "item", "itemCount", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SectionItemViewHolder extends FormItemViewHolder<FormItem, SNSApplicantDataSectionView> {
    public SectionItemViewHolder(@NotNull SNSApplicantDataSectionView sNSApplicantDataSectionView) {
        super(sNSApplicantDataSectionView);
    }

    /* access modifiers changed from: protected */
    public void onBind(@NotNull SNSApplicantDataSectionView sNSApplicantDataSectionView, @NotNull FormItem formItem, int i10) {
        g item = formItem.getItem();
        Context context = sNSApplicantDataSectionView.getContext();
        String l10 = item.l();
        sNSApplicantDataSectionView.setDescription(l10 != null ? h.a((CharSequence) l10, context) : null);
    }
}

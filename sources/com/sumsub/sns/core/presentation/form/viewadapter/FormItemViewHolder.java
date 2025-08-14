package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.presentation.base.adapter.SNSBaseRecyclerViewHolder;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBaseFieldView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b \u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0002\u0010\u0007J\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J%\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0010H$¢\u0006\u0002\u0010\u0014R\u0013\u0010\b\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemViewHolder;", "T", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "V", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSBaseRecyclerViewHolder;", "itemView", "(Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;)V", "formItemView", "getFormItemView", "()Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "bind", "", "item", "itemCount", "", "(Lcom/sumsub/sns/core/presentation/form/model/FormItem;I)V", "onBind", "view", "(Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;Lcom/sumsub/sns/core/presentation/form/model/FormItem;I)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class FormItemViewHolder<T extends FormItem, V extends SNSApplicantDataBaseFieldView> extends SNSBaseRecyclerViewHolder<T> {
    @NotNull
    private final V formItemView;

    public FormItemViewHolder(@NotNull V v10) {
        super(v10);
        this.formItemView = v10;
    }

    @NotNull
    public final V getFormItemView() {
        return this.formItemView;
    }

    /* access modifiers changed from: protected */
    public abstract void onBind(@NotNull V v10, @NotNull T t10, int i10);

    public final void bind(@NotNull T t10, int i10) {
        onBind(this.formItemView, t10, i10);
    }
}

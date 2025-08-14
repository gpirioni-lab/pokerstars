package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.FormItemViewUtilsKt;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionFieldView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$e$a$a;", "it", "", "invoke", "(Lcom/sumsub/sns/core/data/model/h$e$a$a;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class SelectDropdownItemViewHolder$onBind$1 extends t implements Function1<h.e.a.C0552a, Unit> {
    final /* synthetic */ FormItem.SelectDropdown $item;
    final /* synthetic */ SNSApplicantDataSelectionFieldView $view;
    final /* synthetic */ SelectDropdownItemViewHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SelectDropdownItemViewHolder$onBind$1(SelectDropdownItemViewHolder selectDropdownItemViewHolder, FormItem.SelectDropdown selectDropdown, SNSApplicantDataSelectionFieldView sNSApplicantDataSelectionFieldView) {
        super(1);
        this.this$0 = selectDropdownItemViewHolder;
        this.$item = selectDropdown;
        this.$view = sNSApplicantDataSelectionFieldView;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((h.e.a.C0552a) obj);
        return Unit.f39065a;
    }

    public final void invoke(@NotNull h.e.a.C0552a aVar) {
        FormFieldCallback callback = this.this$0.getCallback();
        if (callback != null) {
            FormItem.SelectDropdown selectDropdown = this.$item;
            callback.onValueChanged(selectDropdown, FormItemViewUtilsKt.getValueForItem(this.$view, selectDropdown));
        }
    }
}

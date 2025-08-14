package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.source.applicant.remote.m;
import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionFieldView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0014R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/viewadapter/SelectDropdownItemViewHolder;", "Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemViewHolder;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$SelectDropdown;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataSelectionFieldView;", "view", "item", "", "itemCount", "", "onBind", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "callback", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "getCallback", "()Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "setCallback", "(Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;)V", "itemView", "<init>", "(Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataSelectionFieldView;Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SelectDropdownItemViewHolder extends FormItemViewHolder<FormItem.SelectDropdown, SNSApplicantDataSelectionFieldView> {
    private FormFieldCallback callback;

    public SelectDropdownItemViewHolder(@NotNull SNSApplicantDataSelectionFieldView sNSApplicantDataSelectionFieldView, FormFieldCallback formFieldCallback) {
        super(sNSApplicantDataSelectionFieldView);
        this.callback = formFieldCallback;
    }

    public final FormFieldCallback getCallback() {
        return this.callback;
    }

    /* access modifiers changed from: protected */
    public void onBind(@NotNull SNSApplicantDataSelectionFieldView sNSApplicantDataSelectionFieldView, @NotNull FormItem.SelectDropdown selectDropdown, int i10) {
        List list;
        List<m> r10 = selectDropdown.getItem().r();
        if (r10 != null) {
            list = new ArrayList(s.u(r10, 10));
            int i11 = 0;
            for (T next : r10) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.t();
                }
                m mVar = (m) next;
                String e10 = mVar.e();
                if (e10 == null) {
                    e10 = String.valueOf(i11);
                }
                String c10 = mVar.c();
                if (c10 == null) {
                    c10 = String.valueOf(i11);
                }
                list.add(new h.e.a.C0552a(e10, c10));
                i11 = i12;
            }
        } else {
            list = r.j();
        }
        sNSApplicantDataSelectionFieldView.setItems(list);
        sNSApplicantDataSelectionFieldView.setOnSelectedCallback(new SelectDropdownItemViewHolder$onBind$1(this, selectDropdown, sNSApplicantDataSelectionFieldView));
    }
}

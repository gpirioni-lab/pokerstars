package com.sumsub.sns.core.presentation.form.viewadapter;

import android.text.InputFilter;
import android.widget.EditText;
import com.sumsub.sns.core.data.model.o;
import com.sumsub.sns.core.data.source.applicant.remote.g;
import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.presentation.form.model.QuestionnaireResponseExtensionsKt;
import com.sumsub.sns.core.widget.SNSTextInputEditText;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBaseFieldView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0014R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/viewadapter/DefaultFormItemViewHolder;", "Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemViewHolder;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "view", "item", "", "itemCount", "", "onBind", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "callback", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "getCallback", "()Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "setCallback", "(Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;)V", "boundItem", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "itemView", "<init>", "(Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class DefaultFormItemViewHolder extends FormItemViewHolder<FormItem, SNSApplicantDataBaseFieldView> {
    private FormItem boundItem;
    private FormFieldCallback callback;

    public DefaultFormItemViewHolder(@NotNull SNSApplicantDataBaseFieldView sNSApplicantDataBaseFieldView, FormFieldCallback formFieldCallback) {
        super(sNSApplicantDataBaseFieldView);
        this.callback = formFieldCallback;
    }

    public final FormFieldCallback getCallback() {
        return this.callback;
    }

    /* access modifiers changed from: protected */
    public void onBind(@NotNull SNSApplicantDataBaseFieldView sNSApplicantDataBaseFieldView, @NotNull FormItem formItem, int i10) {
        SNSTextInputEditText sNSTextInputEditText;
        this.boundItem = formItem;
        g item = formItem.getItem();
        o fieldFormat = QuestionnaireResponseExtensionsKt.getFieldFormat(item);
        if (fieldFormat instanceof o.g) {
            InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(((o.g) fieldFormat).a())};
            EditText editText = sNSApplicantDataBaseFieldView.getEditText();
            if (editText != null) {
                editText.setFilters(inputFilterArr);
            }
        }
        EditText editText2 = sNSApplicantDataBaseFieldView.getEditText();
        if (editText2 != null) {
            editText2.setInputType(QuestionnaireResponseExtensionsKt.getInputType(item));
        }
        sNSApplicantDataBaseFieldView.setTextChangedCallback(new DefaultFormItemViewHolder$onBind$1(this, formItem));
        if (formItem instanceof FormItem.Text) {
            EditText editText3 = sNSApplicantDataBaseFieldView.getEditText();
            if (editText3 instanceof SNSTextInputEditText) {
                sNSTextInputEditText = (SNSTextInputEditText) editText3;
            } else {
                sNSTextInputEditText = null;
            }
            if (sNSTextInputEditText != null) {
                sNSTextInputEditText.setMasks(((FormItem.Text) formItem).getMasks());
            }
        }
    }
}

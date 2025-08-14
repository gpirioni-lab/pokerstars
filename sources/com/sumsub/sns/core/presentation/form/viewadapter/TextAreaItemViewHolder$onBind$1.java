package com.sumsub.sns.core.presentation.form.viewadapter;

import android.text.Editable;
import android.widget.EditText;
import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.FormItemViewUtilsKt;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataTextAreaFieldView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class TextAreaItemViewHolder$onBind$1 extends t implements Function1<String, Unit> {
    final /* synthetic */ FormItem.TextArea $item;
    final /* synthetic */ SNSApplicantDataTextAreaFieldView $view;
    final /* synthetic */ TextAreaItemViewHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TextAreaItemViewHolder$onBind$1(SNSApplicantDataTextAreaFieldView sNSApplicantDataTextAreaFieldView, TextAreaItemViewHolder textAreaItemViewHolder, FormItem.TextArea textArea) {
        super(1);
        this.$view = sNSApplicantDataTextAreaFieldView;
        this.this$0 = textAreaItemViewHolder;
        this.$item = textArea;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.f39065a;
    }

    public final void invoke(String str) {
        FormFieldCallback callback;
        EditText editText = this.$view.getEditText();
        Editable text = editText != null ? editText.getText() : null;
        if (!(text == null || text.length() == 0) && (callback = this.this$0.getCallback()) != null) {
            callback.check(this.$item);
        }
        FormFieldCallback callback2 = this.this$0.getCallback();
        if (callback2 != null) {
            FormItem.TextArea textArea = this.$item;
            callback2.onValueChanged(textArea, FormItemViewUtilsKt.getValueForItem(this.$view, textArea));
        }
    }
}

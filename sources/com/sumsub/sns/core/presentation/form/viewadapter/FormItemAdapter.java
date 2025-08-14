package com.sumsub.sns.core.presentation.form.viewadapter;

import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.sumsub.sns.core.presentation.base.adapter.SNSBaseRecyclerAdapter;
import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.FormItemValueProvider;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.SNSApplicantDataFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBaseFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBoolFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataCalendarFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataDateTimeFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataDescriptionView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataMutilselectFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataRadioGroupView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSectionView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionCountryFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSubtitleView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataTextAreaFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataTitleView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u00050\u0001B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J(\u0010\u0015\u001a\u00020\u00162\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J(\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R(\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemAdapter;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSBaseRecyclerAdapter;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemViewHolder;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "Lcom/sumsub/sns/core/presentation/form/viewadapter/ItemViewHolder;", "valueProvider", "Lcom/sumsub/sns/core/presentation/form/FormItemValueProvider;", "(Lcom/sumsub/sns/core/presentation/form/FormItemValueProvider;)V", "_callbackProxy", "Lcom/sumsub/sns/core/presentation/form/viewadapter/CallbackProxy;", "value", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "callback", "getCallback", "()Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "setCallback", "(Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;)V", "getItemViewType", "", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FormItemAdapter extends SNSBaseRecyclerAdapter<FormItem, FormItemViewHolder<FormItem, SNSApplicantDataBaseFieldView>> {
    private CallbackProxy _callbackProxy;
    @NotNull
    private final FormItemValueProvider valueProvider;

    public FormItemAdapter(@NotNull FormItemValueProvider formItemValueProvider) {
        this.valueProvider = formItemValueProvider;
    }

    public final FormFieldCallback getCallback() {
        CallbackProxy callbackProxy = this._callbackProxy;
        if (callbackProxy != null) {
            return callbackProxy.getCallback();
        }
        return null;
    }

    public int getItemViewType(int i10) {
        return FormItemAdapterKt.asViewType((FormItem) getItem(i10));
    }

    public final void setCallback(FormFieldCallback formFieldCallback) {
        this._callbackProxy = null;
        if (formFieldCallback != null) {
            this._callbackProxy = new CallbackProxy(formFieldCallback);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0086, code lost:
        if (r1 != false) goto L_0x0088;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.form.viewadapter.FormItemViewHolder<com.sumsub.sns.core.presentation.form.model.FormItem, com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBaseFieldView> r6, int r7) {
        /*
            r5 = this;
            com.sumsub.sns.core.presentation.form.viewadapter.CallbackProxy r0 = r5._callbackProxy
            r1 = 1
            if (r0 != 0) goto L_0x0006
            goto L_0x0009
        L_0x0006:
            r0.setDisabledCallbacks(r1)
        L_0x0009:
            java.lang.Object r7 = r5.getItem(r7)
            if (r7 == 0) goto L_0x00aa
            com.sumsub.sns.core.presentation.form.model.FormItem r7 = (com.sumsub.sns.core.presentation.form.model.FormItem) r7
            int r0 = r5.getItemCount()
            r6.bind(r7, (int) r0)
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBaseFieldView r6 = r6.getFormItemView()
            android.content.Context r0 = r6.getContext()
            com.sumsub.sns.core.data.source.applicant.remote.g r2 = r7.getItem()
            java.lang.String r3 = r2.x()
            if (r3 == 0) goto L_0x003a
            android.text.Spanned r3 = com.sumsub.sns.core.common.h.a((java.lang.CharSequence) r3, (android.content.Context) r0)
            if (r3 == 0) goto L_0x003a
            boolean r4 = r7.isRequired()
            java.lang.CharSequence r3 = com.sumsub.sns.core.common.ExtensionsKt.formatRequired(r3, r0, r4)
            if (r3 != 0) goto L_0x003c
        L_0x003a:
            java.lang.String r3 = ""
        L_0x003c:
            r6.setLabel(r3)
            java.lang.String r3 = r2.l()
            if (r3 == 0) goto L_0x004a
            android.text.Spanned r0 = com.sumsub.sns.core.common.h.a((java.lang.CharSequence) r3, (android.content.Context) r0)
            goto L_0x004b
        L_0x004a:
            r0 = 0
        L_0x004b:
            r6.setExample(r0)
            boolean r0 = r7.isEnabled()
            r6.setEnabled(r0)
            java.lang.String r0 = r2.t()
            r6.setHint(r0)
            com.sumsub.sns.core.presentation.form.viewadapter.FormItemAdapter$onBindViewHolder$1 r0 = new com.sumsub.sns.core.presentation.form.viewadapter.FormItemAdapter$onBindViewHolder$1
            r0.<init>(r5, r7)
            r6.setOnLinkClicked(r0)
            com.sumsub.sns.core.presentation.form.FormItemValueProvider r0 = r5.valueProvider
            com.sumsub.sns.core.presentation.form.FormItemViewUtilsKt.setValueFromItem(r6, r7, r0)
            java.lang.CharSequence r0 = r7.getError()
            r6.setError(r0)
            boolean r0 = r7 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.Text
            r2 = 0
            if (r0 == 0) goto L_0x0088
            r0 = r7
            com.sumsub.sns.core.presentation.form.model.FormItem$Text r0 = (com.sumsub.sns.core.presentation.form.model.FormItem.Text) r0
            java.util.List r0 = r0.getMasks()
            if (r0 == 0) goto L_0x0086
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0085
            goto L_0x0086
        L_0x0085:
            r1 = 0
        L_0x0086:
            if (r1 == 0) goto L_0x00a1
        L_0x0088:
            com.sumsub.sns.core.data.source.applicant.remote.g r7 = r7.getItem()
            java.lang.String r7 = r7.n()
            if (r7 == 0) goto L_0x00a1
            com.sumsub.sns.core.data.model.o$e r0 = com.sumsub.sns.core.data.model.o.Companion
            com.sumsub.sns.core.data.model.o r7 = r0.a(r7)
            if (r7 == 0) goto L_0x00a1
            android.widget.EditText r6 = r6.getEditText()
            com.sumsub.sns.core.presentation.util.ApplicantDataFieldFormatUtilsKt.applyToEditText(r7, r6)
        L_0x00a1:
            com.sumsub.sns.core.presentation.form.viewadapter.CallbackProxy r6 = r5._callbackProxy
            if (r6 != 0) goto L_0x00a6
            goto L_0x00a9
        L_0x00a6:
            r6.setDisabledCallbacks(r2)
        L_0x00a9:
            return
        L_0x00aa:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Required value was null."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.viewadapter.FormItemAdapter.onBindViewHolder(com.sumsub.sns.core.presentation.form.viewadapter.FormItemViewHolder, int):void");
    }

    @NotNull
    public FormItemViewHolder<FormItem, SNSApplicantDataBaseFieldView> onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        FormItemViewHolder<FormItem, SNSApplicantDataBaseFieldView> formItemViewHolder;
        switch (i10) {
            case 0:
                formItemViewHolder = new TitleViewHolder(new SNSApplicantDataTitleView(viewGroup.getContext()));
                break;
            case 1:
                formItemViewHolder = new SubtitleViewHolder(new SNSApplicantDataSubtitleView(viewGroup.getContext()));
                break;
            case 2:
                formItemViewHolder = new DescriptionViewHolder(new SNSApplicantDataDescriptionView(viewGroup.getContext()));
                break;
            case 4:
                formItemViewHolder = new SectionItemViewHolder(new SNSApplicantDataSectionView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null));
                break;
            case 5:
                formItemViewHolder = new DefaultFormItemViewHolder(new SNSApplicantDataFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 6:
                formItemViewHolder = new CalendarItemViewHolder(new SNSApplicantDataCalendarFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 7:
                formItemViewHolder = new TextAreaItemViewHolder(new SNSApplicantDataTextAreaFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 8:
                formItemViewHolder = new BoolItemViewHolder(new SNSApplicantDataBoolFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 9:
                formItemViewHolder = new DateTimeItemViewHolder(new SNSApplicantDataDateTimeFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 10:
                formItemViewHolder = new PhoneItemViewHolder(new SNSApplicantDataPhoneFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 11:
                formItemViewHolder = new CountrySelectItemViewHolder(new SNSApplicantDataSelectionCountryFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 12:
                formItemViewHolder = new SelectionItemViewHolder(new SNSApplicantDataRadioGroupView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 13:
                formItemViewHolder = new SelectDropdownItemViewHolder(new SNSApplicantDataSelectionFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 14:
                formItemViewHolder = new MultiselectItemViewHolder(new SNSApplicantDataMutilselectFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 15:
                formItemViewHolder = new FileItemViewHolder(new SNSApplicantDataFileFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            case 16:
                formItemViewHolder = new MultiFileItemViewHolder(new SNSApplicantDataFileFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
            default:
                formItemViewHolder = new DefaultFormItemViewHolder(new SNSApplicantDataFieldView(viewGroup.getContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null), this._callbackProxy);
                break;
        }
        formItemViewHolder.itemView.setLayoutParams(new RecyclerView.q(-1, -2));
        return formItemViewHolder;
    }
}

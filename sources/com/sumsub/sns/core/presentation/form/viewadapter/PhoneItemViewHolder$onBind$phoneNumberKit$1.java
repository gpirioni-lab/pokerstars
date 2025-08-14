package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/sumsub/sns/core/presentation/form/viewadapter/PhoneItemViewHolder$onBind$phoneNumberKit$1", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit$ValidationListener;", "onValidate", "", "isValid", "", "isBlank", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PhoneItemViewHolder$onBind$phoneNumberKit$1 implements PhoneNumberKit.ValidationListener {
    final /* synthetic */ FormItem.Phone $item;
    final /* synthetic */ PhoneItemViewHolder this$0;

    PhoneItemViewHolder$onBind$phoneNumberKit$1(PhoneItemViewHolder phoneItemViewHolder, FormItem.Phone phone) {
        this.this$0 = phoneItemViewHolder;
        this.$item = phone;
    }

    public void onValidate(boolean z10, boolean z11) {
        FormFieldCallback callback = this.this$0.getCallback();
        if (callback != null) {
            callback.onValidatePhone(this.$item, z10, z11);
        }
    }
}

package com.sumsub.sns.core.widget.autocompletePhone.bottomsheet;

import android.os.Bundle;
import androidx.fragment.app.z;
import com.sumsub.sns.core.widget.autocompletePhone.bottomsheet.SNSPickerDialog;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import th.d;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$internalPickerCallback$1", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$PickerCallBack;", "onItemSelected", "", "item", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$Item;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSPickerDialog$internalPickerCallback$1 implements SNSPickerDialog.PickerCallBack {
    final /* synthetic */ SNSPickerDialog this$0;

    SNSPickerDialog$internalPickerCallback$1(SNSPickerDialog sNSPickerDialog) {
        this.this$0 = sNSPickerDialog;
    }

    public /* synthetic */ void onCancel() {
        d.a(this);
    }

    public /* synthetic */ void onDialogClose() {
        d.b(this);
    }

    public /* synthetic */ void onDismiss() {
        d.c(this);
    }

    public void onItemSelected(@NotNull SNSPickerDialog.Item item) {
        String str;
        Bundle arguments = this.this$0.getArguments();
        String str2 = null;
        if (arguments != null) {
            str = arguments.getString("extra_request_key");
        } else {
            str = null;
        }
        Bundle arguments2 = this.this$0.getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("EXTRA_RESULT_KEY");
        }
        if (str == null || str2 == null) {
            SNSPickerDialog.PickerCallBack pickerCallBack = this.this$0.getPickerCallBack();
            if (pickerCallBack != null) {
                pickerCallBack.onItemSelected(item);
            }
        } else {
            SNSPickerDialog sNSPickerDialog = this.this$0;
            Bundle bundle = new Bundle();
            bundle.putParcelable(str2, item);
            Unit unit = Unit.f39065a;
            z.c(sNSPickerDialog, str, bundle);
        }
        SNSPickerDialog.PickerCallBack pickerCallBack2 = this.this$0.getPickerCallBack();
        if (pickerCallBack2 != null) {
            pickerCallBack2.onDialogClose();
        }
        this.this$0.dismiss();
    }
}

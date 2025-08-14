package th;

import android.view.View;
import com.sumsub.sns.core.widget.autocompletePhone.bottomsheet.SNSPickerDialog;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSPickerDialog f39973a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SNSPickerDialog.Item f39974b;

    public /* synthetic */ c(SNSPickerDialog sNSPickerDialog, SNSPickerDialog.Item item) {
        this.f39973a = sNSPickerDialog;
        this.f39974b = item;
    }

    public final void onClick(View view) {
        SNSPickerDialog.m57bindItemViewHolder$lambda10(this.f39973a, this.f39974b, view);
    }
}

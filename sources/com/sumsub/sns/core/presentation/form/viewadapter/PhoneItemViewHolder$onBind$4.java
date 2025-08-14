package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class PhoneItemViewHolder$onBind$4 extends t implements Function0<Unit> {
    final /* synthetic */ PhoneNumberKit $phoneNumberKit;
    final /* synthetic */ PhoneItemViewHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PhoneItemViewHolder$onBind$4(PhoneNumberKit phoneNumberKit, PhoneItemViewHolder phoneItemViewHolder) {
        super(0);
        this.$phoneNumberKit = phoneNumberKit;
        this.this$0 = phoneItemViewHolder;
    }

    public final void invoke() {
        this.$phoneNumberKit.detach(this.this$0.getContext());
    }
}

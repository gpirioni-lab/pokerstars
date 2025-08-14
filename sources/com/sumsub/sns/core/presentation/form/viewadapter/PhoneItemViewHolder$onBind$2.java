package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class PhoneItemViewHolder$onBind$2 extends t implements Function0<Boolean> {
    final /* synthetic */ PhoneNumberKit $phoneNumberKit;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PhoneItemViewHolder$onBind$2(PhoneNumberKit phoneNumberKit) {
        super(0);
        this.$phoneNumberKit = phoneNumberKit;
    }

    @NotNull
    public final Boolean invoke() {
        return Boolean.valueOf(this.$phoneNumberKit.isValid());
    }
}

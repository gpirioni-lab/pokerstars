package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "value", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class PhoneItemViewHolder$onBind$1 extends t implements Function1<String, String> {
    final /* synthetic */ PhoneNumberKit $phoneNumberKit;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PhoneItemViewHolder$onBind$1(PhoneNumberKit phoneNumberKit) {
        super(1);
        this.$phoneNumberKit = phoneNumberKit;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r2 = r0.a(r2);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String invoke(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit r0 = r1.$phoneNumberKit
            com.sumsub.sns.core.data.model.remote.c r0 = r0.getMask()
            if (r0 == 0) goto L_0x000e
            java.lang.String r2 = r0.a(r2)
            if (r2 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r2 = ""
        L_0x0010:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.viewadapter.PhoneItemViewHolder$onBind$1.invoke(java.lang.String):java.lang.String");
    }
}

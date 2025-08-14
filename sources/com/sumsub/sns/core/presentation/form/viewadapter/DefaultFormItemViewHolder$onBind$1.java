package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.FormItemViewUtilsKt;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class DefaultFormItemViewHolder$onBind$1 extends t implements Function1<String, Unit> {
    final /* synthetic */ FormItem $item;
    final /* synthetic */ DefaultFormItemViewHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DefaultFormItemViewHolder$onBind$1(DefaultFormItemViewHolder defaultFormItemViewHolder, FormItem formItem) {
        super(1);
        this.this$0 = defaultFormItemViewHolder;
        this.$item = formItem;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.f39065a;
    }

    public final void invoke(String str) {
        FormFieldCallback callback;
        FormFieldCallback callback2 = this.this$0.getCallback();
        if (callback2 != null) {
            callback2.onValueChanged(this.$item, FormItemViewUtilsKt.getValueForItem(this.this$0.getFormItemView(), this.$item));
        }
        if (!(str == null || str.length() == 0) && (callback = this.this$0.getCallback()) != null) {
            callback.check(this.$item);
        }
    }
}

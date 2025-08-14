package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class FileItemViewHolder$onBind$1 extends t implements Function0<Unit> {
    final /* synthetic */ FormItem.FileAttachment $item;
    final /* synthetic */ FileItemViewHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FileItemViewHolder$onBind$1(FileItemViewHolder fileItemViewHolder, FormItem.FileAttachment fileAttachment) {
        super(0);
        this.this$0 = fileItemViewHolder;
        this.$item = fileAttachment;
    }

    public final void invoke() {
        FormFieldCallback callback = this.this$0.getCallback();
        if (callback != null) {
            callback.onPickFileClick(this.$item);
        }
    }
}

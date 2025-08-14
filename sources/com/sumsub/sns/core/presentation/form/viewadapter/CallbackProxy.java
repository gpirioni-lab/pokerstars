package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007H\u0016J \u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u001a\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0016J \u0010\u0015\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013H\u0016R\u0017\u0010\u0016\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/sumsub/sns/core/presentation/form/viewadapter/CallbackProxy;", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "item", "", "check", "onPickFileClick", "", "fileId", "onDeleteFileClick", "url", "onLinkClick", "field", "", "isValid", "isBlank", "onValidatePhone", "value", "onValueChanged", "", "values", "onValuesChanged", "callback", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "getCallback", "()Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "disabledCallbacks", "Z", "getDisabledCallbacks", "()Z", "setDisabledCallbacks", "(Z)V", "<init>", "(Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
final class CallbackProxy implements FormFieldCallback {
    @NotNull
    private final FormFieldCallback callback;
    private boolean disabledCallbacks;

    public CallbackProxy(@NotNull FormFieldCallback formFieldCallback) {
        this.callback = formFieldCallback;
    }

    public void check(@NotNull FormItem formItem) {
        if (!this.disabledCallbacks) {
            this.callback.check(formItem);
        }
    }

    @NotNull
    public final FormFieldCallback getCallback() {
        return this.callback;
    }

    public void onDeleteFileClick(@NotNull FormItem formItem, @NotNull String str) {
        if (!this.disabledCallbacks) {
            this.callback.onDeleteFileClick(formItem, str);
        }
    }

    public void onLinkClick(@NotNull FormItem formItem, @NotNull String str) {
        if (!this.disabledCallbacks) {
            this.callback.onLinkClick(formItem, str);
        }
    }

    public void onPickFileClick(@NotNull FormItem formItem) {
        if (!this.disabledCallbacks) {
            this.callback.onPickFileClick(formItem);
        }
    }

    public void onValidatePhone(@NotNull FormItem formItem, boolean z10, boolean z11) {
        if (!this.disabledCallbacks) {
            this.callback.onValidatePhone(formItem, z10, z11);
        }
    }

    public void onValueChanged(@NotNull FormItem formItem, String str) {
        if (!this.disabledCallbacks) {
            this.callback.onValueChanged(formItem, str);
        }
    }

    public void onValuesChanged(@NotNull FormItem formItem, List<String> list) {
        if (!this.disabledCallbacks) {
            this.callback.onValuesChanged(formItem, list);
        }
    }

    public final void setDisabledCallbacks(boolean z10) {
        this.disabledCallbacks = z10;
    }
}

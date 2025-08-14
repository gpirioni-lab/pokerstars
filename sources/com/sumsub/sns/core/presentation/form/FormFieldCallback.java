package com.sumsub.sns.core.presentation.form;

import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J \u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016J \u0010\u0012\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0006H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "item", "", "check", "", "url", "onLinkClick", "field", "", "isValid", "isBlank", "onValidatePhone", "value", "onValueChanged", "", "values", "onValuesChanged", "onPickFileClick", "fileId", "onDeleteFileClick", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public interface FormFieldCallback {
    void check(@NotNull FormItem formItem);

    void onDeleteFileClick(@NotNull FormItem formItem, @NotNull String str);

    void onLinkClick(@NotNull FormItem formItem, @NotNull String str);

    void onPickFileClick(@NotNull FormItem formItem);

    void onValidatePhone(@NotNull FormItem formItem, boolean z10, boolean z11);

    void onValueChanged(@NotNull FormItem formItem, String str);

    void onValuesChanged(@NotNull FormItem formItem, List<String> list);
}

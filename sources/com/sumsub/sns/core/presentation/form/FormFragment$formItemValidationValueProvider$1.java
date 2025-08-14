package com.sumsub.sns.core.presentation.form;

import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/sumsub/sns/core/presentation/form/FormFragment$formItemValidationValueProvider$1", "Lcom/sumsub/sns/core/presentation/form/FormItemValueProvider;", "getValue", "", "field", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "getValues", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FormFragment$formItemValidationValueProvider$1 implements FormItemValueProvider {
    final /* synthetic */ FormFragment this$0;

    FormFragment$formItemValidationValueProvider$1(FormFragment formFragment) {
        this.this$0 = formFragment;
    }

    public String getValue(@NotNull FormItem formItem) {
        ItemValueCache access$getItemValueCache = this.this$0.getItemValueCache();
        String sectionId = formItem.getSectionId();
        String str = "";
        if (sectionId == null) {
            sectionId = str;
        }
        String p10 = formItem.getItem().p();
        if (p10 != null) {
            str = p10;
        }
        return access$getItemValueCache.valueFor(sectionId, str);
    }

    public List<String> getValues(@NotNull FormItem formItem) {
        ItemValueCache access$getItemValueCache = this.this$0.getItemValueCache();
        String sectionId = formItem.getSectionId();
        String str = "";
        if (sectionId == null) {
            sectionId = str;
        }
        String p10 = formItem.getItem().p();
        if (p10 != null) {
            str = p10;
        }
        return access$getItemValueCache.valuesFor(sectionId, str);
    }
}

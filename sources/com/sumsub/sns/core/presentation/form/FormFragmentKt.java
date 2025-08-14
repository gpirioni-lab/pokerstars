package com.sumsub.sns.core.presentation.form;

import com.sumsub.sns.core.presentation.form.model.FormItem;
import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008BX\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/presentation/form/FieldId;", "getFieldId", "(Lcom/sumsub/sns/core/presentation/form/model/FormItem;)Lcom/sumsub/sns/core/presentation/form/FieldId;", "fieldId", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class FormFragmentKt {
    /* access modifiers changed from: private */
    public static final FieldId getFieldId(FormItem formItem) {
        String sectionId = formItem.getSectionId();
        String str = "";
        if (sectionId == null) {
            sectionId = str;
        }
        String p10 = formItem.getItem().p();
        if (p10 != null) {
            str = p10;
        }
        return new FieldId(sectionId, str);
    }
}

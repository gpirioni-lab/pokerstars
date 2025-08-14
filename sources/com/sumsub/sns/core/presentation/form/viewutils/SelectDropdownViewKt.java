package com.sumsub.sns.core.presentation.form.viewutils;

import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionFieldView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataSelectionFieldView;", "", "aValue", "", "setValueFromItem", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class SelectDropdownViewKt {
    public static final void setValueFromItem(@NotNull SNSApplicantDataSelectionFieldView sNSApplicantDataSelectionFieldView, String str) {
        T t10;
        Iterator<T> it = sNSApplicantDataSelectionFieldView.getItems().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((h.e.a.C0552a) t10).c(), str)) {
                break;
            }
        }
        sNSApplicantDataSelectionFieldView.setSelectedItem((h.e.a.C0552a) t10);
    }
}

package com.sumsub.sns.core.presentation.form.viewutils;

import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.source.applicant.remote.m;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataMutilselectFieldView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\"\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataMutilselectFieldView;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$MultiSelect;", "item", "", "", "aValues", "", "setValuesFromQuestionnaire", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class MultiselectViewKt {
    public static final void setValuesFromQuestionnaire(@NotNull SNSApplicantDataMutilselectFieldView sNSApplicantDataMutilselectFieldView, @NotNull FormItem.MultiSelect multiSelect, List<String> list) {
        h.e.a.C0552a aVar;
        T t10;
        List<m> r10 = multiSelect.getItem().r();
        if (r10 != null && list != null && sNSApplicantDataMutilselectFieldView != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                Iterator<T> it = r10.iterator();
                while (true) {
                    aVar = null;
                    if (!it.hasNext()) {
                        t10 = null;
                        break;
                    }
                    t10 = it.next();
                    if (Intrinsics.a(str, ((m) t10).e())) {
                        break;
                    }
                }
                m mVar = (m) t10;
                if (mVar != null) {
                    String e10 = mVar.e();
                    String str2 = "";
                    if (e10 == null) {
                        e10 = str2;
                    }
                    String c10 = mVar.c();
                    if (c10 != null) {
                        str2 = c10;
                    }
                    aVar = new h.e.a.C0552a(e10, str2);
                }
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            }
            sNSApplicantDataMutilselectFieldView.setSelectedItems(arrayList);
        }
    }
}

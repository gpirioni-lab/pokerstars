package com.sumsub.sns.core.presentation.form.viewutils;

import com.sumsub.sns.core.data.model.o;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.presentation.form.model.QuestionnaireResponseExtensionsKt;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\"\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u001a\u0012\u0010\n\u001a\u00020\t*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataFileFieldView;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$MultiFileAttachments;", "item", "", "", "aValues", "", "setValuesFromQuestionnaire", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "", "isRequired", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class MultiFileAttachmentViewKt {
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean isRequired(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBaseFieldView r8, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.form.model.FormItem.MultiFileAttachments r9) {
        /*
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView r8 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView) r8
            java.util.List r8 = r8.getFiles()
            boolean r8 = r8.isEmpty()
            r0 = 1
            r8 = r8 ^ r0
            com.sumsub.sns.core.data.source.applicant.remote.g r1 = r9.getItem()
            com.sumsub.sns.core.data.model.o r1 = com.sumsub.sns.core.presentation.form.model.QuestionnaireResponseExtensionsKt.getFieldFormat(r1)
            r2 = 0
            if (r1 == 0) goto L_0x0045
            boolean r3 = r1 instanceof com.sumsub.sns.core.data.model.o.d
            if (r3 == 0) goto L_0x002b
            r3 = r1
            com.sumsub.sns.core.data.model.o$d r3 = (com.sumsub.sns.core.data.model.o.d) r3
            com.sumsub.sns.core.data.source.applicant.remote.f r3 = r3.a()
            double r3 = r3.d()
            int r3 = (int) r3
            if (r3 <= 0) goto L_0x002b
            r3 = 1
            goto L_0x002c
        L_0x002b:
            r3 = 0
        L_0x002c:
            boolean r4 = r1 instanceof com.sumsub.sns.core.data.model.o.j
            if (r4 == 0) goto L_0x003e
            com.sumsub.sns.core.data.model.o$j r1 = (com.sumsub.sns.core.data.model.o.j) r1
            double r4 = r1.a()
            r6 = 0
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 <= 0) goto L_0x003e
            r1 = 1
            goto L_0x003f
        L_0x003e:
            r1 = 0
        L_0x003f:
            if (r3 != 0) goto L_0x0043
            if (r1 == 0) goto L_0x0045
        L_0x0043:
            r1 = 1
            goto L_0x0046
        L_0x0045:
            r1 = 0
        L_0x0046:
            boolean r9 = r9.isRequired()
            if (r9 != 0) goto L_0x0052
            if (r8 == 0) goto L_0x0051
            if (r1 == 0) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r0 = 0
        L_0x0052:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.viewutils.MultiFileAttachmentViewKt.isRequired(com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBaseFieldView, com.sumsub.sns.core.presentation.form.model.FormItem$MultiFileAttachments):boolean");
    }

    public static final void setValuesFromQuestionnaire(@NotNull SNSApplicantDataFileFieldView sNSApplicantDataFileFieldView, @NotNull FormItem.MultiFileAttachments multiFileAttachments, List<String> list) {
        int i10;
        List<String> list2;
        if (sNSApplicantDataFileFieldView != null) {
            boolean z10 = true;
            if (list != null) {
                if (!list.isEmpty()) {
                    list2 = list;
                } else {
                    list2 = null;
                }
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList(s.u(list2, 10));
                    for (String str : list2) {
                        arrayList.add(new SNSApplicantDataFileFieldView.Attachment(str, str));
                    }
                    sNSApplicantDataFileFieldView.setFiles(arrayList);
                }
            }
            if (list == null) {
                sNSApplicantDataFileFieldView.setFiles(r.j());
            }
            o fieldFormat = QuestionnaireResponseExtensionsKt.getFieldFormat(multiFileAttachments.getItem());
            if (fieldFormat instanceof o.h) {
                i10 = c.a(((o.h) fieldFormat).a() - ((double) sNSApplicantDataFileFieldView.getFiles().size()));
            } else if (fieldFormat instanceof o.d) {
                i10 = c.a(((o.d) fieldFormat).a().c() - ((double) sNSApplicantDataFileFieldView.getFiles().size()));
            } else {
                i10 = Integer.MAX_VALUE;
            }
            if (i10 <= 0) {
                z10 = false;
            }
            sNSApplicantDataFileFieldView.setShowPickFile(z10);
        }
    }
}

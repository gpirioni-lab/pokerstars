package com.sumsub.sns.core.presentation.form.model;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0018\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0000¨\u0006\u0005"}, d2 = {"parseStatements", "", "Lcom/sumsub/sns/core/presentation/form/model/CheckCondition;", "condition", "", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ConditionsKt {
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x002e A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List<com.sumsub.sns.core.presentation.form.model.CheckCondition> parseStatements(java.lang.String r13) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 1
            r2 = 2
            r3 = 0
            r4 = 0
            if (r13 == 0) goto L_0x0027
            java.lang.String[] r6 = new java.lang.String[r2]
            com.sumsub.sns.core.presentation.form.model.Logic r5 = com.sumsub.sns.core.presentation.form.model.Logic.OR
            java.lang.String r5 = r5.getRawValue()
            r6[r3] = r5
            com.sumsub.sns.core.presentation.form.model.Logic r5 = com.sumsub.sns.core.presentation.form.model.Logic.AND
            java.lang.String r5 = r5.getRawValue()
            r6[r1] = r5
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            r5 = r13
            java.util.List r13 = kotlin.text.s.O0(r5, r6, r7, r8, r9, r10)
            goto L_0x0028
        L_0x0027:
            r13 = r4
        L_0x0028:
            if (r13 == 0) goto L_0x00f2
            java.util.Iterator r13 = r13.iterator()
        L_0x002e:
            boolean r5 = r13.hasNext()
            if (r5 == 0) goto L_0x00f2
            java.lang.Object r5 = r13.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = "!="
            boolean r7 = kotlin.text.s.W(r5, r6, r3, r2, r4)
            java.lang.String r12 = "."
            if (r7 == 0) goto L_0x0083
            java.lang.String[] r7 = new java.lang.String[]{r6}
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            r6 = r5
            java.util.List r6 = kotlin.text.s.O0(r6, r7, r8, r9, r10, r11)
            java.lang.Object r7 = r6.get(r3)
            java.lang.String r7 = (java.lang.String) r7
            com.sumsub.sns.core.data.source.applicant.remote.h r7 = com.sumsub.sns.core.data.source.applicant.remote.i.a(r7, r12)
            if (r7 == 0) goto L_0x0081
            com.sumsub.sns.core.presentation.form.model.CheckCondition$NotEqualCheck r8 = new com.sumsub.sns.core.presentation.form.model.CheckCondition$NotEqualCheck
            java.lang.String r9 = r7.c()
            java.lang.CharSequence r9 = kotlin.text.s.n1(r9)
            java.lang.String r9 = r9.toString()
            java.lang.String r7 = r7.d()
            java.lang.CharSequence r7 = kotlin.text.s.n1(r7)
            java.lang.String r7 = r7.toString()
            java.lang.Object r6 = r6.get(r1)
            java.lang.String r6 = (java.lang.String) r6
            r8.<init>(r5, r9, r7, r6)
            goto L_0x00eb
        L_0x0081:
            r8 = r4
            goto L_0x00eb
        L_0x0083:
            java.lang.String r6 = "="
            boolean r7 = kotlin.text.s.W(r5, r6, r3, r2, r4)
            if (r7 == 0) goto L_0x00c8
            java.lang.String[] r7 = new java.lang.String[]{r6}
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            r6 = r5
            java.util.List r6 = kotlin.text.s.O0(r6, r7, r8, r9, r10, r11)
            java.lang.Object r7 = r6.get(r3)
            java.lang.String r7 = (java.lang.String) r7
            com.sumsub.sns.core.data.source.applicant.remote.h r7 = com.sumsub.sns.core.data.source.applicant.remote.i.a(r7, r12)
            if (r7 == 0) goto L_0x0081
            com.sumsub.sns.core.presentation.form.model.CheckCondition$EqualCheck r8 = new com.sumsub.sns.core.presentation.form.model.CheckCondition$EqualCheck
            java.lang.String r9 = r7.c()
            java.lang.CharSequence r9 = kotlin.text.s.n1(r9)
            java.lang.String r9 = r9.toString()
            java.lang.String r7 = r7.d()
            java.lang.CharSequence r7 = kotlin.text.s.n1(r7)
            java.lang.String r7 = r7.toString()
            java.lang.Object r6 = r6.get(r1)
            java.lang.String r6 = (java.lang.String) r6
            r8.<init>(r5, r9, r7, r6)
            goto L_0x00eb
        L_0x00c8:
            com.sumsub.sns.core.data.source.applicant.remote.h r6 = com.sumsub.sns.core.data.source.applicant.remote.i.a(r5, r12)
            if (r6 == 0) goto L_0x0081
            com.sumsub.sns.core.presentation.form.model.CheckCondition$ExistsCheck r8 = new com.sumsub.sns.core.presentation.form.model.CheckCondition$ExistsCheck
            java.lang.String r7 = r6.c()
            java.lang.CharSequence r7 = kotlin.text.s.n1(r7)
            java.lang.String r7 = r7.toString()
            java.lang.String r6 = r6.d()
            java.lang.CharSequence r6 = kotlin.text.s.n1(r6)
            java.lang.String r6 = r6.toString()
            r8.<init>(r5, r7, r6)
        L_0x00eb:
            if (r8 == 0) goto L_0x002e
            r0.add(r8)
            goto L_0x002e
        L_0x00f2:
            java.util.List r13 = kotlin.collections.z.T0(r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.model.ConditionsKt.parseStatements(java.lang.String):java.util.List");
    }
}

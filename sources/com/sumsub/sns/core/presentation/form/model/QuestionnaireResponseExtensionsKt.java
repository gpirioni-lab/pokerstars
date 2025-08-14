package com.sumsub.sns.core.presentation.form.model;

import com.sumsub.sns.core.data.model.FieldType;
import com.sumsub.sns.core.data.model.o;
import com.sumsub.sns.core.data.source.applicant.remote.g;
import com.sumsub.sns.core.presentation.util.ApplicantDataFieldFormatUtilsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u0000\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0000\u001a\u0016\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Lcom/sumsub/sns/core/data/model/o;", "getFieldFormat", "Lcom/sumsub/sns/core/data/model/FieldType;", "typeEnum", "", "getInputType", "", "value", "Lcom/sumsub/sns/core/presentation/form/model/FieldError;", "check", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class QuestionnaireResponseExtensionsKt {
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001a, code lost:
        if (r0 != false) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.sumsub.sns.core.presentation.form.model.FieldError check(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.source.applicant.remote.g r3, java.lang.String r4) {
        /*
            java.lang.Boolean r0 = r3.v()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001d
            if (r4 == 0) goto L_0x0019
            boolean r0 = kotlin.text.r.E(r4)
            if (r0 == 0) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r0 = 0
            goto L_0x001a
        L_0x0019:
            r0 = 1
        L_0x001a:
            if (r0 == 0) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r1 = 0
        L_0x001e:
            if (r1 == 0) goto L_0x0023
            com.sumsub.sns.core.presentation.form.model.FieldError r3 = com.sumsub.sns.core.presentation.form.model.FieldError.REQUIRED
            goto L_0x0031
        L_0x0023:
            com.sumsub.sns.core.data.model.o r3 = getFieldFormat(r3)
            boolean r3 = com.sumsub.sns.core.presentation.util.ApplicantDataFieldFormatUtilsKt.checkField(r3, r4)
            if (r3 != 0) goto L_0x0030
            com.sumsub.sns.core.presentation.form.model.FieldError r3 = com.sumsub.sns.core.presentation.form.model.FieldError.NOT_VALID
            goto L_0x0031
        L_0x0030:
            r3 = 0
        L_0x0031:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.model.QuestionnaireResponseExtensionsKt.check(com.sumsub.sns.core.data.source.applicant.remote.g, java.lang.String):com.sumsub.sns.core.presentation.form.model.FieldError");
    }

    public static final o getFieldFormat(@NotNull g gVar) {
        return o.Companion.a(gVar.n());
    }

    public static final int getInputType(@NotNull g gVar) {
        Integer inputType;
        o a10 = o.Companion.a(gVar.n());
        if (a10 == null || (inputType = ApplicantDataFieldFormatUtilsKt.getInputType(a10)) == null) {
            return 1;
        }
        return inputType.intValue();
    }

    public static final FieldType typeEnum(@NotNull g gVar) {
        return FieldType.Companion.a(gVar.z());
    }
}

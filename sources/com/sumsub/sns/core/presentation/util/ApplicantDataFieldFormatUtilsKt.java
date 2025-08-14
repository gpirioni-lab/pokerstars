package com.sumsub.sns.core.presentation.util;

import android.text.InputFilter;
import android.widget.EditText;
import com.sumsub.sns.core.data.model.o;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0016\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\u001a=\u0010\n\u001a\u00020\u0001*\u0004\u0018\u00010\u00002\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/data/model/o;", "", "input", "", "checkField", "name", "isAlpha", "", "strings", "required", "getError", "(Lcom/sumsub/sns/core/data/model/o;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/String;", "Landroid/widget/EditText;", "editText", "", "applyToEditText", "(Lcom/sumsub/sns/core/data/model/o;Landroid/widget/EditText;)Lkotlin/Unit;", "", "getInputType", "(Lcom/sumsub/sns/core/data/model/o;)Ljava/lang/Integer;", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class ApplicantDataFieldFormatUtilsKt {
    public static final Unit applyToEditText(o oVar, EditText editText) {
        if (oVar instanceof o.g) {
            InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(((o.g) oVar).a())};
            if (editText != null) {
                editText.setFilters(inputFilterArr);
            }
            return Unit.f39065a;
        }
        Integer inputType = getInputType(oVar);
        if (inputType == null) {
            return null;
        }
        int intValue = inputType.intValue();
        if (editText != null) {
            editText.setInputType(intValue);
        }
        return Unit.f39065a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d1 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean checkField(com.sumsub.sns.core.data.model.o r5, java.lang.String r6) {
        /*
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L_0x00d1
            if (r6 == 0) goto L_0x000f
            boolean r2 = kotlin.text.r.E(r6)
            if (r2 == 0) goto L_0x000d
            goto L_0x000f
        L_0x000d:
            r2 = 0
            goto L_0x0010
        L_0x000f:
            r2 = 1
        L_0x0010:
            if (r2 == 0) goto L_0x0014
            goto L_0x00d1
        L_0x0014:
            boolean r2 = r5 instanceof com.sumsub.sns.core.data.model.o.a
            if (r2 == 0) goto L_0x001e
            boolean r0 = isAlpha(r6)
            goto L_0x00d2
        L_0x001e:
            boolean r2 = r5 instanceof com.sumsub.sns.core.data.model.o.d
            if (r2 == 0) goto L_0x0032
            com.sumsub.sns.core.data.model.o$d r5 = (com.sumsub.sns.core.data.model.o.d) r5
            com.sumsub.sns.core.data.source.applicant.remote.f r5 = r5.a()
            java.lang.Double r6 = kotlin.text.p.n(r6)
            boolean r0 = r5.a(r6)
            goto L_0x00d2
        L_0x0032:
            boolean r2 = r5 instanceof com.sumsub.sns.core.data.model.o.f
            if (r2 == 0) goto L_0x003e
            com.sumsub.sns.core.presentation.screen.base.b r5 = com.sumsub.sns.core.presentation.screen.base.b.f34588a
            boolean r0 = r5.a(r6)
            goto L_0x00d2
        L_0x003e:
            boolean r2 = r5 instanceof com.sumsub.sns.core.data.model.o.h
            r3 = 0
            if (r2 == 0) goto L_0x005a
            java.lang.Double r6 = kotlin.text.p.n(r6)
            if (r6 == 0) goto L_0x004e
            double r3 = r6.doubleValue()
        L_0x004e:
            com.sumsub.sns.core.data.model.o$h r5 = (com.sumsub.sns.core.data.model.o.h) r5
            double r5 = r5.a()
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 > 0) goto L_0x00d2
            goto L_0x00d1
        L_0x005a:
            boolean r2 = r5 instanceof com.sumsub.sns.core.data.model.o.j
            if (r2 == 0) goto L_0x0073
            java.lang.Double r6 = kotlin.text.p.n(r6)
            if (r6 == 0) goto L_0x0068
            double r3 = r6.doubleValue()
        L_0x0068:
            com.sumsub.sns.core.data.model.o$j r5 = (com.sumsub.sns.core.data.model.o.j) r5
            double r5 = r5.a()
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 < 0) goto L_0x00d2
            goto L_0x00d1
        L_0x0073:
            boolean r2 = r5 instanceof com.sumsub.sns.core.data.model.o.k
            if (r2 == 0) goto L_0x007c
            boolean r0 = android.text.TextUtils.isDigitsOnly(r6)
            goto L_0x00d2
        L_0x007c:
            boolean r2 = r5 instanceof com.sumsub.sns.core.data.model.o.l
            if (r2 == 0) goto L_0x0090
            kotlin.text.Regex r0 = new kotlin.text.Regex
            com.sumsub.sns.core.data.model.o$l r5 = (com.sumsub.sns.core.data.model.o.l) r5
            java.lang.String r5 = r5.a()
            r0.<init>((java.lang.String) r5)
            boolean r0 = r0.g(r6)
            goto L_0x00d2
        L_0x0090:
            boolean r2 = r5 instanceof com.sumsub.sns.core.data.model.o.m
            if (r2 == 0) goto L_0x0099
            boolean r0 = android.telephony.PhoneNumberUtils.isGlobalPhoneNumber(r6)
            goto L_0x00d2
        L_0x0099:
            boolean r2 = r5 instanceof com.sumsub.sns.core.data.model.o.g
            if (r2 == 0) goto L_0x00aa
            int r6 = r6.length()
            com.sumsub.sns.core.data.model.o$g r5 = (com.sumsub.sns.core.data.model.o.g) r5
            int r5 = r5.a()
            if (r6 > r5) goto L_0x00d2
            goto L_0x00d1
        L_0x00aa:
            boolean r2 = r5 instanceof com.sumsub.sns.core.data.model.o.i
            if (r2 == 0) goto L_0x00bb
            int r6 = r6.length()
            com.sumsub.sns.core.data.model.o$i r5 = (com.sumsub.sns.core.data.model.o.i) r5
            int r5 = r5.a()
            if (r6 < r5) goto L_0x00d2
            goto L_0x00d1
        L_0x00bb:
            boolean r0 = r5 instanceof com.sumsub.sns.core.data.model.o.c
            if (r0 == 0) goto L_0x00c0
            goto L_0x00d1
        L_0x00c0:
            boolean r5 = r5 instanceof com.sumsub.sns.core.data.model.o.b
            if (r5 == 0) goto L_0x00cb
            com.sumsub.sns.core.presentation.screen.base.b r5 = com.sumsub.sns.core.presentation.screen.base.b.f34588a
            boolean r0 = r5.a(r6)
            goto L_0x00d2
        L_0x00cb:
            sk.r r5 = new sk.r
            r5.<init>()
            throw r5
        L_0x00d1:
            r0 = 1
        L_0x00d2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.util.ApplicantDataFieldFormatUtilsKt.checkField(com.sumsub.sns.core.data.model.o, java.lang.String):boolean");
    }

    @NotNull
    public static final String getError(o oVar, @NotNull Map<String, String> map, String str, Boolean bool) {
        String str2;
        boolean z10;
        boolean z11 = false;
        if (Intrinsics.a(bool, Boolean.TRUE)) {
            if (str == null || !r.E(str)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                z11 = true;
            }
        }
        if (z11) {
            str2 = map.get("sns_quiestionnaire_field_isRequired");
            if (str2 == null) {
                return "";
            }
        } else if (checkField(oVar, str) || (str2 = map.get("sns_quiestionnaire_field_isNotValid")) == null) {
            return "";
        }
        return str2;
    }

    public static final Integer getInputType(o oVar) {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (oVar instanceof o.h) {
            z10 = true;
        } else {
            z10 = oVar instanceof o.j;
        }
        if (z10) {
            z11 = true;
        } else {
            z11 = oVar instanceof o.d;
        }
        if (!z11) {
            z12 = oVar instanceof o.k;
        }
        if (z12) {
            return 8194;
        }
        if (oVar instanceof o.f) {
            return 32;
        }
        if (oVar instanceof o.c) {
            return 8193;
        }
        if (oVar instanceof o.b) {
            return 32;
        }
        return null;
    }

    private static final boolean isAlpha(String str) {
        for (char c10 : str.toCharArray()) {
            if (!Character.isLetter(c10) && !Character.isSpaceChar(c10)) {
                return false;
            }
        }
        return true;
    }
}

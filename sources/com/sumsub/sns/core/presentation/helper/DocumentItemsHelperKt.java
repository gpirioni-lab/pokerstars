package com.sumsub.sns.core.presentation.helper;

import com.sumsub.sns.core.data.model.ApplicantStatus;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.ReviewAnswerType;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewItem;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo;
import com.sumsub.sns.core.widget.SNSStepState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u001a\"\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0010*\u00020\u00128BX\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0018\u0010\u0019\u001a\u00020\u0016*\u00020\u00028BX\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Lcom/sumsub/sns/core/data/model/ApplicantStatus;", "applicantStatus", "", "isTemporaryDeclined", "Lcom/sumsub/sns/core/presentation/helper/DocumentItemsParams;", "params", "", "scene", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewItem;", "viewItemForDocument", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "", "getPOAGEOPrompt", "Lcom/sumsub/sns/core/data/model/Document$b$b;", "getRejectedStatus", "(Lcom/sumsub/sns/core/data/model/Document$b$b;)Ljava/lang/CharSequence;", "rejectedStatus", "Lcom/sumsub/sns/core/widget/SNSStepState;", "getStepState", "(Lcom/sumsub/sns/core/data/model/Document;)Lcom/sumsub/sns/core/widget/SNSStepState;", "stepState", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class DocumentItemsHelperKt {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApplicantStatus.values().length];
            iArr[ApplicantStatus.Reviewing.ordinal()] = 1;
            iArr[ApplicantStatus.Submitting.ordinal()] = 2;
            iArr[ApplicantStatus.Reviewed.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final CharSequence getPOAGEOPrompt(b.c cVar, Document document, g gVar) {
        boolean z10;
        String str;
        g.c.a a10;
        if (gVar == null || (a10 = gVar.a(document.getType())) == null || !a10.s()) {
            z10 = false;
        } else {
            z10 = true;
        }
        String c10 = document.getType().c();
        s0 s0Var = s0.f39155a;
        String format = String.format("sns_step_%s_prompt", Arrays.copyOf(new Object[]{c10}, 1));
        if (z10) {
            str = String.format("sns_step_%s_geolocation_prompt", Arrays.copyOf(new Object[]{c10}, 1));
        } else {
            str = format;
        }
        return cVar.a(str, format, "sns_step_defaults_prompt");
    }

    private static final CharSequence getRejectedStatus(Document.b.C0542b bVar) {
        String str;
        boolean z10;
        String g10 = bVar.g();
        if (g10 != null) {
            int f02 = s.f0(g10);
            while (true) {
                if (-1 >= f02) {
                    str = "";
                    break;
                }
                if (g10.charAt(f02) == 10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    str = g10.substring(0, f02 + 1);
                    break;
                }
                f02--;
            }
            if (str != null) {
                return s.n1(str).toString();
            }
        }
        return null;
    }

    private static final SNSStepState getStepState(Document document) {
        ReviewAnswerType reviewAnswerType;
        if (!document.isSubmitted()) {
            return SNSStepState.INIT;
        }
        Document.b.C0542b review = document.getReview();
        ReviewAnswerType reviewAnswerType2 = null;
        if (review != null) {
            reviewAnswerType = review.e();
        } else {
            reviewAnswerType = null;
        }
        if (reviewAnswerType == ReviewAnswerType.Red) {
            return SNSStepState.REJECTED;
        }
        Document.b.C0542b review2 = document.getReview();
        if (review2 != null) {
            reviewAnswerType2 = review2.e();
        }
        if (reviewAnswerType2 == ReviewAnswerType.Green) {
            return SNSStepState.APPROVED;
        }
        if (document.isRejected()) {
            return SNSStepState.REJECTED;
        }
        if (document.isApproved()) {
            return SNSStepState.APPROVED;
        }
        if (document.isSubmitted()) {
            return SNSStepState.PENDING;
        }
        if (document.isReviewing()) {
            return SNSStepState.PENDING;
        }
        return SNSStepState.INIT;
    }

    @NotNull
    public static final SNSDocumentViewItem viewItemForDocument(@NotNull b.c cVar, @NotNull Document document, @NotNull ApplicantStatus applicantStatus, boolean z10, @NotNull DocumentItemsParams documentItemsParams, String str) {
        SNSStepState sNSStepState;
        CharSequence charSequence;
        CharSequence rejectedStatus;
        b.c cVar2 = cVar;
        Document document2 = document;
        String str2 = str;
        int i10 = WhenMappings.$EnumSwitchMapping$0[applicantStatus.ordinal()];
        boolean z11 = true;
        if (i10 == 1) {
            sNSStepState = SNSStepState.PENDING;
        } else if (i10 != 2) {
            if (i10 != 3) {
                sNSStepState = getStepState(document);
            } else if (document.isSubmitted() || !z10) {
                sNSStepState = getStepState(document);
            } else {
                sNSStepState = SNSStepState.REJECTED;
            }
        } else if (!document.isSubmitted()) {
            sNSStepState = SNSStepState.INIT;
        } else {
            sNSStepState = SNSStepState.PENDING;
        }
        CharSequence a10 = document.getType().a(cVar2);
        if (sNSStepState == SNSStepState.PENDING) {
            charSequence = cVar2.a("sns_iddoc_status_reviewing");
        } else if (sNSStepState == SNSStepState.REJECTED && !document.isSubmitted()) {
            charSequence = cVar2.a("sns_iddoc_status_notSubmitted");
        } else if (document.isRejected()) {
            Document.b.C0542b review = document.getReview();
            if (review == null || (rejectedStatus = getRejectedStatus(review)) == null) {
                charSequence = cVar2.a("sns_iddoc_status_declined");
                if (charSequence == null) {
                    charSequence = "Rejected";
                }
            } else {
                charSequence = rejectedStatus;
            }
        } else if (document.isApproved()) {
            charSequence = cVar2.a("sns_iddoc_status_approved");
        } else if (document.isReviewing() || document.isSubmitted()) {
            charSequence = cVar2.a("sns_iddoc_status_submitted");
        } else if (document.getType().h()) {
            charSequence = getPOAGEOPrompt(cVar2, document2, documentItemsParams.getApplicant());
        } else {
            List<g.c.a> g10 = documentItemsParams.getApplicant().G().g();
            ArrayList<g.c.a> arrayList = new ArrayList<>();
            for (T next : g10) {
                if (Intrinsics.a(((g.c.a) next).m(), document.getType())) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (g.c.a q10 : arrayList) {
                boolean unused = w.z(arrayList2, q10.q());
            }
            String r02 = z.r0(arrayList2, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new DocumentItemsHelperKt$viewItemForDocument$docTypes$3(cVar2), 30, (Object) null);
            if (!Intrinsics.a(str2, "videoident") || !(!r.E(r02))) {
                charSequence = document.getType().a(cVar2, (String) null).toString();
            } else {
                charSequence = r.L(document.getType().a(cVar2, str2).toString(), "{doctypes}", r02, false, 4, (Object) null);
            }
        }
        if (sNSStepState != SNSStepState.REJECTED) {
            z11 = false;
        }
        return new SNSDocumentViewItem(sNSStepState, a10, charSequence, z11, new SNSDocumentViewTypeInfo(SNSDocumentViewTypeInfo.Type.DOCUMENT, document2));
    }

    public static /* synthetic */ SNSDocumentViewItem viewItemForDocument$default(b.c cVar, Document document, ApplicantStatus applicantStatus, boolean z10, DocumentItemsParams documentItemsParams, String str, int i10, Object obj) {
        boolean z11 = (i10 & 8) != 0 ? false : z10;
        if ((i10 & 32) != 0) {
            str = null;
        }
        return viewItemForDocument(cVar, document, applicantStatus, z11, documentItemsParams, str);
    }
}

package com.sumsub.sns.core.presentation.helper.camera;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.sumsub.sns.core.analytics.GlobalStatePayload;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.p;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.presentation.helper.camera.SNSHelperViewState;
import com.sumsub.sns.core.presentation.intro.SNSStepInfo;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.s0;
import org.bouncycastle.i18n.ErrorBundle;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014JQ\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fø\u0001\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/core/presentation/helper/camera/SNSCameraHelperStateFactory;", "", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "Lcom/sumsub/sns/core/data/model/DocumentType;", "type", "Lcom/sumsub/sns/core/data/model/g$c$a;", "docSetItem", "Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "stepInfo", "", "countryCode", "", "Lcom/sumsub/sns/core/data/model/p;", "identityList", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "side", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "prepareBriefDetails", "<init>", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSCameraHelperStateFactory {
    @NotNull
    public static final SNSCameraHelperStateFactory INSTANCE = new SNSCameraHelperStateFactory();

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IdentitySide.values().length];
            iArr[IdentitySide.Front.ordinal()] = 1;
            iArr[IdentitySide.Back.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SNSCameraHelperStateFactory() {
    }

    public static /* synthetic */ SNSHelperViewState prepareBriefDetails$default(SNSCameraHelperStateFactory sNSCameraHelperStateFactory, b.c cVar, DocumentType documentType, g.c.a aVar, SNSStepInfo sNSStepInfo, String str, List list, IdentitySide identitySide, int i10, Object obj) {
        List list2;
        IdentitySide identitySide2;
        if ((i10 & 32) != 0) {
            list2 = r.j();
        } else {
            list2 = list;
        }
        if ((i10 & 64) != 0) {
            identitySide2 = null;
        } else {
            identitySide2 = identitySide;
        }
        return sNSCameraHelperStateFactory.prepareBriefDetails(cVar, documentType, aVar, sNSStepInfo, str, list2, identitySide2);
    }

    @NotNull
    public final SNSHelperViewState prepareBriefDetails(@NotNull b.c cVar, @NotNull DocumentType documentType, g.c.a aVar, @NotNull SNSStepInfo sNSStepInfo, String str, @NotNull List<p> list, IdentitySide identitySide) {
        String str2;
        int i10;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String value;
        p pVar;
        String str11;
        String str12;
        String str13;
        b.c cVar2 = cVar;
        boolean z10 = false;
        if (documentType.k()) {
            if (aVar != null && aVar.t()) {
                z10 = true;
            }
            if (z10) {
                str11 = "portrait";
            } else {
                str11 = "photo";
            }
            String a10 = cVar2.a("sns_step_" + documentType.c() + '_' + str11 + "_title");
            if (a10 == null) {
                str12 = "";
            } else {
                str12 = a10;
            }
            String a11 = cVar2.a("sns_step_" + documentType.c() + '_' + str11 + "_brief");
            if (a11 == null) {
                str13 = "";
            } else {
                str13 = a11;
            }
            String a12 = cVar2.a("sns_step_" + documentType.c() + '_' + str11 + "_details");
            if (a12 == null) {
                a12 = "";
            }
            return new SNSHelperViewState.BriefDetails(str12, str13, a12, sNSStepInfo, str);
        }
        if (list.size() != 1 || (pVar = (p) z.h0(list)) == null) {
            str2 = null;
        } else {
            str2 = pVar.h();
        }
        if (!(identitySide == null || (value = identitySide.getValue()) == null)) {
            com.sumsub.sns.core.analytics.b.f33346a.a(GlobalStatePayload.IdDocSubType, value);
            Unit unit = Unit.f39065a;
        }
        if (identitySide == null) {
            i10 = -1;
        } else {
            i10 = WhenMappings.$EnumSwitchMapping$0[identitySide.ordinal()];
        }
        if (i10 == 1) {
            String a13 = cVar2.a("sns_iddoc_listing_join");
            if (a13 == null) {
                str3 = "";
            } else {
                str3 = a13;
            }
            String r02 = z.r0(list, str3, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new SNSCameraHelperStateFactory$prepareBriefDetails$briefList$1(cVar2), 30, (Object) null);
            String a14 = cVar2.a("sns_iddoc_listing_join_details");
            if (a14 == null) {
                str4 = "";
            } else {
                str4 = a14;
            }
            String r03 = z.r0(list, str4, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new SNSCameraHelperStateFactory$prepareBriefDetails$detailsList$1(cVar2), 30, (Object) null);
            s0 s0Var = s0.f39155a;
            Object[] objArr = new Object[5];
            objArr[0] = documentType.c();
            objArr[1] = "scan";
            objArr[2] = "frontSide";
            objArr[3] = "title";
            if (str2 == null) {
                str5 = null;
            } else {
                str5 = str2;
            }
            objArr[4] = str5;
            String str14 = r03;
            String a15 = cVar2.a(String.format("sns_step_%s_%s_%s_%s::%s", Arrays.copyOf(objArr, 5)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{documentType.c(), "scan", "frontSide", "title"}, 4)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME, "scan", "frontSide", "title"}, 4)));
            Object[] objArr2 = new Object[5];
            objArr2[0] = documentType.c();
            objArr2[1] = "scan";
            objArr2[2] = "frontSide";
            objArr2[3] = "brief";
            if (str2 == null) {
                str6 = null;
            } else {
                str6 = str2;
            }
            objArr2[4] = str6;
            String format = String.format(r.L(cVar2.a(String.format("sns_step_%s_%s_%s_%s::%s", Arrays.copyOf(objArr2, 5)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{documentType.c(), "scan", "frontSide", "brief"}, 4)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME, "scan", "frontSide", "brief"}, 4))), "{doctypes}", "%s", false, 4, (Object) null), Arrays.copyOf(new Object[]{r02}, 1));
            Object[] objArr3 = new Object[5];
            objArr3[0] = documentType.c();
            objArr3[1] = "scan";
            objArr3[2] = "frontSide";
            objArr3[3] = ErrorBundle.DETAIL_ENTRY;
            if (str2 == null) {
                str7 = null;
            } else {
                str7 = str2;
            }
            objArr3[4] = str7;
            return new SNSHelperViewState.BriefDetails(a15, format, String.format(r.L(cVar2.a(String.format("sns_step_%s_%s_%s_%s::%s", Arrays.copyOf(objArr3, 5)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{documentType.c(), "scan", "frontSide", ErrorBundle.DETAIL_ENTRY}, 4)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME, "scan", "frontSide", ErrorBundle.DETAIL_ENTRY}, 4))), "{doctypes}", "%s", false, 4, (Object) null), Arrays.copyOf(new Object[]{str14}, 1)), sNSStepInfo, str);
        } else if (i10 != 2) {
            return SNSHelperViewState.InvalidValue.INSTANCE;
        } else {
            s0 s0Var2 = s0.f39155a;
            Object[] objArr4 = new Object[5];
            objArr4[0] = documentType.c();
            objArr4[1] = "scan";
            objArr4[2] = "backSide";
            objArr4[3] = "title";
            if (str2 == null) {
                str8 = null;
            } else {
                str8 = str2;
            }
            objArr4[4] = str8;
            String a16 = cVar2.a(String.format("sns_step_%s_%s_%s_%s::%s", Arrays.copyOf(objArr4, 5)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{documentType.c(), "scan", "backSide", "title"}, 4)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME, "scan", "backSide", "title"}, 4)));
            Object[] objArr5 = new Object[5];
            objArr5[0] = documentType.c();
            objArr5[1] = "scan";
            objArr5[2] = "backSide";
            objArr5[3] = "brief";
            if (str2 == null) {
                str9 = null;
            } else {
                str9 = str2;
            }
            objArr5[4] = str9;
            String a17 = cVar2.a(String.format("sns_step_%s_%s_%s_%s::%s", Arrays.copyOf(objArr5, 5)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{documentType.c(), "scan", "backSide", "brief"}, 4)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME, "scan", "backSide", "brief"}, 4)));
            Object[] objArr6 = new Object[5];
            objArr6[0] = documentType.c();
            objArr6[1] = "scan";
            objArr6[2] = "backSide";
            objArr6[3] = ErrorBundle.DETAIL_ENTRY;
            if (str2 == null) {
                str10 = null;
            } else {
                str10 = str2;
            }
            objArr6[4] = str10;
            return new SNSHelperViewState.BriefDetails(a16, a17, cVar2.a(String.format("sns_step_%s_%s_%s_%s::%s", Arrays.copyOf(objArr6, 5)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{documentType.c(), "scan", "backSide", ErrorBundle.DETAIL_ENTRY}, 4)), String.format("sns_step_%s_%s_%s_%s", Arrays.copyOf(new Object[]{RemoteConfigComponent.DEFAULTS_FILE_NAME, "scan", "backSide", ErrorBundle.DETAIL_ENTRY}, 4))), sNSStepInfo, str);
        }
    }
}

package com.sumsub.sns.core.data.listener;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.a;
import com.sumsub.sns.core.R$drawable;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/data/listener/SNSDefaultIconHandler;", "Lcom/sumsub/sns/core/data/listener/SNSIconHandler;", "()V", "onResolveIcon", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "key", "", "stepIcon", "", "Lcom/sumsub/sns/core/data/model/DocumentType;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SNSDefaultIconHandler implements SNSIconHandler {
    private final int stepIcon(DocumentType documentType) {
        if (documentType.g()) {
            return R$drawable.sns_ic_step_identity;
        }
        if (documentType.h()) {
            return R$drawable.sns_ic_step_poa;
        }
        if (documentType.k()) {
            return R$drawable.sns_ic_step_selfie;
        }
        if (documentType.d()) {
            return R$drawable.sns_ic_step_applicant_data;
        }
        if (documentType.j()) {
            return R$drawable.sns_ic_step_questionnaire;
        }
        if (documentType.i()) {
            return R$drawable.sns_ic_step_phone;
        }
        if (documentType.f()) {
            return R$drawable.sns_ic_step_email;
        }
        if (documentType.e()) {
            return R$drawable.sns_ic_step_ekyc;
        }
        if (documentType.m()) {
            return R$drawable.sns_ic_step_video_ident;
        }
        return R$drawable.sns_ic_step_identity;
    }

    public Drawable onResolveIcon(@NotNull Context context, @NotNull String str) {
        int i10;
        Drawable f10;
        boolean z10;
        Drawable imageForIconHandler = ThemeHelper.INSTANCE.getImageForIconHandler(str);
        if (imageForIconHandler != null) {
            return imageForIconHandler;
        }
        boolean z11 = true;
        if (Intrinsics.a(str, "default/videoident")) {
            i10 = R$drawable.sns_ic_videoident_intro_face;
        } else if (Intrinsics.a(str, "default/do_idCard")) {
            i10 = R$drawable.sns_ic_intro_do;
        } else if (Intrinsics.a(str, "default/do_passport")) {
            i10 = R$drawable.sns_ic_intro_do_passport;
        } else if (Intrinsics.a(str, "default/dont_idCard")) {
            i10 = R$drawable.sns_ic_intro_dont;
        } else if (Intrinsics.a(str, "default/dont_passport")) {
            i10 = R$drawable.sns_ic_intro_dont_passport;
        } else if (Intrinsics.a(str, "default/facescan")) {
            i10 = R$drawable.sns_ic_intro_liveness;
        } else if (Intrinsics.a(str, "default/do_idCard_backSide")) {
            i10 = R$drawable.sns_ic_intro_do_back;
        } else if (Intrinsics.a(str, "default/dont_idCard_backSide")) {
            i10 = R$drawable.sns_ic_intro_dont_back;
        } else if (Intrinsics.a(str, "IdentityType/PASSPORT")) {
            i10 = R$drawable.sns_ic_iddoc_passport;
        } else if (Intrinsics.a(str, "IdentityType/DRIVERS")) {
            i10 = R$drawable.sns_ic_iddoc_driving_license;
        } else if (Intrinsics.a(str, "IdentityType/RESIDENCE_PERMIT")) {
            i10 = R$drawable.sns_ic_iddoc_residence_permit;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSResultIcons.SUCCESS.getImageName())) {
            i10 = R$drawable.sns_ic_success;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSResultIcons.FAILURE.getImageName())) {
            i10 = R$drawable.sns_ic_fatal;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSResultIcons.SUBMITTED.getImageName())) {
            i10 = R$drawable.sns_ic_submitted;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSResultIcons.WARNING.getImageName())) {
            i10 = R$drawable.sns_ic_warning;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.WARNING_OUTLINE.getImageName())) {
            i10 = R$drawable.sns_ic_warning_outline;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.CLOSE.getImageName())) {
            i10 = R$drawable.sns_ic_close;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.BACK.getImageName())) {
            i10 = R$drawable.sns_ic_back;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.MORE.getImageName())) {
            i10 = R$drawable.sns_ic_step_open;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.TORCH_ON.getImageName())) {
            i10 = R$drawable.sns_ic_flash_on;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.TORCH_OFF.getImageName())) {
            i10 = R$drawable.sns_ic_flash_off;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.GALLERY.getImageName())) {
            i10 = R$drawable.sns_ic_gallery;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.MAIL.getImageName())) {
            i10 = R$drawable.sns_ic_email;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.NFC.getImageName())) {
            i10 = R$drawable.sns_ic_nfc_logo;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.MRTD_PASSPORT.getImageName())) {
            i10 = R$drawable.sns_ic_mrtd_passport;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.MRTD_IDCARD.getImageName())) {
            i10 = R$drawable.sns_ic_mrtd_id_card;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.MRTD_PHONE.getImageName())) {
            i10 = R$drawable.sns_ic_mrtd_hand;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.DELETE.getImageName())) {
            i10 = R$drawable.sns_ic_delete;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.ATTACHMENT.getImageName())) {
            i10 = R$drawable.sns_ic_attachment;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.IMAGE.getImageName())) {
            i10 = R$drawable.sns_ic_image;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.SEARCH.getImageName())) {
            i10 = R$drawable.sns_ic_search;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.NOTIFY.getImageName())) {
            i10 = R$drawable.sns_ic_notify;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.TAKE_PHOTO.getImageName())) {
            i10 = R$drawable.sns_ic_capture;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.LOCATION_ON.getImageName())) {
            i10 = R$drawable.sns_ic_location_on;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.LOCATION_OFF.getImageName())) {
            i10 = R$drawable.sns_ic_location_off;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.COUNTRY_OTHER.getImageName())) {
            i10 = R$drawable.sns_ic_flag_placeholder;
        } else if (Intrinsics.a(str, SNSIconHandler.SNSCommonIcons.PICTURE_AGREEMENT.getImageName())) {
            i10 = R$drawable.sns_ic_earth;
        } else if (r.R(str, "IdentityType/", false, 2, (Object) null)) {
            i10 = R$drawable.sns_ic_iddoc_id_card;
        } else if (r.R(str, "Flag/", false, 2, (Object) null)) {
            Integer valueOf = Integer.valueOf(h.a(context, "sns_ic_flag_" + s.a1(str, "/", (String) null, 2, (Object) null)));
            if (valueOf.intValue() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                valueOf = null;
            }
            if (valueOf != null) {
                i10 = valueOf.intValue();
            } else {
                i10 = R$drawable.sns_ic_flag_placeholder;
            }
        } else if (r.R(str, "DocType/", false, 2, (Object) null)) {
            i10 = stepIcon(new DocumentType(s.a1(str, "/", (String) null, 2, (Object) null)));
        } else {
            i10 = -1;
        }
        Integer valueOf2 = Integer.valueOf(i10);
        if (valueOf2.intValue() == -1) {
            z11 = false;
        }
        if (!z11) {
            valueOf2 = null;
        }
        if (valueOf2 == null || (f10 = androidx.core.content.res.h.f(context.getResources(), valueOf2.intValue(), context.getTheme())) == null) {
            return null;
        }
        a.a(f10, context.getTheme());
        return f10;
    }
}

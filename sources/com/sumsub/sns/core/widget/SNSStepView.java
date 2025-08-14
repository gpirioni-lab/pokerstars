package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.k;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0012\u00103\u001a\u0002042\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\bH\u0002J\b\u00108\u001a\u0004\u0018\u000109J\b\u0010:\u001a\u00020$H\u0016J\u0010\u0010;\u001a\u0002062\u0006\u0010<\u001a\u00020\bH\u0014J\u0010\u0010=\u001a\u0002042\u0006\u0010>\u001a\u000209H\u0016J\u0010\u0010?\u001a\u0002042\u0006\u0010@\u001a\u00020$H\u0016J\u000e\u0010A\u001a\u0002042\u0006\u0010B\u001a\u000209J\u000e\u0010C\u001a\u0002042\u0006\u0010B\u001a\u000209R(\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e8F@FX\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00158DX\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e8F@FX\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0013R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00158BX\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0017R(\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\u001d8F@FX\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u0002\n\u0000R(\u0010%\u001a\u0004\u0018\u00010\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\u001d8F@FX\u000e¢\u0006\f\u001a\u0004\b&\u0010 \"\u0004\b'\u0010\"R\u0016\u0010(\u001a\u0004\u0018\u00010)8BX\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R(\u0010,\u001a\u0004\u0018\u00010\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\u001d8F@FX\u000e¢\u0006\f\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R\u0016\u0010/\u001a\u0004\u0018\u00010)8BX\u0004¢\u0006\u0006\u001a\u0004\b0\u0010+R\u0016\u00101\u001a\u0004\u0018\u00010)8BX\u0004¢\u0006\u0006\u001a\u0004\b2\u0010+¨\u0006D"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSStepView;", "Lcom/google/android/material/card/MaterialCardView;", "Lcom/sumsub/sns/core/widget/SNSStepStateProvider;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "cardStyle", "Lcom/sumsub/sns/core/theme/SNSMetricElement;", "(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/sumsub/sns/core/theme/SNSMetricElement;)V", "value", "Landroid/graphics/drawable/Drawable;", "iconEnd", "getIconEnd", "()Landroid/graphics/drawable/Drawable;", "setIconEnd", "(Landroid/graphics/drawable/Drawable;)V", "iconEndView", "Landroid/widget/ImageView;", "getIconEndView", "()Landroid/widget/ImageView;", "iconStart", "getIconStart", "setIconStart", "iconStartView", "getIconStartView", "", "placeholder", "getPlaceholder", "()Ljava/lang/CharSequence;", "setPlaceholder", "(Ljava/lang/CharSequence;)V", "stepState", "Lcom/sumsub/sns/core/widget/SNSStepState;", "subtitle", "getSubtitle", "setSubtitle", "subtitleView", "Landroid/widget/TextView;", "getSubtitleView", "()Landroid/widget/TextView;", "title", "getTitle", "setTitle", "titlePlaceholderView", "getTitlePlaceholderView", "titleView", "getTitleView", "applyTheme", "", "getContentColorsList", "", "defaultColor", "getIconTintColor", "Landroid/content/res/ColorStateList;", "getSNSStepState", "onCreateDrawableState", "extraSpace", "setIconTintColor", "tintColor", "setSNSStepState", "state", "setSubtitleTextColor", "colorStateList", "setTitleTextColor", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SNSStepView extends MaterialCardView implements SNSStepStateProvider {
    private SNSStepState stepState;

    public SNSStepView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, (SNSMetricElement) null, 28, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSStepView(Context context, AttributeSet attributeSet, int i10, int i11, SNSMetricElement sNSMetricElement, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_StepViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSStepView : i11, (i12 & 16) != 0 ? SNSMetricElement.VERIFICATION_STEP_CARD_STYLE : sNSMetricElement);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0007, code lost:
        r2 = com.sumsub.sns.core.presentation.helper.ThemeHelper.INSTANCE;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void applyTheme(com.sumsub.sns.core.theme.SNSMetricElement r23) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            if (r1 != 0) goto L_0x0007
            return
        L_0x0007:
            com.sumsub.sns.core.presentation.helper.ThemeHelper r2 = com.sumsub.sns.core.presentation.helper.ThemeHelper.INSTANCE
            com.sumsub.sns.core.theme.d r3 = r2.getCustomTheme()
            if (r3 != 0) goto L_0x0010
            return
        L_0x0010:
            r4 = 6
            int[][] r5 = new int[r4][]
            r6 = 1
            int[] r7 = new int[r6]
            int r8 = com.sumsub.sns.core.R$attr.sns_stateInit
            r9 = 0
            r7[r9] = r8
            r5[r9] = r7
            int[] r7 = new int[r6]
            int r10 = com.sumsub.sns.core.R$attr.sns_statePending
            r7[r9] = r10
            r5[r6] = r7
            int[] r7 = new int[r6]
            int r11 = com.sumsub.sns.core.R$attr.sns_stateApproved
            r7[r9] = r11
            r12 = 2
            r5[r12] = r7
            int[] r7 = new int[r6]
            int r13 = com.sumsub.sns.core.R$attr.sns_stateRejected
            r7[r9] = r13
            r14 = 3
            r5[r14] = r7
            int[] r7 = new int[r6]
            int r15 = com.sumsub.sns.core.R$attr.sns_stateProcessing
            r7[r9] = r15
            r16 = 4
            r5[r16] = r7
            int[] r7 = new int[r9]
            r17 = 5
            r5[r17] = r7
            android.content.res.ColorStateList r7 = r22.getIconTintColor()
            r14 = -65281(0xffffffffffff00ff, float:NaN)
            if (r7 != 0) goto L_0x0054
            android.content.res.ColorStateList r7 = android.content.res.ColorStateList.valueOf(r14)
        L_0x0054:
            com.sumsub.sns.core.theme.SNSColorElement r12 = com.sumsub.sns.core.theme.SNSColorElement.CONTENT_WEAK
            java.lang.Integer r12 = r2.getThemeColor(r0, r12)
            if (r12 == 0) goto L_0x0061
            int r12 = r12.intValue()
            goto L_0x0069
        L_0x0061:
            int[] r12 = new int[r6]
            r12[r9] = r8
            int r12 = r7.getColorForState(r12, r14)
        L_0x0069:
            int[] r12 = r0.getContentColorsList(r12)
            android.content.res.ColorStateList r4 = new android.content.res.ColorStateList
            r4.<init>(r5, r12)
            r0.setIconTintColor(r4)
            android.content.res.ColorStateList r4 = r22.getCardBackgroundColor()
            com.sumsub.sns.core.theme.SNSColorElement r14 = com.sumsub.sns.core.theme.SNSColorElement.BACKGROUND_NEUTRAL
            java.lang.Integer r18 = r2.getThemeColor(r0, r14)
            if (r18 == 0) goto L_0x008c
            int r18 = r18.intValue()
            r21 = r18
            r18 = r7
            r7 = r21
            goto L_0x0099
        L_0x008c:
            r18 = r7
            int[] r7 = new int[r6]
            r7[r9] = r8
            r9 = -65281(0xffffffffffff00ff, float:NaN)
            int r7 = r4.getColorForState(r7, r9)
        L_0x0099:
            com.sumsub.sns.core.theme.SNSColorElement r9 = com.sumsub.sns.core.theme.SNSColorElement.BACKGROUND_WARNING
            java.lang.Integer r20 = r2.getThemeColor(r0, r9)
            if (r20 == 0) goto L_0x00ab
            int r10 = r20.intValue()
            r20 = r8
            r8 = r10
            r19 = 0
            goto L_0x00ba
        L_0x00ab:
            r20 = r8
            int[] r8 = new int[r6]
            r19 = 0
            r8[r19] = r10
            r10 = -65281(0xffffffffffff00ff, float:NaN)
            int r8 = r4.getColorForState(r8, r10)
        L_0x00ba:
            com.sumsub.sns.core.theme.SNSColorElement r10 = com.sumsub.sns.core.theme.SNSColorElement.BACKGROUND_SUCCESS
            java.lang.Integer r10 = r2.getThemeColor(r0, r10)
            if (r10 == 0) goto L_0x00c7
            int r10 = r10.intValue()
            goto L_0x00d2
        L_0x00c7:
            int[] r10 = new int[r6]
            r10[r19] = r11
            r11 = -65281(0xffffffffffff00ff, float:NaN)
            int r10 = r4.getColorForState(r10, r11)
        L_0x00d2:
            com.sumsub.sns.core.theme.SNSColorElement r11 = com.sumsub.sns.core.theme.SNSColorElement.BACKGROUND_CRITICAL
            java.lang.Integer r11 = r2.getThemeColor(r0, r11)
            if (r11 == 0) goto L_0x00e2
            int r11 = r11.intValue()
            r13 = -65281(0xffffffffffff00ff, float:NaN)
            goto L_0x00ed
        L_0x00e2:
            int[] r11 = new int[r6]
            r11[r19] = r13
            r13 = -65281(0xffffffffffff00ff, float:NaN)
            int r11 = r4.getColorForState(r11, r13)
        L_0x00ed:
            java.lang.Integer r9 = r2.getThemeColor(r0, r9)
            if (r9 == 0) goto L_0x00f8
            int r9 = r9.intValue()
            goto L_0x0100
        L_0x00f8:
            int[] r9 = new int[r6]
            r9[r19] = r15
            int r9 = r4.getColorForState(r9, r13)
        L_0x0100:
            java.lang.Integer r13 = r2.getThemeColor(r0, r14)
            if (r13 == 0) goto L_0x010b
            int r4 = r13.intValue()
            goto L_0x010f
        L_0x010b:
            int r4 = r4.getDefaultColor()
        L_0x010f:
            r13 = 6
            int[] r13 = new int[r13]
            r13[r19] = r7
            r13[r6] = r8
            r7 = 2
            r13[r7] = r10
            r7 = 3
            r13[r7] = r11
            r13[r16] = r9
            r13[r17] = r4
            com.sumsub.sns.core.theme.SNSMetricElement r4 = com.sumsub.sns.core.theme.SNSMetricElement.CARD_CORNER_RADIUS
            java.lang.Float r4 = r2.getMetricDimension(r3, r4)
            if (r4 == 0) goto L_0x012f
            float r4 = r4.floatValue()
            r0.setRadius(r4)
        L_0x012f:
            com.sumsub.sns.core.theme.SNSColorElement r4 = com.sumsub.sns.core.theme.SNSColorElement.CONTENT_STRONG
            java.lang.Integer r4 = r2.getThemeColor(r0, r4)
            if (r4 == 0) goto L_0x0144
            int r4 = r4.intValue()
            android.widget.TextView r7 = r22.getTitleView()
            if (r7 == 0) goto L_0x0144
            r7.setTextColor(r4)
        L_0x0144:
            java.lang.String r1 = r2.getMetricStyle(r3, r1)
            com.sumsub.sns.core.theme.SNSThemeMetric$CardStyle r4 = com.sumsub.sns.core.theme.SNSThemeMetric$CardStyle.BORDERED
            java.lang.String r4 = r4.getValue()
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r1, r4)
            r7 = 0
            if (r4 == 0) goto L_0x01c5
            com.sumsub.sns.core.theme.SNSMetricElement r1 = com.sumsub.sns.core.theme.SNSMetricElement.CARD_BORDER_WIDTH
            java.lang.Float r1 = r2.getMetricDimension(r3, r1)
            if (r1 == 0) goto L_0x0163
            float r1 = r1.floatValue()
            int r1 = (int) r1
            goto L_0x0167
        L_0x0163:
            int r1 = com.sumsub.sns.core.common.h.a((int) r6)
        L_0x0167:
            r0.setStrokeWidth(r1)
            android.content.res.ColorStateList r1 = new android.content.res.ColorStateList
            r1.<init>(r5, r12)
            r0.setStrokeColor((android.content.res.ColorStateList) r1)
            com.sumsub.sns.core.theme.SNSColorElement r1 = com.sumsub.sns.core.theme.SNSColorElement.CARD_BORDERED_BACKGROUND
            java.lang.Integer r1 = r2.getThemeColor(r0, r1)
            if (r1 == 0) goto L_0x0192
            int r1 = r1.intValue()
            android.graphics.drawable.GradientDrawable r3 = new android.graphics.drawable.GradientDrawable
            r3.<init>()
            float r4 = r22.getRadius()
            r3.setCornerRadius(r4)
            r3.setColor(r1)
            r0.setBackground(r3)
            kotlin.Unit r7 = kotlin.Unit.f39065a
        L_0x0192:
            r1 = 0
            if (r7 != 0) goto L_0x0198
            r0.setBackgroundColor(r1)
        L_0x0198:
            com.sumsub.sns.core.theme.SNSColorElement r3 = com.sumsub.sns.core.theme.SNSColorElement.CONTENT_NEUTRAL
            java.lang.Integer r2 = r2.getThemeColor(r0, r3)
            if (r2 == 0) goto L_0x01a5
            int r1 = r2.intValue()
            goto L_0x01b2
        L_0x01a5:
            int[] r2 = new int[r6]
            r2[r1] = r20
            r7 = r18
            r1 = -65281(0xffffffffffff00ff, float:NaN)
            int r1 = r7.getColorForState(r2, r1)
        L_0x01b2:
            android.widget.TextView r2 = r22.getSubtitleView()
            if (r2 == 0) goto L_0x0232
            android.content.res.ColorStateList r3 = new android.content.res.ColorStateList
            int[] r1 = r0.getContentColorsList(r1)
            r3.<init>(r5, r1)
            r2.setTextColor(r3)
            goto L_0x0232
        L_0x01c5:
            com.sumsub.sns.core.theme.SNSThemeMetric$CardStyle r3 = com.sumsub.sns.core.theme.SNSThemeMetric$CardStyle.PLAIN
            java.lang.String r3 = r3.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r3)
            if (r1 == 0) goto L_0x0211
            r1 = 0
            r0.setStrokeWidth(r1)
            com.sumsub.sns.core.theme.SNSColorElement r1 = com.sumsub.sns.core.theme.SNSColorElement.CARD_PLAIN_BACKGROUND
            java.lang.Integer r1 = r2.getThemeColor(r0, r1)
            if (r1 == 0) goto L_0x01f5
            int r1 = r1.intValue()
            android.graphics.drawable.GradientDrawable r3 = new android.graphics.drawable.GradientDrawable
            r3.<init>()
            float r4 = r22.getRadius()
            r3.setCornerRadius(r4)
            r3.setColor(r1)
            r0.setBackground(r3)
            kotlin.Unit r7 = kotlin.Unit.f39065a
        L_0x01f5:
            if (r7 != 0) goto L_0x01fb
            r1 = 0
            r0.setBackgroundColor(r1)
        L_0x01fb:
            com.sumsub.sns.core.theme.SNSColorElement r1 = com.sumsub.sns.core.theme.SNSColorElement.CONTENT_NEUTRAL
            java.lang.Integer r1 = r2.getThemeColor(r0, r1)
            if (r1 == 0) goto L_0x0232
            int r1 = r1.intValue()
            android.widget.TextView r2 = r22.getSubtitleView()
            if (r2 == 0) goto L_0x0232
            r2.setTextColor(r1)
            goto L_0x0232
        L_0x0211:
            r1 = 0
            r0.setStrokeWidth(r1)
            android.content.res.ColorStateList r1 = new android.content.res.ColorStateList
            r1.<init>(r5, r13)
            r0.setCardBackgroundColor((android.content.res.ColorStateList) r1)
            com.sumsub.sns.core.theme.SNSColorElement r1 = com.sumsub.sns.core.theme.SNSColorElement.CONTENT_NEUTRAL
            java.lang.Integer r1 = r2.getThemeColor(r0, r1)
            if (r1 == 0) goto L_0x0232
            int r1 = r1.intValue()
            android.widget.TextView r2 = r22.getSubtitleView()
            if (r2 == 0) goto L_0x0232
            r2.setTextColor(r1)
        L_0x0232:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.SNSStepView.applyTheme(com.sumsub.sns.core.theme.SNSMetricElement):void");
    }

    private final int[] getContentColorsList(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ColorStateList iconTintColor = getIconTintColor();
        if (iconTintColor == null) {
            iconTintColor = ColorStateList.valueOf(-65281);
        }
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        SNSColorElement sNSColorElement = SNSColorElement.CONTENT_WARNING;
        Integer themeColor = themeHelper.getThemeColor(this, sNSColorElement);
        if (themeColor != null) {
            i11 = themeColor.intValue();
        } else {
            i11 = iconTintColor.getColorForState(new int[]{R$attr.sns_statePending}, -65281);
        }
        Integer themeColor2 = themeHelper.getThemeColor(this, SNSColorElement.CONTENT_SUCCESS);
        if (themeColor2 != null) {
            i12 = themeColor2.intValue();
        } else {
            i12 = iconTintColor.getColorForState(new int[]{R$attr.sns_stateApproved}, -65281);
        }
        Integer themeColor3 = themeHelper.getThemeColor(this, SNSColorElement.CONTENT_CRITICAL);
        if (themeColor3 != null) {
            i13 = themeColor3.intValue();
        } else {
            i13 = iconTintColor.getColorForState(new int[]{R$attr.sns_stateRejected}, -65281);
        }
        Integer themeColor4 = themeHelper.getThemeColor(this, sNSColorElement);
        if (themeColor4 != null) {
            i14 = themeColor4.intValue();
        } else {
            i14 = iconTintColor.getColorForState(new int[]{R$attr.sns_stateProcessing}, -65281);
        }
        Integer themeColor5 = themeHelper.getThemeColor(this, SNSColorElement.CONTENT_WEAK);
        if (themeColor5 != null) {
            i15 = themeColor5.intValue();
        } else {
            i15 = iconTintColor.getDefaultColor();
        }
        return new int[]{i10, i11, i12, i13, i14, i15};
    }

    private final ImageView getIconStartView() {
        return (ImageView) findViewById(R$id.sns_item_start_icon);
    }

    private final TextView getSubtitleView() {
        return (TextView) findViewById(R$id.sns_item_subtitle);
    }

    private final TextView getTitlePlaceholderView() {
        return (TextView) findViewById(R$id.sns_item_title_placeholder);
    }

    private final TextView getTitleView() {
        return (TextView) findViewById(R$id.sns_item_title);
    }

    public final Drawable getIconEnd() {
        ImageView iconEndView = getIconEndView();
        if (iconEndView != null) {
            return iconEndView.getDrawable();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public final ImageView getIconEndView() {
        return (ImageView) findViewById(R$id.sns_item_end_icon);
    }

    public final Drawable getIconStart() {
        ImageView iconStartView = getIconStartView();
        if (iconStartView != null) {
            return iconStartView.getDrawable();
        }
        return null;
    }

    public final ColorStateList getIconTintColor() {
        ImageView iconStartView = getIconStartView();
        if (iconStartView != null) {
            return iconStartView.getImageTintList();
        }
        return null;
    }

    public final CharSequence getPlaceholder() {
        TextView titlePlaceholderView = getTitlePlaceholderView();
        if (titlePlaceholderView != null) {
            return titlePlaceholderView.getText();
        }
        return null;
    }

    @NotNull
    public SNSStepState getSNSStepState() {
        SNSStepState sNSStepState = this.stepState;
        return sNSStepState == null ? SNSStepState.INIT : sNSStepState;
    }

    public final CharSequence getSubtitle() {
        TextView subtitleView = getSubtitleView();
        if (subtitleView != null) {
            return subtitleView.getText();
        }
        return null;
    }

    public final CharSequence getTitle() {
        TextView titleView = getTitleView();
        if (titleView != null) {
            return titleView.getText();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public int[] onCreateDrawableState(int i10) {
        return View.mergeDrawableStates(super.onCreateDrawableState(i10 + 1), this.stepState != null ? SNSStepStateKt.getSnsStepStateDrawable(this) : new int[]{R$attr.sns_stateInit});
    }

    public final void setIconEnd(Drawable drawable) {
        int i10;
        ImageView iconEndView = getIconEndView();
        if (iconEndView != null) {
            iconEndView.setImageDrawable(drawable);
        }
        ImageView iconEndView2 = getIconEndView();
        if (iconEndView2 != null) {
            if (drawable == null) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            iconEndView2.setVisibility(i10);
        }
    }

    public final void setIconStart(Drawable drawable) {
        int i10;
        ImageView iconStartView = getIconStartView();
        if (iconStartView != null) {
            iconStartView.setImageDrawable(drawable);
        }
        ImageView iconStartView2 = getIconStartView();
        if (iconStartView2 != null) {
            if (drawable == null) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            iconStartView2.setVisibility(i10);
        }
    }

    public void setIconTintColor(@NotNull ColorStateList colorStateList) {
        ImageView iconStartView = getIconStartView();
        if (iconStartView != null) {
            k.c(iconStartView, colorStateList);
        }
        ImageView iconEndView = getIconEndView();
        if (iconEndView != null) {
            k.c(iconEndView, colorStateList);
        }
    }

    public final void setPlaceholder(CharSequence charSequence) {
        boolean z10;
        TextView titlePlaceholderView = getTitlePlaceholderView();
        if (titlePlaceholderView != null) {
            titlePlaceholderView.setText(charSequence);
        }
        TextView titlePlaceholderView2 = getTitlePlaceholderView();
        if (titlePlaceholderView2 != null) {
            CharSequence title = getTitle();
            if (title == null || title.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            h.a((View) titlePlaceholderView2, !z10);
        }
    }

    public void setSNSStepState(@NotNull SNSStepState sNSStepState) {
        if (sNSStepState != this.stepState) {
            this.stepState = sNSStepState;
            refreshDrawableState();
            TextView titleView = getTitleView();
            if (titleView != null) {
                SNSStepStateKt.setSnsStepState(titleView, sNSStepState);
            }
            TextView subtitleView = getSubtitleView();
            if (subtitleView != null) {
                SNSStepStateKt.setSnsStepState(subtitleView, sNSStepState);
            }
            ImageView iconStartView = getIconStartView();
            if (iconStartView != null) {
                SNSStepStateKt.setSnsStepState(iconStartView, sNSStepState);
            }
            ImageView iconEndView = getIconEndView();
            if (iconEndView != null) {
                SNSStepStateKt.setSnsStepState(iconEndView, sNSStepState);
            }
        }
    }

    public final void setSubtitle(CharSequence charSequence) {
        int i10;
        TextView subtitleView = getSubtitleView();
        if (subtitleView != null) {
            subtitleView.setText(charSequence);
        }
        TextView subtitleView2 = getSubtitleView();
        if (subtitleView2 != null) {
            if (charSequence == null) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            subtitleView2.setVisibility(i10);
        }
    }

    public final void setSubtitleTextColor(@NotNull ColorStateList colorStateList) {
        TextView subtitleView = getSubtitleView();
        if (subtitleView != null) {
            subtitleView.setTextColor(colorStateList);
        }
    }

    public final void setTitle(CharSequence charSequence) {
        boolean z10;
        int i10;
        TextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setText(charSequence);
        }
        TextView titleView2 = getTitleView();
        boolean z11 = false;
        if (titleView2 != null) {
            if (charSequence == null || charSequence.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            titleView2.setVisibility(i10);
        }
        TextView titlePlaceholderView = getTitlePlaceholderView();
        if (titlePlaceholderView != null) {
            if (charSequence == null || charSequence.length() == 0) {
                z11 = true;
            }
            h.a((View) titlePlaceholderView, !z11);
        }
    }

    public final void setTitleTextColor(@NotNull ColorStateList colorStateList) {
        TextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setTextColor(colorStateList);
        }
    }

    public SNSStepView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11, SNSMetricElement sNSMetricElement) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i10, i11), attributeSet, i10);
        this.stepState = SNSStepState.INIT;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSStepView, i10, i11);
        int i12 = R$styleable.SNSStepView_sns_stepBackgroundColor;
        if (obtainStyledAttributes.hasValue(i12)) {
            setCardBackgroundColor(h.a(obtainStyledAttributes, context, i12));
        }
        int i13 = R$styleable.SNSStepView_sns_stepStrokeColor;
        if (obtainStyledAttributes.hasValue(i13)) {
            setStrokeColor(h.a(obtainStyledAttributes, context, i13));
        }
        setStrokeWidth(obtainStyledAttributes.getDimensionPixelSize(R$styleable.SNSStepView_sns_stepStrokeWidth, 0));
        int i14 = R$styleable.SNSStepView_elevation;
        if (obtainStyledAttributes.hasValue(i14)) {
            setCardElevation(obtainStyledAttributes.getDimension(i14, 0.0f));
        }
        setShapeAppearanceModel(ShapeAppearanceModel.builder(context, attributeSet, i10, i11).build());
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(R$styleable.SNSStepView_sns_stepViewLayout, 0), this, true);
        int i15 = R$styleable.SNSStepView_sns_stepIconTintColor;
        if (obtainStyledAttributes.hasValue(i15)) {
            setIconTintColor(h.a(obtainStyledAttributes, context, i15));
        }
        int i16 = R$styleable.SNSStepView_sns_stepTitleTextColor;
        if (obtainStyledAttributes.hasValue(i16)) {
            setTitleTextColor(h.a(obtainStyledAttributes, context, i16));
        }
        int i17 = R$styleable.SNSStepView_sns_stepSubtitleTextColor;
        if (obtainStyledAttributes.hasValue(i17)) {
            setSubtitleTextColor(h.a(obtainStyledAttributes, context, i17));
        }
        setIconStart(obtainStyledAttributes.getDrawable(R$styleable.SNSStepView_sns_iconStart));
        setIconEnd(obtainStyledAttributes.getDrawable(R$styleable.SNSStepView_sns_iconEnd));
        setTitle(obtainStyledAttributes.getText(R$styleable.SNSStepView_sns_title));
        setSubtitle(obtainStyledAttributes.getText(R$styleable.SNSStepView_sns_subtitle));
        Unit unit = Unit.f39065a;
        obtainStyledAttributes.recycle();
        applyTheme(sNSMetricElement);
    }
}

package com.sumsub.sns.core.widget.applicantData;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.core.view.m2;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$layout;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import com.sumsub.sns.core.widget.SNSRadioGroup;
import com.sumsub.sns.core.widget.SNSStepState;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010,\u001a\u00020+\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u00100\u001a\u00020/\u0012\b\b\u0002\u00101\u001a\u00020/¢\u0006\u0004\b2\u00103R>\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u00022\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR0\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158BX\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\u0004\u0018\u00010\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u00198V@VX\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r8V@VX\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R4\u0010'\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\u000e\u0010\u0005\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048F@FX\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010*\u001a\u0004\u0018\u00010\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u00198V@VX\u000e¢\u0006\f\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001d¨\u00064"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataRadioGroupView;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "", "Lcom/sumsub/sns/core/data/model/h$e$a$a;", "Lcom/sumsub/sns/core/widget/applicantData/Item;", "value", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Lkotlin/Function1;", "", "", "onSelectionChanged", "Lkotlin/jvm/functions/Function1;", "getOnSelectionChanged", "()Lkotlin/jvm/functions/Function1;", "setOnSelectionChanged", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/sumsub/sns/core/widget/SNSRadioGroup;", "getRadioGroup", "()Lcom/sumsub/sns/core/widget/SNSRadioGroup;", "radioGroup", "", "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", "label", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "getSelectedItem", "()Lcom/sumsub/sns/core/data/model/h$e$a$a;", "setSelectedItem", "(Lcom/sumsub/sns/core/data/model/h$e$a$a;)V", "selectedItem", "getError", "setError", "error", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSApplicantDataRadioGroupView extends SNSApplicantDataBaseFieldView {
    @NotNull
    private List<h.e.a.C0552a> items;
    private Function1<? super String, Unit> onSelectionChanged;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSApplicantDataRadioGroupView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_applicantDataRadioGroupViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSApplicantDataRadioGroupView : i11);
    }

    /* access modifiers changed from: private */
    /* renamed from: _set_items_$lambda-4$lambda-3$lambda-2  reason: not valid java name */
    public static final void m47_set_items_$lambda4$lambda3$lambda2(SNSApplicantDataRadioGroupView sNSApplicantDataRadioGroupView, CompoundButton compoundButton, boolean z10) {
        Function1<? super String, Unit> function1;
        String str;
        T t10 = null;
        sNSApplicantDataRadioGroupView.setError((CharSequence) null);
        Iterator<T> it = sNSApplicantDataRadioGroupView.items.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            String c10 = ((h.e.a.C0552a) next).c();
            Object tag = compoundButton.getTag();
            if (tag instanceof String) {
                str = (String) tag;
            } else {
                str = null;
            }
            if (Intrinsics.a(c10, str)) {
                t10 = next;
                break;
            }
        }
        h.e.a.C0552a aVar = (h.e.a.C0552a) t10;
        if (aVar != null && z10 && (function1 = sNSApplicantDataRadioGroupView.onSelectionChanged) != null) {
            function1.invoke(aVar.c());
        }
    }

    private final SNSRadioGroup getRadioGroup() {
        return (SNSRadioGroup) findViewById(R$id.sns_radiogroup);
    }

    public CharSequence getError() {
        TextView tvError = getTvError();
        if (tvError != null) {
            return tvError.getText();
        }
        return null;
    }

    @NotNull
    public final List<h.e.a.C0552a> getItems() {
        return this.items;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.getText();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.CharSequence getLabel() {
        /*
            r1 = this;
            android.widget.TextView r0 = r1.getTvLabel$idensic_mobile_sdk_ui_release()
            if (r0 == 0) goto L_0x000c
            java.lang.CharSequence r0 = r0.getText()
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            java.lang.String r0 = ""
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataRadioGroupView.getLabel():java.lang.CharSequence");
    }

    public final Function1<String, Unit> getOnSelectionChanged() {
        return this.onSelectionChanged;
    }

    public final h.e.a.C0552a getSelectedItem() {
        Sequence<View> a10;
        Sequence r10;
        Sequence r11;
        Sequence B;
        Object u10;
        String str;
        SNSRadioGroup radioGroup = getRadioGroup();
        T t10 = null;
        if (radioGroup == null || (a10 = m2.a(radioGroup)) == null || (r10 = q.r(a10, SNSApplicantDataRadioGroupView$special$$inlined$filterIsInstance$1.INSTANCE)) == null || (r11 = q.r(r10, SNSApplicantDataRadioGroupView$selectedItem$1.INSTANCE)) == null || (B = q.B(r11, SNSApplicantDataRadioGroupView$selectedItem$2.INSTANCE)) == null || (u10 = q.u(B)) == null) {
            return null;
        }
        Iterator<T> it = this.items.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            String c10 = ((h.e.a.C0552a) next).c();
            if (u10 instanceof String) {
                str = (String) u10;
            } else {
                str = null;
            }
            if (Intrinsics.a(c10, str)) {
                t10 = next;
                break;
            }
        }
        return (h.e.a.C0552a) t10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.c();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getValue() {
        /*
            r1 = this;
            com.sumsub.sns.core.data.model.h$e$a$a r0 = r1.getSelectedItem()
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = r0.c()
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            java.lang.String r0 = ""
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataRadioGroupView.getValue():java.lang.String");
    }

    public void setError(CharSequence charSequence) {
        boolean z10;
        SNSStepState sNSStepState;
        TextView tvError = getTvError();
        if (tvError != null) {
            com.sumsub.sns.core.common.h.a(tvError, charSequence);
        }
        SNSRadioGroup radioGroup = getRadioGroup();
        if (radioGroup != null) {
            if (charSequence == null || charSequence.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                sNSStepState = SNSStepState.INIT;
            } else {
                sNSStepState = SNSStepState.REJECTED;
            }
            SNSStepStateKt.setSnsStepState(radioGroup, sNSStepState);
        }
    }

    public final void setItems(@NotNull List<h.e.a.C0552a> list) {
        SNSRadioGroup radioGroup = getRadioGroup();
        if (radioGroup != null) {
            radioGroup.removeAllViews();
        }
        for (h.e.a.C0552a aVar : list) {
            MaterialRadioButton materialRadioButton = new MaterialRadioButton(getContext());
            materialRadioButton.setText(aVar.d());
            materialRadioButton.setOnCheckedChangeListener(new e(this));
            materialRadioButton.setTag(aVar.c());
            SNSRadioGroup radioGroup2 = getRadioGroup();
            if (radioGroup2 != null) {
                radioGroup2.addView(materialRadioButton);
            }
            ThemeHelper.INSTANCE.applyTheme(materialRadioButton, SNSTypographyElement.SUBTITLE2, SNSColorElement.CONTENT_NEUTRAL);
        }
        this.items = list;
    }

    public void setLabel(CharSequence charSequence) {
        TextView tvLabel$idensic_mobile_sdk_ui_release = getTvLabel$idensic_mobile_sdk_ui_release();
        if (tvLabel$idensic_mobile_sdk_ui_release != null) {
            com.sumsub.sns.core.common.h.a(tvLabel$idensic_mobile_sdk_ui_release, charSequence);
        }
    }

    public final void setOnSelectionChanged(Function1<? super String, Unit> function1) {
        this.onSelectionChanged = function1;
    }

    public final void setSelectedItem(h.e.a.C0552a aVar) {
        Sequence<View> a10;
        Sequence<RadioButton> r10;
        String str;
        SNSRadioGroup radioGroup = getRadioGroup();
        if (radioGroup != null && (a10 = m2.a(radioGroup)) != null && (r10 = q.r(a10, SNSApplicantDataRadioGroupView$special$$inlined$filterIsInstance$2.INSTANCE)) != null) {
            for (RadioButton radioButton : r10) {
                Object tag = radioButton.getTag();
                String str2 = null;
                if (tag instanceof String) {
                    str = (String) tag;
                } else {
                    str = null;
                }
                if (aVar != null) {
                    str2 = aVar.c();
                }
                radioButton.setChecked(Intrinsics.a(str, str2));
            }
        }
    }

    public void setValue(@NotNull String str) {
        T t10;
        Iterator<T> it = this.items.iterator();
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
        setSelectedItem((h.e.a.C0552a) t10);
    }

    public SNSApplicantDataRadioGroupView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.items = r.j();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSApplicantDataRadioGroupView, i10, i11);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(R$styleable.SNSApplicantDataRadioGroupView_sns_applicantDataRadioGroupLayout, R$layout.sns_layout_applicant_data_radio_group_view), this, true);
        obtainStyledAttributes.recycle();
        onInitializationFinished();
    }
}

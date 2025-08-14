package com.sumsub.sns.core.widget.applicantData;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.l2;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$layout;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import com.sumsub.sns.core.widget.SNSCheckGroup;
import com.sumsub.sns.core.widget.SNSStepState;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010,\u001a\u00020+\u0012\b\b\u0002\u0010-\u001a\u00020+¢\u0006\u0004\b.\u0010/R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R6\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R6\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8BX\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR(\u0010#\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001e8V@VX\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010&\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001e8V@VX\u000e¢\u0006\f\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"¨\u00060"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataMutilselectFieldView;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "", "isUpdating", "Z", "", "Lcom/sumsub/sns/core/data/model/h$e$a$a;", "value", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Lkotlin/Function0;", "", "onSelectionChanged", "Lkotlin/jvm/functions/Function0;", "getOnSelectionChanged", "()Lkotlin/jvm/functions/Function0;", "setOnSelectionChanged", "(Lkotlin/jvm/functions/Function0;)V", "aValue", "selectedItems", "getSelectedItems", "setSelectedItems", "Lcom/sumsub/sns/core/widget/SNSCheckGroup;", "getCheckGroup", "()Lcom/sumsub/sns/core/widget/SNSCheckGroup;", "checkGroup", "", "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", "label", "getError", "setError", "error", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSApplicantDataMutilselectFieldView extends SNSApplicantDataBaseFieldView {
    private boolean isUpdating;
    @NotNull
    private List<h.e.a.C0552a> items;
    private Function0<Unit> onSelectionChanged;
    @NotNull
    private List<h.e.a.C0552a> selectedItems;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSApplicantDataMutilselectFieldView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_applicantDataMutilselectFieldViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSApplicantDataMutilselectFieldView : i11);
    }

    /* access modifiers changed from: private */
    /* renamed from: _set_items_$lambda-5$lambda-4$lambda-3  reason: not valid java name */
    public static final void m46_set_items_$lambda5$lambda4$lambda3(SNSApplicantDataMutilselectFieldView sNSApplicantDataMutilselectFieldView, CompoundButton compoundButton, boolean z10) {
        T t10 = null;
        sNSApplicantDataMutilselectFieldView.setError((CharSequence) null);
        String str = (String) compoundButton.getTag();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(sNSApplicantDataMutilselectFieldView.selectedItems);
        boolean unused = w.E(arrayList, new SNSApplicantDataMutilselectFieldView$items$1$1$2$1(str));
        if (z10) {
            Iterator<T> it = sNSApplicantDataMutilselectFieldView.items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                T next = it.next();
                if (Intrinsics.a(((h.e.a.C0552a) next).c(), str)) {
                    t10 = next;
                    break;
                }
            }
            h.e.a.C0552a aVar = (h.e.a.C0552a) t10;
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        if (!sNSApplicantDataMutilselectFieldView.isUpdating) {
            sNSApplicantDataMutilselectFieldView.setSelectedItems(arrayList);
            Function0<Unit> function0 = sNSApplicantDataMutilselectFieldView.onSelectionChanged;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    private final SNSCheckGroup getCheckGroup() {
        return (SNSCheckGroup) findViewById(R$id.sns_checkgroup);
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
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataMutilselectFieldView.getLabel():java.lang.CharSequence");
    }

    public final Function0<Unit> getOnSelectionChanged() {
        return this.onSelectionChanged;
    }

    @NotNull
    public final List<h.e.a.C0552a> getSelectedItems() {
        return this.selectedItems;
    }

    public void setError(CharSequence charSequence) {
        boolean z10;
        SNSStepState sNSStepState;
        TextView tvError = getTvError();
        if (tvError != null) {
            com.sumsub.sns.core.common.h.a(tvError, charSequence);
        }
        SNSCheckGroup checkGroup = getCheckGroup();
        if (checkGroup != null) {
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
            SNSStepStateKt.setSnsStepState(checkGroup, sNSStepState);
        }
    }

    public final void setItems(@NotNull List<h.e.a.C0552a> list) {
        boolean z10;
        SNSCheckGroup checkGroup = getCheckGroup();
        if (checkGroup != null) {
            checkGroup.removeAllViews();
        }
        for (h.e.a.C0552a next : list) {
            MaterialCheckBox materialCheckBox = new MaterialCheckBox(getContext());
            String d10 = next.d();
            if (d10.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!Boolean.valueOf(z10).booleanValue()) {
                d10 = null;
            }
            if (d10 == null) {
                d10 = StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
            }
            materialCheckBox.setText(d10);
            materialCheckBox.setOnCheckedChangeListener(new d(this));
            ThemeHelper.INSTANCE.applyTheme(materialCheckBox, SNSTypographyElement.SUBTITLE2, SNSColorElement.CONTENT_NEUTRAL);
            materialCheckBox.setTag(next.c());
            SNSCheckGroup checkGroup2 = getCheckGroup();
            if (checkGroup2 != null) {
                checkGroup2.addView(materialCheckBox);
            }
        }
        this.items = list;
    }

    public void setLabel(CharSequence charSequence) {
        TextView tvLabel$idensic_mobile_sdk_ui_release = getTvLabel$idensic_mobile_sdk_ui_release();
        if (tvLabel$idensic_mobile_sdk_ui_release != null) {
            com.sumsub.sns.core.common.h.a(tvLabel$idensic_mobile_sdk_ui_release, charSequence);
        }
    }

    public final void setOnSelectionChanged(Function0<Unit> function0) {
        this.onSelectionChanged = function0;
    }

    public final void setSelectedItems(@NotNull List<h.e.a.C0552a> list) {
        Sequence<View> b10;
        boolean z10;
        this.isUpdating = true;
        SNSCheckGroup checkGroup = getCheckGroup();
        if (!(checkGroup == null || (b10 = l2.b(checkGroup)) == null)) {
            Iterator<View> it = b10.iterator();
            while (it.hasNext()) {
                MaterialCheckBox materialCheckBox = (MaterialCheckBox) it.next();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (Intrinsics.a(((h.e.a.C0552a) it2.next()).c(), materialCheckBox.getTag())) {
                                z10 = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    materialCheckBox.setChecked(z10);
                }
                z10 = false;
                materialCheckBox.setChecked(z10);
            }
        }
        this.isUpdating = false;
        this.selectedItems = list;
    }

    public SNSApplicantDataMutilselectFieldView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.items = new ArrayList();
        this.selectedItems = r.j();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSApplicantDataMutilselectFieldView, i10, i11);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(R$styleable.SNSApplicantDataMutilselectFieldView_sns_applicantDataMutilselectFieldViewLayout, R$layout.sns_layout_applicant_data_multiselect_view), this, true);
        obtainStyledAttributes.recycle();
        onInitializationFinished();
    }
}

package com.sumsub.sns.core.widget.applicantData;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputLayout;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.widget.SNSApplicantDataFieldView;
import com.sumsub.sns.core.widget.SNSTextInputEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002R6\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataSelectionFieldView;", "Lcom/sumsub/sns/core/widget/SNSApplicantDataFieldView;", "", "showDialog", "", "Lcom/sumsub/sns/core/data/model/h$e$a$a;", "value", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Lkotlin/Function1;", "onSelectedCallback", "Lkotlin/jvm/functions/Function1;", "getOnSelectedCallback", "()Lkotlin/jvm/functions/Function1;", "setOnSelectedCallback", "(Lkotlin/jvm/functions/Function1;)V", "aValue", "selectedItem", "Lcom/sumsub/sns/core/data/model/h$e$a$a;", "getSelectedItem", "()Lcom/sumsub/sns/core/data/model/h$e$a$a;", "setSelectedItem", "(Lcom/sumsub/sns/core/data/model/h$e$a$a;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSApplicantDataSelectionFieldView extends SNSApplicantDataFieldView {
    @NotNull
    private List<h.e.a.C0552a> items;
    private Function1<? super h.e.a.C0552a, Unit> onSelectedCallback;
    private h.e.a.C0552a selectedItem;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSApplicantDataSelectionFieldView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R$attr.sns_applicantDataFieldViewStyle : i10);
    }

    /* access modifiers changed from: private */
    /* renamed from: _init_$lambda-0  reason: not valid java name */
    public static final void m52_init_$lambda0(SNSApplicantDataSelectionFieldView sNSApplicantDataSelectionFieldView, View view) {
        if (!sNSApplicantDataSelectionFieldView.items.isEmpty()) {
            sNSApplicantDataSelectionFieldView.showDialog();
        }
    }

    /* access modifiers changed from: private */
    public final void showDialog() {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(getContext());
        List<h.e.a.C0552a> list = this.items;
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (h.e.a.C0552a d10 : list) {
            arrayList.add(d10.d());
        }
        materialAlertDialogBuilder.setItems((CharSequence[]) arrayList.toArray(new String[0]), (DialogInterface.OnClickListener) new j(this)).setCancelable(true).setOnDismissListener((DialogInterface.OnDismissListener) new k(this)).create().show();
    }

    /* access modifiers changed from: private */
    /* renamed from: showDialog$lambda-2  reason: not valid java name */
    public static final void m53showDialog$lambda2(SNSApplicantDataSelectionFieldView sNSApplicantDataSelectionFieldView, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        sNSApplicantDataSelectionFieldView.setValue(sNSApplicantDataSelectionFieldView.items.get(i10).d());
        sNSApplicantDataSelectionFieldView.setSelectedItem(sNSApplicantDataSelectionFieldView.items.get(i10));
        Function1<? super h.e.a.C0552a, Unit> function1 = sNSApplicantDataSelectionFieldView.onSelectedCallback;
        if (function1 != null) {
            function1.invoke(sNSApplicantDataSelectionFieldView.items.get(i10));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: showDialog$lambda-3  reason: not valid java name */
    public static final void m54showDialog$lambda3(SNSApplicantDataSelectionFieldView sNSApplicantDataSelectionFieldView, DialogInterface dialogInterface) {
        EditText editText;
        TextInputLayout inputLayout = sNSApplicantDataSelectionFieldView.getInputLayout();
        if (inputLayout != null && (editText = inputLayout.getEditText()) != null) {
            editText.clearFocus();
        }
    }

    @NotNull
    public final List<h.e.a.C0552a> getItems() {
        return this.items;
    }

    public final Function1<h.e.a.C0552a, Unit> getOnSelectedCallback() {
        return this.onSelectedCallback;
    }

    public final h.e.a.C0552a getSelectedItem() {
        return this.selectedItem;
    }

    public final void setItems(@NotNull List<h.e.a.C0552a> list) {
        if (!Intrinsics.a(this.items, list)) {
            this.items = list;
            if (!list.isEmpty()) {
                disableInput();
            } else {
                enableInput();
            }
        }
    }

    public final void setOnSelectedCallback(Function1<? super h.e.a.C0552a, Unit> function1) {
        this.onSelectedCallback = function1;
    }

    public final void setSelectedItem(h.e.a.C0552a aVar) {
        String str;
        this.selectedItem = aVar;
        if (aVar == null || (str = aVar.d()) == null) {
            str = "";
        }
        setValue(str);
    }

    public SNSApplicantDataSelectionFieldView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, 0, 8, (DefaultConstructorMarker) null);
        EditText editText;
        this.items = new ArrayList();
        TextInputLayout inputLayout = getInputLayout();
        SNSTextInputEditText sNSTextInputEditText = null;
        TextView editText2 = inputLayout != null ? inputLayout.getEditText() : null;
        sNSTextInputEditText = editText2 instanceof SNSTextInputEditText ? (SNSTextInputEditText) editText2 : sNSTextInputEditText;
        if (sNSTextInputEditText != null) {
            sNSTextInputEditText.setOnFocusRequestListener(new SNSTextInputEditText.OnFocusRequestListener(this) {
                final /* synthetic */ SNSApplicantDataSelectionFieldView this$0;

                {
                    this.this$0 = r1;
                }

                public void onFocusRequested(int i10, Rect rect) {
                    if (!this.this$0.getItems().isEmpty()) {
                        this.this$0.showDialog();
                    }
                }
            });
        }
        TextInputLayout inputLayout2 = getInputLayout();
        if (!(inputLayout2 == null || (editText = inputLayout2.getEditText()) == null)) {
            editText.setOnClickListener(new l(this));
        }
        TextInputLayout inputLayout3 = getInputLayout();
        if (inputLayout3 != null) {
            inputLayout3.setEndIconDrawable(b0.f33428a.getIconHandler().onResolveIcon(context, SNSIconHandler.SNSCommonIcons.MORE.getImageName()));
        }
        onInitializationFinished();
    }
}

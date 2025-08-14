package com.sumsub.sns.core.widget.applicantData;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s;
import com.google.android.material.textfield.TextInputLayout;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.data.listener.SNSDefaultCountryPickerKt;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.widget.SNSApplicantDataFieldView;
import com.sumsub.sns.core.widget.SNSFlagView;
import com.sumsub.sns.core.widget.SNSFlaggedInputLayout;
import com.sumsub.sns.core.widget.autocompletePhone.bottomsheet.SNSPickerDialog;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 32\u00020\u0001:\u00013B1\b\u0007\u0012\u0006\u0010+\u001a\u00020*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010/\u001a\u00020.\u0012\b\b\u0002\u00100\u001a\u00020.¢\u0006\u0004\b1\u00102J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R0\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006@BX\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010%\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00048V@VX\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00064"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataSelectionCountryFieldView;", "Lcom/sumsub/sns/core/widget/SNSApplicantDataFieldView;", "", "setFragmentResultListener", "", "getCountryRequestKey", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "item", "", "onCountrySelected", "", "tag", "setTag", "", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Lkotlin/Function1;", "onCountrySelectedCallback", "Lkotlin/jvm/functions/Function1;", "getOnCountrySelectedCallback", "()Lkotlin/jvm/functions/Function1;", "setOnCountrySelectedCallback", "(Lkotlin/jvm/functions/Function1;)V", "<set-?>", "selectedCountry", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "getSelectedCountry", "()Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "fragmentListenerSet", "Z", "Ljava/lang/Runnable;", "picker", "Ljava/lang/Runnable;", "value", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Companion", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSApplicantDataSelectionCountryFieldView extends SNSApplicantDataFieldView {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private boolean fragmentListenerSet;
    @NotNull
    private List<SNSCountryPicker.CountryItem> items;
    private Function1<? super SNSCountryPicker.CountryItem, Unit> onCountrySelectedCallback;
    @NotNull
    private final Runnable picker;
    private SNSCountryPicker.CountryItem selectedCountry;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataSelectionCountryFieldView$Companion;", "", "()V", "COUNTRY_PICKER_REQUEST_KEY", "", "COUNTRY_PICKER_RESULT_KEY", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SNSApplicantDataSelectionCountryFieldView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSApplicantDataSelectionCountryFieldView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_applicantDataFieldViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSApplicantDataFieldView_Country : i11);
    }

    /* access modifiers changed from: private */
    /* renamed from: _init_$lambda-4  reason: not valid java name */
    public static final void m48_init_$lambda4(SNSApplicantDataSelectionCountryFieldView sNSApplicantDataSelectionCountryFieldView, View view) {
        sNSApplicantDataSelectionCountryFieldView.picker.run();
    }

    /* access modifiers changed from: private */
    /* renamed from: _init_$lambda-5  reason: not valid java name */
    public static final void m49_init_$lambda5(SNSApplicantDataSelectionCountryFieldView sNSApplicantDataSelectionCountryFieldView, View view, boolean z10) {
        if (z10) {
            sNSApplicantDataSelectionCountryFieldView.picker.run();
        }
    }

    /* access modifiers changed from: private */
    public final String getCountryRequestKey() {
        Object obj;
        Object tag = getTag();
        if (tag instanceof h.d) {
            obj = ((h.d) tag).q();
        } else if (tag instanceof h.c) {
            obj = ((h.c) tag).i();
        } else {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        s0 s0Var = s0.f39155a;
        return String.format("SNSApplicantDataSelectionCountryFieldView_country_picker_request_key_%s", Arrays.copyOf(new Object[]{obj}, 1));
    }

    /* access modifiers changed from: private */
    public final void onCountrySelected(SNSCountryPicker.CountryItem countryItem) {
        SNSFlaggedInputLayout sNSFlaggedInputLayout;
        SNSFlagView flagView;
        EditText editText;
        EditText editText2;
        TextInputLayout inputLayout = getInputLayout();
        if (!(inputLayout == null || (editText2 = inputLayout.getEditText()) == null)) {
            editText2.clearFocus();
        }
        TextInputLayout inputLayout2 = getInputLayout();
        if (!(inputLayout2 == null || (editText = inputLayout2.getEditText()) == null)) {
            editText.setText(countryItem.getName());
        }
        TextInputLayout inputLayout3 = getInputLayout();
        if (inputLayout3 instanceof SNSFlaggedInputLayout) {
            sNSFlaggedInputLayout = (SNSFlaggedInputLayout) inputLayout3;
        } else {
            sNSFlaggedInputLayout = null;
        }
        if (!(sNSFlaggedInputLayout == null || (flagView = sNSFlaggedInputLayout.getFlagView()) == null)) {
            flagView.setImageDrawable(SNSDefaultCountryPickerKt.getFlagDrawable(countryItem, flagView.getContext()));
        }
        this.selectedCountry = countryItem;
        Function1<? super SNSCountryPicker.CountryItem, Unit> function1 = this.onCountrySelectedCallback;
        if (function1 != null) {
            function1.invoke(countryItem);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: picker$lambda-3  reason: not valid java name */
    public static final void m50picker$lambda3(SNSApplicantDataSelectionCountryFieldView sNSApplicantDataSelectionCountryFieldView, Context context) {
        String str;
        String str2;
        if (sNSApplicantDataSelectionCountryFieldView.isEnabled()) {
            SNSCountryPicker countryPicker = b0.f33428a.getCountryPicker();
            List<SNSCountryPicker.CountryItem> list = sNSApplicantDataSelectionCountryFieldView.items;
            SNSApplicantDataSelectionCountryFieldView$picker$1$1 sNSApplicantDataSelectionCountryFieldView$picker$1$1 = new SNSApplicantDataSelectionCountryFieldView$picker$1$1(sNSApplicantDataSelectionCountryFieldView);
            if (sNSApplicantDataSelectionCountryFieldView.fragmentListenerSet) {
                str = sNSApplicantDataSelectionCountryFieldView.getCountryRequestKey();
            } else {
                str = null;
            }
            if (sNSApplicantDataSelectionCountryFieldView.fragmentListenerSet) {
                str2 = "SNSApplicantDataSelectionCountryFieldView_country_picker_result_key";
            } else {
                str2 = null;
            }
            countryPicker.pickCountry(context, list, sNSApplicantDataSelectionCountryFieldView$picker$1$1, str, str2);
        }
    }

    private final boolean setFragmentResultListener() {
        s sVar;
        String countryRequestKey = getCountryRequestKey();
        if (countryRequestKey == null) {
            return false;
        }
        Context context = getContext();
        if (context instanceof s) {
            sVar = (s) context;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            return false;
        }
        sVar.getSupportFragmentManager().C1(countryRequestKey, sVar, new f(this));
        return true;
    }

    /* access modifiers changed from: private */
    /* renamed from: setFragmentResultListener$lambda-9$lambda-8  reason: not valid java name */
    public static final void m51setFragmentResultListener$lambda9$lambda8(SNSApplicantDataSelectionCountryFieldView sNSApplicantDataSelectionCountryFieldView, String str, Bundle bundle) {
        SNSPickerDialog.Item item;
        Parcelable parcelable = bundle.getParcelable("SNSApplicantDataSelectionCountryFieldView_country_picker_result_key");
        if (parcelable instanceof SNSPickerDialog.Item) {
            item = (SNSPickerDialog.Item) parcelable;
        } else {
            item = null;
        }
        if (item != null) {
            sNSApplicantDataSelectionCountryFieldView.onCountrySelected(new SNSCountryPicker.CountryItem(item.getId(), item.getTitle()));
        }
    }

    @NotNull
    public final List<SNSCountryPicker.CountryItem> getItems() {
        return this.items;
    }

    public final Function1<SNSCountryPicker.CountryItem, Unit> getOnCountrySelectedCallback() {
        return this.onCountrySelectedCallback;
    }

    public final SNSCountryPicker.CountryItem getSelectedCountry() {
        return this.selectedCountry;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.getEditText();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getValue() {
        /*
            r1 = this;
            com.google.android.material.textfield.TextInputLayout r0 = r1.getInputLayout()
            if (r0 == 0) goto L_0x0011
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x0011
            android.text.Editable r0 = r0.getText()
            goto L_0x0012
        L_0x0011:
            r0 = 0
        L_0x0012:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionCountryFieldView.getValue():java.lang.String");
    }

    public final void setItems(@NotNull List<SNSCountryPicker.CountryItem> list) {
        this.items = list;
    }

    public final void setOnCountrySelectedCallback(Function1<? super SNSCountryPicker.CountryItem, Unit> function1) {
        this.onCountrySelectedCallback = function1;
    }

    public void setTag(Object obj) {
        super.setTag(obj);
        this.fragmentListenerSet = setFragmentResultListener();
    }

    /* JADX WARNING: type inference failed for: r6v6, types: [com.google.android.material.textfield.TextInputLayout] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setValue(@org.jetbrains.annotations.NotNull java.lang.String r6) {
        /*
            r5 = this;
            com.google.android.material.textfield.TextInputLayout r0 = r5.getInputLayout()
            if (r0 == 0) goto L_0x000f
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x000f
            r0.setText(r6)
        L_0x000f:
            java.util.List<com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem> r0 = r5.items
            java.util.Iterator r0 = r0.iterator()
        L_0x0015:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L_0x0038
            java.lang.Object r1 = r0.next()
            r3 = r1
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r3 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r3
            java.lang.String r3 = r3.getName()
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r4)
            java.lang.String r4 = r6.toLowerCase(r4)
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r4)
            if (r3 == 0) goto L_0x0015
            goto L_0x0039
        L_0x0038:
            r1 = r2
        L_0x0039:
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r1 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r1
            if (r1 == 0) goto L_0x005e
            com.google.android.material.textfield.TextInputLayout r6 = r5.getInputLayout()
            boolean r0 = r6 instanceof com.sumsub.sns.core.widget.SNSFlaggedInputLayout
            if (r0 == 0) goto L_0x0048
            r2 = r6
            com.sumsub.sns.core.widget.SNSFlaggedInputLayout r2 = (com.sumsub.sns.core.widget.SNSFlaggedInputLayout) r2
        L_0x0048:
            if (r2 == 0) goto L_0x005b
            com.sumsub.sns.core.widget.SNSFlagView r6 = r2.getFlagView()
            if (r6 == 0) goto L_0x005b
            android.content.Context r0 = r5.getContext()
            android.graphics.drawable.Drawable r0 = com.sumsub.sns.core.data.listener.SNSDefaultCountryPickerKt.getFlagDrawable(r1, r0)
            r6.setImageDrawable(r0)
        L_0x005b:
            r5.selectedCountry = r1
            goto L_0x0077
        L_0x005e:
            com.google.android.material.textfield.TextInputLayout r6 = r5.getInputLayout()
            boolean r0 = r6 instanceof com.sumsub.sns.core.widget.SNSFlaggedInputLayout
            if (r0 == 0) goto L_0x0069
            com.sumsub.sns.core.widget.SNSFlaggedInputLayout r6 = (com.sumsub.sns.core.widget.SNSFlaggedInputLayout) r6
            goto L_0x006a
        L_0x0069:
            r6 = r2
        L_0x006a:
            if (r6 == 0) goto L_0x0075
            com.sumsub.sns.core.widget.SNSFlagView r6 = r6.getFlagView()
            if (r6 == 0) goto L_0x0075
            r6.setImageDrawable(r2)
        L_0x0075:
            r5.selectedCountry = r2
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionCountryFieldView.setValue(java.lang.String):void");
    }

    public SNSApplicantDataSelectionCountryFieldView(@NotNull final Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        EditText editText;
        EditText editText2;
        this.items = r.j();
        this.picker = new g(this, context);
        TextInputLayout inputLayout = getInputLayout();
        if (inputLayout != null) {
            inputLayout.setEndIconDrawable(b0.f33428a.getIconHandler().onResolveIcon(context, SNSIconHandler.SNSCommonIcons.MORE.getImageName()));
        }
        TextInputLayout inputLayout2 = getInputLayout();
        if (!(inputLayout2 == null || (editText2 = inputLayout2.getEditText()) == null)) {
            editText2.setOnClickListener(new h(this));
        }
        TextInputLayout inputLayout3 = getInputLayout();
        if (!(inputLayout3 == null || (editText = inputLayout3.getEditText()) == null)) {
            editText.setOnFocusChangeListener(new i(this));
        }
        TextInputLayout inputLayout4 = getInputLayout();
        EditText editText3 = inputLayout4 != null ? inputLayout4.getEditText() : null;
        if (editText3 != null) {
            editText3.setKeyListener((KeyListener) null);
        }
        setOnClear(new Function0<Unit>(this) {
            final /* synthetic */ SNSApplicantDataSelectionCountryFieldView this$0;

            {
                this.this$0 = r1;
            }

            public final void invoke() {
                s a10;
                FragmentManager supportFragmentManager;
                String access$getCountryRequestKey = this.this$0.getCountryRequestKey();
                if (access$getCountryRequestKey != null && (a10 = com.sumsub.sns.core.common.h.a(context)) != null && (supportFragmentManager = a10.getSupportFragmentManager()) != null) {
                    supportFragmentManager.w(access$getCountryRequestKey);
                }
            }
        });
        onInitializationFinished();
    }
}

package com.sumsub.sns.core.widget.applicantData;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import com.sumsub.sns.core.widget.SNSTextInputEditText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\b\u0010J\u001a\u00020)H\u0017J\b\u0010K\u001a\u00020)H\u0014J\b\u0010L\u001a\u00020)H\u0004R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8V@VX\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@FX\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R(\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@FX\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u000e\u0010\u001b\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R(\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e@@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u0004\u0018\u00010\u000fX¦\u000e¢\u0006\f\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\"\u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R@\u00100\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020)\u0018\u00010.2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020)\u0018\u00010.@VX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u000106X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010;\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\u0004\u0012\u00020)\u0018\u00010.X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00102\"\u0004\b=\u00104R\u0016\u0010>\u001a\u0004\u0018\u00010?8DX\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0016\u0010B\u001a\u0004\u0018\u00010?8BX\u0004¢\u0006\u0006\u001a\u0004\bC\u0010AR\u0016\u0010D\u001a\u0004\u0018\u00010?8@X\u0004¢\u0006\u0006\u001a\u0004\bE\u0010AR$\u0010\u000e\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020/8V@VX\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006M"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "editText", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "value", "", "error", "getError", "()Ljava/lang/CharSequence;", "setError", "(Ljava/lang/CharSequence;)V", "example", "getExample", "setExample", "hint", "getHint", "setHint", "initizationFinishedCalled", "", "<set-?>", "Lcom/google/android/material/textfield/TextInputLayout;", "inputLayout", "getInputLayout", "()Lcom/google/android/material/textfield/TextInputLayout;", "setInputLayout$idensic_mobile_sdk_ui_release", "(Lcom/google/android/material/textfield/TextInputLayout;)V", "label", "getLabel", "setLabel", "onClear", "Lkotlin/Function0;", "", "getOnClear", "()Lkotlin/jvm/functions/Function0;", "setOnClear", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "", "onLinkClicked", "getOnLinkClicked", "()Lkotlin/jvm/functions/Function1;", "setOnLinkClicked", "(Lkotlin/jvm/functions/Function1;)V", "onSubmitForm", "Ljava/lang/Runnable;", "getOnSubmitForm", "()Ljava/lang/Runnable;", "setOnSubmitForm", "(Ljava/lang/Runnable;)V", "textChangedCallback", "getTextChangedCallback", "setTextChangedCallback", "tvError", "Landroid/widget/TextView;", "getTvError", "()Landroid/widget/TextView;", "tvExample", "getTvExample", "tvLabel", "getTvLabel$idensic_mobile_sdk_ui_release", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "clear", "onAttachedToWindow", "onInitializationFinished", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SNSApplicantDataBaseFieldView extends ConstraintLayout {
    private boolean initizationFinishedCalled;
    private TextInputLayout inputLayout;
    private Function0<Unit> onClear;
    private Function1<? super String, Unit> onLinkClicked;
    private Runnable onSubmitForm;
    private Function1<? super String, Unit> textChangedCallback;

    public SNSApplicantDataBaseFieldView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSApplicantDataBaseFieldView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_applicantDataFieldViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSApplicantDataFieldView : i11);
    }

    private final TextView getTvExample() {
        return (TextView) findViewById(R$id.sns_example);
    }

    public void clear() {
        Function0<Unit> function0 = this.onClear;
        if (function0 != null) {
            function0.invoke();
        }
        setOnLinkClicked((Function1<? super String, Unit>) null);
        this.textChangedCallback = null;
    }

    public final EditText getEditText() {
        TextInputLayout textInputLayout = this.inputLayout;
        if (textInputLayout != null) {
            return textInputLayout.getEditText();
        }
        return null;
    }

    public CharSequence getError() {
        TextInputLayout textInputLayout = this.inputLayout;
        if (textInputLayout != null) {
            return textInputLayout.getError();
        }
        return null;
    }

    public final CharSequence getExample() {
        TextView tvExample = getTvExample();
        if (tvExample != null) {
            return tvExample.getText();
        }
        return null;
    }

    public final CharSequence getHint() {
        EditText editText;
        TextInputLayout textInputLayout = this.inputLayout;
        if (textInputLayout == null || (editText = textInputLayout.getEditText()) == null) {
            return null;
        }
        return editText.getHint();
    }

    public final TextInputLayout getInputLayout() {
        return this.inputLayout;
    }

    public abstract CharSequence getLabel();

    public final Function0<Unit> getOnClear() {
        return this.onClear;
    }

    public Function1<String, Unit> getOnLinkClicked() {
        return this.onLinkClicked;
    }

    public final Runnable getOnSubmitForm() {
        return this.onSubmitForm;
    }

    public final Function1<String, Unit> getTextChangedCallback() {
        return this.textChangedCallback;
    }

    /* access modifiers changed from: protected */
    public final TextView getTvError() {
        return (TextView) findViewById(R$id.sns_error);
    }

    public final TextView getTvLabel$idensic_mobile_sdk_ui_release() {
        return (TextView) findViewById(R$id.sns_label);
    }

    @NotNull
    public String getValue() {
        EditText editText;
        SNSTextInputEditText sNSTextInputEditText;
        String rawText;
        TextInputLayout textInputLayout = this.inputLayout;
        Editable editable = null;
        if (textInputLayout != null) {
            editText = textInputLayout.getEditText();
        } else {
            editText = null;
        }
        if (editText instanceof SNSTextInputEditText) {
            sNSTextInputEditText = (SNSTextInputEditText) editText;
        } else {
            sNSTextInputEditText = null;
        }
        if (sNSTextInputEditText != null && (rawText = sNSTextInputEditText.getRawText()) != null) {
            return rawText;
        }
        if (editText != null) {
            editable = editText.getText();
        }
        return String.valueOf(editable);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.initizationFinishedCalled) {
            throw new IllegalStateException(("onInitializationFinished not called for " + h.a((Object) this)).toString());
        }
    }

    /* access modifiers changed from: protected */
    public final void onInitializationFinished() {
        this.initizationFinishedCalled = true;
        EditText editText = getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new SNSApplicantDataBaseFieldView$onInitializationFinished$$inlined$addTextChangedListener$default$1(this));
        }
        TextView tvLabel$idensic_mobile_sdk_ui_release = getTvLabel$idensic_mobile_sdk_ui_release();
        if (tvLabel$idensic_mobile_sdk_ui_release != null) {
            ThemeHelper.INSTANCE.applyTheme(tvLabel$idensic_mobile_sdk_ui_release, SNSTypographyElement.SUBTITLE1, SNSColorElement.CONTENT_STRONG);
        }
    }

    public void setError(CharSequence charSequence) {
        EditText editText;
        TextInputLayout textInputLayout = this.inputLayout;
        if (textInputLayout != null) {
            textInputLayout.setError(charSequence);
        }
        TextInputLayout textInputLayout2 = this.inputLayout;
        if (textInputLayout2 != null && (editText = textInputLayout2.getEditText()) != null) {
            editText.setSelection(getValue().length());
        }
    }

    public final void setExample(CharSequence charSequence) {
        TextView tvExample = getTvExample();
        if (tvExample != null) {
            h.a(tvExample, charSequence);
        }
    }

    public final void setHint(CharSequence charSequence) {
        TextInputLayout textInputLayout = this.inputLayout;
        EditText editText = textInputLayout != null ? textInputLayout.getEditText() : null;
        if (editText != null) {
            editText.setHint(charSequence);
        }
    }

    public final void setInputLayout$idensic_mobile_sdk_ui_release(TextInputLayout textInputLayout) {
        this.inputLayout = textInputLayout;
    }

    public abstract void setLabel(CharSequence charSequence);

    public final void setOnClear(Function0<Unit> function0) {
        this.onClear = function0;
    }

    public void setOnLinkClicked(Function1<? super String, Unit> function1) {
        TextView tvLabel$idensic_mobile_sdk_ui_release = getTvLabel$idensic_mobile_sdk_ui_release();
        if (tvLabel$idensic_mobile_sdk_ui_release != null) {
            ExtensionsKt.handleUrlClicks(tvLabel$idensic_mobile_sdk_ui_release, function1);
        }
        TextView tvExample = getTvExample();
        if (tvExample != null) {
            ExtensionsKt.handleUrlClicks(tvExample, function1);
        }
        this.onLinkClicked = function1;
    }

    public final void setOnSubmitForm(Runnable runnable) {
        this.onSubmitForm = runnable;
    }

    public final void setTextChangedCallback(Function1<? super String, Unit> function1) {
        this.textChangedCallback = function1;
    }

    public void setValue(@NotNull String str) {
        EditText editText;
        EditText editText2;
        TextInputLayout textInputLayout = this.inputLayout;
        if (!(textInputLayout == null || (editText2 = textInputLayout.getEditText()) == null)) {
            editText2.setText(str);
        }
        TextInputLayout textInputLayout2 = this.inputLayout;
        if (textInputLayout2 != null && (editText = textInputLayout2.getEditText()) != null) {
            editText.setSelection(str.length());
        }
    }

    public SNSApplicantDataBaseFieldView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}

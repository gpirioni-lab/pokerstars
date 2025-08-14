package com.plaid.internal.core.ui_components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.plaid.link.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010#\u001a\u00020\r¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rR*\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188F@FX\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006&"}, d2 = {"Lcom/plaid/internal/core/ui_components/PlaidInput;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "enabled", "", "setEnabled", "", "hint", "setHint", "label", "setLabel", "error", "setError", "", "inputType", "setInputType", "isLoading", "k", "Z", "getLoading", "()Z", "setLoading", "(Z)V", "loading", "", "value", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "text", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ui-components_release"}, k = 1, mv = {1, 6, 0})
public final class PlaidInput extends ConstraintLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final TextInputLayout f21945a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final TextInputEditText f21946b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final View f21947c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final View f21948d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f21949e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f21950f;

    /* renamed from: g  reason: collision with root package name */
    public CharSequence f21951g;

    /* renamed from: h  reason: collision with root package name */
    public CharSequence f21952h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f21953i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final TextWatcher f21954j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f21955k;

    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PlaidInput f21956a;

        public a(PlaidInput plaidInput) {
            this.f21956a = plaidInput;
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            this.f21956a.setError("");
        }
    }

    public PlaidInput(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    public PlaidInput(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlaidInput(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static final void a(View view) {
    }

    public final void a() {
        this.f21946b.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.f21946b.invalidate();
    }

    public final boolean getLoading() {
        return this.f21955k;
    }

    public final String getText() {
        Editable text = this.f21945a.getEditText().getText();
        if (text == null) {
            return null;
        }
        return text.toString();
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f21945a.setEnabled(z10);
        this.f21953i = z10;
    }

    public final void setError(CharSequence charSequence) {
        int i10;
        View view = this.f21948d;
        int i11 = 8;
        if (TextUtils.isEmpty(charSequence)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        view.setVisibility(i10);
        LinearLayout linearLayout = this.f21949e;
        if (!TextUtils.isEmpty(charSequence)) {
            i11 = 0;
        }
        linearLayout.setVisibility(i11);
        this.f21950f.setText(charSequence);
    }

    public final void setHint(CharSequence charSequence) {
        this.f21951g = charSequence;
        this.f21946b.setHint(charSequence);
        this.f21945a.setHintEnabled(true);
    }

    public final void setInputType(int i10) {
        EditText editText = this.f21945a.getEditText();
        if (editText != null) {
            editText.setInputType(i10);
        }
    }

    public final void setLabel(CharSequence charSequence) {
        this.f21952h = charSequence;
        this.f21945a.setHint(charSequence);
    }

    public final void setLoading(boolean z10) {
        boolean z11;
        CharSequence charSequence;
        String str;
        this.f21955k = z10;
        setError("");
        CharSequence charSequence2 = null;
        if (this.f21955k) {
            this.f21946b.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f21946b.invalidate();
        }
        TextInputLayout textInputLayout = this.f21945a;
        int i10 = 0;
        if (this.f21955k) {
            z11 = false;
        } else {
            z11 = this.f21953i;
        }
        textInputLayout.setEnabled(z11);
        if (this.f21955k) {
            EditText editText = this.f21945a.getEditText();
            if (editText != null) {
                editText.removeTextChangedListener(this.f21954j);
            }
        } else {
            EditText editText2 = this.f21945a.getEditText();
            if (editText2 != null) {
                editText2.addTextChangedListener(this.f21954j);
            }
        }
        EditText editText3 = this.f21945a.getEditText();
        if (editText3 != null) {
            if (this.f21955k) {
                str = null;
            } else {
                str = getText();
            }
            editText3.setText(str);
        }
        EditText editText4 = this.f21945a.getEditText();
        if (editText4 != null) {
            if (this.f21955k) {
                charSequence = null;
            } else {
                charSequence = this.f21951g;
            }
            editText4.setHint(charSequence);
        }
        TextInputLayout textInputLayout2 = this.f21945a;
        if (!this.f21955k) {
            charSequence2 = this.f21952h;
        }
        textInputLayout2.setHint(charSequence2);
        View view = this.f21947c;
        if (!this.f21955k) {
            i10 = 8;
        }
        view.setVisibility(i10);
    }

    public final void setText(String str) {
        this.f21945a.getEditText().setText(str);
    }

    public PlaidInput(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21951g = "";
        this.f21952h = "";
        this.f21953i = true;
        View.inflate(context, R.layout.plaid_input, this);
        TextInputLayout textInputLayout = (TextInputLayout) findViewById(R.id.plaid_input_layout);
        this.f21945a = textInputLayout;
        this.f21946b = (TextInputEditText) findViewById(R.id.plaid_input_edit_text);
        View findViewById = findViewById(R.id.loading_layout);
        this.f21947c = findViewById;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.loading_layout_view);
        this.f21948d = findViewById(R.id.error_guide);
        this.f21949e = (LinearLayout) findViewById(R.id.error_view);
        this.f21950f = (TextView) findViewById(R.id.error_text);
        textInputLayout.setErrorIconDrawable((Drawable) new ColorDrawable(0));
        a aVar = new a(this);
        this.f21954j = aVar;
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editText.addTextChangedListener(aVar);
        }
        findViewById.setOnClickListener(new jd.a());
        TextPaint textPaint = new TextPaint(129);
        textPaint.setTextSize(15.0f);
        textPaint.setTypeface(textInputLayout.getTypeface());
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaidInput, 0, 0);
            setHint(obtainStyledAttributes.getText(R.styleable.PlaidInput_plaid_hint));
            if (obtainStyledAttributes.getBoolean(R.styleable.PlaidInput_hide_lock, false)) {
                a();
            }
            obtainStyledAttributes.recycle();
        }
    }
}

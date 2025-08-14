package com.plaid.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.plaid.link.R;
import id.a0;
import id.b0;
import id.y;
import id.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public abstract class qc extends ConstraintLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m f23192a = o.a(new d(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final m f23193b = o.a(new a(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final m f23194c = o.a(new b(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final m f23195d = o.a(new c(this));

    public static final class a extends t implements Function0<TextView> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qc f23196a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(qc qcVar) {
            super(0);
            this.f23196a = qcVar;
        }

        public Object invoke() {
            return (TextView) this.f23196a.findViewById(R.id.plaidDescriptorText);
        }
    }

    public static final class b extends t implements Function0<TextView> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qc f23197a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(qc qcVar) {
            super(0);
            this.f23197a = qcVar;
        }

        public Object invoke() {
            return (TextView) this.f23197a.findViewById(R.id.plaidMetaText);
        }
    }

    public static final class c extends t implements Function0<ImageView> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qc f23198a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(qc qcVar) {
            super(0);
            this.f23198a = qcVar;
        }

        public Object invoke() {
            return (ImageView) this.f23198a.findViewById(R.id.plaidTrailingIcon);
        }
    }

    public static final class d extends t implements Function0<TextView> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qc f23199a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(qc qcVar) {
            super(0);
            this.f23199a = qcVar;
        }

        public Object invoke() {
            return (TextView) this.f23199a.findViewById(R.id.plaidValueText);
        }
    }

    public qc(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.plaid_space_1x);
        setBackgroundResource(R.drawable.plaid_list_item_background);
        setClickable(true);
        setFocusable(true);
        setEnabled(true);
        setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        setOnClickListener(new y(this));
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaidListItemSelection, 0, 0);
            setValue(obtainStyledAttributes.getText(R.styleable.PlaidListItemSelection_plaid_list_item_value));
            setDescriptor(obtainStyledAttributes.getText(R.styleable.PlaidListItemSelection_plaid_list_item_descriptor));
            setMeta(obtainStyledAttributes.getText(R.styleable.PlaidListItemSelection_plaid_list_item_meta));
            setTrailingIcon(obtainStyledAttributes.getDrawable(R.styleable.PlaidListItemSelection_plaid_list_item_trailing_icon));
            obtainStyledAttributes.recycle();
        }
        setOnTouchListener(new z(this));
    }

    public static final void a(qc qcVar, View view) {
        qcVar.getPlaidCompoundButton().setChecked(!qcVar.getPlaidCompoundButton().isChecked());
    }

    private final TextView getPlaidDescriptorText() {
        return (TextView) this.f23193b.getValue();
    }

    private final TextView getPlaidMetaText() {
        return (TextView) this.f23194c.getValue();
    }

    private final ImageView getPlaidTrailingIcon() {
        return (ImageView) this.f23195d.getValue();
    }

    private final TextView getPlaidValueText() {
        return (TextView) this.f23192a.getValue();
    }

    @NotNull
    public abstract CompoundButton getPlaidCompoundButton();

    public final void setChecked(boolean z10) {
        getPlaidCompoundButton().setChecked(z10);
    }

    public final void setDescriptor(CharSequence charSequence) {
        boolean z10;
        TextView plaidDescriptorText = getPlaidDescriptorText();
        int i10 = 0;
        if (charSequence == null || charSequence.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!(true ^ z10)) {
            i10 = 8;
        }
        plaidDescriptorText.setVisibility(i10);
        getPlaidDescriptorText().setText(charSequence);
    }

    public final void setIsEnabled(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            getPlaidCompoundButton().setEnabled(bool.booleanValue());
            getPlaidValueText().setEnabled(bool.booleanValue());
            getPlaidDescriptorText().setEnabled(bool.booleanValue());
            getPlaidMetaText().setEnabled(bool.booleanValue());
            super.setEnabled(bool.booleanValue());
        }
    }

    public final void setMeta(CharSequence charSequence) {
        boolean z10;
        TextView plaidMetaText = getPlaidMetaText();
        int i10 = 0;
        if (charSequence == null || charSequence.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!(true ^ z10)) {
            i10 = 8;
        }
        plaidMetaText.setVisibility(i10);
        getPlaidMetaText().setText(charSequence);
    }

    public final void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        getPlaidCompoundButton().setOnCheckedChangeListener(new a0(this, onCheckedChangeListener));
    }

    public final void setTrailingIcon(Drawable drawable) {
        if (drawable == null) {
            getPlaidTrailingIcon().setVisibility(8);
            return;
        }
        getPlaidTrailingIcon().setVisibility(0);
        getPlaidTrailingIcon().setImageDrawable(drawable);
    }

    public final void setValue(@NotNull CharSequence charSequence) {
        getPlaidValueText().setText(charSequence);
    }

    public static final boolean a(qc qcVar, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            qcVar.a(!qcVar.getPlaidCompoundButton().isChecked());
        } else if (action != 1) {
            qcVar.a(qcVar.getPlaidCompoundButton().isChecked());
        } else {
            qcVar.performClick();
        }
        return true;
    }

    public static final void a(qc qcVar, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, CompoundButton compoundButton, boolean z10) {
        qcVar.a(z10);
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    public final void a(boolean z10) {
        float translationZ = getTranslationZ();
        float dimension = z10 ? getResources().getDimension(R.dimen.plaid_shadow3_elevation) : 0.0f;
        if (!(translationZ == dimension)) {
            animate().translationZ(dimension).withEndAction(new b0(this, dimension));
        }
    }

    public static final void a(qc qcVar, float f10) {
        qcVar.setTranslationZ(f10);
    }
}

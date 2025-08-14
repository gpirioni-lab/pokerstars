package com.plaid.internal.core.ui_components;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.plaid.link.R;
import f4.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00105\u001a\u000204\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\b\b\u0002\u00108\u001a\u00020\u0002¢\u0006\u0004\b9\u0010:J\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0010\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0014\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u0017\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R#\u0010(\u001a\n $*\u0004\u0018\u00010#0#8FX\u0002¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010'R#\u0010-\u001a\n $*\u0004\u0018\u00010)0)8BX\u0002¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010,R#\u00100\u001a\n $*\u0004\u0018\u00010)0)8BX\u0002¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b/\u0010,R#\u00103\u001a\n $*\u0004\u0018\u00010#0#8FX\u0002¢\u0006\f\n\u0004\b1\u0010\u001f\u001a\u0004\b2\u0010'¨\u0006;"}, d2 = {"Lcom/plaid/internal/core/ui_components/PlaidListItemInstitution;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "imageResId", "", "setImageResId", "", "imageUrl", "setImageUrl", "Landroid/graphics/drawable/Drawable;", "image", "setImage", "color", "setImageColor", "", "title", "setTitle", "subtitle", "setSubtitle", "drawableResId", "setCtaResId", "drawable", "setCta", "Landroid/view/View$OnClickListener;", "listener", "setCtaClickListener", "", "enabled", "setIsEnabled", "(Ljava/lang/Boolean;)V", "a", "Lsk/m;", "getDisabledColor", "()I", "disabledColor", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "b", "getPlaidListItemImage", "()Landroid/widget/ImageView;", "plaidListItemImage", "Landroid/widget/TextView;", "c", "getPlaidListItemTitle", "()Landroid/widget/TextView;", "plaidListItemTitle", "d", "getPlaidListItemSubtitle", "plaidListItemSubtitle", "e", "getPlaidListItemCta", "plaidListItemCta", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ui-components_release"}, k = 1, mv = {1, 6, 0})
public final class PlaidListItemInstitution extends ConstraintLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m f21968a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final m f21969b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final m f21970c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final m f21971d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final m f21972e;

    /* renamed from: f  reason: collision with root package name */
    public f4.e f21973f;

    public static final class a extends t implements Function0<Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f21974a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.f21974a = context;
        }

        public Object invoke() {
            Resources.Theme theme = this.f21974a.getTheme();
            int i10 = R.attr.plaidDisabledListItemBackgroundColor;
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(i10, typedValue, true);
            return Integer.valueOf(typedValue.data);
        }
    }

    public static final class b extends t implements Function0<ImageView> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PlaidListItemInstitution f21975a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(PlaidListItemInstitution plaidListItemInstitution) {
            super(0);
            this.f21975a = plaidListItemInstitution;
        }

        public Object invoke() {
            return (ImageView) this.f21975a.findViewById(R.id.plaidListItemCta);
        }
    }

    public static final class c extends t implements Function0<ImageView> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PlaidListItemInstitution f21976a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(PlaidListItemInstitution plaidListItemInstitution) {
            super(0);
            this.f21976a = plaidListItemInstitution;
        }

        public Object invoke() {
            return (ImageView) this.f21976a.findViewById(R.id.plaidListItemImage);
        }
    }

    public static final class d extends t implements Function0<TextView> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PlaidListItemInstitution f21977a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(PlaidListItemInstitution plaidListItemInstitution) {
            super(0);
            this.f21977a = plaidListItemInstitution;
        }

        public Object invoke() {
            return (TextView) this.f21977a.findViewById(R.id.plaidListItemSubtitle);
        }
    }

    public static final class e extends t implements Function0<TextView> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PlaidListItemInstitution f21978a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(PlaidListItemInstitution plaidListItemInstitution) {
            super(0);
            this.f21978a = plaidListItemInstitution;
        }

        public Object invoke() {
            return (TextView) this.f21978a.findViewById(R.id.plaidListItemTitle);
        }
    }

    public PlaidListItemInstitution(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    public PlaidListItemInstitution(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlaidListItemInstitution(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final int getDisabledColor() {
        return ((Number) this.f21968a.getValue()).intValue();
    }

    private final TextView getPlaidListItemSubtitle() {
        return (TextView) this.f21971d.getValue();
    }

    private final TextView getPlaidListItemTitle() {
        return (TextView) this.f21970c.getValue();
    }

    public final ImageView getPlaidListItemCta() {
        return (ImageView) this.f21972e.getValue();
    }

    public final ImageView getPlaidListItemImage() {
        return (ImageView) this.f21969b.getValue();
    }

    public void onDetachedFromWindow() {
        f4.e eVar = this.f21973f;
        if (eVar != null) {
            eVar.dispose();
        }
        super.onDetachedFromWindow();
    }

    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(R.dimen.plaid_list_item_size), 1073741824));
    }

    public final void setCta(Drawable drawable) {
        boolean z10;
        getPlaidListItemCta().setImageDrawable(drawable);
        ImageView plaidListItemCta = getPlaidListItemCta();
        int i10 = 0;
        if (drawable != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            i10 = 8;
        }
        plaidListItemCta.setVisibility(i10);
    }

    public final void setCtaClickListener(View.OnClickListener onClickListener) {
        getPlaidListItemCta().setOnClickListener(onClickListener);
    }

    public final void setCtaResId(int i10) {
        getPlaidListItemCta().setImageResource(i10);
        getPlaidListItemCta().setVisibility(0);
    }

    public final void setImage(Drawable drawable) {
        getPlaidListItemImage().setImageDrawable(drawable);
    }

    public final void setImageColor(int i10) {
        getPlaidListItemImage().setBackgroundColor(i10);
    }

    public final void setImageResId(int i10) {
        getPlaidListItemImage().setImageResource(i10);
    }

    public final void setImageUrl(@NotNull String str) {
        ImageView plaidListItemImage = getPlaidListItemImage();
        v3.d a10 = v3.a.a(plaidListItemImage.getContext());
        h.a i10 = new h.a(plaidListItemImage.getContext()).b(str).i(plaidListItemImage);
        Unit unit = Unit.f39065a;
        this.f21973f = a10.b(i10.a());
    }

    public final void setIsEnabled(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            setClickable(bool.booleanValue());
            setFocusable(bool.booleanValue());
            getPlaidListItemTitle().setEnabled(bool.booleanValue());
            getPlaidListItemSubtitle().setEnabled(bool.booleanValue());
            if (!bool.booleanValue()) {
                getPlaidListItemImage().setColorFilter(getDisabledColor(), PorterDuff.Mode.SRC_IN);
            } else {
                getPlaidListItemImage().clearColorFilter();
            }
        }
    }

    public final void setSubtitle(CharSequence charSequence) {
        getPlaidListItemSubtitle().setText(charSequence);
    }

    public final void setTitle(CharSequence charSequence) {
        getPlaidListItemTitle().setText(charSequence);
    }

    public PlaidListItemInstitution(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21968a = o.a(new a(context));
        this.f21969b = o.a(new c(this));
        this.f21970c = o.a(new e(this));
        this.f21971d = o.a(new d(this));
        this.f21972e = o.a(new b(this));
        View.inflate(context, R.layout.plaid_list_item_institution, this);
        setClickable(true);
        setFocusable(true);
        setEnabled(true);
        setBackgroundResource(R.drawable.plaid_list_item_background);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaidListItemInstitution, 0, 0);
            setImage(obtainStyledAttributes.getDrawable(R.styleable.PlaidListItemInstitution_plaid_image));
            setTitle(obtainStyledAttributes.getText(R.styleable.PlaidListItemInstitution_plaid_title));
            setSubtitle(obtainStyledAttributes.getText(R.styleable.PlaidListItemInstitution_plaid_subtitle));
            setCta(obtainStyledAttributes.getDrawable(R.styleable.PlaidListItemInstitution_plaid_list_item_cta));
            obtainStyledAttributes.recycle();
        }
    }
}

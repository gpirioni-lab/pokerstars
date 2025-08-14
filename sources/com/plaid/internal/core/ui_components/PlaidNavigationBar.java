package com.plaid.internal.core.ui_components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.plaid.link.R;
import jd.c;
import jd.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u001c\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u001c\u0010\b\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¨\u0006\u0014"}, d2 = {"Lcom/plaid/internal/core/ui_components/PlaidNavigationBar;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "listener", "", "setOnBackClickListener", "Lkotlin/Function1;", "Landroid/view/View;", "setOnExitClickListener", "", "charSequence", "setText", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ui-components_release"}, k = 1, mv = {1, 6, 0})
public final class PlaidNavigationBar extends LinearLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ImageView f21987a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f21988b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f21989c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f21990d;

    public PlaidNavigationBar(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    public PlaidNavigationBar(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlaidNavigationBar(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static final void a(Function1 function1, View view) {
        function1.invoke(view);
    }

    public static final void b(Function1 function1, View view) {
        function1.invoke(view);
    }

    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(R.dimen.plaid_navigation_height), 1073741824));
    }

    public final void setOnBackClickListener(View.OnClickListener onClickListener) {
        this.f21987a.setVisibility(onClickListener != null ? 0 : 4);
        this.f21987a.setOnClickListener(onClickListener);
    }

    public final void setOnExitClickListener(View.OnClickListener onClickListener) {
        this.f21990d.setVisibility(onClickListener != null ? 0 : 4);
        this.f21990d.setOnClickListener(onClickListener);
    }

    public final void setText(CharSequence charSequence) {
        this.f21989c.setVisibility(0);
        this.f21988b.setVisibility(8);
        this.f21989c.setText(charSequence);
    }

    public PlaidNavigationBar(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(0);
        View.inflate(context, R.layout.plaid_navigation, this);
        this.f21987a = (ImageView) findViewById(R.id.plaid_back_icon);
        this.f21988b = (ImageView) findViewById(R.id.plaid_logo);
        this.f21989c = (TextView) findViewById(R.id.plaid_navbar_title);
        this.f21990d = (ImageView) findViewById(R.id.plaid_close_icon);
    }

    public final void setOnBackClickListener(Function1<? super View, Unit> function1) {
        this.f21987a.setVisibility(function1 != null ? 0 : 4);
        this.f21987a.setOnClickListener(function1 == null ? null : new c(function1));
    }

    public final void setOnExitClickListener(Function1<? super View, Unit> function1) {
        this.f21990d.setVisibility(function1 != null ? 0 : 4);
        this.f21990d.setOnClickListener(function1 == null ? null : new d(function1));
    }
}

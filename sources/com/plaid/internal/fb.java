package com.plaid.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.plaid.link.R;
import id.n;
import id.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class fb extends LinearLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ImageView f22157a = ((ImageView) findViewById(R.id.plaid_image));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22158b = ((TextView) findViewById(R.id.plaid_bottom_sheet_title));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f22159c = ((TextView) findViewById(R.id.plaid_bottom_sheet_summary));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f22160d = ((TextView) findViewById(R.id.plaid_bottom_sheet_primary_button));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f22161e = ((TextView) findViewById(R.id.plaid_bottom_sheet_secondary_button));

    public fb(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        View.inflate(context, R.layout.plaid_bottom_sheet, this);
        setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.plaid_space_2x));
    }

    public final void a(String str, @NotNull Function1<? super View, Unit> function1) {
        rf.a(this.f22160d, str);
        this.f22160d.setOnClickListener(new n(function1));
    }

    public final void b(String str, @NotNull Function1<? super View, Unit> function1) {
        if (str.length() == 0) {
            this.f22161e.setVisibility(8);
        } else {
            this.f22161e.setVisibility(0);
            this.f22161e.setText(str);
        }
        this.f22161e.setOnClickListener(new o(function1));
    }

    public final void setImage(Drawable drawable) {
        if (drawable == null) {
            this.f22157a.setVisibility(8);
            return;
        }
        this.f22157a.setVisibility(0);
        this.f22157a.setImageDrawable(drawable);
    }

    public final void setSummary(String str) {
        rf.a(this.f22159c, str);
    }

    public final void setTitle(String str) {
        rf.a(this.f22158b, str);
    }

    public static final void a(Function1 function1, View view) {
        function1.invoke(view);
    }

    public static final void b(Function1 function1, View view) {
        function1.invoke(view);
    }
}

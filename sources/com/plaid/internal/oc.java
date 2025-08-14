package com.plaid.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import androidx.core.content.res.h;
import com.plaid.link.R;
import id.v;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class oc extends qc {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final m f23001e;

    public static final class a extends t implements Function0<CompoundButton> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ oc f23002a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Context f23003b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(oc ocVar, Context context) {
            super(0);
            this.f23002a = ocVar;
            this.f23003b = context;
        }

        public Object invoke() {
            View findViewById = this.f23002a.findViewById(R.id.plaidCheckBox);
            Context context = this.f23003b;
            CompoundButton compoundButton = (CompoundButton) findViewById;
            compoundButton.setClickable(false);
            compoundButton.setButtonTintList(h.e(compoundButton.getResources(), R.color.plaid_compound_button_background, context.getTheme()));
            return compoundButton;
        }
    }

    public oc(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f23001e = o.a(new a(this, context));
        View.inflate(context, R.layout.plaid_list_item_multi_line_check_box_selection, this);
        getPlaidCompoundButton().setOnCheckedChangeListener(new v(this));
    }

    public static final void a(oc ocVar, CompoundButton compoundButton, boolean z10) {
        ocVar.a(z10);
    }

    @NotNull
    public CompoundButton getPlaidCompoundButton() {
        return (CompoundButton) this.f23001e.getValue();
    }
}

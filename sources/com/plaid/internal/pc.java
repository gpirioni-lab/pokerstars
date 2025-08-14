package com.plaid.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import androidx.core.content.res.h;
import com.plaid.link.R;
import id.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class pc extends qc {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final m f23110e;

    public static final class a extends t implements Function0<CompoundButton> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ pc f23111a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Context f23112b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(pc pcVar, Context context) {
            super(0);
            this.f23111a = pcVar;
            this.f23112b = context;
        }

        public Object invoke() {
            View findViewById = this.f23111a.findViewById(R.id.plaidRadioButton);
            Context context = this.f23112b;
            CompoundButton compoundButton = (CompoundButton) findViewById;
            compoundButton.setClickable(false);
            compoundButton.setButtonTintList(h.e(compoundButton.getResources(), R.color.plaid_compound_button_background, context.getTheme()));
            return compoundButton;
        }
    }

    public pc(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f23110e = o.a(new a(this, context));
        View.inflate(context, R.layout.plaid_list_item_multi_line_radio_button_selection, this);
        getPlaidCompoundButton().setOnCheckedChangeListener(new x(this));
    }

    public static final void a(pc pcVar, CompoundButton compoundButton, boolean z10) {
        pcVar.a(z10);
    }

    @NotNull
    public CompoundButton getPlaidCompoundButton() {
        return (CompoundButton) this.f23110e.getValue();
    }
}

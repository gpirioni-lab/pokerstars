package com.plaid.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.plaid.link.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.r;

public final class rc extends ConstraintLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m f23228a = o.a(new d(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final m f23229b = o.a(new c(this));

    public enum a {
        LEADING_LABEL,
        TRAILING_LABEL
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23231a;

        static {
            int[] iArr = new int[a.values().length];
            iArr[a.LEADING_LABEL.ordinal()] = 1;
            iArr[a.TRAILING_LABEL.ordinal()] = 2;
            f23231a = iArr;
        }
    }

    public static final class c extends t implements Function0<TextView> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rc f23232a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(rc rcVar) {
            super(0);
            this.f23232a = rcVar;
        }

        public Object invoke() {
            return (TextView) this.f23232a.findViewById(R.id.label);
        }
    }

    public static final class d extends t implements Function0<TextView> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rc f23233a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(rc rcVar) {
            super(0);
            this.f23233a = rcVar;
        }

        public Object invoke() {
            return (TextView) this.f23233a.findViewById(R.id.title);
        }
    }

    public rc(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        View.inflate(context, R.layout.plaid_list_item_table_row, this);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaidListItemTableRow, 0, 0);
            setTitle(obtainStyledAttributes.getText(R.styleable.PlaidListItemTableRow_plaid_title));
            setLabel(obtainStyledAttributes.getText(R.styleable.PlaidListItemTableRow_plaid_label));
            obtainStyledAttributes.recycle();
        }
    }

    private final TextView getTableRowLabel() {
        return (TextView) this.f23229b.getValue();
    }

    private final TextView getTableRowTitle() {
        return (TextView) this.f23228a.getValue();
    }

    public final void setLabel(CharSequence charSequence) {
        getTableRowLabel().setText(charSequence);
    }

    public final void setStyle(@NotNull a aVar) {
        int i10 = b.f23231a[aVar.ordinal()];
        if (i10 == 1) {
            int i11 = R.layout.plaid_list_item_table_row_leading;
            androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
            dVar.m(getContext(), i11);
            dVar.i(this);
        } else if (i10 == 2) {
            int i12 = R.layout.plaid_list_item_table_row_trailing;
            androidx.constraintlayout.widget.d dVar2 = new androidx.constraintlayout.widget.d();
            dVar2.m(getContext(), i12);
            dVar2.i(this);
        } else {
            throw new r();
        }
    }

    public final void setTitle(CharSequence charSequence) {
        getTableRowTitle().setText(charSequence);
    }
}

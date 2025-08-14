package com.liveperson.lp_structured_content.ui.customlayout;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import fa.b;
import u9.k;

public class CustomTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    public static final String f20984a = CustomTextView.class.getSimpleName();

    public CustomTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        b.a(this, context, attributeSet, k.A, k.B);
    }
}

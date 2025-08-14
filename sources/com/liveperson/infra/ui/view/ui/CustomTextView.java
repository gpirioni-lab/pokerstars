package com.liveperson.infra.ui.view.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import k9.j;
import p9.c;

public class CustomTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    public static final String f20919a = CustomTextView.class.getSimpleName();

    public CustomTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context, attributeSet);
    }

    private void c(Context context, AttributeSet attributeSet) {
        c.a(this, context, attributeSet, j.U, j.V);
    }

    public CustomTextView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        c(context, attributeSet);
    }
}

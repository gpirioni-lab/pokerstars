package com.liveperson.infra.ui.view.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import k9.j;
import p9.c;

public class CustomButton extends AppCompatButton {

    /* renamed from: a  reason: collision with root package name */
    public static final String f20917a = CustomButton.class.getSimpleName();

    public CustomButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        c.a(this, context, attributeSet, j.Q, j.R);
    }
}

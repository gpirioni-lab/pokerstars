package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.a;
import androidx.core.view.accessibility.l;

class ClickActionDelegate extends a {
    private final l.a clickAction;

    public ClickActionDelegate(Context context, int i10) {
        this.clickAction = new l.a(16, context.getString(i10));
    }

    public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        lVar.b(this.clickAction);
    }
}

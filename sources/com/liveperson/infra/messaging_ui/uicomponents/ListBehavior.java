package com.liveperson.infra.messaging_ui.uicomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.Snackbar;
import u7.c;

public class ListBehavior extends CoordinatorLayout.c<View> {
    public ListBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean layoutDependsOn(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        return view2 instanceof Snackbar.SnackbarLayout;
    }

    public boolean onDependentViewChanged(@NonNull CoordinatorLayout coordinatorLayout, View view, View view2) {
        view.setTranslationY(Math.min(0.0f, view2.getTranslationY() - ((float) view2.getHeight())));
        return true;
    }

    public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, @NonNull View view2) {
        c cVar = c.f17176a;
        cVar.a("ListBehavior", "onDependentViewRemoved parent.getBottom() = " + coordinatorLayout.getBottom() + " child.getBottom() = " + view.getBottom());
        super.onDependentViewRemoved(coordinatorLayout, view, view2);
        view.setTranslationY((float) Math.min(0, coordinatorLayout.getBottom() - view.getBottom()));
    }
}

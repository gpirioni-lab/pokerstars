package com.liveperson.infra.messaging_ui.uicomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.liveperson.infra.ui.view.sticky.StickyHeadersLinearLayoutManager;

public class StickyHeadersBehavior extends CoordinatorLayout.c<View> {
    public StickyHeadersBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void a(View view, float f10) {
        RecyclerView recyclerView = (RecyclerView) view;
        RecyclerView.p layoutManager = recyclerView.getLayoutManager();
        recyclerView.setTranslationY(f10);
        if (layoutManager instanceof StickyHeadersLinearLayoutManager) {
            ((StickyHeadersLinearLayoutManager) layoutManager).C(-f10);
        }
    }

    public boolean layoutDependsOn(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        return view2 instanceof Snackbar.SnackbarLayout;
    }

    public boolean onDependentViewChanged(@NonNull CoordinatorLayout coordinatorLayout, View view, View view2) {
        a(view, Math.min(0.0f, view2.getTranslationY() - ((float) view2.getHeight())));
        return true;
    }

    public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, @NonNull View view2) {
        super.onDependentViewRemoved(coordinatorLayout, view, view2);
        a(view, (float) Math.min(0, coordinatorLayout.getBottom() - view.getBottom()));
    }
}

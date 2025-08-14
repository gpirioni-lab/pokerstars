package com.pokerstars.mpbba.impl.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;

public class TabBarView extends LinearLayout {
    private BaseAdapter tabBarAdapter;

    public TabBarView(Context context) {
        this(context, (AttributeSet) null);
    }

    public void refreshView() {
        boolean z10;
        View view;
        BaseAdapter baseAdapter = this.tabBarAdapter;
        if (baseAdapter != null) {
            if (baseAdapter.getCount() == getChildCount()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                removeAllViews();
            }
            int count = this.tabBarAdapter.getCount();
            for (int i10 = 0; i10 < count; i10++) {
                if (getChildCount() > i10) {
                    view = getChildAt(i10);
                } else {
                    view = null;
                }
                View view2 = this.tabBarAdapter.getView(i10, view, this);
                if (!z10) {
                    addView(view2);
                }
            }
        }
    }

    public void setTabBarAdapter(BaseAdapter baseAdapter) {
        this.tabBarAdapter = baseAdapter;
    }

    public TabBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TabBarView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}

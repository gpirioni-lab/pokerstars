package com.pokerstars.casinog.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import com.pokerstars.mf.k1;

public final class MfGridLayoutManager extends GridLayoutManager {
    public MfGridLayoutManager(Context context, int i10) {
        super(context, i10);
    }

    public boolean supportsPredictiveItemAnimations() {
        if (k1.VIEW_PREDICTIVE_ITEM_ANIMATION.on()) {
            return super.supportsPredictiveItemAnimations();
        }
        return false;
    }

    public MfGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    public MfGridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i10, i11, z10);
    }
}

package com.pokerstars.casinog.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.pokerstars.mf.k1;

public class MfLinearLayoutManager extends LinearLayoutManager {
    public MfLinearLayoutManager(Context context) {
        super(context);
    }

    public boolean supportsPredictiveItemAnimations() {
        if (k1.VIEW_PREDICTIVE_ITEM_ANIMATION.on()) {
            return super.supportsPredictiveItemAnimations();
        }
        return false;
    }

    public MfLinearLayoutManager(Context context, int i10, boolean z10) {
        super(context, i10, z10);
    }

    public MfLinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}

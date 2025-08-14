package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.v2;
import androidx.core.view.x2;
import com.google.android.material.animation.AnimationUtils;
import java.util.Iterator;
import java.util.List;

class InsetsAnimationCallback extends v2.b {
    private int startTranslationY;
    private int startY;
    private final int[] tmpLocation = new int[2];
    private final View view;

    public InsetsAnimationCallback(View view2) {
        super(0);
        this.view = view2;
    }

    public void onEnd(@NonNull v2 v2Var) {
        this.view.setTranslationY(0.0f);
    }

    public void onPrepare(@NonNull v2 v2Var) {
        this.view.getLocationOnScreen(this.tmpLocation);
        this.startY = this.tmpLocation[1];
    }

    @NonNull
    public x2 onProgress(@NonNull x2 x2Var, @NonNull List<v2> list) {
        Iterator<v2> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            v2 next = it.next();
            if ((next.c() & x2.m.a()) != 0) {
                this.view.setTranslationY((float) AnimationUtils.lerp(this.startTranslationY, 0, next.b()));
                break;
            }
        }
        return x2Var;
    }

    @NonNull
    public v2.a onStart(@NonNull v2 v2Var, @NonNull v2.a aVar) {
        this.view.getLocationOnScreen(this.tmpLocation);
        int i10 = this.startY - this.tmpLocation[1];
        this.startTranslationY = i10;
        this.view.setTranslationY((float) i10);
        return aVar;
    }
}

package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

class u {
    static int a(RecyclerView.b0 b0Var, r rVar, View view, View view2, RecyclerView.p pVar, boolean z10) {
        if (pVar.getChildCount() == 0 || b0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(pVar.getPosition(view) - pVar.getPosition(view2)) + 1;
        }
        return Math.min(rVar.n(), rVar.d(view2) - rVar.g(view));
    }

    static int b(RecyclerView.b0 b0Var, r rVar, View view, View view2, RecyclerView.p pVar, boolean z10, boolean z11) {
        int i10;
        if (pVar.getChildCount() == 0 || b0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(pVar.getPosition(view), pVar.getPosition(view2));
        int max = Math.max(pVar.getPosition(view), pVar.getPosition(view2));
        if (z11) {
            i10 = Math.max(0, (b0Var.b() - max) - 1);
        } else {
            i10 = Math.max(0, min);
        }
        if (!z10) {
            return i10;
        }
        return Math.round((((float) i10) * (((float) Math.abs(rVar.d(view2) - rVar.g(view))) / ((float) (Math.abs(pVar.getPosition(view) - pVar.getPosition(view2)) + 1)))) + ((float) (rVar.m() - rVar.g(view))));
    }

    static int c(RecyclerView.b0 b0Var, r rVar, View view, View view2, RecyclerView.p pVar, boolean z10) {
        if (pVar.getChildCount() == 0 || b0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return b0Var.b();
        }
        return (int) ((((float) (rVar.d(view2) - rVar.g(view))) / ((float) (Math.abs(pVar.getPosition(view) - pVar.getPosition(view2)) + 1))) * ((float) b0Var.b()));
    }
}

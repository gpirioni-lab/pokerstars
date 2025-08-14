package com.plaid.internal;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.jetbrains.annotations.NotNull;

public final class rd extends RecyclerView.o {

    /* renamed from: a  reason: collision with root package name */
    public final int f23234a;

    public rd(int i10) {
        this.f23234a = i10;
    }

    public void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        super.getItemOffsets(rect, view, recyclerView, b0Var);
        int i10 = this.f23234a;
        rect.set(i10, i10, i10, i10);
    }
}

package com.sumsub.sns.core.presentation.base.adapter.decorator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.core.view.l2;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/decorator/DividersItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$o;", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$b0;", "state", "", "onDrawOver", "", "marginLeft", "F", "marginRight", "separatorHeight", "", "color", "I", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Paint;", "<init>", "(FFFI)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class DividersItemDecoration extends RecyclerView.o {
    private final int color;
    private final float marginLeft;
    private final float marginRight;
    @NotNull
    private final Paint paint;
    private final float separatorHeight;

    public DividersItemDecoration(float f10, float f11, float f12, int i10) {
        this.marginLeft = f10;
        this.marginRight = f11;
        this.separatorHeight = f12;
        this.color = i10;
        Paint paint2 = new Paint();
        paint2.setColor(i10);
        paint2.setStrokeWidth(f12);
        this.paint = paint2;
    }

    public void onDrawOver(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        int childCount = recyclerView.getChildCount();
        int i10 = 0;
        for (View next : l2.b(recyclerView)) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            View view = next;
            if (i10 != childCount - 1) {
                float bottom = (float) view.getBottom();
                canvas.drawLine(this.marginLeft, bottom, ((float) view.getRight()) - this.marginRight, bottom, this.paint);
            }
            i10 = i11;
        }
    }
}

package qd;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.jetbrains.annotations.NotNull;

public final class g extends RecyclerView.o {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f27746b;

    public interface a {
        View b();

        void r(View view);
    }

    public g(@NotNull a aVar) {
        this.f27746b = aVar;
    }

    private final int d(View view) {
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        return iArr[1];
    }

    public void onDrawOver(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        View b10 = this.f27746b.b();
        if (b10 != null) {
            int height = recyclerView.getHeight() - b10.getHeight();
            if (d(recyclerView) + height < d(b10)) {
                canvas.save();
                canvas.translate(0.0f, (float) height);
                b10.draw(canvas);
                canvas.restore();
            }
        }
    }
}

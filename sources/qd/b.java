package qd;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class b extends d {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f27737c;

    static final class a extends t implements Function0<Integer> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ RecyclerView f27738l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ View f27739m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(RecyclerView recyclerView, View view) {
            super(0);
            this.f27738l = recyclerView;
            this.f27739m = view;
        }

        @NotNull
        public final Integer invoke() {
            return Integer.valueOf(this.f27738l.getChildAdapterPosition(this.f27739m));
        }
    }

    public b(@NotNull int[] iArr, boolean z10) {
        super(Arrays.copyOf(iArr, iArr.length));
        this.f27737c = z10;
    }

    private static final int d(m<Integer> mVar) {
        return mVar.getValue().intValue();
    }

    public void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        super.getItemOffsets(rect, view, recyclerView, b0Var);
        m a10 = o.a(new a(recyclerView, view));
        if (this.f27737c && d(a10) == b0Var.b() - 1) {
            rect.setEmpty();
        }
    }
}

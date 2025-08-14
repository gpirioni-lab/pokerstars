package ze;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class c0 extends RecyclerView.u {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f40846d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayoutManager f40847a;

    /* renamed from: b  reason: collision with root package name */
    private int f40848b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f40849c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c0(int i10, @NotNull LinearLayoutManager linearLayoutManager) {
        this.f40847a = linearLayoutManager;
        this.f40848b = i10;
    }

    public final int a() {
        return this.f40848b;
    }

    public abstract void b();

    public void onScrolled(@NotNull RecyclerView recyclerView, int i10, int i11) {
        int i12;
        if (i11 > 0) {
            boolean z10 = true;
            if (this.f40847a.getItemCount() - 1 <= this.f40847a.findLastVisibleItemPosition()) {
                RecyclerView.h adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    i12 = adapter.getItemCount();
                } else {
                    i12 = 0;
                }
                if (this.f40848b != i12) {
                    z10 = false;
                }
                this.f40849c = z10;
                this.f40848b = i12 * 2;
                if (z10) {
                    this.f40849c = false;
                    b();
                }
            }
        }
    }
}

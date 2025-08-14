package nd;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import cf.s;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import we.i;
import ze.m;

public final class a0 extends RecyclerView.h<s> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<le.a0> f27216f;

    /* renamed from: g  reason: collision with root package name */
    private final Fragment f27217g;

    public a0(@NotNull List<? extends le.a0> list, Fragment fragment) {
        this.f27216f = list;
        this.f27217g = fragment;
    }

    /* access modifiers changed from: private */
    public static final boolean G(View view, MotionEvent motionEvent) {
        Integer num;
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 1) {
            i.f28681a.a(view);
        }
        if (view != null) {
            return view.onTouchEvent(motionEvent);
        }
        return true;
    }

    /* renamed from: F */
    public void onBindViewHolder(@NotNull s sVar, int i10) {
        m.f40873a.d(sVar, this.f27216f.get(i10), this.f27217g);
        sVar.itemView.setOnTouchListener(new z());
    }

    @NotNull
    /* renamed from: H */
    public s onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return m.f40873a.g("widget-badge-item", viewGroup);
    }

    public int getItemCount() {
        return this.f27216f.size();
    }
}

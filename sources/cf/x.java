package cf;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public final class x extends RecyclerView.h<w> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public List<f0> f30202f;

    public static final class a extends h.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f30203a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList<f0> f30204b;

        a(x xVar, ArrayList<f0> arrayList) {
            this.f30203a = xVar;
            this.f30204b = arrayList;
        }

        public boolean areContentsTheSame(int i10, int i11) {
            return Intrinsics.a(this.f30203a.f30202f.get(i10), this.f30204b.get(i11));
        }

        public boolean areItemsTheSame(int i10, int i11) {
            return i10 == i11;
        }

        public int getNewListSize() {
            return this.f30204b.size();
        }

        public int getOldListSize() {
            return this.f30203a.f30202f.size();
        }
    }

    public x(@NotNull List<f0> list) {
        this.f30202f = list;
    }

    /* renamed from: F */
    public void onBindViewHolder(@NotNull w wVar, int i10) {
        wVar.u(this.f30202f.get(i10), i10);
    }

    @NotNull
    /* renamed from: G */
    public w onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new w(LayoutInflater.from(viewGroup.getContext()).inflate(o1.blind_item, viewGroup, false), i10 == 0 ? "@blind-line-even-style" : "@blind-line-odd-style");
    }

    public final void H(@NotNull ArrayList<f0> arrayList) {
        h.b(new a(this, arrayList)).c(this);
    }

    public int getItemCount() {
        return this.f30202f.size();
    }

    public int getItemViewType(int i10) {
        return (i10 + 1) % 2;
    }
}

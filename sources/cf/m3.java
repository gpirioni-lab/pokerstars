package cf;

import ae.a3;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfCasinoBonusGameDelegate;
import nd.r0;
import org.jetbrains.annotations.NotNull;

public final class m3 extends z2 {
    private MfCasinoBonusGameDelegate A = new a(this);
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final View f29857w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final String f29858x;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public final a3 f29859y = a3.a(this.itemView);

    /* renamed from: z  reason: collision with root package name */
    private final boolean f29860z = true;

    public static final class a extends MfCasinoBonusGameDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m3 f29861a;

        a(m3 m3Var) {
            this.f29861a = m3Var;
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public void c() {
            int i10;
            boolean z10;
            RecyclerView.h adapter = this.f29861a.f29859y.f19216e.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            View k02 = this.f29861a.k0();
            RecyclerView.h adapter2 = this.f29861a.f29859y.f19216e.getAdapter();
            int i11 = 0;
            if (adapter2 != null) {
                i10 = adapter2.getItemCount();
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i11 = 8;
            }
            k02.setVisibility(i11);
        }
    }

    public m3(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29857w = view;
        this.f29858x = str;
    }

    /* access modifiers changed from: protected */
    public boolean K() {
        return this.f29860z;
    }

    public void X(@NotNull JsonObject jsonObject, int i10) {
        int i11;
        boolean z10;
        int i12;
        super.X(jsonObject, i10);
        a3 a3Var = this.f29859y;
        int i13 = 0;
        a3Var.b().setVisibility(0);
        a3Var.f19216e.setAdapter(new r0());
        a3Var.f19216e.setVisibility(0);
        View view = this.f29857w;
        RecyclerView.h adapter = this.f29859y.f19216e.getAdapter();
        if (adapter != null) {
            i11 = adapter.getItemCount();
        } else {
            i11 = 0;
        }
        if (i11 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        view.setVisibility(i12);
        RecyclerView.h adapter2 = a3Var.f19216e.getAdapter();
        if (adapter2 != null) {
            i13 = adapter2.getItemCount();
        }
        i0(i13);
    }

    @NotNull
    public final View k0() {
        return this.f29857w;
    }
}

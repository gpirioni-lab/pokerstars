package cf;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import kotlin.jvm.internal.Intrinsics;
import ld.m1;
import ld.o1;
import le.a0;
import org.jetbrains.annotations.NotNull;
import we.e2;

public abstract class s extends RecyclerView.f0 {

    /* renamed from: d  reason: collision with root package name */
    public a0 f30039d;

    public s(@NotNull View view) {
        super(view);
    }

    private final void m(a0 a0Var, JsonObject jsonObject) {
        if (a0Var.r()) {
            TextView textView = (TextView) this.itemView.findViewById(m1.appVersion);
            if (textView == null) {
                LayoutInflater.from(this.itemView.getContext()).inflate(o1.app_version, (ViewGroup) this.itemView, true);
            } else {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setText(e2.b());
            }
            if (!jsonObject.has(RemoteConfigConstants.RequestFieldKey.APP_VERSION)) {
                jsonObject.add(RemoteConfigConstants.RequestFieldKey.APP_VERSION, y7.e().h("default-version-font"));
            }
        }
    }

    private final void s() {
        ViewGroup viewGroup;
        View view = this.itemView;
        if (view instanceof ViewGroup) {
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    viewGroup.getChildAt(i10).setVisibility(8);
                }
            }
        }
    }

    public void n(Fragment fragment) {
    }

    public final void o(@NotNull a0 a0Var, Fragment fragment) {
        if (this.f30039d == null || !Intrinsics.a(a0Var, p())) {
            t(a0Var);
            s();
            JsonObject L = w1.L(y7.e().h(p().c()));
            m(p(), L);
            d.K(this.itemView, L);
            u(fragment);
        }
    }

    @NotNull
    public final a0 p() {
        a0 a0Var = this.f30039d;
        if (a0Var != null) {
            return a0Var;
        }
        return null;
    }

    public void q() {
    }

    public void r() {
    }

    public final void t(@NotNull a0 a0Var) {
        this.f30039d = a0Var;
    }

    public abstract void u(Fragment fragment);
}

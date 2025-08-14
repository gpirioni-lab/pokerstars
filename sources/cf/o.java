package cf;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.y7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import le.a0;
import me.a;
import org.jetbrains.annotations.NotNull;

public abstract class o extends RecyclerView.f0 {
    public o(@NotNull View view, String str, boolean z10) {
        super(view);
        JsonObject f10 = y7.f(str);
        if (z10) {
            d.K(view, f10);
        } else {
            d.h(view, f10);
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
    }

    public void n(@NotNull a0 a0Var) {
    }

    public void o(@NotNull a aVar, int i10) {
    }

    public void p() {
    }

    public String q() {
        return null;
    }

    public String r() {
        return null;
    }

    public void s(boolean z10) {
    }

    public void t() {
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(View view, String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, str, (i10 & 4) != 0 ? true : z10);
    }
}

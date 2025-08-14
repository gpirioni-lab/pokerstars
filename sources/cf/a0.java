package cf;

import ae.o4;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import org.jetbrains.annotations.NotNull;

public final class a0 extends RecyclerView.f0 {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final o4 f29331d;

    public a0(@NotNull View view, @NotNull JsonObject jsonObject) {
        super(view);
        this.f29331d = o4.a(view);
        d.K(view, jsonObject);
    }

    public final void m(String str) {
        if (str != null) {
            this.f29331d.f19983b.setText(str);
        }
    }
}

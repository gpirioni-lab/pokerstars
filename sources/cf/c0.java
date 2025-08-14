package cf;

import ae.l;
import ag.g;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import le.e;
import org.jetbrains.annotations.NotNull;
import ze.i;

public final class c0 extends e {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final l f29482m;

    public c0(@NotNull l lVar, @NotNull JsonObject jsonObject, int i10, @NotNull ViewGroup viewGroup, @NotNull Fragment fragment) {
        super(lVar.b(), jsonObject, i10, (e) null, 8, (DefaultConstructorMarker) null);
        String N;
        this.f29482m = lVar;
        d.K(lVar.b(), jsonObject);
        lVar.b().getLayoutParams().height = -2;
        LinearLayout linearLayout = lVar.f19794b;
        linearLayout.removeAllViews();
        for (JsonElement L : MfLobbyService.n1().s0()) {
            JsonObject L2 = w1.L(L);
            if (g.c(L2.get("visibility"), false, 2, (Object) null) && (N = w1.N(L2.get(TtmlNode.TAG_STYLE))) != null) {
                i.a aVar = i.f40865a;
                o d10 = aVar.d(w1.O(L2.get("uuid"), StyleConstants.SystemFontNames.DEFAULT), N, viewGroup, fragment);
                aVar.a(d10, L2, 0);
                linearLayout.addView(d10.itemView);
            }
        }
    }
}

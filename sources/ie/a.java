package ie;

import ae.b2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import le.b0;
import nd.p0;
import org.jetbrains.annotations.NotNull;
import re.b;

public final class a extends q {
    @NotNull
    public static final C0380a Q = new C0380a((DefaultConstructorMarker) null);
    @NotNull
    private String O = "sn.wizard";
    private b2 P;

    /* renamed from: ie.a$a  reason: collision with other inner class name */
    public static final class C0380a {
        private C0380a() {
        }

        public /* synthetic */ C0380a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ a b(C0380a aVar, String str, b bVar, String str2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                bVar = new b((List) null, 1, (DefaultConstructorMarker) null);
            }
            if ((i10 & 4) != 0) {
                str2 = "sn.wizard";
            }
            return aVar.a(str, bVar, str2);
        }

        @NotNull
        public final a a(@NotNull String str, @NotNull b bVar, @NotNull String str2) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putString("ATTR_LAYOUT_PAYLOAD_KEY", str);
            bundle.putString("ATTR_LAYOUT_PAYLOAD_QUERY", w1.R(bVar));
            bundle.putString("ATTR_GAI_SCREEN_NAME", str2);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @NotNull
    public String i0() {
        return "sn.gai.dontsend";
    }

    public void onAttach(@NotNull Context context) {
        String string;
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("ATTR_GAI_SCREEN_NAME")) != null) {
            this.O = string;
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        sd.a.h(this.O);
        b2 c10 = b2.c(layoutInflater, viewGroup, false);
        this.P = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.P = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        String str2;
        RecyclerView recyclerView;
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("ATTR_LAYOUT_PAYLOAD_KEY");
        } else {
            str = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("ATTR_LAYOUT_PAYLOAD_QUERY")) == null) {
            str2 = "";
        }
        JsonObject G = w1.G(str2);
        List<b0> S1 = MfLobbyService.n1().S1(str);
        b2 b2Var = this.P;
        if (b2Var != null && (recyclerView = b2Var.f19275c) != null) {
            recyclerView.setLayoutManager(new MfLinearLayoutManager(getActivity()));
            recyclerView.setAdapter(new p0(S1, this, G));
        }
    }

    public boolean shouldClose() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        d.K(view, w1.L(y7.e().h("pkr-search-wizard")));
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}

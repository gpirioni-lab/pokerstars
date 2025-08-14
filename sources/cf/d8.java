package cf;

import ag.g;
import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.fragment.app.Fragment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.NGMaxTableSizeTypes;
import com.pokerstars.mppoker.NGTableHasAnteTypes;
import com.pokerstars.mppoker.NGTableHasCapTypes;
import com.pokerstars.mppoker.NGTableVariantTypes;
import com.pokerstars.mppoker.NGTournSpeedTypes;
import com.pokerstars.mppoker.NGTournVariantTypes;
import com.pokerstars.mppoker.PKRGameCategoryType;
import com.pokerstars.mppoker.PKRGameType;
import com.pokerstars.mppoker.VectorTournVariantType;
import de.l0;
import hf.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import sd.c;
import sd.d;
import vf.e0;
import vf.q;
import we.p1;

public final class d8 extends n {

    /* renamed from: e  reason: collision with root package name */
    private final ViewGroup f29548e;

    /* renamed from: f  reason: collision with root package name */
    private final TextView f29549f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final SparseArray<JsonObject> f29550g = new SparseArray<>();

    /* renamed from: h  reason: collision with root package name */
    private final boolean f29551h;

    public d8(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        l0 l0Var;
        boolean z10;
        this.f29548e = (ViewGroup) view.findViewById(m1.buttonsLayout);
        this.f29549f = (TextView) view.findViewById(m1.Eg);
        if (fragment instanceof l0) {
            l0Var = (l0) fragment;
        } else {
            l0Var = null;
        }
        if (l0Var != null) {
            z10 = l0Var.K1();
        } else {
            z10 = false;
        }
        this.f29551h = z10;
    }

    private final boolean A(int i10, String[] strArr) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        ListProvider.Filter A = q.A();
        if (A != null) {
            if (i10 == 1) {
                if (A.getTableVariantTypes() != null && A.getTableVariantTypes().size() > 1) {
                    for (NGTableVariantTypes u10 : A.getTableVariantTypes()) {
                        String u11 = e0.u(u10);
                        if (strArr == null || !m.z(strArr, u11)) {
                            z13 = false;
                            continue;
                        } else {
                            z13 = true;
                            continue;
                        }
                        if (z13) {
                            return true;
                        }
                    }
                }
                if (A.getTableHasCapTypes() != null && A.getTableHasCapTypes().size() > 1) {
                    for (NGTableHasCapTypes q10 : A.getTableHasCapTypes()) {
                        String q11 = e0.q(q10);
                        if (strArr == null || !m.z(strArr, q11)) {
                            z12 = false;
                            continue;
                        } else {
                            z12 = true;
                            continue;
                        }
                        if (z12) {
                            return true;
                        }
                    }
                }
                if (A.getTableHasAnteTypes() != null && A.getTableHasAnteTypes().size() > 1) {
                    for (NGTableHasAnteTypes o10 : A.getTableHasAnteTypes()) {
                        String o11 = e0.o(o10);
                        if (strArr == null || !m.z(strArr, o11)) {
                            z11 = false;
                            continue;
                        } else {
                            z11 = true;
                            continue;
                        }
                        if (z11) {
                            return true;
                        }
                    }
                }
                if (A.getGameCategoryTypes() != null && A.getGameCategoryTypes().size() > 1) {
                    for (PKRGameCategoryType e10 : A.getGameCategoryTypes()) {
                        String e11 = e0.e(e10);
                        if (strArr == null || !m.z(strArr, e11)) {
                            z10 = false;
                            continue;
                        } else {
                            z10 = true;
                            continue;
                        }
                        if (z10) {
                            return true;
                        }
                    }
                }
            } else if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 6 || i10 == 9) {
                            if (A.getTournVariantTypes() == null || A.getTournVariantTypes().size() == 0 || this.f29551h) {
                                return false;
                            }
                            for (NGTournVariantTypes l10 : A.getTournVariantTypes()) {
                                String l11 = e0.l(l10);
                                if (strArr == null || !m.z(strArr, l11)) {
                                    z17 = false;
                                    continue;
                                } else {
                                    z17 = true;
                                    continue;
                                }
                                if (z17) {
                                    return true;
                                }
                            }
                        } else if (i10 != 10) {
                            return false;
                        } else {
                            return true;
                        }
                    } else if (A.getGameSpeeds() == null || A.getGameSpeeds().size() == 0) {
                        return false;
                    } else {
                        for (NGTournSpeedTypes x10 : A.getGameSpeeds()) {
                            String x11 = e0.x(x10);
                            if (strArr == null || !m.z(strArr, x11)) {
                                z16 = false;
                                continue;
                            } else {
                                z16 = true;
                                continue;
                            }
                            if (z16) {
                                return true;
                            }
                        }
                    }
                } else if (A.getMaxTableSizeTypes() == null || A.getMaxTableSizeTypes().size() == 0) {
                    return false;
                } else {
                    for (NGMaxTableSizeTypes s10 : A.getMaxTableSizeTypes()) {
                        String s11 = e0.s(s10);
                        if (strArr == null || !m.z(strArr, s11)) {
                            z15 = false;
                            continue;
                        } else {
                            z15 = true;
                            continue;
                        }
                        if (z15) {
                            return true;
                        }
                    }
                }
            } else if (A.getGameTypes() == null || A.getGameTypes().size() == 0) {
                return false;
            } else {
                for (PKRGameType j10 : A.getGameTypes()) {
                    String j11 = e0.j(j10);
                    if (strArr == null || !m.z(strArr, j11)) {
                        z14 = false;
                        continue;
                    } else {
                        z14 = true;
                        continue;
                    }
                    if (z14) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final List<String> B(JsonObject jsonObject, boolean z10) {
        List list;
        List<String> r02;
        JsonObject u10 = w1.u(jsonObject, "filterData");
        int r10 = w1.r(u10, "filterType", -1);
        String[] y10 = w1.y(u10, "filterValues");
        c cVar = c.f28159a;
        String y11 = y(r10);
        d.a aVar = d.a.kBEInputType_switch;
        String valueOf = String.valueOf(z10);
        if (y10 != null) {
            list = m.r0(y10);
        } else {
            list = null;
        }
        cVar.y(y11, aVar, valueOf, list);
        if (y10 == null || (r02 = m.r0(y10)) == null) {
            return r.j();
        }
        return r02;
    }

    /* access modifiers changed from: private */
    public static final void x(d8 d8Var, ToggleButton toggleButton, CompoundButton compoundButton, boolean z10) {
        JsonObject jsonObject = d8Var.f29550g.get(toggleButton.getId());
        d8Var.B(jsonObject, z10);
        jsonObject.addProperty("checked", Boolean.valueOf(z10));
        i.j().g(d8Var.u(), jsonObject);
    }

    private final String y(int i10) {
        switch (i10) {
            case 1:
                return "GameFormat";
            case 2:
                return "GameType";
            case 3:
                return "TableSize";
            case 4:
                return "GameSpeed";
            case 5:
                return "TournState";
            case 6:
                return "TournVariant";
            case 7:
                return "NumberOfPlayers";
            case 8:
                return "BuyInRange";
            case 9:
                return "TournVariantExcluded";
            case 10:
                return "GameFormatRegular";
            default:
                return "";
        }
    }

    private final boolean z(int i10, String[] strArr) {
        boolean z10;
        ListProvider.Filter v10 = q.v();
        if (v10 != null) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 6) {
                                if (i10 == 9) {
                                    if (v10.getNegateTournVariantTypes() != null) {
                                        VectorTournVariantType negateTournVariantTypes = v10.getNegateTournVariantTypes();
                                        if (negateTournVariantTypes == null || negateTournVariantTypes.size() != 0) {
                                            z10 = false;
                                        } else {
                                            z10 = true;
                                        }
                                        if (!z10) {
                                            if (strArr != null) {
                                                for (String k10 : strArr) {
                                                    if (!v10.getNegateTournVariantTypes().contains(e0.k(k10))) {
                                                        return true;
                                                    }
                                                }
                                            }
                                            return false;
                                        }
                                    }
                                    return true;
                                } else if (i10 != 10) {
                                    return true;
                                } else {
                                    if (strArr != null) {
                                        for (String str : strArr) {
                                            NGTableVariantTypes t10 = e0.t(str);
                                            NGTableHasAnteTypes n10 = e0.n(str);
                                            NGTableHasCapTypes p10 = e0.p(str);
                                            PKRGameCategoryType d10 = e0.d(str);
                                            if (v10.getTableVariantTypes().contains(t10) || v10.getTableHasAnteTypes().contains(n10) || v10.getTableHasCapTypes().contains(p10) || (d10 != null && v10.getGameCategoryTypes().contains(d10))) {
                                                return true;
                                            }
                                        }
                                    }
                                    return false;
                                }
                            } else if (strArr != null) {
                                for (String k11 : strArr) {
                                    if (!v10.getTournVariantTypes().contains(e0.k(k11))) {
                                        return false;
                                    }
                                }
                            }
                        } else if (strArr != null) {
                            for (String w10 : strArr) {
                                if (!v10.getGameSpeeds().contains(e0.w(w10))) {
                                    return false;
                                }
                            }
                        }
                    } else if (strArr != null) {
                        for (String r10 : strArr) {
                            if (!v10.getMaxTableSizeTypes().contains(e0.r(r10))) {
                                return false;
                            }
                        }
                    }
                } else if (strArr != null) {
                    for (String i11 : strArr) {
                        if (!v10.getGameTypes().contains(e0.i(i11))) {
                            return false;
                        }
                    }
                }
            } else if (strArr != null) {
                for (String str2 : strArr) {
                    NGTableVariantTypes t11 = e0.t(str2);
                    NGTableHasAnteTypes n11 = e0.n(str2);
                    NGTableHasCapTypes p11 = e0.p(str2);
                    PKRGameCategoryType d11 = e0.d(str2);
                    if (!v10.getTableVariantTypes().contains(t11) && !v10.getTableHasAnteTypes().contains(n11) && !v10.getTableHasCapTypes().contains(p11) && (d11 == null || !v10.getGameCategoryTypes().contains(d11))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        Context context;
        JsonArray jsonArray;
        boolean z10;
        boolean z11;
        boolean z12;
        JsonObject jsonObject2 = jsonObject;
        String C = p1.C(w1.z(jsonObject2, "title"));
        int i11 = 2;
        int r10 = w1.r(jsonObject2, "filterMinOptions", 2);
        TextView textView = this.f29549f;
        if (textView != null) {
            if (C.length() > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                textView.setText(C);
            } else {
                textView.setVisibility(8);
            }
        }
        Fragment u10 = u();
        Object obj = null;
        if (u10 != null) {
            context = u10.getContext();
        } else {
            context = null;
        }
        LayoutInflater from = LayoutInflater.from(context);
        ViewGroup viewGroup = this.f29548e;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.f29550g.clear();
        JsonArray n10 = w1.n(jsonObject2, FirebaseAnalytics.Param.ITEMS);
        int size = n10.size();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            JsonObject L = w1.L(n10.get(i12));
            if (g.c(L.get("visibility"), false, i11, obj)) {
                JsonObject u11 = w1.u(L, "action");
                if (Intrinsics.a(w1.z(u11, "uuid"), "action-toggle-filter")) {
                    JsonObject u12 = w1.u(u11, "filterData");
                    int r11 = w1.r(u12, "filterType", -1);
                    String[] y10 = w1.y(u12, "filterValues");
                    if (A(r11, y10)) {
                        z10 = z(r11, y10);
                    }
                } else {
                    z10 = false;
                }
                JsonObject f10 = y7.f(w1.z(L, TtmlNode.TAG_STYLE));
                String z13 = w1.z(w1.u(w1.u(L, "custom"), "icon"), "uri");
                jsonArray = n10;
                ToggleButton toggleButton = (ToggleButton) from.inflate(o1.lobby_stack_button, this.f29548e, false);
                toggleButton.setChecked(z10);
                if (toggleButton.getId() == -1) {
                    toggleButton.setId(View.generateViewId());
                }
                toggleButton.setOnCheckedChangeListener(new c8(this, toggleButton));
                if (z13 == null || z13.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    f10.addProperty("drawableStart", z13);
                }
                toggleButton.setText(p1.C(w1.z(L, "title")));
                toggleButton.setTextOn(toggleButton.getText());
                toggleButton.setTextOff(toggleButton.getText());
                com.pokerstars.casinog.views.d.h(toggleButton, f10);
                this.f29550g.put(toggleButton.getId(), u11);
                ViewGroup viewGroup2 = this.f29548e;
                if (viewGroup2 != null) {
                    viewGroup2.addView(toggleButton, i13);
                    i13++;
                }
                i12++;
                n10 = jsonArray;
                i11 = 2;
                obj = null;
            }
            jsonArray = n10;
            i12++;
            n10 = jsonArray;
            i11 = 2;
            obj = null;
        }
        if (i13 < r10) {
            this.itemView.setVisibility(8);
            return;
        }
        com.pokerstars.casinog.views.d.h(this.itemView, y7.f(w1.z(jsonObject2, TtmlNode.TAG_STYLE)));
    }
}

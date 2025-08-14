package ie;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.m;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.bb;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.PKRWizardType;
import com.pokerstars.mppoker.VectorString;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.o1;
import nd.h0;
import oe.d;
import org.jetbrains.annotations.NotNull;
import sd.c;
import vf.q;

public final class e extends bb {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f26247h0 = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a(@NotNull re.b bVar) {
            e eVar = new e();
            Bundle bundle = new Bundle();
            bundle.putBoolean("secondary", true);
            bundle.putString("ARG_CATEGORY_ID", bVar.a().get(0).b());
            bundle.putString("ARG_WIZARD_QUERY", w1.R(bVar));
            eVar.setArguments(bundle);
            return eVar;
        }
    }

    public static final class b implements h0.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f26248a;

        b(e eVar) {
            this.f26248a = eVar;
        }

        public void a(String str, @NotNull q3 q3Var, @NotNull ListProvider.ItemListInfo itemListInfo, @NotNull String str2) {
            x3 f12 = this.f26248a.I;
            if (f12 != null) {
                f12.E(false);
            }
        }

        public void b(@NotNull List<GameItem> list) {
            c.f28159a.m(list);
        }
    }

    @NotNull
    public static final e g1(@NotNull re.b bVar) {
        return f26247h0.a(bVar);
    }

    public h0 Y0(@NotNull String str) {
        String str2;
        boolean z10;
        boolean z11;
        int i10;
        List<re.a> a10;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle arguments = getArguments();
        if (arguments != null) {
            str2 = arguments.getString("ARG_WIZARD_QUERY");
        } else {
            str2 = null;
        }
        re.b bVar = (re.b) w1.l(str2, re.b.class);
        PKRWizardType pKRWizardType = PKRWizardType.PKRWIZ_Unknown;
        int swigValue = pKRWizardType.swigValue();
        if (bVar == null || (a10 = bVar.a()) == null || !(!a10.isEmpty())) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            Integer c10 = bVar.a().get(0).c();
            if (c10 != null) {
                i10 = c10.intValue();
            } else {
                i10 = pKRWizardType.swigValue();
            }
            swigValue = i10;
            for (re.a next : bVar.a()) {
                if (!(next.d() == null || next.a() == null)) {
                    linkedHashMap.put(next.a(), next.d());
                }
            }
        }
        Lobby.WizardRequestData Q = q.f40310c.Q(swigValue, !MfRAMService.R1().P3(), linkedHashMap);
        b bVar2 = new b(this);
        JsonObject a12 = a1();
        if (getLifecycle().b() == m.b.RESUMED) {
            z11 = true;
        } else {
            z11 = false;
        }
        return new h0(str, 30, a12, (d) null, z11, bVar2, (BigInteger) null, Q, (VectorString) null, (Integer) null, (JsonArray) null, 1856, (DefaultConstructorMarker) null);
    }

    @NotNull
    public String getTitleText() {
        return y6.f(i0());
    }

    @NotNull
    public String i0() {
        return "sn.branded.lobby/wizard-results";
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e1("pkr-search-wizard-results");
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_search_wizard_result, viewGroup, false);
    }
}

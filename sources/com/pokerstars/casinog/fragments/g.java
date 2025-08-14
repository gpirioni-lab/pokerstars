package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.m1;
import ld.o1;
import nd.e;
import org.jetbrains.annotations.NotNull;

public final class g extends q {
    @NotNull
    public static final a T = new a((DefaultConstructorMarker) null);
    private ArrayList<le.d> O;
    /* access modifiers changed from: private */
    public b P;
    private e Q;
    private String R;
    @NotNull
    private HashMap<UUID, Boolean> S = new HashMap<>();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g a(@NotNull Bundle bundle) {
            g gVar = new g();
            gVar.setArguments(bundle);
            return gVar;
        }
    }

    public interface b {
        void a();

        void b(@NotNull UUID uuid);
    }

    static final class c extends t implements Function1<UUID, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f24048l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(g gVar) {
            super(1);
            this.f24048l = gVar;
        }

        public final void a(@NotNull UUID uuid) {
            b F0 = this.f24048l.P;
            if (F0 != null) {
                F0.b(uuid);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((UUID) obj);
            return Unit.f39065a;
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f24049l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(g gVar) {
            super(0);
            this.f24049l = gVar;
        }

        public final void invoke() {
            b F0 = this.f24049l.P;
            if (F0 != null) {
                F0.a();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void G0(g gVar, View view) {
        ArrayList<le.d> arrayList;
        if (gVar.getActivity() != null) {
            RecyclerView recyclerView = (RecyclerView) view.findViewById(m1.vertical_recycler_view);
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new MfLinearLayoutManager(gVar.getActivity(), 1, false));
            }
            s activity = gVar.getActivity();
            ArrayList<le.d> arrayList2 = gVar.O;
            if (arrayList2 == null) {
                arrayList = null;
            } else {
                arrayList = arrayList2;
            }
            gVar.Q = new e(activity, arrayList, new c(gVar), new d(gVar), view.getWidth());
            if (gVar.R == null) {
                i iVar = new i(gVar.getActivity(), 1);
                if (recyclerView != null) {
                    recyclerView.addItemDecoration(iVar);
                }
                e eVar = gVar.Q;
                if (eVar == null) {
                    eVar = null;
                }
                eVar.N(gVar.S);
            }
            e eVar2 = gVar.Q;
            if (eVar2 == null) {
                eVar2 = null;
            }
            eVar2.L(gVar.R);
            if (recyclerView != null) {
                e eVar3 = gVar.Q;
                if (eVar3 == null) {
                    eVar3 = null;
                }
                recyclerView.setAdapter(eVar3);
            }
        }
        Fragment r10 = g3.r();
        if (r10 != null) {
            g3.Y(r10, (Navigator.OnCompletedListener) null, 2, (Object) null);
        }
    }

    public final void H0() {
        e eVar = this.Q;
        if (eVar == null) {
            eVar = null;
        }
        eVar.notifyDataSetChanged();
    }

    public final void I0(b bVar) {
        this.P = bVar;
    }

    @NotNull
    public String i0() {
        return "sn.change-avatar";
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.R = arguments.getString("category");
            ArrayList<le.d> parcelableArrayList = arguments.getParcelableArrayList("avatars_data");
            if (parcelableArrayList == null) {
                parcelableArrayList = new ArrayList<>();
            }
            this.O = parcelableArrayList;
            if (arguments.containsKey("see_all_visibility")) {
                this.S = (HashMap) BundleCompat.getSerializable(arguments, "see_all_visibility", HashMap.class);
            }
        }
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(o1.fragment_avatar_panel, viewGroup, false);
        com.pokerstars.casinog.views.d.K(inflate, w1.L(y7.e().h("avatar_panel")));
        return inflate;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.post(new f(this, view));
    }

    public boolean shouldClose() {
        return true;
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}

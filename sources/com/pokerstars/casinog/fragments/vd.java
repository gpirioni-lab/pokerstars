package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.m;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.x3;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.VectorString;
import java.math.BigInteger;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.o1;
import nd.h0;
import oe.d;
import org.jetbrains.annotations.NotNull;

public final class vd extends bb {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f24659h0 = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final vd a(@NotNull String str, boolean z10) {
            vd vdVar = new vd();
            Bundle bundle = new Bundle();
            bundle.putBoolean("secondary", true);
            bundle.putBoolean("ARG_IS_DIALOG", z10);
            bundle.putString("ARG_CATEGORY_ID", "tickets");
            bundle.putString("ARG_TICKET_NAME", str);
            vdVar.setArguments(bundle);
            return vdVar;
        }
    }

    public static final class b implements h0.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ vd f24660a;

        b(vd vdVar) {
            this.f24660a = vdVar;
        }

        public void a(String str, @NotNull q3 q3Var, @NotNull ListProvider.ItemListInfo itemListInfo, @NotNull String str2) {
            x3 x3Var = this.f24660a.I;
            if (x3Var != null) {
                x3Var.E(false);
            }
        }

        public void b(@NotNull List<GameItem> list) {
        }
    }

    @NotNull
    public static final vd f1(@NotNull String str, boolean z10) {
        return f24659h0.a(str, z10);
    }

    public h0 Y0(@NotNull String str) {
        boolean z10;
        String string;
        b bVar = new b(this);
        VectorString vectorString = new VectorString();
        Bundle arguments = getArguments();
        if (!(arguments == null || (string = arguments.getString("ARG_TICKET_NAME")) == null)) {
            vectorString.add(string);
        }
        JsonObject a12 = a1();
        if (getLifecycle().b() == m.b.RESUMED) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new h0(str, 30, a12, (d) null, z10, bVar, (BigInteger) null, (Lobby.WizardRequestData) null, vectorString, (Integer) null, (JsonArray) null, 1728, (DefaultConstructorMarker) null);
    }

    public int Z0() {
        int Z0 = super.Z0();
        boolean z10 = true;
        if (Z0 <= 1) {
            return Z0;
        }
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("ARG_IS_DIALOG")) {
            z10 = false;
        }
        if (z10) {
            return Z0 - 1;
        }
        return Z0;
    }

    public String getTitleText() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_TICKET_NAME");
        }
        return null;
    }

    @NotNull
    public String i0() {
        return "sn.tournament.ticket.detail";
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e1("pkr-tournament-ticket-detail-style");
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(o1.fragment_tournament_ticket_detail, viewGroup, false);
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.I = x3Var;
        x3Var.x(inflate, layoutInflater, bundle);
        return inflate;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.E(true);
        }
    }
}

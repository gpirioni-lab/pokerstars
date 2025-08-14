package com.pokerstars.casinog.fragments;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.content.res.h;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.firebase.messaging.Constants;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.PYRGeoLocationError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class o1 extends pb {
    @NotNull
    public static final a B0 = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final o1 a(@NotNull String str, @NotNull PYRGeoLocationError pYRGeoLocationError, @NotNull String str2, int i10, boolean z10) {
            JsonObject h22 = MfLobbyService.n1().h2(str);
            o1 o1Var = (o1) fe.k1(new o1(), w1.O(h22.get("uri"), ""), (String) null, y6.n(w1.O(h22.get("sn"), "sn.gai.dontsend")));
            Bundle arguments = o1Var.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
                o1Var.setArguments(arguments);
            }
            arguments.putInt("ARG_ERROR", pYRGeoLocationError.ordinal());
            arguments.putString("ARG_ERROR_MESSAGE", str2);
            arguments.putInt("ARG_REF_CON", i10);
            arguments.putBoolean("ARG_WITH_LIVE_PERSON", z10);
            return o1Var;
        }
    }

    @NotNull
    public static final o1 Q1(@NotNull String str, @NotNull PYRGeoLocationError pYRGeoLocationError, @NotNull String str2, int i10, boolean z10) {
        return B0.a(str, pYRGeoLocationError, str2, i10, z10);
    }

    public Drawable e1() {
        return h.f(getResources(), 17301673, (Resources.Theme) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Uri.Builder f1(@NotNull String str) {
        Uri.Builder buildUpon = UrlUtils.safeParseUri("GeoLocationErrorFragment", str).buildUpon();
        int H1 = H1();
        int G1 = G1();
        JsonObject jsonObject = new JsonObject();
        Bundle arguments = getArguments();
        if (arguments != null) {
            jsonObject.addProperty(Constants.IPC_BUNDLE_KEY_SEND_ERROR, (Number) Integer.valueOf(arguments.getInt("ARG_ERROR")));
            jsonObject.addProperty("msg", arguments.getString("ARG_ERROR_MESSAGE"));
            jsonObject.addProperty("refcon", (Number) Integer.valueOf(arguments.getInt("ARG_REF_CON")));
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.getBoolean("ARG_WITH_LIVE_PERSON", false)) {
            buildUpon.appendQueryParameter("ng_livechat", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        buildUpon.appendQueryParameter("ng_data", jsonObject.toString());
        fe.a1(buildUpon, H1, G1);
        return buildUpon;
    }
}

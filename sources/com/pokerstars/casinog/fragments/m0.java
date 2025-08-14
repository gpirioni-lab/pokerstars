package com.pokerstars.casinog.fragments;

import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.a;
import ce.c1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import ld.f0;
import tf.q;
import we.g0;
import we.j;

public class m0 extends c1 {
    private String C0;
    private long D0;

    private Point X1() {
        return g0.w(getActivity());
    }

    public static m0 Y1(String str, String str2, long j10) {
        m0 m0Var = (m0) fe.k1(new m0(), str, (String) null, "sn.deepinfo");
        Bundle arguments = m0Var.getArguments();
        arguments.putString("gameId", str2);
        arguments.putLong("v_id", j10);
        m0Var.setArguments(arguments);
        return m0Var;
    }

    public Drawable e1() {
        return new ColorDrawable(a.getColor(getActivity(), 17170445));
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Uri.Builder f1(@NonNull String str) {
        Uri.Builder buildUpon = UrlUtils.safeParseUri("DeepInfoFragment", str).buildUpon();
        Point X1 = X1();
        buildUpon.appendQueryParameter("ng_gameid", this.C0);
        buildUpon.appendQueryParameter("ng_size", X1.x + "x" + X1.y);
        buildUpon.appendQueryParameter("ng_language", f0.E0());
        buildUpon.appendQueryParameter("ng_license", q.l().o());
        buildUpon.appendQueryParameter("ng_vid", String.valueOf(this.D0));
        fe.a1(buildUpon, 0, 0);
        return buildUpon;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (j.e(arguments)) {
            this.C0 = arguments.getString("gameId");
            this.D0 = arguments.getLong("v_id");
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Point X1 = X1();
        K1(X1.x, X1.y);
    }
}

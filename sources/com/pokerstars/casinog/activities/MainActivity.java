package com.pokerstars.casinog.activities;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.d;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.ExoPlayer;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f4;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import java.util.ArrayList;
import java.util.Iterator;
import ld.f0;
import ld.m1;
import ld.o1;
import ld.r1;
import md.f;
import sd.c;
import we.o0;

public class MainActivity extends d {
    private ArrayList<String> t() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(getString(r1.one_link_prefix));
        String packageName = getApplicationContext().getPackageName();
        for (int i10 = 1; i10 <= 10; i10++) {
            Resources resources = getResources();
            int identifier = resources.getIdentifier("one_link_prefix" + i10, "string", packageName);
            if (identifier != 0) {
                arrayList.add((String) getResources().getText(identifier));
            }
        }
        return arrayList;
    }

    @Nullable
    private Uri u() {
        Intent intent = getIntent();
        if (intent == null || intent.getData() == null) {
            return null;
        }
        return intent.getData();
    }

    private boolean v(String str) {
        return str.contains("af_dp");
    }

    private boolean w(String str) {
        Iterator<String> it = t().iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String x() {
        return "mf - mainactivity (coldstart) bootstrap activity - restarting app...";
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(o1.activity_main);
        f0 A0 = f0.A0();
        if (bundle != null) {
            a3.f30956a.u(this, new f());
            finish();
            A0.onApplicationRestart();
        } else {
            Uri u10 = u();
            if (u10 != null) {
                String uri = u10.toString();
                if (!w(uri) && !v(uri)) {
                    A0.F1(UrlUtils.safeParseUri("MainActivity", uri.replace("deeplink/", "")), (Fragment) null);
                }
            }
        }
        ((ImageView) findViewById(m1.app_image)).setImageResource(o0.o("&logo_psc_compacted"));
    }

    public void onPause() {
        super.onPause();
        overridePendingTransition(0, 0);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (!x7.J1()) {
            y();
        } else {
            PlatformApplication.getInstance().postDelayed(new a(this), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    /* access modifiers changed from: protected */
    public void y() {
        f0.A0().O1();
        if (f4.l().n("mfprefs_app_launch_counter") == 1) {
            c.f28159a.o();
        } else {
            c.f28159a.p();
        }
        Intent intent = new Intent(f0.y0(), MainActivityBase.class);
        intent.setFlags(335609856);
        startActivity(intent);
        finish();
    }
}

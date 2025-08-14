package n;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.s;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import d.a;
import e.x;
import h.d;
import h.f;
import q.j;
import sk.y;
import u.q;

public class b {
    public boolean a(@NonNull s sVar, @NonNull a aVar, @Nullable OTConfiguration oTConfiguration, @NonNull OTUIDisplayReason oTUIDisplayReason) {
        SharedPreferences sharedPreferences;
        boolean z10;
        SharedPreferences sharedPreferences2;
        f fVar;
        boolean z11;
        f fVar2;
        boolean z12;
        s sVar2 = sVar;
        a aVar2 = aVar;
        OTConfiguration oTConfiguration2 = oTConfiguration;
        if (c.k(sVar2, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
            return false;
        }
        SharedPreferences sharedPreferences3 = sVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        SharedPreferences a10 = new d(sVar2, "OTT_DEFAULT_USER", false).a();
        Boolean bool = Boolean.FALSE;
        if (x.v(a10.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            sharedPreferences = new f(sVar2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z10 = true;
        } else {
            z10 = false;
            sharedPreferences = null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ui type ");
        if (z10) {
            sharedPreferences2 = sharedPreferences;
        } else {
            sharedPreferences2 = sharedPreferences3;
        }
        SharedPreferences sharedPreferences4 = sharedPreferences3;
        sb2.append(sharedPreferences2.getInt("OT_UI_MODE_TYPE", 102));
        OTLogger.a(4, "OneTrust", sb2.toString());
        if (!z10) {
            sharedPreferences = sharedPreferences4;
        }
        if (sharedPreferences.getInt("OT_UI_MODE_TYPE", 102) == 101) {
            v.b.f(sVar2, j.B0(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG, aVar2, 0, oTConfiguration2), OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        } else {
            q.Y.getClass();
            Bundle a11 = androidx.core.os.d.a(y.a(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_BANNER_FRAGMENT_TAG));
            q qVar = new q();
            qVar.setArguments(a11);
            qVar.L = aVar2;
            qVar.O = oTConfiguration2;
            v.b.f(sVar2, qVar, OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        }
        OTLogger.a(4, "OneTrust", "Showing Banner");
        OTLogger.a(4, "OneTrust", oTUIDisplayReason.logReason());
        d.b bVar = new d.b(1);
        bVar.f10794f = oTUIDisplayReason;
        if (aVar2 != null) {
            aVar2.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        SharedPreferences sharedPreferences5 = sVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(sVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new f(sVar2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            z11 = false;
            fVar = null;
        }
        if (z11) {
            sharedPreferences5 = fVar;
        }
        if (sharedPreferences5.getInt("OneTrustBannerShownToUser", -1) >= 1) {
            return true;
        }
        SharedPreferences sharedPreferences6 = sVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(sVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar2 = new f(sVar2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
            z12 = true;
        } else {
            z12 = false;
            fVar2 = null;
        }
        if (z12) {
            sharedPreferences6 = fVar2;
        }
        sharedPreferences6.edit().putInt("OneTrustBannerShownToUser", 1).apply();
        return true;
    }
}

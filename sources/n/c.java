package n;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.n;
import androidx.fragment.app.s;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import d.a;
import d.b;
import e.x;
import h.d;
import h.f;
import q.j;
import u.j0;

public class c {
    public boolean a(@NonNull s sVar, @NonNull a aVar, @Nullable OTConfiguration oTConfiguration, @NonNull OTUIDisplayReason oTUIDisplayReason) {
        boolean z10;
        f fVar;
        SharedPreferences sharedPreferences;
        f fVar2;
        f fVar3;
        n nVar;
        f fVar4;
        boolean z11;
        String str;
        boolean z12;
        s sVar2 = sVar;
        a aVar2 = aVar;
        OTConfiguration oTConfiguration2 = oTConfiguration;
        String str2 = OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG;
        if (b.c.k(sVar2, str2)) {
            return false;
        }
        OTLogger.a(4, "OneTrust", "Showing Preference Center");
        OTLogger.a(4, "OneTrust", oTUIDisplayReason.logReason());
        b bVar = new b(5);
        bVar.f10794f = oTUIDisplayReason;
        SharedPreferences sharedPreferences2 = sVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        SharedPreferences a10 = new d(sVar2, "OTT_DEFAULT_USER", false).a();
        Boolean bool = Boolean.FALSE;
        f fVar5 = null;
        if (x.v(a10.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new f(sVar2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            z10 = true;
        } else {
            fVar = null;
            z10 = false;
        }
        StringBuilder sb2 = new StringBuilder();
        f fVar6 = fVar;
        sb2.append("ui type ");
        if (z10) {
            sharedPreferences = sharedPreferences2;
            fVar2 = fVar6;
        } else {
            fVar2 = sharedPreferences2;
            sharedPreferences = fVar2;
        }
        String str3 = "";
        sb2.append(fVar2.getInt("OT_UI_MODE_TYPE", 102));
        OTLogger.a(4, "OneTrust", sb2.toString());
        if (z10) {
            fVar3 = fVar6;
        } else {
            fVar3 = sharedPreferences;
        }
        if (fVar3.getInt("OT_UI_MODE_TYPE", 102) == 101) {
            str2 = OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG;
            nVar = j.B0(str2, aVar2, 1, oTConfiguration2);
        } else {
            nVar = j0.A0(str2, aVar2, oTConfiguration2);
        }
        v.b.f(sVar2, nVar, str2);
        if (aVar2 != null) {
            aVar2.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        SharedPreferences sharedPreferences3 = sVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(sVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            str = str3;
            fVar4 = new f(sVar2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", str));
            z11 = true;
        } else {
            str = str3;
            fVar4 = null;
            z11 = false;
        }
        if (z11) {
            sharedPreferences3 = fVar4;
        }
        if (sharedPreferences3.getInt("OneTrustBannerShownToUser", -1) >= 1) {
            return true;
        }
        SharedPreferences sharedPreferences4 = sVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(sVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar5 = new f(sVar2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", str));
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            sharedPreferences4 = fVar5;
        }
        sharedPreferences4.edit().putInt("OneTrustBannerShownToUser", 1).apply();
        return true;
    }
}

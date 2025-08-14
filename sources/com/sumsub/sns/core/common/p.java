package com.sumsub.sns.core.common;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.sumsub.log.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"Landroidx/fragment/app/Fragment;", "", "url", "", "a", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class p {
    public static final void a(@NotNull Fragment fragment, @NotNull String str) {
        String str2;
        if (r.R(str, "http://", false, 2, (Object) null) || r.R(str, "https://", false, 2, (Object) null)) {
            str2 = str;
        } else {
            str2 = "https://" + str;
        }
        try {
            fragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
        } catch (Exception e10) {
            a.f32454a.e(h.a((Object) fragment), "Can't open url " + str, e10);
        }
    }
}

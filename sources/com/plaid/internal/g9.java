package com.plaid.internal;

import android.content.res.Resources;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.xd;
import com.plaid.link.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class g9 {
    public static /* synthetic */ String a(Common$LocalizedString common$LocalizedString, Resources resources, String str, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            i10 = R.string.plaid_empty_string;
        }
        return a(common$LocalizedString, resources, str, i10);
    }

    @NotNull
    public static final String a(@NotNull Common$LocalizedString common$LocalizedString, @NotNull Resources resources, String str, int i10) {
        if (!common$LocalizedString.hasKey() && !common$LocalizedString.hasTranslation()) {
            return "";
        }
        if (common$LocalizedString.hasTranslation()) {
            String translation = common$LocalizedString.getTranslation();
            return translation == null ? resources.getString(i10) : translation;
        }
        String i11 = Intrinsics.i("plaid_", r.L(common$LocalizedString.getKey(), ".", "_", false, 4, (Object) null));
        int identifier = resources.getIdentifier(i11, "string", str);
        if (str != null && identifier == 0) {
            xd.a.b(xd.f23627a, Intrinsics.i("LocalizedString.toText is missing for: ", i11), false, 2);
        }
        try {
            return resources.getString(identifier);
        } catch (Exception unused) {
            return resources.getString(i10);
        }
    }

    public static final Common$LocalizedString a(@NotNull String str) {
        return (Common$LocalizedString) Common$LocalizedString.newBuilder().b(str).build();
    }
}

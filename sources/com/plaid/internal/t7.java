package com.plaid.internal;

import com.plaid.link.event.LinkEventMetadata;
import com.plaid.link.event.LinkEventViewName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class t7 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final t7 f23303a = new t7();

    public static LinkEventMetadata a(t7 t7Var, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i10) {
        int i11 = i10;
        return new LinkEventMetadata((i11 & 4096) != 0 ? "" : str13, (i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? "" : str6, (i11 & 64) != 0 ? "" : str7, str8, (i11 & 256) != 0 ? "" : str9, (i11 & 512) != 0 ? "" : str10, (i11 & 8192) != 0 ? "" : str14, str11, LinkEventViewName.Companion.fromString$link_sdk_release((i11 & 2048) != 0 ? "" : str12), (i11 & 32768) != 0 ? "" : str16, (String) null, 32768, (DefaultConstructorMarker) null);
    }
}

package com.plaid.internal;

import com.plaid.link.result.LinkError;
import com.plaid.link.result.LinkErrorCode;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkExitMetadata;
import com.plaid.link.result.LinkExitMetadataStatus;
import com.plaid.link.result.LinkInstitution;
import org.jetbrains.annotations.NotNull;

public final class h8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h8 f22245a = new h8();

    @NotNull
    public final LinkExit a(LinkError linkError, @NotNull LinkExitMetadata linkExitMetadata) {
        return new LinkExit(linkError, linkExitMetadata);
    }

    public final LinkInstitution b(String str, String str2) {
        boolean z10;
        boolean z11 = false;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (str2 == null || str2.length() == 0) {
                z11 = true;
            }
            if (!z11) {
                return new LinkInstitution(str, str2);
            }
        }
        return null;
    }

    @NotNull
    public final LinkError a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        return new LinkError(LinkErrorCode.Companion.convert(str), str2, str3, str4);
    }

    public static /* synthetic */ LinkExitMetadata a(h8 h8Var, String str, String str2, String str3, String str4, LinkExitMetadataStatus linkExitMetadataStatus, String str5, int i10) {
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        return h8Var.a((String) null, (String) null, (String) null, str4, (LinkExitMetadataStatus) null, (String) null);
    }

    @NotNull
    public final LinkExitMetadata a(String str, String str2, String str3, String str4, LinkExitMetadataStatus linkExitMetadataStatus, String str5) {
        return new LinkExitMetadata(linkExitMetadataStatus, b(str3, str2), str, str4, str5);
    }

    @NotNull
    public final String a(@NotNull String str, @NotNull String str2) {
        return "{\"link_session_id\":\"" + str + "\",\"request_id\":\"" + str2 + "\"}";
    }
}

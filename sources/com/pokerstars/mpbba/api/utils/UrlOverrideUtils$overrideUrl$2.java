package com.pokerstars.mpbba.api.utils;

import android.net.Uri;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

final class UrlOverrideUtils$overrideUrl$2 extends t implements Function1<String, Uri.Builder> {
    final /* synthetic */ Uri.Builder $builder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UrlOverrideUtils$overrideUrl$2(Uri.Builder builder) {
        super(1);
        this.$builder = builder;
    }

    @NotNull
    public final Uri.Builder invoke(@NotNull String str) {
        return this.$builder.authority(str);
    }
}

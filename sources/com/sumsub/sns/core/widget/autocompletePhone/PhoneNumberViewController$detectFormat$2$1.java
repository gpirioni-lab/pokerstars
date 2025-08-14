package com.sumsub.sns.core.widget.autocompletePhone;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "countryIsoCode", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class PhoneNumberViewController$detectFormat$2$1 extends t implements Function1<String, Boolean> {
    final /* synthetic */ String $excludeCountry;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PhoneNumberViewController$detectFormat$2$1(String str) {
        super(1);
        this.$excludeCountry = str;
    }

    @NotNull
    public final Boolean invoke(@NotNull String str) {
        return Boolean.valueOf(Intrinsics.a(str, this.$excludeCountry));
    }
}

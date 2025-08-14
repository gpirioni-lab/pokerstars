package com.urbanairship.json;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 176)
public final class JsonExtensionsKt$optionalFieldConverted$1 extends t implements Function0<String> {

    /* renamed from: l  reason: collision with root package name */
    final /* synthetic */ String f37445l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JsonExtensionsKt$optionalFieldConverted$1(String str) {
        super(0);
        this.f37445l = str;
    }

    @NotNull
    public final String invoke() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Failed to parse ");
        Intrinsics.f(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        sb2.append(n0.b(Object.class).n());
        sb2.append(" from ");
        sb2.append(this.f37445l);
        return sb2.toString();
    }
}

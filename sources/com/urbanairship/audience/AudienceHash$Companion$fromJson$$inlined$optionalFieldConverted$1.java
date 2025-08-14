package com.urbanairship.audience;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "T", "invoke", "com/urbanairship/json/JsonExtensionsKt$optionalFieldConverted$1"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AudienceHash$Companion$fromJson$$inlined$optionalFieldConverted$1 extends t implements Function0<String> {

    /* renamed from: l  reason: collision with root package name */
    final /* synthetic */ String f36579l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AudienceHash$Companion$fromJson$$inlined$optionalFieldConverted$1(String str) {
        super(0);
        this.f36579l = str;
    }

    @NotNull
    public final String invoke() {
        return "Failed to parse " + n0.b(HashIdentifiers.class).n() + " from " + this.f36579l;
    }
}

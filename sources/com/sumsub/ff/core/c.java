package com.sumsub.ff.core;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\r\u0010\u0005R\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\b\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/sumsub/ff/core/c;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "name", "", "b", "Z", "d", "()Z", "isEnabled", "c", "value", "Lcom/sumsub/ff/core/FeatureFlagValueType;", "Lcom/sumsub/ff/core/FeatureFlagValueType;", "()Lcom/sumsub/ff/core/FeatureFlagValueType;", "type", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lcom/sumsub/ff/core/FeatureFlagValueType;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f32442a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f32443b;

    /* renamed from: c  reason: collision with root package name */
    private final String f32444c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final FeatureFlagValueType f32445d;

    public c(@NotNull String str, boolean z10, String str2, @NotNull FeatureFlagValueType featureFlagValueType) {
        this.f32442a = str;
        this.f32443b = z10;
        this.f32444c = str2;
        this.f32445d = featureFlagValueType;
    }

    public final String c() {
        return this.f32444c;
    }

    public final boolean d() {
        return this.f32443b;
    }
}

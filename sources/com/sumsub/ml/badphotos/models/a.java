package com.sumsub.ml.badphotos.models;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0004\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/sumsub/ml/badphotos/models/a;", "", "", "toString", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "modelName", "", "F", "c", "()F", "score", "", "J", "()J", "executionTimeMs", "<init>", "(Ljava/lang/String;FJ)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f32519a;

    /* renamed from: b  reason: collision with root package name */
    private final float f32520b;

    /* renamed from: c  reason: collision with root package name */
    private final long f32521c;

    public a(@NotNull String str, float f10, long j10) {
        this.f32519a = str;
        this.f32520b = f10;
        this.f32521c = j10;
    }

    public final long a() {
        return this.f32521c;
    }

    @NotNull
    public final String b() {
        return this.f32519a;
    }

    public final float c() {
        return this.f32520b;
    }

    @NotNull
    public String toString() {
        return "UnsatisfactoryPhotosDetectorResult(res=" + this.f32520b + ')';
    }
}

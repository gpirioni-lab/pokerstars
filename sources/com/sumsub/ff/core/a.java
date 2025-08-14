package com.sumsub.ff.core;

import androidx.annotation.VisibleForTesting;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010!J\u0006\u0010\u0003\u001a\u00020\u0002J\u001a\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\n\u001a\u00020\u0002J\u001a\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000f\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\b\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\t\u0010\rR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0010¨\u0006\""}, d2 = {"Lcom/sumsub/ff/core/a;", "", "", "i", "", "isEnabled", "", "value", "c", "b", "a", "Lcom/sumsub/ff/core/c;", "h", "()Lcom/sumsub/ff/core/c;", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "name", "humanReadableDescription", "Z", "d", "()Z", "localOnly", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "remoteValue", "clientOverrideValue", "f", "localOverrideValue", "g", "Lcom/sumsub/ff/core/c;", "defaultValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f32433a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f32434b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f32435c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final AtomicReference<c> f32436d = new AtomicReference<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final AtomicReference<c> f32437e = new AtomicReference<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final AtomicReference<c> f32438f = new AtomicReference<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final c f32439g;

    public a(@NotNull String str, @NotNull String str2, boolean z10, String str3) {
        this.f32433a = str;
        this.f32434b = str2;
        this.f32435c = z10;
        this.f32439g = new c(str, false, str3, FeatureFlagValueType.DEFAULT);
    }

    public final void a() {
        this.f32438f.set((Object) null);
    }

    @NotNull
    public final c b() {
        return this.f32439g;
    }

    @NotNull
    public final String c() {
        return this.f32434b;
    }

    public final boolean d() {
        return this.f32435c;
    }

    @NotNull
    public final String e() {
        return this.f32433a;
    }

    public final String f() {
        return h().c();
    }

    public final boolean g() {
        return h().d();
    }

    @NotNull
    @VisibleForTesting
    public final c h() {
        c cVar;
        c cVar2 = this.f32438f.get();
        if (cVar2 != null) {
            return cVar2;
        }
        c cVar3 = this.f32437e.get();
        if (cVar3 != null) {
            return cVar3;
        }
        if (this.f32435c || (cVar = this.f32436d.get()) == null) {
            return this.f32439g;
        }
        return cVar;
    }

    public final void i() {
        this.f32436d.set((Object) null);
        this.f32438f.set((Object) null);
        this.f32437e.set((Object) null);
    }

    public static /* synthetic */ void a(a aVar, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        aVar.a(z10, str);
    }

    public final void b(boolean z10, String str) {
        this.f32438f.set(new c(this.f32433a, z10, str, FeatureFlagValueType.LOCAL_OVERRIDE));
    }

    public final void c(boolean z10, String str) {
        this.f32436d.set(new c(this.f32433a, z10, str, FeatureFlagValueType.REMOTE));
    }

    public final void a(boolean z10, String str) {
        this.f32437e.set(new c(this.f32433a, z10, str, FeatureFlagValueType.CLIENT_OVERRIDE));
    }
}

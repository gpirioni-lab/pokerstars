package com.sumsub.ff.core;

import com.sumsub.sns.core.data.source.dynamic.b;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nJ\u000e\u0010\t\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u000eJ+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\t\u0010\u0010J+\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/sumsub/ff/core/b;", "", "", "name", "defaultValue", "description", "", "localOnly", "Lcom/sumsub/ff/core/a;", "a", "", "b", "Lcom/sumsub/sns/core/data/source/dynamic/b$b;", "featureFlags", "", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/sumsub/ff/core/a;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "remoteFeatures", "localFeatures", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<String, a> f32440a = new ConcurrentHashMap<>();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, a> f32441b = new ConcurrentHashMap<>();

    @NotNull
    public final Collection<a> a() {
        return this.f32441b.values();
    }

    @NotNull
    public final Collection<a> b() {
        return this.f32440a.values();
    }

    public final void c() {
        for (Map.Entry<String, a> value : this.f32440a.entrySet()) {
            ((a) value.getValue()).i();
        }
        for (Map.Entry<String, a> value2 : this.f32441b.entrySet()) {
            ((a) value2.getValue()).i();
        }
    }

    public static /* synthetic */ a b(b bVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return bVar.b(str, str2, str3);
    }

    public final void a(@NotNull b.C0575b bVar) {
        for (b.C0575b.a aVar : bVar.a()) {
            a aVar2 = this.f32440a.get(aVar.d());
            if (aVar2 != null) {
                aVar2.c(aVar.f(), aVar.e());
            }
        }
    }

    @NotNull
    public final a b(@NotNull String str, @NotNull String str2, String str3) {
        return a(str, str3, str2, true);
    }

    public final a a(@NotNull String str) {
        a aVar = this.f32440a.get(str);
        return aVar == null ? this.f32441b.get(str) : aVar;
    }

    public static /* synthetic */ a a(b bVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return bVar.a(str, str2, str3);
    }

    @NotNull
    public final a a(@NotNull String str, @NotNull String str2, String str3) {
        return a(str, str3, str2, false);
    }

    private final a a(String str, String str2, String str3, boolean z10) {
        if (this.f32441b.contains(str) || this.f32440a.contains(str)) {
            throw new IllegalArgumentException("Feature name " + str + " is already used");
        }
        a aVar = new a(str, str3, z10, str2);
        if (z10) {
            this.f32441b.put(str, aVar);
        } else {
            this.f32440a.put(str, aVar);
        }
        return aVar;
    }
}

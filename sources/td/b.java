package td;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.pokerstars.casinog.analytics.reporting.b f28393a;

    /* renamed from: b  reason: collision with root package name */
    private final long f28394b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Object> f28395c;

    /* renamed from: d  reason: collision with root package name */
    private long f28396d;

    public b(@NotNull com.pokerstars.casinog.analytics.reporting.b bVar, long j10, long j11, @NotNull Map<String, ? extends Object> map) {
        this.f28393a = bVar;
        this.f28394b = j10;
        this.f28395c = map;
        this.f28396d = j11;
    }

    public final long a() {
        return this.f28394b;
    }

    @NotNull
    public final Map<String, Object> b() {
        return this.f28395c;
    }

    public final long c() {
        return this.f28396d;
    }

    @NotNull
    public final com.pokerstars.casinog.analytics.reporting.b d() {
        return this.f28393a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(com.pokerstars.casinog.analytics.reporting.b bVar, long j10, long j11, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, j10, (i10 & 4) != 0 ? 0 : j11, map);
    }

    public b(@NotNull b bVar, long j10) {
        this.f28393a = bVar.f28393a;
        this.f28394b = j10 + bVar.f28394b;
        this.f28395c = bVar.f28395c;
    }
}

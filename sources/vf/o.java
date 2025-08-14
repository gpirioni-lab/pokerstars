package vf;

import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class o {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f40294g = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Long> f40295a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Long> f40296b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Long> f40297c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Long> f40298d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, Long> f40299e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, Long> f40300f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final Map<String, Long> b(JsonObject jsonObject, String str) {
            return w1.b(w1.u(jsonObject, str));
        }
    }

    public o(@NotNull JsonObject jsonObject) {
        a aVar = f40294g;
        this.f40295a = aVar.b(jsonObject, "stakes");
        this.f40296b = aVar.b(jsonObject, "buyin");
        this.f40297c = aVar.b(jsonObject, "6plusholdemnl-stakes");
        this.f40298d = aVar.b(jsonObject, "pff-stakes");
        this.f40299e = aVar.b(jsonObject, "pff-buyin");
        this.f40300f = aVar.b(jsonObject, "pff-6plusholdemnl-stakes");
    }

    @NotNull
    public final Map<String, Long> a() {
        return this.f40299e;
    }

    @NotNull
    public final Map<String, Long> b() {
        return this.f40298d;
    }

    @NotNull
    public final Map<String, Long> c() {
        return this.f40296b;
    }

    @NotNull
    public final Map<String, Long> d() {
        return this.f40295a;
    }
}

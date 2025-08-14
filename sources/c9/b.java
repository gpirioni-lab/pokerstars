package c9;

import android.content.Context;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0016R2\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00060\rj\b\u0012\u0004\u0012\u00020\u0006`\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lc9/b;", "Lc9/c;", "Landroid/content/Context;", "applicationContext", "", "j", "", "event", "brandId", "g", "", "i", "h", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "c", "Ljava/util/HashSet;", "getLogs", "()Ljava/util/HashSet;", "setLogs", "(Ljava/util/HashSet;)V", "logs", "<init>", "()V", "d", "a", "infra_release"}, k = 1, mv = {1, 6, 0})
public class b extends c {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f17404d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private HashSet<String> f17405c = new HashSet<>();

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lc9/b$a;", "", "", "KEY_LOG_SERVICE_TYPE_EVENT_MANAGER", "Ljava/lang/String;", "TAG", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void g(@NotNull String str, @NotNull String str2) {
        boolean z10;
        if (this.f17405c.isEmpty()) {
            Set<String> c10 = c(a(str2, "log_service_type_event_manager"));
            if (c10 == null || c10.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (c10 != null) {
                    this.f17405c = (HashSet) c10;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.util.HashSet<kotlin.String>{ kotlin.collections.TypeAliasesKt.HashSet<kotlin.String> }");
                }
            }
        }
        this.f17405c.add(str);
        f(a(str2, "log_service_type_event_manager"), this.f17405c);
    }

    public void h(@NotNull String str) {
        this.f17405c.clear();
        e(a(str, "log_service_type_event_manager"));
    }

    public Set<String> i(@NotNull String str) {
        return c(a(str, "log_service_type_event_manager"));
    }

    public final void j(@NotNull Context context) {
        d(context);
    }
}

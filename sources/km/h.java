package km;

import im.v;
import im.w;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class h {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f42518b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final h f42519c = new h(r.j());
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<v> f42520a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h a(@NotNull w wVar) {
            if (wVar.q() == 0) {
                return b();
            }
            return new h(wVar.r(), (DefaultConstructorMarker) null);
        }

        @NotNull
        public final h b() {
            return h.f42519c;
        }
    }

    private h(List<v> list) {
        this.f42520a = list;
    }

    public /* synthetic */ h(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }
}

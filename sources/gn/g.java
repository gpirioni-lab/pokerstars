package gn;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f41726a;

    public static final class a extends g {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final a f41727b = new a();

        private a() {
            super(false, (DefaultConstructorMarker) null);
        }
    }

    public static final class b extends g {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f41728b;

        public b(@NotNull String str) {
            super(false, (DefaultConstructorMarker) null);
            this.f41728b = str;
        }
    }

    public static final class c extends g {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final c f41729b = new c();

        private c() {
            super(true, (DefaultConstructorMarker) null);
        }
    }

    private g(boolean z10) {
        this.f41726a = z10;
    }

    public /* synthetic */ g(boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10);
    }

    public final boolean a() {
        return this.f41726a;
    }
}

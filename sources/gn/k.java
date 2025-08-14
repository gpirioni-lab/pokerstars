package gn;

import gn.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import pl.y;

public abstract class k implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f41741a;

    public static final class a extends k {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final a f41742b = new a();

        private a() {
            super("must be a member function", (DefaultConstructorMarker) null);
        }

        public boolean b(@NotNull y yVar) {
            return yVar.I() != null;
        }
    }

    public static final class b extends k {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final b f41743b = new b();

        private b() {
            super("must be a member or an extension function", (DefaultConstructorMarker) null);
        }

        public boolean b(@NotNull y yVar) {
            return (yVar.I() == null && yVar.L() == null) ? false : true;
        }
    }

    private k(String str) {
        this.f41741a = str;
    }

    public /* synthetic */ k(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String a(@NotNull y yVar) {
        return f.a.a(this, yVar);
    }

    @NotNull
    public String getDescription() {
        return this.f41741a;
    }
}

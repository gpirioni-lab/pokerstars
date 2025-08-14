package gn;

import gn.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import pl.y;

public abstract class t implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f41794a;

    public static final class a extends t {

        /* renamed from: b  reason: collision with root package name */
        private final int f41795b;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(int r3) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "must have at least "
                r0.append(r1)
                r0.append(r3)
                java.lang.String r1 = " value parameter"
                r0.append(r1)
                r1 = 1
                if (r3 <= r1) goto L_0x0018
                java.lang.String r1 = "s"
                goto L_0x001a
            L_0x0018:
                java.lang.String r1 = ""
            L_0x001a:
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r1 = 0
                r2.<init>(r0, r1)
                r2.f41795b = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gn.t.a.<init>(int):void");
        }

        public boolean b(@NotNull y yVar) {
            return yVar.h().size() >= this.f41795b;
        }
    }

    public static final class b extends t {

        /* renamed from: b  reason: collision with root package name */
        private final int f41796b;

        public b(int i10) {
            super("must have exactly " + i10 + " value parameters", (DefaultConstructorMarker) null);
            this.f41796b = i10;
        }

        public boolean b(@NotNull y yVar) {
            return yVar.h().size() == this.f41796b;
        }
    }

    public static final class c extends t {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final c f41797b = new c();

        private c() {
            super("must have no value parameters", (DefaultConstructorMarker) null);
        }

        public boolean b(@NotNull y yVar) {
            return yVar.h().isEmpty();
        }
    }

    public static final class d extends t {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final d f41798b = new d();

        private d() {
            super("must have a single value parameter", (DefaultConstructorMarker) null);
        }

        public boolean b(@NotNull y yVar) {
            return yVar.h().size() == 1;
        }
    }

    private t(String str) {
        this.f41794a = str;
    }

    public /* synthetic */ t(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String a(@NotNull y yVar) {
        return f.a.a(this, yVar);
    }

    @NotNull
    public String getDescription() {
        return this.f41794a;
    }
}

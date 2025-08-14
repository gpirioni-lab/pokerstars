package gm;

import em.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mm.e;
import nm.b;
import org.jetbrains.annotations.NotNull;
import ym.t;

public interface q extends t {

    public static abstract class a {

        /* renamed from: gm.q$a$a  reason: collision with other inner class name */
        public static final class C0754a extends a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final byte[] f41705a;

            @NotNull
            public final byte[] b() {
                return this.f41705a;
            }
        }

        public static final class b extends a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final s f41706a;

            /* renamed from: b  reason: collision with root package name */
            private final byte[] f41707b;

            public b(@NotNull s sVar, byte[] bArr) {
                super((DefaultConstructorMarker) null);
                this.f41706a = sVar;
                this.f41707b = bArr;
            }

            @NotNull
            public final s b() {
                return this.f41706a;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ b(s sVar, byte[] bArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(sVar, (i10 & 2) != 0 ? null : bArr);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final s a() {
            b bVar = this instanceof b ? (b) this : null;
            if (bVar != null) {
                return bVar.b();
            }
            return null;
        }
    }

    a a(@NotNull g gVar, @NotNull e eVar);

    a c(@NotNull b bVar, @NotNull e eVar);
}

package xl;

import em.g;
import em.u;
import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nm.b;
import nm.c;
import org.jetbrains.annotations.NotNull;

public interface p {
    Set<String> a(@NotNull c cVar);

    u b(@NotNull c cVar, boolean z10);

    g c(@NotNull a aVar);

    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final b f46848a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f46849b;

        /* renamed from: c  reason: collision with root package name */
        private final g f46850c;

        public a(@NotNull b bVar, byte[] bArr, g gVar) {
            this.f46848a = bVar;
            this.f46849b = bArr;
            this.f46850c = gVar;
        }

        @NotNull
        public final b a() {
            return this.f46848a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f46848a, aVar.f46848a) && Intrinsics.a(this.f46849b, aVar.f46849b) && Intrinsics.a(this.f46850c, aVar.f46850c);
        }

        public int hashCode() {
            int hashCode = this.f46848a.hashCode() * 31;
            byte[] bArr = this.f46849b;
            int i10 = 0;
            int hashCode2 = (hashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            g gVar = this.f46850c;
            if (gVar != null) {
                i10 = gVar.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "Request(classId=" + this.f46848a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f46849b) + ", outerClass=" + this.f46850c + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(b bVar, byte[] bArr, g gVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, (i10 & 2) != 0 ? null : bArr, (i10 & 4) != 0 ? null : gVar);
        }
    }
}
